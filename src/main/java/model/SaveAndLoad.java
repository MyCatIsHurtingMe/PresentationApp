 package model;

 import com.google.gson.Gson;
 import com.google.gson.GsonBuilder;
 import com.google.gson.reflect.TypeToken;
 import view.SDF_Object;

 import java.io.BufferedReader;
 import java.io.FileReader;
 import java.io.FileWriter;
 import java.io.IOException;
 import java.lang.reflect.Type;
 import java.util.ArrayList;


 public class SaveAndLoad {

     public static void saveSlides(ArrayList<Slide> slides, final String fileName) {
         Gson gson = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().serializeNulls().create(); // Creates a Gson instance with specified setting
         try (FileWriter writer = new FileWriter(fileName)) {
             Type slideListType = new TypeToken<ArrayList<Slide>>(){}.getType(); // Specify the type of the list
             gson.toJson(slides, slideListType, writer); // Writes all slides objects to Gson instance
         } catch (IOException e) {
             e.printStackTrace();
         }
     }

     public static ArrayList<Slide> loadSlides(final String fileName) {
         Gson gson = new GsonBuilder().registerTypeAdapter(SDF_Object.class, new SDF_ObjectDeserializer()).excludeFieldsWithoutExposeAnnotation().create(); // Creates a Gson instance, specifies a type adapter to deal with SDF_Object class
         ArrayList<Slide> slides = null;

         try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
             Type slideListType = new TypeToken<ArrayList<Slide>>(){}.getType(); // Specify the type of the list
             slides = gson.fromJson(reader, slideListType);
         } catch (IOException e) {
             e.printStackTrace();
         }

         return slides;
     }
 }