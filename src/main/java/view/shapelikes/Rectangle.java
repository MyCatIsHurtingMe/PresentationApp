package view.shapelikes;

import view.SDF_Shape;
import view.ShapeDrawer3;

import java.awt.*;

public class Rectangle extends SDF_Shape {

    public Rectangle(int x, int y, int width, int height) {
        super(x, y, width, height);
        objectType= ShapeDrawer3.ShapeType.RECTANGLE;
    }

    public void draw(Graphics2D g) {
        g.setColor(fill);
        g.setStroke(new BasicStroke(thickness));
        g.fillRect(x, y, width, height);
        g.setColor(colour);
        g.drawRect(x, y, width, height);
    }
    public void savePrep(){
        colourG=colour.getGreen();
        colourB=colour.getBlue();
        colourR=colour.getRed();
        colourA=colour.getAlpha();
        fillG=fill.getGreen();
        fillB=fill.getBlue();
        fillR=fill.getRed();
        fillA=fill.getAlpha();
    }
    public void loadPrep(){
        colour=new Color(colourR,colourG,colourB,colourA);
        fill=new Color(fillR,fillG,fillB,fillA);
    }
}