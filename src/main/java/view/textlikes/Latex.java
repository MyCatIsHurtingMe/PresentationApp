package view.textlikes;

import com.google.gson.annotations.*;
import org.scilab.forge.jlatexmath.*;
import view.SDF_Object;
import view.ShapeDrawer3;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Latex extends SDF_Object {
    @Expose
    private String latexCode;
    @Expose
    private JLabel latexLabel;
    @Expose
    private int x;
    @Expose
    private int y;

    public Latex(int x, int y) {
        this.x=x;
        this.y=y;
        objectType= ShapeDrawer3.ShapeType.LATEX;
    }

    public void setLatexCode(String latexCode) {
        latexLabel = new JLabel();
        this.latexCode = latexCode;

        TeXFormula formula = new TeXFormula(latexCode); // Translate text to Latex
//        TeXIcon icon = formula.createTeXIcon(TeXConstants.STYLE_DISPLAY, 20);
//        BufferedImage image = new BufferedImage(icon.getIconWidth(), icon.getIconHeight(), BufferedImage.TYPE_INT_ARGB);
        BufferedImage image = (BufferedImage) formula.createBufferedImage(TeXFormula.SERIF, 20, Color.BLACK, null);
//        Graphics2D g2 = image.createGraphics();
//        g2.setColor(Color.white);
//        g2.fillRect(0, 0, icon.getIconWidth(), icon.getIconHeight());
//        JLabel jl = new JLabel();
//        jl.setForeground(new Color(0, 0, 0));
//        icon.paintIcon(jl, g2, 0, 0);

        latexLabel.setIcon(new ImageIcon(image));
        latexLabel.setBounds(x,y,image.getWidth(),image.getHeight());
    }

    public String getLatexCode() {
        return this.latexCode;
    }

    public JLabel getLatexLabel() {
        return this.latexLabel;
    }

    @Override
    public void move(Point point) {
        x = point.x - latexLabel.getWidth()/2;
        y = point.y - latexLabel.getHeight()/2;
        latexLabel.setLocation(point);
    }
    public boolean contains(Point point){
        return x <= point.x && point.x <= x + latexLabel.getWidth() && y <= point.y && point.y <= y + latexLabel.getHeight();
    }
    public void loadPrep(){
        setLatexCode(latexCode);
    }
}
