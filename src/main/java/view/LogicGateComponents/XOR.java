package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;

public class XOR extends DoubleInputTransformer {
    public XOR(int x, int y) {
        super(x, y);
        label=new JLabel("XOR");
        objectType= ShapeDrawer3.ShapeType.XOR;
    }
    public void defineOutput(){
        if(inputConnectors[0]!=null&&inputConnectors[1]!=null)this.output= (!inputConnectors[0].getOutput() || !inputConnectors[1].getOutput()) && (inputConnectors[0].getOutput() || inputConnectors[1].getOutput());
        if(outputConnector!=null)outputConnector.defineOutput();
    }
}
