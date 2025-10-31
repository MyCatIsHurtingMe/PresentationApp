package view.LogicGateComponents;

import com.google.gson.annotations.*;
import view.ShapeDrawer3;

import java.awt.*;

public class LogicGateConnector extends LogicGateObject {
    private LogicGateObject startObject;
    private LogicGateObject endObject;
    @Expose
    private int startPairing;
    @Expose
    private  int endPairing;
    @Expose
    private int x2;
    @Expose
    private int y2;
    public LogicGateConnector() {
        super(0,0);
        objectType= ShapeDrawer3.ShapeType.CONNECTOR;
    }
    @Override
    public void addStartObject(LogicGateObject l){
        startObject=l;
        x=startObject.getX()+(startObject.getWidth()/2);
        y=startObject.getY()+(startObject.getHeight()/2);
        x2=startObject.getX()+(startObject.getWidth()/2);
        y2=startObject.getY()+(startObject.getHeight()/2);
    }
    public LogicGateObject getStartObject() {
        return startObject;
    }
    public void addEndObject(LogicGateObject l){
        endObject=l;
        x2=endObject.getX()+(endObject.getWidth()/2);
        y2=endObject.getY()+(endObject.getHeight()/2);
        defineOutput();
    }
    public LogicGateObject getEndObject() {
        return endObject;
    }
    public void move(){
        x = startObject.getX() + (startObject.getWidth() / 2);
        y = startObject.getY() + (startObject.getHeight() / 2);
        x2 = endObject.getX() + (endObject.getWidth() / 2);
        y2 = endObject.getY() + (endObject.getHeight() / 2);
    }
    public void draw(Graphics2D g){
        if(output)g.setColor(Color.GREEN);
        if(!output)g.setColor(Color.RED);
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(x, y, x2, y2);
    }
    @Override
    public void defineOutput(){
        output=startObject.getOutput();
        endObject.defineOutput();
    }
    public int getStartPairing(){
        return startPairing;
    }
    public void setStartPairing(int i){
        startPairing=i;
    }
    public int getEndPairing(){
        return endPairing;
    }
    public void setEndPairing(int i){
        endPairing=i;
    }
    public int getX(){
        return x;
    }
    public void setX(int i){
        x=i;
    }
    public int getY(){
        return y;
    }
    public void setY(int i){
        y=i;
    }
    public int getX2(){
        return x2;
    }
    public void setX2(int i){
        x2=i;
    }
    public int getY2(){
        return y2;
    }
    public void setY2(int i){
        y2=i;
    }
    public int getWidth(){
        return width;
    }
    public void setWidth(int i){
        width=i;
    }
    public int getHeight(){
        return height;
    }
    public void setHeight(int i){
        height=i;
    }
}
