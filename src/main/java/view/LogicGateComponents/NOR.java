package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;

public class NOR extends DoubleInputTransformer {
    public NOR(int x, int y) {
        super(x, y);
        label=new JLabel("NOR");
        objectType= ShapeDrawer3.ShapeType.NOR;
    }
    public void defineOutput(){
        if(inputConnectors[0]!=null&&inputConnectors[1]!=null)output= !(inputConnectors[0].getOutput()||inputConnectors[1].getOutput());
        if(outputConnector!=null)outputConnector.defineOutput();
    }
}
