package view.LogicGateComponents;

import view.ShapeDrawer3;

import java.awt.*;

public class OutputBox extends LogicGateTransformer{
    public OutputBox(int x, int y) {
        super(x, y);
        width=100;
        height=50;
        inputConnectors=new LogicGateConnector[1];
        inputPairings=new int[1];
        objectType= ShapeDrawer3.ShapeType.OUTPUT;
    }
    public void draw(Graphics2D g){
        if(output)g.setColor(Color.GREEN);
        if(!output)g.setColor(Color.RED);
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.fillRect(x,y,width,height);
        g.setColor(Color.BLACK);
        g.drawRect(x,y,width,height);
    }
    @Override
    public void move(Point point){
        x = point.x - width/2;
        y = point.y - height/2;
        if(inputConnectors[0]!=null)inputConnectors[0].move();
    }
    @Override
    public void addOutput(LogicGateConnector l){

    }
    @Override
    public boolean inputIsFull(){
        return inputConnectors[0]!=null;
    }
    @Override
    public boolean outputIsFull(){
        return true;
    }
    public void defineOutput(){
        output=inputConnectors[0].getOutput();
    }
    public void initialiseInputArray(){
        if(inputConnectors==null)inputConnectors=new LogicGateConnector[1];
    }
    public void initialiseInputPairings(){inputPairings=new int[1];}
    @Override
    public void initialiseLabel() {}
}
