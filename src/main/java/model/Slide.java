package model;

import com.google.gson.annotations.*;
import view.*;
import view.LogicGateComponents.LogicGateConnector;
import view.LogicGateComponents.LogicGateObject;
import view.LogicGateComponents.LogicGateTransformer;
import view.textlikes.Code;
import view.shapelikes.SlideImage;
import view.shapelikes.Line;
import view.shapelikes.Pencil;
import view.textlikes.Latex;
import view.textlikes.Table;
import view.textlikes.Text;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


// Slide class extends JButton to potentially represent each slide as a clickable object
public class Slide extends JButton {
    private JPanel jPanel;
    @Expose
    private List<SDF_Object> objects;
    @Expose
    private int index;
    public enum SlideOpenTransitions{FADE_IN,COALESCE,EXPLODE};
    public enum SlideCloseTransitions{FADE_OUT,DISPERSE,IMPLODE};
    @Expose
    private SlideOpenTransitions openTransition=SlideOpenTransitions.EXPLODE;
    @Expose
    private SlideCloseTransitions closeTransition;

    // Constructor initializes the slide with default settings
    public Slide(){
        this.objects=new ArrayList<>();
        this.jPanel=new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                for (SDF_Object object : objects) {
                    if(!(object instanceof SlideImage)){
                        downscaleObject(object);
                        object.draw(g2d);
                        upscaleObject(object);
                    }
                }
            }
        };
        jPanel.setFocusable(false);
        this.setFocusable(false);
        this.add(jPanel);
    }
    public void addObject(SDF_Object o){
        objects.add(o);
    }

    public void setIndex(int i){
        this.index=i;
    }
    public int getIndex(){
        return index;
    }
    public List<SDF_Object> getObjects(){
        return objects;
    }

    public void setObjects(List<SDF_Object> l) {
        this.objects=l;
    }
    public SlideOpenTransitions getOpenTransition(){
        return openTransition;
    }
    public void setOpenTransition(SlideOpenTransitions o){
        openTransition=o;
    }
    public SlideCloseTransitions getCloseTransition(){
        return closeTransition;
    }
    public void setCloseTransition(SlideCloseTransitions c){
        closeTransition=c;
    }
    public void downscaleObject(SDF_Object o){
        o.setX(o.getX()/4);
        o.setY(o.getY()/4);
        o.setWidth(o.getWidth()/4);
        o.setHeight(o.getHeight()/4);
        o.setThickness(o.getThickness()/4);
        if(o instanceof Pencil){
            List<Point> points=((Pencil) o).getPencilPoints();
            for(Point p:points){
                p.setLocation(p.getX()/4,p.getY()/4);
            }
        }
        if(o instanceof Line){
            ((Line) o).setStartPoint(((Line) o).getStartPoint().getX()/4,((Line) o).getStartPoint().getY()/4);
            ((Line) o).setEndPoint(((Line) o).getEndPoint().getX()/4,((Line) o).getEndPoint().getY()/4);
        }
        if(o instanceof LogicGateConnector){
            ((LogicGateConnector) o).setX2(((LogicGateConnector) o).getX2()/4);
            ((LogicGateConnector) o).setY2(((LogicGateConnector) o).getY2()/4);
        }
    }
    public void upscaleObject(SDF_Object o){
        o.setX(o.getX()*4);
        o.setY(o.getY()*4);
        o.setWidth(o.getWidth()*4);
        o.setHeight(o.getHeight()*4);
        o.setThickness(o.getThickness()*4);
        if(o instanceof Pencil){
            List<Point> points=((Pencil) o).getPencilPoints();
            for(Point p:points){
                p.setLocation(p.getX()*4,p.getY()*4);
            }
        }
        if(o instanceof Line){
            ((Line) o).setStartPoint(((Line) o).getStartPoint().getX()*4,((Line) o).getStartPoint().getY()*4);
            ((Line) o).setEndPoint(((Line) o).getEndPoint().getX()*4,((Line) o).getEndPoint().getY()*4);
        }
        if(o instanceof LogicGateConnector){
            ((LogicGateConnector) o).setX2(((LogicGateConnector) o).getX2()*4);
            ((LogicGateConnector) o).setY2(((LogicGateConnector) o).getY2()*4);
        }
    }
    public void callRepaint(){
        jPanel.repaint();
    }
    public void changeSlide(Slides slides, ShapeDrawer3 slidePanel){
        slides.getCurrentSlide().setObjects(slidePanel.getShapes());
        List<SDF_Object> list=slidePanel.getShapes();
        for(SDF_Object obj:list){
            if(obj instanceof Table){
                slidePanel.removeFromPanel((Table) obj);
            }
            if(obj instanceof Latex){
                slidePanel.removeFromPanel((Latex)obj);
            }
            if(obj instanceof Code){
                slidePanel.removeFromPanel((Code) obj);
            }else if(obj instanceof Text){
                slidePanel.removeFromPanel((Text) obj);
            }
            if(obj instanceof LogicGateTransformer){
                if(((LogicGateTransformer) obj).getLabel()!=null)slidePanel.getDrawingPanel().remove(((LogicGateTransformer) obj).getLabel());
            }
        }
        slides.setCurrentSlide(this.getIndex());
        slidePanel.setShapes(slides.getCurrentSlide().getObjects());
        list=slidePanel.getShapes();
        for(SDF_Object obj:list){
            if(obj instanceof Table){
                slidePanel.addToPanel((Table) obj);
            }
            if(obj instanceof Latex){
                slidePanel.addToPanel((Latex)obj);
            }
            if(obj instanceof Code){
                slidePanel.addToPanel((Code) obj);
            }else if(obj instanceof Text){
                slidePanel.addToPanel((Text) obj);
            }
            if(obj instanceof LogicGateTransformer){
                if(((LogicGateTransformer) obj).getLabel()!=null)slidePanel.getDrawingPanel().add(((LogicGateTransformer) obj).getLabel());
            }
        }
        slidePanel.setCurrentSlide(this);
        slidePanel.repaint();
    }
    public void savePrep(){
        int i=1;
        for(SDF_Object o:objects){
            if(o instanceof LogicGateConnector){
                ((LogicGateConnector) o).setStartPairing(i);
                o.getStartObject().setOutputPairing(i);
                i++;
                ((LogicGateConnector) o).setEndPairing(i);
                o.getEndObject().setInputPairing(i);
                i++;
            }
        }
    }
    public void loadPrep(){
        for(SDF_Object o:objects){
            if(o instanceof LogicGateConnector){
                for(SDF_Object p:objects){
                    if(p instanceof LogicGateTransformer){
                        if(((LogicGateTransformer) p).checkOutputPairing(((LogicGateConnector) o).getStartPairing())){
                            ((LogicGateTransformer) p).addOutput((LogicGateConnector) o);
                            o.addStartObject((LogicGateObject) p);
                            break;
                        }
                    }
                }
                for(SDF_Object p:objects){
                    if(p instanceof LogicGateTransformer){
                        if(((LogicGateTransformer) p).checkInputPairing(((LogicGateConnector) o).getEndPairing())){
                            ((LogicGateTransformer) p).addInput((LogicGateConnector) o);
                            o.addEndObject((LogicGateObject) p);
                            break;
                        }
                    }
                }
            }
        }
    }
}
