package com.rspaint.ui;

import lombok.Getter;
import lombok.Setter;
import net.runelite.api.Client;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class ShapeToolbarButton extends ToolbarButton {
    public enum SelectedShape {
        RECTANGLE,
        ELLIPSE,
        LINE,
    }

    // Current shape to draw
    @Getter
    private SelectedShape selectedShape;

    public ShapeToolbarButton(int index) {
        super(index);
        this.selectedShape = SelectedShape.RECTANGLE;
        this.toolTipText = "Draw Rectangle";
    }

    // Cycle through shapes
    public void cycleSelectedShape(){
        if (selectedShape == SelectedShape.RECTANGLE){
            setSelectedShape(SelectedShape.ELLIPSE);
        }
        else if (selectedShape == SelectedShape.ELLIPSE){
            setSelectedShape(SelectedShape.LINE);
        }
        else if (selectedShape == SelectedShape.LINE){
            setSelectedShape(SelectedShape.RECTANGLE);
        }
    }

    // Sets the shape and updates the tooltip
    public void setSelectedShape(SelectedShape selectedShape) {
        this.selectedShape = selectedShape;
        switch (this.selectedShape) {
            case RECTANGLE:
                this.toolTipText = "Draw Rectangle";
                break;
            case ELLIPSE:
                this.toolTipText = "Draw Ellipse";
                break;
            case LINE:
                this.toolTipText = "Draw Line";
                break;
        }
    }

    @Override
    public void draw(Graphics2D g, Client ctx) {
        super.draw(g, ctx);
        g.setColor(Color.LIGHT_GRAY);
        Rectangle r2 = new Rectangle(this.bounds.x, this.bounds.y, this.bounds.width, this.bounds.height);
        r2.grow(-3, -3);
        switch (this.selectedShape) {
            case RECTANGLE:
                g.draw(r2);
                break;
            case ELLIPSE:
                Ellipse2D ellipse = new Ellipse2D.Float(r2.x, r2.y, r2.width, r2.height);
                g.draw(ellipse);
                break;
            case LINE:
                g.drawLine(r2.x, r2.y, r2.x + r2.width, r2.y + r2.height);
                break;
        }
    }
}
