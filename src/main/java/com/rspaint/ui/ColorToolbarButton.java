package com.rspaint.ui;

import lombok.Getter;
import lombok.Setter;
import net.runelite.api.Client;
import javax.swing.*;
import java.awt.*;

public class ColorToolbarButton extends ToolbarButton {
    @Setter @Getter
    private Color color;

    public ColorToolbarButton(int index, Color color) {
        super(index);
        this.toolTipText = "Select color";
        if (color == null) {
            this.color = Color.LIGHT_GRAY;
        }
        else {
            this.color = color;
        }
    }

    @Override public void draw(Graphics2D g, Client ctx) {
        if (this.color != null) {
            g.setColor(this.color);
            g.fill(this.bounds);
            g.setColor(Color.GRAY);
            g.draw(this.bounds);
        }
    }

    // Swaps colors with another ColorToolbarButton
    public void onDrag(ColorToolbarButton b) {
        Color tmp = this.color;
        this.color = b.getColor();
        b.setColor(tmp);
    }
}
