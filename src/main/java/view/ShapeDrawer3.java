package view;

import model.Slide;
import view.LogicGateComponents.*;
import view.shapelikes.Circle;
import view.shapelikes.Line;
import view.shapelikes.Pencil;
import view.shapelikes.Rectangle;
import view.textlikes.*;
import view.shapelikes.SlideImage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Thread.sleep;

public class ShapeDrawer3 extends JPanel {
    public enum ShapeType { CIRCLE, RECTANGLE, LINE, PENCIL, TEXT, CODE, TABLE, LATEX, IMAGE, NULL, AND, NAND, OR, NOR, XOR, XNOR, NOT, CONNECTOR, INPUT, OUTPUT}
    private boolean shiftPressed=false;
    private ShapeType currentShape=ShapeType.NULL;// = ShapeType.CIRCLE;
    private Point startPoint;
    private Point endPoint;
    private List<SDF_Object> shapes = new ArrayList<>();
    private List<Point> pencilPoints = new ArrayList<>();
    private float currentThickness = 5.0f;
    private Color colour = Color.black;
    private SDF_Object addingSDFObject;
    private SDF_Object selectedShape = null;
    private static SDF_Object rightClickedShape = null;

    private boolean presMode=false;
    private Slide currentSlide;
    private int[] tableDimensions=new int[2];
    private String latexInput;
    private BufferedImage image;
    private JPanel drawingPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            for (SDF_Object object : shapes) {
                object.draw(g2d);
            }
            drawShape(g2d);
            if(currentSlide!=null)currentSlide.callRepaint();
        }
    };

    public ShapeDrawer3() {

        JPopupMenu attributeMenu = createAttributeMenu();


        //Drawing panel
        drawingPanel.setLayout(null);
        // Mouse listener
        drawingPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e){
                if(currentShape==ShapeType.CONNECTOR&&e.getButton()==1){
                    for(SDF_Object s:shapes){
                        if(s instanceof LogicGateTransformer){
                            if(s.contains(e.getPoint())){
                                if(addingSDFObject instanceof LogicGateConnector){
                                    if(!(((LogicGateTransformer) s).inputIsFull())&&!(addingSDFObject.getStartObject()==s)){
                                        ((LogicGateTransformer) s).addInput((LogicGateConnector) addingSDFObject);
                                        addingSDFObject.addEndObject((LogicGateObject) s);
                                        addShape(addingSDFObject);
                                        currentShape=ShapeType.NULL;
                                        break;
                                    }
                                }else {
                                    if(!(((LogicGateTransformer) s).outputIsFull())){
                                        addingSDFObject=new LogicGateConnector();
                                        ((LogicGateTransformer) s).addOutput((LogicGateConnector) addingSDFObject);
                                        addingSDFObject.addStartObject((LogicGateObject) s);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if(currentShape==ShapeType.NULL){
                    for (SDF_Object s : shapes) {
                        if (s.contains(e.getPoint()) && s instanceof InputBox) {
                            ((InputBox) s).defineOutput();
                            return;
                        }
                    }
                }
            }
            // Mouse pressed
            @Override
            public void mousePressed(MouseEvent e) { // Handles Drag movement
                startPoint = e.getPoint();
                endPoint=e.getPoint();
                drawingPanel.repaint();
                if(e.getButton()==1){
                    if (currentShape == ShapeType.PENCIL) {
                        pencilPoints.add(startPoint);
                    }
                    for (SDF_Object shape: shapes){
                        if (shape.contains(e.getPoint())){
                            selectedShape = shape;
                            break;
                        }
                    }
                }
            }
            // Mouse Release. adds the shape and puts listening focus back on window
            @Override
            public void mouseReleased(MouseEvent e) {
                endPoint = e.getPoint();
                if(currentShape==ShapeType.TEXT){
                    //this code is a bit iffy, might want to redo in future
                    addingSDFObject.initialiseTextBox();
                    drawingPanel.add(addingSDFObject.getText());
                }
                if(currentShape==ShapeType.CODE){
                    addingSDFObject.initialiseTextBox();
                    drawingPanel.add(addingSDFObject.getText());
                    drawingPanel.add(addingSDFObject.getRunButton());
                }
                if(currentShape==ShapeType.TABLE){
                    ((Table)addingSDFObject).initialiseTable(getShapeDrawer3());
//                    drawingPanel.add(addingSDFObject.getTable());
                }
                if(currentShape==ShapeType.LATEX){
                    addingSDFObject.setLatexCode(latexInput);
                    drawingPanel.add(addingSDFObject.getLatexLabel());
                }
                if(addingSDFObject instanceof LogicGateTransformer&&!((addingSDFObject instanceof InputBox)||(addingSDFObject instanceof OutputBox))){
                    ((LogicGateTransformer) addingSDFObject).initialiseLabel();
                    drawingPanel.add(((LogicGateTransformer) addingSDFObject).getLabel());
//                    ((LogicGateTransformer) addingSDFObject).getLabel().setVisible(true);
                }
                drawingPanel.repaint();
                if(!(addingSDFObject instanceof LogicGateConnector)){
                    addShape(addingSDFObject);

                }
                if(currentShape!=ShapeType.PENCIL&&currentShape!=ShapeType.CONNECTOR)currentShape = ShapeType.NULL;
                selectedShape = null;
                // Puts the listening focus back on the window. i had a problem with the dropdown updating without this
                //((Component)e.getSource()).requestFocusInWindow();


                // Right clicks
                if (e.getButton() == 3)//== MouseEvent.)
                {
                    // If a shape is right-clicked
                    for (SDF_Object shape: shapes){
                        if (shape.contains(e.getPoint())){
                            rightClickedShape = shape;

                            attributeMenu.show(e.getComponent(), e.getX(), e.getY());

                            break;
                        }
                    }
                }
            }
        });

        // Mouse moved. adds points to pencil points to log the mouses path when dragged
        drawingPanel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                endPoint = e.getPoint();
                if (currentShape == ShapeType.PENCIL) {
                    pencilPoints.add(endPoint);
                }

                if (selectedShape != null&&currentShape==ShapeType.NULL&& !presMode) {
                    selectedShape.move(e.getPoint());
                    if(selectedShape instanceof Text){
                        ((Text) selectedShape).moveTextBox();
                    }
                    if(selectedShape instanceof Table){
                        ((Table) selectedShape).moveTable();
                    }
                }
                drawingPanel.repaint();
            }
        });

        setLayout(new BorderLayout());
        add(drawingPanel, BorderLayout.CENTER);
        setVisible(true);
    }




    /**
     * Draws the current shape
     * @param g
     */
    private void drawShape(Graphics2D g) {
        if (startPoint != null && endPoint != null) {
            int x = Math.min(startPoint.x, endPoint.x);
            int y = Math.min(startPoint.y, endPoint.y);
            int width = Math.abs(startPoint.x - endPoint.x);
            int height = Math.abs(startPoint.y - endPoint.y);
            if(shiftPressed){
                width=Math.min(width,height);
                height=Math.min(width,height);
            }
            //g.setColor(colour);
            g.setStroke(new BasicStroke(currentThickness));

            switch (currentShape) {
                case CIRCLE:
                    addingSDFObject = new Circle(x,y, width, height);
                    break;
                case RECTANGLE:
                    addingSDFObject = new Rectangle(x,y, width, height);
                    break;

                case LINE:
                    addingSDFObject = new Line(startPoint, endPoint);
                    break;

                case PENCIL:                   
                    addingSDFObject = new Pencil(pencilPoints);
                    break;
                case TEXT:
                    addingSDFObject=new Text(x,y,width,height);
                    break;
                case CODE:
                    addingSDFObject=new Code(x,y,width,height);
                    break;
                case TABLE:
                    addingSDFObject=new Table(x,y,width,height,tableDimensions[0],tableDimensions[1]);
                    break;
                case LATEX:
                    addingSDFObject=new Latex(x,y);
                    break;
                case IMAGE:
                    addingSDFObject=new SlideImage(x,y,image,width,height);
                    break;
                case AND:
                    addingSDFObject=new AND(x,y);
                    break;
                case NAND:
                    addingSDFObject=new NAND(x,y);
                    break;
                case OR:
                    addingSDFObject=new OR(x,y);
                    break;
                case NOR:
                    addingSDFObject=new NOR(x,y);
                    break;
                case XOR:
                    addingSDFObject=new XOR(x,y);
                    break;
                case XNOR:
                    addingSDFObject=new XNOR(x,y);
                    break;
                case NOT:
                    addingSDFObject=new NOT(x,y);
                    break;
                case INPUT:
                    addingSDFObject=new InputBox(x,y);
                    break;
                case OUTPUT:
                    addingSDFObject=new OutputBox(x,y);
                    break;
                default:
                    break;
            }
            if(addingSDFObject!=null) {
                addingSDFObject.setThickness(currentThickness);
                addingSDFObject.setFill(new Color(0, 0 , 0, 0));
                addingSDFObject.setColour(colour);
                addingSDFObject.draw(g);
            }
        }
    }

    // Sets the thickness when a thickness is selected
    public void setThickness(float thickness){
        this.currentThickness = thickness;
    }

    // Sets the shape when a shape is clicked
    public void setShape(ShapeType currentShape){
        this.currentShape = currentShape;
    }

    public void setColour(Color colour){
        this.colour = colour;
    }

    public Color getColour(){
        return colour;
    }
    private void addShape(SDF_Object sdfObject) {
        if (startPoint != null && endPoint != null && sdfObject != null) {
            shapes.add(sdfObject);
            addingSDFObject = null;
            pencilPoints.clear();
        }
    }
    public List<SDF_Object> getShapes(){
        return this.shapes;
    }
    public void setShapes(List<SDF_Object> s){
        this.shapes=s;
    }
    public void addToPanel(Text text){
        drawingPanel.add(text.getText());
    }
    public void removeFromPanel(Text text){
        drawingPanel.remove(text.getText());
    }
    public void addToPanel(Code code){
        drawingPanel.add(code.getText());
        drawingPanel.add(code.getRunButton());
    }
    public void removeFromPanel(Code code){
        drawingPanel.remove(code.getText());
        drawingPanel.remove(code.getRunButton());
    }
    public void addToPanel(Table table){
        drawingPanel.add(table.getTable());
        for(ArrayList<JTextArea> a:table.getCells()){
            for(JTextArea t:a){
                table.getTable().add(t);
            }
        }
    }
    public void removeFromPanel(Table table){
        drawingPanel.remove(table.getTable());
        for(ArrayList<JTextArea> a:table.getCells()){
            for(JTextArea t:a){
                table.getTable().remove(t);
            }
        }
    }
    public void addToPanel(Latex latex){
        drawingPanel.add(latex.getLatexLabel());
    }
    public void removeFromPanel(Latex latex){
        drawingPanel.remove(latex.getLatexLabel());
    }
    public void addToPanel(LogicGateTransformer obj) {
        if(obj.getLabel()!=null)drawingPanel.add(obj.getLabel());
    }
    public void removeFromPanel(LogicGateTransformer obj) {
        if(obj.getLabel()!=null)drawingPanel.remove(obj.getLabel());
    }
    public void upscaleShapes(){
        for(SDF_Object o:shapes){
            o.setX(o.getX()*3/2);
            o.setY(o.getY()*3/2);
            o.setWidth(o.getWidth()*3/2);
            o.setHeight(o.getHeight()*3/2);
            o.setThickness(o.getThickness()*3/2);
            if(o instanceof Pencil){
                List<Point> points=((Pencil) o).getPencilPoints();
                for(Point p:points){
                    p.setLocation(p.getX()*3/2,p.getY()*3/2);
                }
            }
            if(o instanceof Line){
                ((Line) o).setStartPoint(((Line) o).getStartPoint().getX()*3/2,((Line) o).getStartPoint().getY()*3/2);
                ((Line) o).setEndPoint(((Line) o).getEndPoint().getX()*3/2,((Line) o).getEndPoint().getY()*3/2);
            }
            if(o instanceof LogicGateConnector){
                ((LogicGateConnector) o).setX2(((LogicGateConnector) o).getX2()*3/2);
                ((LogicGateConnector) o).setY2(((LogicGateConnector) o).getY2()*3/2);
            }
        }
    }
    public void downscaleShapes(){
        for(SDF_Object o:shapes){
            o.setX(o.getX()*2/3);
            o.setY(o.getY()*2/3);
            o.setWidth(o.getWidth()*2/3);
            o.setHeight(o.getHeight()*2/3);
            o.setThickness(o.getThickness()*2/3);
            if(o instanceof Pencil){
                List<Point> points=((Pencil) o).getPencilPoints();
                for(Point p:points){
                    p.setLocation(p.getX()*2/3,p.getY()*2/3);
                }
            }
            if(o instanceof Line){
                ((Line) o).setStartPoint(((Line) o).getStartPoint().getX()*2/3,((Line) o).getStartPoint().getY()*2/3);
                ((Line) o).setEndPoint(((Line) o).getEndPoint().getX()*2/3,((Line) o).getEndPoint().getY()*2/3);
            }
            if(o instanceof LogicGateConnector){
                ((LogicGateConnector) o).setX2(((LogicGateConnector) o).getX2()*2/3);
                ((LogicGateConnector) o).setY2(((LogicGateConnector) o).getY2()*2/3);
            }
        }
    }
    public void setPresMode(boolean b){
        presMode=b;
    }

    /**
     *
     * @return a menu that is intended to show when a shape is clicked
     */
    public JPopupMenu createAttributeMenu(){
        
        JPopupMenu attributeMenu = new JPopupMenu();

        // Rectangle


        
        JButton colourButton = new JButton("Change outline colour" );
        colourButton.setFocusable(false);
        //colourButton.addActionListener( new ActionListener() {

        colourButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(rightClickedShape!=null){
                    Color newColour = JColorChooser.showDialog(new JColorChooser(), "Choose colour", null);
                    if(newColour != null ) rightClickedShape.setColour(newColour);
                    drawingPanel.repaint();
                    rightClickedShape = null;
                }

            }
        });
        attributeMenu.add(colourButton);


        
        JButton fillButton = new JButton("Change fill colour");
        fillButton.setFocusable(false);
        fillButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(rightClickedShape!=null){
                    Color newColour = JColorChooser.showDialog(new JColorChooser(), "Choose colour", null);
                    if(newColour != null ) rightClickedShape.setFill(newColour);
                    drawingPanel.repaint();
                }
                rightClickedShape = null;
            }
        });
        attributeMenu.add(fillButton);
        JButton dimensionButton=new JButton("Change Dimensions");
        dimensionButton.setFocusable(false);
        dimensionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                JPanel panel=new JPanel(new GridLayout(2,1));
                JTextField width= new JTextField(4);
                JTextField height= new JTextField(4);
                panel.add(new JLabel("width:"));
                width.setText(Integer.toString(rightClickedShape.getWidth()));
                panel.add(width);
                panel.add(new JLabel("height:"));
                height.setText(Integer.toString(rightClickedShape.getHeight()));
                panel.add(height);
                int result=JOptionPane.showConfirmDialog(null,panel,"enter new dimensions",JOptionPane.OK_CANCEL_OPTION);
                if(result==JOptionPane.OK_OPTION){
                    int w=-1;
                    int h=-1;
                    boolean successful=false;
                    try{
                        w=Integer.parseInt(width.getText());
                        h=Integer.parseInt(height.getText());
                        successful=true;
                    }catch(Exception e){
                        JOptionPane.showMessageDialog(null, "Please input an integer value","Error",JOptionPane.INFORMATION_MESSAGE);
                    }
                    if(successful){
                        if(w>=0&&h>=0){
                            rightClickedShape.setWidth(w);
                            rightClickedShape.setHeight(h);
                            rightClickedShape.resizeImage();
                            drawingPanel.repaint();
                        }else{
                            JOptionPane.showMessageDialog(null, "Please input a positive value","Error",JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                }
            }
        });
        attributeMenu.add(dimensionButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setFocusable(false);
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { // Removes shape from list of objects and repaints
                if (rightClickedShape != null) {
                    if(rightClickedShape instanceof LogicGateTransformer){
                        if(((LogicGateTransformer) rightClickedShape).getInputConnectors()!=null)for(LogicGateConnector l:((LogicGateTransformer) rightClickedShape).getInputConnectors()){
                            if(l!=null){
                                l.getStartObject().removeOutputConnector(l);
                                shapes.remove(l);
                            }
                        }
                        if(((LogicGateTransformer) rightClickedShape).getOutputConnector()!=null){
                            LogicGateConnector l=((LogicGateTransformer) rightClickedShape).getOutputConnector();
                            l.getEndObject().removeInputConnector(l);
                            shapes.remove(l);
                        }
                        if(((LogicGateTransformer) rightClickedShape).getLabel()!=null)drawingPanel.remove(((LogicGateTransformer) rightClickedShape).getLabel());
                    }
                    shapes.remove(rightClickedShape);
                    drawingPanel.repaint();
                }
                attributeMenu.setVisible(false);
                rightClickedShape=null;
            }
        });
        attributeMenu.add(deleteButton);
        
        return attributeMenu;
    }


    public void setCurrentSlide(Slide s){
        currentSlide=s;
    }

    
    public void setTableDimensions(int rows, int columns){
        tableDimensions[0]=rows;
        tableDimensions[1]=columns;
    }
    public void openAnimation(Slide.SlideOpenTransitions openTransition){
        for(SDF_Object o:shapes){
            o.setAnchors();
        }
        switch(openTransition){
            case EXPLODE:
                for(SDF_Object o:shapes){
                    o.setX((int)Toolkit.getDefaultToolkit().getScreenSize().getWidth()/2);
                    o.setY((int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()/2);
                    o.setWidth(0);
                    o.setHeight(0);
                    o.setChanges();
                }
                for(int i=0;i<50;i++){
                    for(SDF_Object o:shapes){
                        o.moveShape();
                    }
                    drawingPanel.repaint();
                    try{sleep(20);}catch(Exception e){}
                }

            case FADE_IN:

            case COALESCE:

            default:
        }
    }
    public void closeAnimation(Slide.SlideCloseTransitions closeTransition){
        switch(closeTransition){
            case IMPLODE:

            case DISPERSE:

            case FADE_OUT:

            default:
        }
    }

    public void setLatexInput(String s){
        latexInput=s;
    }
    public void setImage(BufferedImage image) {
        this.image=image;
    }
    public void setShiftPressed(boolean b) {
        shiftPressed=b;
    }
    public JPanel getDrawingPanel(){
        return drawingPanel;
    }
    public void setRightClickedShape(SDF_Object o){
        rightClickedShape=o;
    }
    public ShapeDrawer3 getShapeDrawer3(){
        return this;
    }
}