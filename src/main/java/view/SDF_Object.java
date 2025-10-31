package view;

import com.google.gson.annotations.*;
import view.LogicGateComponents.LogicGateObject;
import view.LogicGateComponents.LogicGateTransformer;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;


public class SDF_Object {
    @Expose
    protected float thickness;
    protected Color colour;
    @Expose
    protected int colourR;
    @Expose
    protected int colourG;
    @Expose
    protected int colourB;
    @Expose
    protected int colourA;
    protected Color fill;
    @Expose
    protected int fillR;
    @Expose
    protected int fillG;
    @Expose
    protected int fillB;
    @Expose
    protected int fillA;
    public void addStartObject(LogicGateObject l){}
    public LogicGateObject getStartObject() {
        return null;
    }
    public void addEndObject(LogicGateObject l){}
    public LogicGateObject getEndObject() {
        return null;
    }
    public enum ObjectType{CIRCLE,CODE,IMAGE,LATEX,LINE,PENCIL,RECTANGLE,TABLE,TEXT}
    @Expose
    public ShapeDrawer3.ShapeType objectType;
    public SDF_Object() {
    }

    public void draw(Graphics2D g) {

    }
    public int getX(){
        return 0;
    }
    public void setX(int i){}
    public int getY(){
        return 0;
    }
    public void setY(int i){}
    public int getWidth(){
        return 0;
    }
    public void setWidth(int i){}
    public int getHeight(){
        return 0;
    }
    public void setHeight(int i){}
    public float getThickness(){
        return thickness;
    }
    public void setThickness(float thickness){
        this.thickness = thickness;

    }

    public void setColour(Color colour){
        this.colour = colour;
        // System.out.println("colour set to");
        // System.out.println(colour);
    }
    
    public void setFill(Color fill){
        this.fill = fill;
        // System.out.println("colour set to");
        // System.out.println(colour);
    }
    public JTextArea getText(){
        return null;
    }
    public void initialiseTextBox(){}
    public void initialiseTable(){}

    public boolean contains(Point point) {
        return false;
    }

    public void move(Point point){}
    public JPanel getTable() {return null;}
    public int getXAnchor(){return 0;}
    public int getYAnchor(){return 0;}
    public int getWidthAnchor(){return 0;}
    public int getHeightAnchor(){return 0;}
    public void setAnchors(){}
    public void setChanges(){}
    public void moveShape(){}
    public JButton getRunButton(){return null;}

    public void setLatexCode(String latexInput) {}

    public JLabel getLatexLabel() {return null;}

    public void setImage(BufferedImage image) {}
    public ShapeDrawer3.ShapeType getObjectType(){
        return objectType;
    }
    public void resizeImage(){}
    public void savePrep(){}
    public void loadPrep(){}
}
