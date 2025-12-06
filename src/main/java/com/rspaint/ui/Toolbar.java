package com.rspaint.ui;

import net.runelite.api.Client;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Toolbar {
    int x;
    int y;

    ArrayList<ToolbarButton> buttonList = new ArrayList<>();
    BrushToolbarButton brushToolbarButton = new BrushToolbarButton(0);
    StrokeSizeToolbarButton strokeSizeButton = new StrokeSizeToolbarButton(1);
    ColorToolbarButton colorButton1 = new ColorToolbarButton(2, Color.BLACK);
    ColorToolbarButton colorButton2 = new ColorToolbarButton(3, Color.WHITE);

    ToolbarState toolbarState = ToolbarState.BRUSH;


    public enum ToolbarState {
        BRUSH,
        ERASE,
        STROKE_SIZE,
        SHAPE,
        PRIMARY_COLOR,
        SECONDARY_COLOR
    }

    public Toolbar() {
        brushToolbarButton.selected = true;
        // Throw them into the list for convenience
        buttonList.add(brushToolbarButton);
        buttonList.add(strokeSizeButton);
        buttonList.add(colorButton1);
        buttonList.add(colorButton2);
        // Stroke size -> Prompt a number
        // Color -> Prompt a color
        // Brush -> (When clicked again) cycle through Brush, Circle, Line, Square, etc.
    }

    public void draw(Graphics2D g, Client ctx) {
        for (ToolbarButton button : buttonList) {
            button.draw(g, ctx);
        }
    }

    // Returns the button that the mouse is over right now
    public ToolbarButton getMouseOverButton(Client ctx){
        for  (ToolbarButton button : buttonList){
            if (button.mouseOver(ctx)){
                return button;
            }
        }
        return null;
    }

    public ToolbarButton getSelectedButton(){
        for (ToolbarButton button : buttonList){
            if (button.selected){
                return button;
            }
        }
        return null;
    }

    // Toggles one button on and all the others off
    public void select(ToolbarButton buttonToSelect){
        for (ToolbarButton button : buttonList) {
            if (button == buttonToSelect){
                button.setSelected(true);
            }
            else{
                button.setSelected(false);
            }
        }
    }

    // If the mouse is over *any* button return true
    public boolean mouseOverAny(Client ctx){
        return getMouseOverButton(ctx) != null;
    }

    public Color getPrimaryColor(){
        return colorButton1.getColor();
    }
    public Color getSecondaryColor(){
        return colorButton2.getColor();
    }

    public double getStroke(){
        return this.strokeSizeButton.getStrokeSize();
    }

    public void setStroke(double stroke){
        this.strokeSizeButton.setStrokeSize(stroke);
    }
}
