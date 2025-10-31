package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;

public class NAND extends DoubleInputTransformer {
    public NAND(int x, int y) {
        super(x, y);
        label=new JLabel("NAND");
        objectType= ShapeDrawer3.ShapeType.NAND;
    }
    public void defineOutput(){
        if(inputConnectors[0]!=null&&inputConnectors[1]!=null)output= !(inputConnectors[0].getOutput()&&inputConnectors[1].getOutput());
        if(outputConnector!=null)outputConnector.defineOutput();
    }
}
