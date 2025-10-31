package view.LogicGateComponents;

import com.google.gson.annotations.Expose;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static Toolbar.Toolbar3.createIcon;

public class LogicGateTransformer extends LogicGateObject {
    protected LogicGateConnector[] inputConnectors;
    protected  LogicGateConnector outputConnector;
    @Expose
    protected int[] inputPairings;
    @Expose
    protected int outputPairing;
    protected JLabel label;
    public LogicGateTransformer(int x, int y) {
        super(x, y);

    }
    public void addInput(LogicGateConnector l){
        for(int i=0; i<inputConnectors.length;i++){
            if(inputConnectors[i]==null){
                inputConnectors[i]=l;
                return;
            }
        }
    }
    public void addOutput(LogicGateConnector l){
        if(outputConnector==null){
            outputConnector=l;
        }
    }
    public JLabel getLabel(){
        return label;
    }

    public void initialiseLabel() {
        label=new JLabel();
        label.setIcon(createIcon("/"+objectType.toString()+".png",60,60));
        width=(int)label.getPreferredSize().getWidth();
        height=(int)label.getPreferredSize().getHeight();
        label.setBounds(x,y,width,height);
    }
    public void move(Point point){
        x = point.x - width/2;
        y = point.y - height/2;
        label.setLocation(x,y);
        for(int i=0;i<inputConnectors.length;i++){
            if(inputConnectors[i]!=null)inputConnectors[i].move();
        }
        if(outputConnector!=null)outputConnector.move();
    }
    public boolean inputIsFull(){
        return inputConnectors[1] != null;
    }
    public boolean outputIsFull(){
        return outputConnector!=null;
    }
    public int getX(){
        return x;
    }
    public void setX(int i){
        x=i;
    }
    public int getY(){
        return y;
    }
    public void setY(int i){
        y=i;
    }
    public int getWidth(){
        return width;
    }
    public void setWidth(int i){
        width=i;
    }
    public int getHeight(){
        return height;
    }
    public void setHeight(int i){
        height=i;
    }
    public LogicGateConnector[] getInputConnectors(){
        return inputConnectors;
    }
    public LogicGateConnector getOutputConnector(){
        return outputConnector;
    }
    public void savePrep(){
        initialiseInputPairings();
    }
    public void loadPrep(){
        initialiseLabel();
        initialiseInputArray();
    }
    public void setInputPairing(int i){
        for(int j=0; j<inputPairings.length;j++){
            if(inputPairings[j]==0){
                inputPairings[j]=i;
                return;
            }
        }
    }
    public boolean checkInputPairing(int i){
        for(int j=0; j<inputPairings.length;j++){
            if(inputPairings[j]==i){
                return true;
            }
        }
        return false;
    }
    public void setOutputPairing(int i){
        outputPairing=i;
    }
    public boolean checkOutputPairing(int i){
        return outputPairing==i;
    }
    public void initialiseInputPairings() {}
    public void removeInputConnector(LogicGateConnector l) {
        for(int i=0;i<inputConnectors.length;i++){
            if(inputConnectors[i]==l){
                inputConnectors[i]=null;
                break;
            }

        }
    }
    public void removeOutputConnector(LogicGateConnector l) {
        if(outputConnector==l)outputConnector=null;
    }
}
