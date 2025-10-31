package view.shapelikes;

import view.SDF_Shape;
import view.ShapeDrawer3;

import java.awt.*;


public class Circle extends SDF_Shape {
    public Circle(int x, int y, int width, int height) {
        super(x, y, width, height);
        objectType= ShapeDrawer3.ShapeType.CIRCLE;
    }
    @Override
    public void draw(Graphics2D g) {
        g.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(fill);
        g.fillOval(x, y, width, height);
        g.setColor(colour);
        g.drawOval(x, y, width, height);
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