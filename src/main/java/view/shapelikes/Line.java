package view.shapelikes;

import com.google.gson.annotations.*;
import view.SDF_Object;
import view.ShapeDrawer3;

import java.awt.*;


public class Line extends SDF_Object {
    private Point startPoint;
    private Point endPoint;
    @Expose
    private double startX;
    @Expose
    private double startY;
    @Expose
    private double endX;
    @Expose
    private double endY;

    public Line(Point startPoint,Point endPoint) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        objectType= ShapeDrawer3.ShapeType.LINE;
    }

    public void draw(Graphics2D g) {
        g.setColor(colour);
        g.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(startPoint.x, startPoint.y, endPoint.x, endPoint.y);
    }
    public Point getStartPoint(){
        return startPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }
    public void setStartPoint(double x, double y){
        startPoint.setLocation(x,y);
    }
    public void setEndPoint(double x, double y){
        endPoint.setLocation(x,y);
    }
    public void savePrep(){
        colourG=colour.getGreen();
        colourB=colour.getBlue();
        colourR=colour.getRed();
        colourA=colour.getAlpha();
        fillG=fill.getGreen();
        fillB=fill.getBlue();
        fillR=fill.getRed();
        fillA=fill.getAlpha();
        startX=startPoint.getX();
        startY=startPoint.getY();
        endX=endPoint.getX();
        endY=endPoint.getY();
    }
    public void loadPrep(){
        colour=new Color(colourR,colourG,colourB,colourA);
        fill=new Color(fillR,fillG,fillB,fillA);
        startPoint=new Point((int)startX,(int)startY);
        endPoint=new Point((int)endX,(int)endY);
    }
}