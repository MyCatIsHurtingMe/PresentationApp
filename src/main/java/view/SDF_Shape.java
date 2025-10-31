package view;


import com.google.gson.annotations.*;

import java.awt.*;

public class SDF_Shape extends SDF_Object {
    @Expose
    protected int x, y, width, height;
    protected double trueX,trueY,trueWidth,trueHeight;
    protected int xAnchor,yAnchor,widthAnchor,heightAnchor;
    protected double xChange,yChange,widthChange,heightChange;
    @Override
    public int getX(){
        return x;
    }
    public void setX(int i){x=i;}
    @Override
    public int getY(){
        return y;
    }
    public void setY(int i){y=i;}
    @Override
    public int getWidth(){
        return width;
    }
    public void setWidth(int i){width=i;}
    @Override
    public int getHeight(){
        return height;
    }
    public void setHeight(int i){height=i;}
    public int getXAnchor(){
        return xAnchor;
    }
    public int getYAnchor(){
        return yAnchor;
    }
    public int getWidthAnchor(){
        return widthAnchor;
    }
    public int getHeightAnchor(){
        return heightAnchor;
    }
    public void setAnchors(){
        xAnchor=x;
        yAnchor=y;
        widthAnchor=width;
        heightAnchor=height;
    }
    public void setChanges(){
        xChange= (double) (xAnchor - x) /50;
        yChange= (double) (yAnchor - y) /50;
        widthChange= (double) (widthAnchor - width) /50;
        heightChange= (double) (heightAnchor - height) /50;
        trueX=x;
        trueY=y;
        trueWidth=width;
        trueHeight=height;
    }

    public SDF_Shape(int x, int y, int width, int height) {
        super();
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Checks if a point clicked is within an object
    public boolean contains(Point point) {
        return x <= point.x && point.x <= x + width && y <= point.y && point.y <= y + height;
    }
    // Moves current object selected taking mouse point as input
    public void move(Point point){
        x = point.x - width/2;
        y = point.y - height/2;
    }
    public void moveShape(){
        trueX+=xChange;
        trueY+=yChange;
        trueWidth+=widthChange;
        trueHeight+=heightChange;
        x=(int)trueX;
        y=(int)trueY;
        width=(int)trueWidth;
        height=(int)trueHeight;
    }
}