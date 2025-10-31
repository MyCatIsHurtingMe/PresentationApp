package view.LogicGateComponents;

public class DoubleInputTransformer extends LogicGateTransformer{
    public DoubleInputTransformer(int x, int y) {
        super(x, y);
        inputConnectors=new LogicGateConnector[2];
        inputPairings=new int[2];
    }
    public void initialiseInputArray(){
        if(inputConnectors==null)inputConnectors=new LogicGateConnector[2];
    }
    public void initialiseInputPairings(){inputPairings=new int[2];}
}
