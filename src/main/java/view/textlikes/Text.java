package view.textlikes;

import com.google.gson.annotations.*;
import view.SDF_Shape;
import view.ShapeDrawer3;

import javax.swing.*;
import java.awt.*;

public class Text extends SDF_Shape {
    @Expose
    protected String textAreaText;
    @Expose
    protected JTextArea text;
    @Expose
    protected Boolean drawOutline=true;
    final static float[] dash = { 10.0f };
    final static BasicStroke dashed = new BasicStroke(1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0f, dash, 0.0f);
    public Text(int x, int y, int width, int height){
        super(x,y,width,height);
        objectType= ShapeDrawer3.ShapeType.TEXT;
    }
    @Override
    public void draw(Graphics2D g){
        if(drawOutline) {
            g.setColor(Color.BLACK);
            g.setStroke(dashed);
            g.drawRect(x, y, width, height);
        }
    }
    @Override
    public JTextArea getText(){
        return text;
    }
    @Override
    public void initialiseTextBox(){
        this.text=new JTextArea();
        text.setBounds(x+1, y+1, width-2,height-2);
        text.setLineWrap(true);
        text.setOpaque(false);
        text.setBackground(new Color(0,0,0,0));
    }
    public void moveTextBox(){
        text.setBounds(x+1,y+1,width-2,height-2);
    }
    public void setDrawOutline(boolean b){
        drawOutline=b;
    }
    public void savePrep(){
        textAreaText=text.getText();
    }
    public void loadPrep(){
        this.initialiseTextBox();
        text.setText(textAreaText);
    }
}
