package view.LogicGateComponents;

import com.google.gson.annotations.*;
import view.ShapeDrawer3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import static Toolbar.Toolbar3.createIcon;
import static com.sun.java.accessibility.util.AWTEventMonitor.addMouseListener;

public class InputBox extends LogicGateTransformer {
    public InputBox(int x, int y) {
        super(x, y);
        width=100;
        height=50;
        output=true;
        objectType= ShapeDrawer3.ShapeType.INPUT;
    }
    public void draw(Graphics2D g){
        if(output)g.setColor(Color.GREEN);
        if(!output)g.setColor(Color.RED);
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.fillRect(x,y,width,height);
    }
    @Override
    public void move(Point point){
        x = point.x - width/2;
        y = point.y - height/2;
        if(outputConnector!=null)outputConnector.move();
    }
    @Override
    public void addInput(LogicGateConnector l){

    }
    @Override
    public boolean inputIsFull(){
        return true;
    }
    public void defineOutput(){
        output = !output;
        if(outputConnector!=null){
            outputConnector.defineOutput();
        }
    }
    @Override
    public boolean checkInputPairing(int i){
        return false;
    }
    @Override
    public void initialiseLabel() {}
}
