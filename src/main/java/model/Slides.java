package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Slides {
    private ArrayList<Slide> slideArray;
    private int currentSlide=0;
    private String saveLocation;
    public Slides(){
        this.slideArray=new ArrayList<Slide>();
    }
    public void addSlide(Slide slide){
        this.slideArray.add(slide);
    }
    public void setSlideArray(ArrayList<Slide> s) {
        slideArray=s;
    }
    public ArrayList<Slide> getSlideArray(){
        return slideArray;
    }

    public int getSize() {
        return this.slideArray.size();
    }
    public Slide getCurrentSlide(){
        return this.slideArray.get(currentSlide);
    }
    public void setCurrentSlide(int i){
        if(0<=i&&i<this.getSize())this.currentSlide=i;
    }
    public String getSaveLocation(){
        return saveLocation;
    }
    public void setSaveLocation(String s){
        saveLocation=s;
    }
}
