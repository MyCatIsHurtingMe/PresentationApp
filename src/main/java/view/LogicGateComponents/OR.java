package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;

public class OR extends DoubleInputTransformer {
    public OR(int x, int y) {
        super(x, y);
        label=new JLabel("OR");
        objectType= ShapeDrawer3.ShapeType.OR;
    }
    public void defineOutput(){
        if(inputConnectors[0]!=null&&inputConnectors[1]!=null)this.output= inputConnectors[0].getOutput() || inputConnectors[1].getOutput();
        if(outputConnector!=null)outputConnector.defineOutput();
    }
}
