package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;

public class XNOR extends DoubleInputTransformer {
    public XNOR(int x, int y) {
        super(x, y);
        label=new JLabel("XNOR");
        objectType= ShapeDrawer3.ShapeType.XNOR;
    }
    public void defineOutput(){
        if(inputConnectors[0]!=null&&inputConnectors[1]!=null)this.output= (inputConnectors[0].getOutput() && inputConnectors[1].getOutput()) || (!inputConnectors[0].getOutput() && !inputConnectors[1].getOutput());
        if(outputConnector!=null)outputConnector.defineOutput();
    }
}
