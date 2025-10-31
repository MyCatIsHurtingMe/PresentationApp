package view.textlikes;

import bsh.*;
import view.SDF_Object;
import view.ShapeDrawer3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Code extends Text{
    private JButton runButton;
    public Code(int x, int y, int width, int height) {
        super(x, y, width, height);
        objectType=ShapeDrawer3.ShapeType.CODE;
    }
    @Override
    public void initialiseTextBox() {
        this.text=new JTextArea();
        text.setBounds(x+1, y+1, width-2, height-2);
        text.setVisible(true);
        text.setLineWrap(true);
        text.setBackground(Color.LIGHT_GRAY);
        runButton = new JButton("Run"); // Creates a run button for the code
        runButton.setBounds(x, y + height + 10, 100, 30);
        runButton.addActionListener(new ActionListener() { // When Run button is clicked code is executed
            @Override
            public void actionPerformed(ActionEvent e) {
                executeCode();
            }
        });
        this.drawOutline = false;
        runButton.setFocusable(false);
    }

    public void moveTextBox() {
        text.setBounds(x+1,y+1,width-2,height-2);
        runButton.setLocation(x, y +getHeight() + 10);
    }
    // Deals with the execution of code
    public void executeCode() {
        String stringOfCode = text.getText();
        Interpreter interpreter = new Interpreter(); // Creates an interpreter instance

        try {
            interpreter.eval(stringOfCode); // Runs code
        } catch (EvalError evalError) {
            evalError.printStackTrace();
        }
    }
    public JButton getRunButton(){
        return runButton;
    }
}
