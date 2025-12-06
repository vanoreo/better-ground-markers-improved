package com.rspaint.util;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;

public class Brush {
    public enum BrushType {
        DRAW,
        ERASE,
        RECTANGLE,
        ELLIPSE,
        LINE
    }

    @Getter @Setter
    private Color primaryColor;
    @Getter @Setter
    private Color secondaryColor;
    @Getter @Setter
    private int strokeSize;
    @Getter
    private BrushType brushType;
    @Getter @Setter
    private String brushDescription;

    public Brush(){
        this.primaryColor = Color.BLACK;
        this.secondaryColor = Color.WHITE;
        this.strokeSize = 1;
        this.brushType = BrushType.DRAW;
        this.brushDescription = "Draw";
    }

    // Sets the brush type
    public void setBrushType(BrushType brushType) {
        this.brushType = brushType;
        switch (brushType) {
            case ERASE:
                this.brushDescription = "Erase";
                break;
            case RECTANGLE:
                this.brushDescription = "Draw rectangle";
                break;
            case ELLIPSE:
                this.brushDescription = "Draw ellipse";
                break;
            case LINE:
                this.brushDescription = "Draw line";
                break;
            default:
                this.brushDescription = "Draw";
                break;
        }
    }
}
