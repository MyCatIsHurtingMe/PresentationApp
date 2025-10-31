package model;

import com.google.gson.*;
import view.*;
import view.LogicGateComponents.*;
import view.shapelikes.*;
import view.textlikes.*;

import java.lang.reflect.Type;

public class SDF_ObjectDeserializer implements JsonDeserializer<SDF_Object> {
    @Override
    public SDF_Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject=jsonElement.getAsJsonObject();
        String switchCase=jsonObject.get("objectType").getAsString();
        if(switchCase.equals("CIRCLE")){
            return jsonDeserializationContext.deserialize(jsonElement, Circle.class);
        }
        if(switchCase.equals("CODE")){
            return jsonDeserializationContext.deserialize(jsonElement, Code.class);
        }
        if(switchCase.equals("IMAGE")){
            return jsonDeserializationContext.deserialize(jsonElement, SlideImage.class);
        }
        if(switchCase.equals("LATEX")){
            return jsonDeserializationContext.deserialize(jsonElement, Latex.class);
        }
        if(switchCase.equals("LINE")){
            return jsonDeserializationContext.deserialize(jsonElement, Line.class);
        }
        if(switchCase.equals("PENCIL")){
            return jsonDeserializationContext.deserialize(jsonElement, Pencil.class);
        }
        if(switchCase.equals("RECTANGLE")){
            return jsonDeserializationContext.deserialize(jsonElement, Rectangle.class);
        }
        if(switchCase.equals("TABLE")){
            return jsonDeserializationContext.deserialize(jsonElement, Table.class);
        }
        if(switchCase.equals("TEXT")){
            return jsonDeserializationContext.deserialize(jsonElement, Text.class);
        }
        if(switchCase.equals("AND")){
            return jsonDeserializationContext.deserialize(jsonElement, AND.class);
        }
        if(switchCase.equals("NAND")){
            return jsonDeserializationContext.deserialize(jsonElement, NAND.class);
        }
        if(switchCase.equals("OR")){
            return jsonDeserializationContext.deserialize(jsonElement, OR.class);
        }
        if(switchCase.equals("NOR")){
            return jsonDeserializationContext.deserialize(jsonElement, NOR.class);
        }
        if(switchCase.equals("XOR")){
            return jsonDeserializationContext.deserialize(jsonElement, XOR.class);
        }
        if(switchCase.equals("XNOR")){
            return jsonDeserializationContext.deserialize(jsonElement, XNOR.class);
        }
        if(switchCase.equals("NOT")){
            return jsonDeserializationContext.deserialize(jsonElement, NOT.class);
        }
        if(switchCase.equals("INPUT")){
            return jsonDeserializationContext.deserialize(jsonElement, InputBox.class);
        }
        if(switchCase.equals("OUTPUT")){
            return jsonDeserializationContext.deserialize(jsonElement, OutputBox.class);
        }
        if(switchCase.equals("CONNECTOR")){
            return jsonDeserializationContext.deserialize(jsonElement, LogicGateConnector.class);
        }
        return null;
    }
}
