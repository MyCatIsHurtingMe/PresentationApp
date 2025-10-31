package view.LogicGateComponents;

import com.google.gson.annotations.*;
import view.SDF_Object;
import view.SDF_Shape;

import java.awt.*;

public class LogicGateObject extends SDF_Object {
    @Expose
    protected boolean output;
    @Expose
    protected int x;
    @Expose
    protected int y;
    @Expose
    protected int width;
    @Expose
    protected int height;
    public LogicGateObject(int x, int y) {
        this.x=x;
        this.y=y;
    }
    public void defineOutput(){
    }
    public boolean getOutput(){
        return output;
    }
    public boolean contains(Point point) {
        return x <= point.x && point.x <= x + width && y <= point.y && point.y <= y + height;
    }
    public void addInput(LogicGateConnector l){

    }

    public void addOutput(LogicGateConnector l) {
    }
    public void initialiseInputArray(){}
    public void setInputPairing(int i) {}
    public void setOutputPairing(int i) {}
    public void removeInputConnector(LogicGateConnector l){}
    public void removeOutputConnector(LogicGateConnector l) {}
}
