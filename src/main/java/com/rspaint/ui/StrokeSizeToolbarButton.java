package com.rspaint.ui;

import lombok.Getter;
import lombok.Setter;
import net.runelite.api.Client;

import java.awt.*;

public class StrokeSizeToolbarButton extends ToolbarButton {
    @Getter @Setter
    double strokeSize = 1.0;

    public StrokeSizeToolbarButton(int index){
        super(index);
        this.toolTipText = "Select stroke size";
    }

    // Draw the stroke numerically
    @Override public void draw(Graphics2D g, Client ctx) {
        FontMetrics metrics = g.getFontMetrics();
        super.draw(g, ctx);
        String str = String.format("%d", (int)this.strokeSize);
        int x = this.bounds.x + (this.bounds.width - metrics.stringWidth(str)) / 2;
        int y = this.bounds.y + ((this.bounds.height - metrics.getHeight()) / 2) + metrics.getAscent();
        g.setColor(Color.LIGHT_GRAY);
        g.drawString(String.format(str), x, y);
    }

}
