package view.textlikes;

import com.google.gson.annotations.*;
import view.SDF_Shape;
import view.ShapeDrawer3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Table extends SDF_Shape {
    @Expose
    private JPanel table;
    @Expose
    private Boolean initialised=false;
    @Expose
    private int rows;
    @Expose
    private int columns;
    @Expose
    private ArrayList<ArrayList<JTextArea>> cells;
    @Expose
    private ArrayList<ArrayList<String>> cellText;
    private ShapeDrawer3 shapeDrawer;
    public Table(int x, int y, int width, int height, int rows,int columns) {
        super(x, y, width, height);
        this.rows=rows;
        this.columns=columns;
        objectType= ShapeDrawer3.ShapeType.TABLE;
    }
    public void draw(Graphics2D g){
        if(!initialised) {
            g.setColor(Color.BLACK);
            g.drawRect(x, y, width, height);
        }
    }
    public void initialiseTable(ShapeDrawer3 s){
        cells=new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            cells.add(new ArrayList<>());
            for (int j = 0; j < columns; j++) {
                JTextArea text = new JTextArea();
                text.setLineWrap(true);
                text.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if(e.getButton()==3){
                            onRightClick();
                        }
                    }
                });
                cells.get(i).add(text);
            }
        }
        table = new JPanel(new GridLayout(rows, columns,1,1));
        table.setBounds(x+1, y+1, width-2, height-2);
        table.setVisible(true);
        table.setBackground(Color.BLACK);
        for(ArrayList<JTextArea> a:cells){
            for(JTextArea t:a){
                t.setSize(((width-2) / columns) - 2, ((height-2) / rows) - 2);
                table.add(t);
            }
        }
        s.getDrawingPanel().add(table);
        s.getDrawingPanel().revalidate();
        shapeDrawer=s;
        initialised=true;
    }
    public JPanel getTable(){return table;}
    public ArrayList<ArrayList<JTextArea>> getCells(){
        return cells;
    }
    public void moveTable(){
        if(table!=null)table.setBounds(x+1,y+1,width-2,height-2);
    }
    public void setDrawingPanel(ShapeDrawer3 s) {shapeDrawer=s;}
    public void onRightClick(){
        shapeDrawer.setRightClickedShape(this);
        shapeDrawer.createAttributeMenu();
    }
    public void savePrep(){
        cellText=new ArrayList<>();
        for(int i=0;i<cells.size();i++){
            ArrayList<String> saveArray=new ArrayList<>();
            for(int j=0; j<cells.get(i).size();j++){
                saveArray.add(cells.get(i).get(j).getText());
            }
            cellText.add(saveArray);
        }
    }
    public void loadPrep(){
        initialiseTable(shapeDrawer);
        for(int i=0;i<cellText.size();i++){
            for(int j=0; j<cellText.get(i).size();j++){
                cells.get(i).get(j).setText(cellText.get(i).get(j));
            }
        }
    }
}
