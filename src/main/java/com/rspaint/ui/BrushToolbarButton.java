package com.rspaint.ui;

import net.runelite.api.Client;
import net.runelite.api.SpritePixels;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.nio.Buffer;

public class BrushToolbarButton extends ToolbarButton {

    private BrushState brushState;

    public enum BrushState {
        DRAW,
        ERASE,
        RECTANGLE,
        ELLIPSE,
        LINE
    }

    public BrushToolbarButton(int index) {
        super(index);
        this.brushState = BrushState.DRAW;
        this.toolTipText = "Draw";
    }

    public void setBrushState(BrushState brushState) {
        this.brushState = brushState == null ? BrushState.DRAW : brushState;
        switch (this.brushState) {
            case ERASE:
                this.toolTipText = "Erase";
                break;
            case RECTANGLE:
                this.toolTipText = "Draw rectangle";
                break;
            case ELLIPSE:
                this.toolTipText = "Draw ellipse";
                break;
            case LINE:
                this.toolTipText = "Draw line";
                break;
            default:
                this.toolTipText = "Draw";
                break;
        }
    }

    public void cycleBrushState(){
        switch (this.brushState){
            case DRAW:
                setBrushState(BrushState.ERASE);
                break;
            case ERASE:
                setBrushState(BrushState.RECTANGLE);
                break;
            case RECTANGLE:
                setBrushState(BrushState.ELLIPSE);
                break;
            case ELLIPSE:
                setBrushState(BrushState.LINE);
                break;
            default:
                setBrushState(BrushState.DRAW);
        }
    }

    public void toggleBrushMode(){
        if (this.brushState == BrushState.DRAW){
            this.brushState = BrushState.ERASE;
            this.toolTipText = "Erase";
        }
        else {
            this.brushState = BrushState.DRAW;
            this.toolTipText = "Draw";
        }
    }

    // Draws a brush tool
    @Override
    public void draw(Graphics2D g, Client ctx) {
        int BRUSH_ICON_ID = 19517;
        int ERASER_ICON_ID = 3188;
        super.draw(g, ctx);
        SpritePixels sprite;
        BufferedImage iconBuffer;
        Image icon;
        Rectangle r2 = new Rectangle(this.bounds.x, this.bounds.y, this.bounds.width, this.bounds.height);
        r2.grow(-3, -3);

        // Depending on the selected brush, draw accordingly
        switch (this.brushState){
            case ERASE:
                sprite = ctx.createItemSprite(ERASER_ICON_ID, 1, 1, SpritePixels.DEFAULT_SHADOW_COLOR, 0, true, 512);
                iconBuffer = sprite.toBufferedImage();
                icon = iconBuffer.getScaledInstance(this.bounds.width - 3, this.bounds.height - 3, BufferedImage.SCALE_DEFAULT);
                g.drawImage(icon, this.bounds.x + 3, this.bounds.y + 3, null);
                break;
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
            default:
                sprite = ctx.createItemSprite(BRUSH_ICON_ID, 1, 1, SpritePixels.DEFAULT_SHADOW_COLOR, 0, true, 512);
                iconBuffer = sprite.toBufferedImage();
                icon = iconBuffer.getScaledInstance(this.bounds.width - 3, this.bounds.height - 3, BufferedImage.SCALE_DEFAULT);
                g.drawImage(icon, this.bounds.x + 3, this.bounds.y + 3, null);
                break;
        }



        //int iconId = this.brushState == BrushState.DRAW ? BRUSH_ICON_ID : ERASER_ICON_ID;
        //SpritePixels sprite = ctx.createItemSprite(iconId, 1, 1, SpritePixels.DEFAULT_SHADOW_COLOR, 0, true, 512);
        //BufferedImage iconBuffer = sprite.toBufferedImage();
        //Image icon = iconBuffer.getScaledInstance(this.bounds.width - 3, this.bounds.height - 3, BufferedImage.SCALE_DEFAULT);
        //g.drawImage(icon, this.bounds.x + 3, this.bounds.y + 3, null);

    }
}
