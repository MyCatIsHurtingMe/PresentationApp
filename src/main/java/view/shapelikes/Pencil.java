package view.shapelikes;

import com.google.gson.annotations.*;
import view.SDF_Object;
import view.ShapeDrawer3;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;


public class Pencil extends SDF_Object {
    private List<Point> pencilPoints;
    @Expose
    private List<Double> pencilX;
    @Expose
    private List<Double> pencilY;

    public Pencil(List<Point> pencilPoints ) {
        this.pencilPoints = new ArrayList<>(pencilPoints);
        pencilX=new ArrayList<>();
        pencilY=new ArrayList<>();
        objectType= ShapeDrawer3.ShapeType.PENCIL;
    }

    public void draw(Graphics2D g) {
        g.setColor(colour);
        g.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        for (int i = 0; i < pencilPoints.size() - 1; i++) {
            Point p1 = pencilPoints.get(i);
            Point p2 = pencilPoints.get(i + 1);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
    public List<Point> getPencilPoints(){
        return pencilPoints;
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
        for(int i=0;i<pencilPoints.size();i++){
            pencilX.add(pencilPoints.get(i).getX());
            pencilY.add(pencilPoints.get(i).getY());
        }
    }
    public void loadPrep(){
        colour=new Color(colourR,colourG,colourB,colourA);
        fill=new Color(fillR,fillG,fillB,fillA);
        pencilPoints = new ArrayList<>();
        for(int i=0;i<pencilX.size();i++){
            pencilPoints.add(new Point((int)Math.round(pencilX.get(i)),(int)Math.round(pencilY.get(i))));
        }
    }
}