package view.LogicGateComponents;

import view.ShapeDrawer3;

import javax.swing.*;
import java.awt.image.BufferedImage;

import static Toolbar.Toolbar3.createIcon;
public class AND extends DoubleInputTransformer {
    public AND(int x, int y) {
        super(x, y);
        objectType= ShapeDrawer3.ShapeType.AND;
    }
    public void defineOutput(){
       if(inputConnectors[0]!=null&&inputConnectors[1]!=null)output= inputConnectors[0].getOutput() && inputConnectors[1].getOutput();
       if(outputConnector!=null)outputConnector.defineOutput();
    }
}
