package PresentationMode;

import model.Slides;
import view.LogicGateComponents.LogicGateTransformer;
import view.textlikes.Code;
import view.SDF_Object;
import view.ShapeDrawer3;
import view.textlikes.Latex;
import view.textlikes.Table;
import view.textlikes.Text;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;


// Starts the presentation mode by initializing a JFrame to display slides
public class PresentationMode {
    static int i=0;
    public static void startPresentation(Slides slides){
        SwingUtilities.invokeLater(() -> {
            JFrame presFrame=new JFrame("Presentation");
            presFrame.setCursor( presFrame.getToolkit().createCustomCursor(new BufferedImage( 1, 1, BufferedImage.TYPE_INT_ARGB ), new Point(), null ) );
            presFrame.setUndecorated(true);
            presFrame.setSize(Toolkit.getDefaultToolkit().getScreenSize());
            ShapeDrawer3 slideDisplay=new ShapeDrawer3();
            presFrame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    slideDisplay.downscaleShapes();
                    for(SDF_Object obj:slideDisplay.getShapes()){
                        if(obj instanceof Text){
                            obj.getText().setBounds(obj.getX(),obj.getY(),obj.getWidth(),obj.getHeight());
                            obj.getText().setEditable(true);
                            obj.getText().setFocusable(true);
                            if(obj instanceof Code){
                                obj.getRunButton().setLocation(obj.getX(),obj.getY()+obj.getHeight()+10);
                                slideDisplay.removeFromPanel((Code) obj);
                            }else {
                                slideDisplay.removeFromPanel((Text) obj);
                                ((Text) obj).setDrawOutline(true);
                            }
                        }
                        if(obj instanceof Latex){
                            obj.getLatexLabel().setBounds(obj.getLatexLabel().getX()*2/3,obj.getLatexLabel().getY()*2/3,obj.getLatexLabel().getWidth()*2/3,obj.getLatexLabel().getHeight()*2/3);
                            slideDisplay.removeFromPanel((Latex) obj);
                        }
                        if(obj instanceof LogicGateTransformer){
                            if(((LogicGateTransformer) obj).getLabel()!=null)((LogicGateTransformer) obj).getLabel().setBounds(((LogicGateTransformer) obj).getLabel().getX()*2/3,((LogicGateTransformer) obj).getLabel().getY()*2/3,((LogicGateTransformer) obj).getLabel().getWidth()*2/3,((LogicGateTransformer) obj).getLabel().getHeight()*2/3);
                            slideDisplay.removeFromPanel((LogicGateTransformer) obj);
                        }
                        if(obj instanceof Table){
                            obj.getTable().setBounds(obj.getTable().getX()*2/3,obj.getTable().getY()*2/3,obj.getTable().getWidth()*2/3,obj.getTable().getHeight()*2/3);
                            for(ArrayList<JTextArea> a:((Table) obj).getCells()){
                                for(JTextArea t:a){
                                    t.setBounds(t.getX()*2/3,t.getY()*2/3,t.getWidth()*2/3,t.getHeight()*2/3);
                                }
                            }
                            slideDisplay.removeFromPanel((Table) obj);
                        }
                    }
                    i=0;

                }
            });
            slideDisplay.setPresMode(true);
            presFrame.add(slideDisplay);
            slideDisplay.setShapes(slides.getSlideArray().get(i).getObjects());
            slideDisplay.upscaleShapes();
            for(SDF_Object obj:slideDisplay.getShapes()){
                if(obj instanceof Text){
                    obj.getText().setBounds(obj.getX(),obj.getY(),obj.getWidth(),obj.getHeight());
                    ((Text) obj).setDrawOutline(false);
                    obj.getText().setEditable(false);
                    obj.getText().setFocusable(false);

                    if(obj instanceof Code){
                        obj.getRunButton().setLocation(obj.getX(),obj.getY()+obj.getHeight()+10);
                        slideDisplay.addToPanel((Code) obj);
                    }else slideDisplay.addToPanel((Text) obj);
                }
                if(obj instanceof Latex){
                    obj.getLatexLabel().setBounds(obj.getLatexLabel().getX()*3/2,obj.getLatexLabel().getY()*3/2,obj.getLatexLabel().getWidth()*3/2,obj.getLatexLabel().getHeight()*3/2);
                    slideDisplay.addToPanel((Latex) obj);
                }
                if(obj instanceof LogicGateTransformer){
                    if(((LogicGateTransformer) obj).getLabel()!=null)((LogicGateTransformer) obj).getLabel().setBounds(((LogicGateTransformer) obj).getLabel().getX()*3/2,((LogicGateTransformer) obj).getLabel().getY()*3/2,((LogicGateTransformer) obj).getLabel().getWidth()*3/2,((LogicGateTransformer) obj).getLabel().getHeight()*3/2);
                    slideDisplay.addToPanel((LogicGateTransformer) obj);
                }
                if(obj instanceof Table){
                    obj.getTable().setBounds(obj.getTable().getX()*3/2,obj.getTable().getY()*3/2,obj.getTable().getWidth()*3/2,obj.getTable().getHeight()*3/2);
                    for(ArrayList<JTextArea> a:((Table) obj).getCells()){
                        for(JTextArea t:a){
                            t.setBounds(t.getX()*3/2,t.getY()*3/2,t.getWidth()*3/2,t.getHeight()*3/2);
                        }
                    }
                    slideDisplay.addToPanel((Table) obj);
                }
            }
            slideDisplay.repaint();
            presFrame.addKeyListener(new KeyListener() {
                // Adds a window listener to handle window closing events
                @Override
                public void keyTyped(KeyEvent e) {

                }

                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_F10){
                        slideDisplay.downscaleShapes();
                        for(SDF_Object obj:slideDisplay.getShapes()){
                            if(obj instanceof Text){
                                // Adjusts the properties of the text objects for display
                                obj.getText().setBounds(obj.getX(),obj.getY(),obj.getWidth(),obj.getHeight());
                                obj.getText().setEditable(true);
                                obj.getText().setFocusable(true);
                                if(obj instanceof Code){
                                    obj.getRunButton().setLocation(obj.getX(),obj.getY()+obj.getHeight()+10);
                                    slideDisplay.removeFromPanel((Code) obj);
                                }else {
                                    slideDisplay.removeFromPanel((Text) obj);
                                    ((Text) obj).setDrawOutline(true);
                                }
                            }
                            if(obj instanceof Latex){
                                obj.getLatexLabel().setBounds(obj.getLatexLabel().getX()*2/3,obj.getLatexLabel().getY()*2/3,obj.getLatexLabel().getWidth()*2/3,obj.getLatexLabel().getHeight()*2/3);
                            }
                            if(obj instanceof LogicGateTransformer){
                                if(((LogicGateTransformer) obj).getLabel()!=null)((LogicGateTransformer) obj).getLabel().setBounds(((LogicGateTransformer) obj).getLabel().getX()*2/3,((LogicGateTransformer) obj).getLabel().getY()*2/3,((LogicGateTransformer) obj).getLabel().getWidth()*2/3,((LogicGateTransformer) obj).getLabel().getHeight()*2/3);
                                slideDisplay.removeFromPanel((LogicGateTransformer) obj);
                            }
                            if(obj instanceof Table){
                                obj.getTable().setBounds(obj.getTable().getX()*2/3,obj.getTable().getY()*2/3,obj.getTable().getWidth()*2/3,obj.getTable().getHeight()*2/3);
                                for(ArrayList<JTextArea> a:((Table) obj).getCells()){
                                    for(JTextArea t:a){
                                        t.setBounds(t.getX()*2/3,t.getY()*2/3,t.getWidth()*2/3,t.getHeight()*2/3);
                                    }
                                }
                                slideDisplay.removeFromPanel((Table) obj);
                            }
                        }
                        i=0;
                        presFrame.dispose();
                    }
                    if(e.getKeyCode()==KeyEvent.VK_SPACE){
                        if(i< slides.getSize()-1) {
                            slideDisplay.downscaleShapes();
                            i++;
                            for(SDF_Object obj:slideDisplay.getShapes()){
                                if(obj instanceof Text){
                                    obj.getText().setBounds(obj.getX(),obj.getY(),obj.getWidth(),obj.getHeight());
                                    slideDisplay.removeFromPanel((Text) obj);
                                    obj.getText().setEditable(true);
                                    obj.getText().setFocusable(true);
                                    if(obj instanceof Code){
                                        obj.getRunButton().setLocation(obj.getX(),obj.getY()+obj.getHeight()+10);
                                        slideDisplay.removeFromPanel((Code) obj);
                                    }else {
                                        slideDisplay.removeFromPanel((Text) obj);
                                        ((Text) obj).setDrawOutline(true);
                                    }
                                }
                                if(obj instanceof Latex){
                                    obj.getLatexLabel().setBounds(obj.getLatexLabel().getX()*2/3,obj.getLatexLabel().getY()*2/3,obj.getLatexLabel().getWidth()*2/3,obj.getLatexLabel().getHeight()*2/3);
                                    slideDisplay.removeFromPanel((Latex) obj);
                                }
                                if(obj instanceof LogicGateTransformer){
                                    if(((LogicGateTransformer) obj).getLabel()!=null)((LogicGateTransformer) obj).getLabel().setBounds(((LogicGateTransformer) obj).getLabel().getX()*2/3,((LogicGateTransformer) obj).getLabel().getY()*2/3,((LogicGateTransformer) obj).getLabel().getWidth()*2/3,((LogicGateTransformer) obj).getLabel().getHeight()*2/3);
                                    slideDisplay.removeFromPanel((LogicGateTransformer) obj);
                                }
                                if(obj instanceof Table){
                                    obj.getTable().setBounds(obj.getTable().getX()*2/3,obj.getTable().getY()*2/3,obj.getTable().getWidth()*2/3,obj.getTable().getHeight()*2/3);
                                    for(ArrayList<JTextArea> a:((Table) obj).getCells()){
                                        for(JTextArea t:a){
                                            t.setBounds(t.getX()*2/3,t.getY()*2/3,t.getWidth()*2/3,t.getHeight()*2/3);
                                        }
                                    }
                                    slideDisplay.removeFromPanel((Table) obj);
                                }
                            }
                            slideDisplay.setShapes(slides.getSlideArray().get(i).getObjects());
                            slideDisplay.upscaleShapes();
                            //slideDisplay.openAnimation(slides.getSlideArray().get(i).getOpenTransition());
                            for(SDF_Object obj:slideDisplay.getShapes()){
                                if(obj instanceof Text){
                                    obj.getText().setBounds(obj.getX(),obj.getY(),obj.getWidth(),obj.getHeight());
                                    ((Text) obj).setDrawOutline(false);
                                    obj.getText().setEditable(false);
                                    obj.getText().setFocusable(false);
                                    if(obj instanceof Code){
                                        obj.getRunButton().setLocation(obj.getX(),obj.getY()+obj.getHeight()+10);
                                        slideDisplay.addToPanel((Code) obj);
                                    }else slideDisplay.addToPanel((Text) obj);
                                }
                                if(obj instanceof Latex){
                                    obj.getLatexLabel().setBounds(obj.getLatexLabel().getX()*3/2,obj.getLatexLabel().getY()*3/2,obj.getLatexLabel().getWidth()*3/2,obj.getLatexLabel().getHeight()*3/2);
                                    slideDisplay.addToPanel((Latex) obj);
                                }
                                if(obj instanceof LogicGateTransformer){
                                    if(((LogicGateTransformer) obj).getLabel()!=null)((LogicGateTransformer) obj).getLabel().setBounds(((LogicGateTransformer) obj).getLabel().getX()*3/2,((LogicGateTransformer) obj).getLabel().getY()*3/2,((LogicGateTransformer) obj).getLabel().getWidth()*3/2,((LogicGateTransformer) obj).getLabel().getHeight()*3/2);
                                    slideDisplay.addToPanel((LogicGateTransformer) obj);
                                }
                                if(obj instanceof Table){
                                    obj.getTable().setBounds(obj.getTable().getX()*3/2,obj.getTable().getY()*3/2,obj.getTable().getWidth()*3/2,obj.getTable().getHeight()*3/2);
                                    for(ArrayList<JTextArea> a:((Table) obj).getCells()){
                                        for(JTextArea t:a){
                                            t.setBounds(t.getX()*3/2,t.getY()*3/2,t.getWidth()*3/2,t.getHeight()*3/2);
                                        }
                                    }
                                    slideDisplay.addToPanel((Table) obj);
                                }
                            }
                            slideDisplay.repaint();
                        }else {
                            slideDisplay.downscaleShapes();
                            for(SDF_Object obj:slideDisplay.getShapes()){
                                if(obj instanceof Text){
                                    obj.getText().setBounds(obj.getX(),obj.getY(),obj.getWidth(),obj.getHeight());
                                    obj.getText().setEditable(true);
                                    obj.getText().setFocusable(true);
                                    if(obj instanceof Code){
                                        obj.getRunButton().setLocation(obj.getX(),obj.getY()+obj.getHeight()+10);
                                        slideDisplay.removeFromPanel((Code) obj);
                                    }else {
                                        slideDisplay.removeFromPanel((Text) obj);
                                        ((Text) obj).setDrawOutline(true);
                                    }
                                }
                                if(obj instanceof Latex){
                                    obj.getLatexLabel().setBounds(obj.getLatexLabel().getX()*2/3,obj.getLatexLabel().getY()*2/3,obj.getLatexLabel().getWidth()*2/3,obj.getLatexLabel().getHeight()*2/3);
                                    slideDisplay.removeFromPanel((Latex) obj);
                                }
                                if(obj instanceof LogicGateTransformer){
                                    if(((LogicGateTransformer) obj).getLabel()!=null)((LogicGateTransformer) obj).getLabel().setBounds(((LogicGateTransformer) obj).getLabel().getX()*2/3,((LogicGateTransformer) obj).getLabel().getY()*2/3,((LogicGateTransformer) obj).getLabel().getWidth()*2/3,((LogicGateTransformer) obj).getLabel().getHeight()*2/3);
                                    slideDisplay.removeFromPanel((LogicGateTransformer) obj);
                                }
                                if(obj instanceof Table){
                                    obj.getTable().setBounds(obj.getTable().getX()*2/3,obj.getTable().getY()*2/3,obj.getTable().getWidth()*2/3,obj.getTable().getHeight()*2/3);
                                    for(ArrayList<JTextArea> a:((Table) obj).getCells()){
                                        for(JTextArea t:a){
                                            t.setBounds(t.getX()*2/3,t.getY()*2/3,t.getWidth()*2/3,t.getHeight()*2/3);
                                        }
                                    }
                                    slideDisplay.removeFromPanel((Table) obj);
                                }
                            }
                            i=0;
                            presFrame.dispose();
                        }
                    }
                    if(e.getKeyCode()==KeyEvent.VK_LEFT){
                        if(i>0) {
                            i--;
                            slideDisplay.setShapes(slides.getSlideArray().get(i).getObjects());
                        }
                    }
                }

                @Override
                public void keyReleased(KeyEvent e) {

                }
            });
            presFrame.setVisible(true);
        });
    }
}
