package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;

public class NOT extends LogicGateTransformer {
    public NOT(int x, int y) {
        super(x, y);
        label=new JLabel("NOT");
        inputConnectors=new LogicGateConnector[1];
        inputPairings=new int[1];
        objectType= ShapeDrawer3.ShapeType.NOT;
    }
    public void defineOutput(){
        output= !inputConnectors[0].getOutput();
        if(outputConnector!=null)outputConnector.defineOutput();
    }
    public void initialiseInputArray(){
        if(inputConnectors==null)inputConnectors=new LogicGateConnector[1];
    }
    public void initialiseInputPairings(){inputPairings=new int[1];}
    @Override
    public boolean inputIsFull(){
        return inputConnectors[0] != null;
    }
}
