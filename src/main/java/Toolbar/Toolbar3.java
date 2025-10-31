package Toolbar;

import model.*;
import view.ShapeDrawer3;
import view.SDF_Object;
import view.SDF_Shape;
import view.textlikes.*;
import view.shapelikes.*;
import view.LogicGateComponents.*;
import PresentationMode.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import static PresentationMode.PresentationMode.startPresentation;



public class Toolbar3 {
    // Available shapes
    //private enum ShapeType { CIRCLE, RECTANGLE, LINE, PENCIL }
    static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    static enum Templates{TITLE, NULL};
    static Templates slideType=Templates.NULL;
    public static void main(String[] args) {

        //SwingUtilities.invokeLater(() -> new ShapeDrawer2());

        // Create the frame WINDOW AND TITLE

        
        //ArrayList<JButton> slideButtons=new ArrayList<JButton>();

        Slides slides=new Slides();
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Prototype 1");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            // Create the toolbar
            JToolBar toolbar = new JToolBar();
            toolbar.setPreferredSize(new Dimension((int)screenSize.getWidth(),(int)screenSize.getHeight()/6));
            frame.add(toolbar, BorderLayout.NORTH);
            JToolBar slidebar=new JToolBar(SwingConstants.VERTICAL);
            JScrollPane scrollPane=new JScrollPane(slidebar, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            scrollPane.setPreferredSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()));
            frame.add(scrollPane,BorderLayout.WEST);
            ShapeDrawer3 slidePanel = new ShapeDrawer3();
            Slide slide=new Slide();
            slides.addSlide(slide);
            slide.setText("Slide");
            slide.setPreferredSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
            slide.setMaximumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
            slide.setMinimumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
            slide.setIndex(0);
            slide.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    slide.changeSlide(slides, slidePanel);
                }
            });
            slidePanel.setCurrentSlide(slide);
            slidebar.add(slide);
            slidePanel.setShapes(slide.getObjects());
            JPanel innerPanel = new JPanel();
            innerPanel.setPreferredSize(new Dimension((int)screenSize.getWidth()*5/6,(int)screenSize.getHeight()*5/6));
            slidePanel.setPreferredSize(new Dimension((int)screenSize.getWidth()*2/3,(int)screenSize.getHeight()*2/3));
            slidePanel.setBackground(Color.WHITE);
            innerPanel.setBackground(Color.BLACK);
            innerPanel.add(slidePanel,BorderLayout.CENTER);
            frame.add(innerPanel,BorderLayout.EAST);
            frame.setFocusable(true);
            frame.addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {

                }

                @Override
                public void keyPressed(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SHIFT){
                        slidePanel.setShiftPressed(true);
                    }
                }

                @Override
                public void keyReleased(KeyEvent e) {
                    if(e.getKeyCode()==KeyEvent.VK_SHIFT){
                        slidePanel.setShiftPressed(false);
                    }
                }
            });
            //  JBUTTONS JBUTTONS JBUTTONS JBUTTONS  JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS JBUTTONS //
            // Adds the +  button to the toolbar

            // icon images shall be located within the same directory of the this folder to function


            // Adds the + button to the toolbar with icon
            toolbar.add(createAddButton(slides, slidePanel, slidebar));

            // File button with icon
            toolbar.add(createFileButton(slides, slidePanel, slidebar, scrollPane));

            // Insert button with icon
            toolbar.add(createInsertButton(slides, slidePanel, slidebar));

            // Select pen thickness. This includes a JLabel and JComboBox
            toolbar.add(createThicknessPanel(slides, slidePanel, slidebar));

            // Colour button with icon
            toolbar.add(createColourButton(slides, slidePanel, slidebar));

            // Present button
            toolbar.add(createPresentButton(slides, slidePanel, slidebar));

            //  window size
            frame.setSize(screenSize);
            frame.setVisible(true);

            

            ImageIcon logicIcon = createIcon("/LOGIC.png", 60, 60); //LOGIC GATES IMAGE
            JButton logicButton = new JButton("Logic",logicIcon);
            logicButton.setFocusable(false);
            logicButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JPopupMenu insertMenu = new JPopupMenu();
                    JMenuItem drawAND=new JMenuItem("AND gate");
                    drawAND.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.AND);
                        }
                    });
                    insertMenu.add(drawAND);
                    JMenuItem drawNAND=new JMenuItem("NAND gate");
                    drawNAND.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.NAND);
                        }
                    });
                    insertMenu.add(drawNAND);
                    JMenuItem drawOR=new JMenuItem("OR gate");
                    drawOR.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.OR);
                        }
                    });
                    insertMenu.add(drawOR);
                    JMenuItem drawNOR=new JMenuItem("NOR gate");
                    drawNOR.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.NOR);
                        }
                    });
                    insertMenu.add(drawNOR);
                    JMenuItem drawXOR=new JMenuItem("XOR gate");
                    drawXOR.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.XOR);
                        }
                    });
                    insertMenu.add(drawXOR);
                    JMenuItem drawXNOR=new JMenuItem("XNOR gate");
                    drawXNOR.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.XNOR);
                        }
                    });
                    insertMenu.add(drawXNOR);
                    JMenuItem drawNOT=new JMenuItem("NOT gate");
                    drawNOT.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.NOT);
                        }
                    });
                    insertMenu.add(drawNOT);
                    JMenuItem drawConnector=new JMenuItem("Connector");
                    drawConnector.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.CONNECTOR);
                        }
                    });
                    insertMenu.add(drawConnector);
                    JMenuItem drawInput=new JMenuItem("Input box");
                    drawInput.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.INPUT);
                        }
                    });
                    insertMenu.add(drawInput);
                    JMenuItem drawOutput=new JMenuItem("Output box");
                    drawOutput.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent actionEvent) {
                            slidePanel.setShape(ShapeDrawer3.ShapeType.OUTPUT);
                        }
                    });
                    insertMenu.add(drawOutput);
                    insertMenu.show(logicButton, 0, logicButton.getHeight());
                }
            });
            toolbar.add(logicButton);

        });
    }

    

    public static ImageIcon createIcon(String path, int width, int height) {
        URL imgUrl = Toolbar3.class.getResource(path);
        if (imgUrl != null) {
            ImageIcon icon = new ImageIcon(imgUrl);
            Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(image);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    private static JButton createAddButton(Slides slides, ShapeDrawer3 slidePanel, JToolBar slidebar){
        
        ImageIcon add = createIcon("/add.png", 60, 60);

        JButton addButton = new JButton("Add",add);
        addButton.setFocusable(false);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPopupMenu addMenu=new JPopupMenu();
                JMenuItem blankSlide=new JMenuItem("Blank Slide");
                blankSlide.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        Slide slide=new Slide();
                        slide.setIndex(slides.getSize());
                        slides.addSlide(slide);
                        slide.setText("Slide");
                        slide.setPreferredSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                        slide.setMaximumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                        slide.setMinimumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                        slide.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                slide.changeSlide(slides, slidePanel);
                            }
                        });
                        slidebar.add(slide);
                    }
                });
                addMenu.add(blankSlide);
                JMenuItem titleSlide = new JMenuItem("Title Slide");
                titleSlide.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        Slide slide=new Slide();
                        slide.setIndex(slides.getSize());
                        slides.addSlide(slide);
                        slide.setText("Slide");
                        slide.setPreferredSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                        slide.setMaximumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                        slide.setMinimumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                        Text titleText=new Text(screenSize.width/12, screenSize.height/5, screenSize.width/3, screenSize.height/20);
                        titleText.initialiseTextBox();
                        slide.addObject(titleText);
                        Text subtitleText=new Text(screenSize.width/8, screenSize.height/4, screenSize.width/4, screenSize.height/20);
                        subtitleText.initialiseTextBox();
                        slide.addObject(subtitleText);
                        slide.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                slide.changeSlide(slides, slidePanel);
                            }
                        });
                        slidebar.add(slide);
                    }
                });
                addMenu.add(titleSlide);
                addMenu.show(addButton,0,addButton.getHeight());
            }
        });
        return addButton;
    }

    private static JButton createFileButton(final Slides slides, ShapeDrawer3 slidePanel, JToolBar slidebar, JScrollPane scrollPane){

        ImageIcon icon = createIcon("/image.png", 60, 60);
        JButton fileButton = new JButton("File",icon);
        fileButton.setFocusable(false);
        fileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // dropdown menu //
                JPopupMenu fileMenu = new JPopupMenu();

                JMenuItem saveItem = new JMenuItem("Save");
                saveItem.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(slides.getSaveLocation()!=null){
                            try {
                                for (Slide slide : slides.getSlideArray()) {
                                    for (SDF_Object o : slide.getObjects()) {
                                        o.savePrep();
                                    }
                                    slide.savePrep();
                                }
                                SaveAndLoad.saveSlides(slides.getSlideArray(), slides.getSaveLocation());
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        }else {
                            JFileChooser fileChooser = new JFileChooser();
                            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text files", "txt"));
                            int returnValue = fileChooser.showOpenDialog(null);
                            if (returnValue == JFileChooser.APPROVE_OPTION) {
                                try {
                                    File selectedFile = fileChooser.getSelectedFile();
                                    for (Slide slide : slides.getSlideArray()) {
                                        for (SDF_Object o : slide.getObjects()) {
                                            o.savePrep();
                                        }
                                        slide.savePrep();
                                    }
                                    SaveAndLoad.saveSlides(slides.getSlideArray(), selectedFile.getAbsolutePath());
                                } catch (Exception ex) {
                                    ex.printStackTrace();
                                    JOptionPane.showMessageDialog(null,"Please make sure your file is of the right type","Unable to save file",JOptionPane.ERROR_MESSAGE);
                                }
                            }
                        }
                    }
                });
                fileMenu.add(saveItem);

                JMenuItem saveAsItem = new JMenuItem("Save as");
                saveAsItem.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JFileChooser fileChooser = new JFileChooser();
                        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text files", "txt"));
                        int returnValue = fileChooser.showOpenDialog(null);
                        if (returnValue == JFileChooser.APPROVE_OPTION) {
                            try {
                                File selectedFile = fileChooser.getSelectedFile();
                                for (Slide slide : slides.getSlideArray()) {
                                    for (SDF_Object o : slide.getObjects()) {
                                        o.savePrep();
                                    }
                                    slide.savePrep();
                                }
                                SaveAndLoad.saveSlides(slides.getSlideArray(), selectedFile.getAbsolutePath());
                            } catch (Exception ex) {
                                ex.printStackTrace();
                                JOptionPane.showMessageDialog(null,"Please make sure your file is of the right type","Unable to save file",JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                });
                fileMenu.add(saveAsItem);

                JMenuItem loadItem = new JMenuItem("Load");
                loadItem.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JFileChooser fileChooser=new JFileChooser();
                        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text files", "txt"));
                        int returnValue = fileChooser.showOpenDialog(null);
                        if (returnValue == JFileChooser.APPROVE_OPTION) {
                            try {
                                File selectedFile = fileChooser.getSelectedFile();
                                slidePanel.getDrawingPanel().removeAll();
                                slides.setSlideArray(SaveAndLoad.loadSlides(selectedFile.getAbsolutePath()));
                                slidebar.removeAll();
                                slidePanel.setShapes(null);
                                for(Slide slide:slides.getSlideArray()){
                                    slide.setText("Slide");
                                    slide.setPreferredSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                                    slide.setMaximumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                                    slide.setMinimumSize(new Dimension((int)screenSize.getWidth()/6,(int)screenSize.getHeight()/6));
                                    slide.addActionListener(new ActionListener() {
                                        @Override
                                        public void actionPerformed(ActionEvent e) {
                                            slide.changeSlide(slides, slidePanel);
                                        }
                                    });
                                    for(SDF_Object o:slide.getObjects()){
                                        if(o instanceof Table) ((Table) o).setDrawingPanel(slidePanel);
                                        o.loadPrep();
                                    }
                                    slide.loadPrep();
                                    slidebar.add(slide);
                                }
                                slides.setCurrentSlide(0);
                                slidePanel.setShapes(slides.getCurrentSlide().getObjects());
                                slides.getCurrentSlide().changeSlide(slides,slidePanel);
                                slides.setSaveLocation(selectedFile.getAbsolutePath());
                                slidePanel.repaint();
                                scrollPane.revalidate();
                            } catch (Exception ex) {
                                ex.printStackTrace();
                                JOptionPane.showMessageDialog(null,"Please make sure your file is of the right type","Unable to load file",JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                });
                fileMenu.add(loadItem);

                // drop menu location
                fileMenu.show(fileButton, 0, fileButton.getHeight());
            }
        });
        return fileButton;
    }

    private static JButton createInsertButton(Slides slides, ShapeDrawer3 slidePanel, JToolBar slidebar){
        ImageIcon insert = createIcon("/insert.png", 60, 60);
        ImageIcon rectangleIcon = createIcon("/rectangle.png", 60, 60);
        ImageIcon ovalIcon = createIcon("/oval.png", 60, 60);
        ImageIcon lineIcon = createIcon("/line.png", 60, 60);
        ImageIcon pencilIcon = createIcon("/pencil.png", 60, 60);
        ImageIcon textIcon = createIcon("/text.png", 60, 60);
        JButton insertButton = new JButton("Insert", insert);

        insertButton.setFocusable(false);
        insertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPopupMenu insertMenu = new JPopupMenu();

                // Rectangle
                JMenuItem drawRectangle = new JMenuItem(rectangleIcon);
                drawRectangle.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        slidePanel.setShape(ShapeDrawer3.ShapeType.RECTANGLE);
                    }
                });
                insertMenu.add(drawRectangle);

                // Oval
                JMenuItem drawOval = new JMenuItem(ovalIcon);
                drawOval.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        slidePanel.setShape(ShapeDrawer3.ShapeType.CIRCLE);

                    }
                });
                insertMenu.add(drawOval);

                // Line
                JMenuItem drawLine = new JMenuItem(lineIcon);
                drawLine.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        slidePanel.setShape(ShapeDrawer3.ShapeType.LINE);

                    }
                });
                insertMenu.add(drawLine);

                 // Pencil
                 JMenuItem drawPencil = new JMenuItem(pencilIcon);
                 drawPencil.addActionListener(new ActionListener() {
                     @Override
                     public void actionPerformed(ActionEvent e) {
                         slidePanel.setShape(ShapeDrawer3.ShapeType.PENCIL);

                     }
                 });
                 insertMenu.add(drawPencil);   

                 // Text
                 JMenuItem drawText = new JMenuItem(textIcon);
                 drawText.addActionListener(new ActionListener() {
                     @Override
                     public void actionPerformed(ActionEvent e) {
                         slidePanel.setShape(ShapeDrawer3.ShapeType.TEXT);

                     }
                 });
                 insertMenu.add(drawText);

                 //Code box
                JMenuItem drawCodeBox=new JMenuItem("Code");
                drawCodeBox.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        slidePanel.setShape(ShapeDrawer3.ShapeType.CODE);
                    }
                });
                insertMenu.add(drawCodeBox);

                JMenuItem drawTable=new JMenuItem("Table");
                drawTable.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        String[] options={"1","2","3","4","5","6","7","8","9","10"};
                        JComboBox<String> rows=new JComboBox<>(options);
                        rows.setSelectedItem("1");
                        JComboBox<String> columns=new JComboBox<>(options);
                        columns.setSelectedItem("1");
                        JPanel jPanel=new JPanel(new GridLayout(2,1));
                        jPanel.add(new JLabel("Rows"));
                        jPanel.add(rows);
                        jPanel.add(new JLabel("Columns"));
                        jPanel.add(columns);
                        int returnValue=JOptionPane.showConfirmDialog(null,jPanel,"Table Dimensions",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
                        if(returnValue==JOptionPane.OK_OPTION){
                            slidePanel.setShape(ShapeDrawer3.ShapeType.TABLE);
                            slidePanel.setTableDimensions(Integer.parseInt((String) rows.getSelectedItem()),Integer.parseInt((String) columns.getSelectedItem()));
                        }
                    }
                });
                insertMenu.add(drawTable);

                JMenuItem drawLatex=new JMenuItem("LaTeX");
                drawLatex.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        String returnValue=JOptionPane.showInputDialog("Input LaTeX");
                        slidePanel.setLatexInput(returnValue);
                        slidePanel.setShape(ShapeDrawer3.ShapeType.LATEX);
                    }
                });
                insertMenu.add(drawLatex);
                JMenuItem drawImage=new  JMenuItem("Image");
                drawImage.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent actionEvent) {
                        JFileChooser fileChooser = new JFileChooser();
                        // File Chooser
                        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Images", "jpg","jpeg","png","gif"));
                        int returnValue = fileChooser.showOpenDialog(null);
                        if (returnValue == JFileChooser.APPROVE_OPTION) {
                            try {
                                File selectedFile = fileChooser.getSelectedFile();
                                BufferedImage image = ImageIO.read(selectedFile);
                                slidePanel.setShape(ShapeDrawer3.ShapeType.IMAGE);
                                slidePanel.setImage(image);
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        }
                    }
                });
                insertMenu.add(drawImage);
                insertMenu.show(insertButton, 0, insertButton.getHeight());
            }
        });
        
        return insertButton;
    }

    private static JPanel createThicknessPanel(Slides slides, ShapeDrawer3 slidePanel, JToolBar slidebar){
        ImageIcon thicknessIcon = createIcon("/thickness.png", 40, 40);

        String[] thicknessOptions = {"1.0", "2.0", "3.0", "4.0", "5.0", "6.0", "7.0", "8.0", "9.0", "10.0", "11.0", "12.0", "13.0", "14.0", "15.0", "16.0", "17.0", "18.0", "19.0", "20.0"};
        JComboBox<String> thicknessComboBox = new JComboBox<>(thicknessOptions);
        thicknessComboBox.setSelectedItem("10.0");;
        thicknessComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                slidePanel.setThickness(Float.parseFloat((String)thicknessComboBox.getSelectedItem()));;
            }
        });
        // Set size
        thicknessComboBox.setMaximumSize(new Dimension(60,thicknessComboBox.getPreferredSize().height));
        
        JLabel thicknessLabel = new JLabel(thicknessIcon);
        //centre the image and combo box
        thicknessLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        thicknessComboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel thicknessPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        thicknessPanel.setLayout(new BoxLayout(thicknessPanel, BoxLayout.Y_AXIS));
        thicknessPanel.add(thicknessLabel);
        thicknessPanel.add(thicknessComboBox);
        
        return thicknessPanel;
    }    

    private static JButton createColourButton(Slides slides, ShapeDrawer3 slidePanel, JToolBar slidebar){
        ImageIcon colourIcon = createIcon("/colour.png", 60, 60);
        
        JButton colourButton = new JButton("Colour",colourIcon);
        colourButton.setForeground(Color.BLACK);
        colourButton.setFocusable(false);
        colourButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Color initiaColor = Color.BLACK;
                Color selectedColor = slidePanel.getColour();
                Color newColor = JColorChooser.showDialog(new JColorChooser(), "Choose colour", null);
                if(newColor != null) selectedColor = newColor;
                colourButton.setForeground(newColor);
                slidePanel.setColour(selectedColor);
            }
        });

        return colourButton;
    }

    private static JButton createPresentButton(Slides slides, ShapeDrawer3 slidePanel, JToolBar slidebar){
        ImageIcon Present = createIcon("/present.png", 60, 60);
        JButton presentButton=new JButton("Present",Present);
        presentButton.setFocusable(false);
        presentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                startPresentation(slides);
            }
        });

        return presentButton;
    }
}
