package view.shapelikes;

import com.google.gson.annotations.*;
import view.SDF_Object;
import view.ShapeDrawer3;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;

public class SlideImage extends SDF_Object {
    @Expose
    transient private BufferedImage image;
    @Expose
    private int x;
    @Expose
    private int y;
    @Expose
    private byte[] imageBytes;
    @Expose
    private int width;
    @Expose
    private int height;
    public SlideImage(int x, int y, BufferedImage i, int ImgWidth, int ImgHeight){
        this.x=x;
        this.y=y;
        this.width=i.getWidth();
        this.height=i.getHeight();
        this.image=i;
        objectType= ShapeDrawer3.ShapeType.IMAGE;
    }
    public void setImage(BufferedImage i){image=i;}
    public BufferedImage getImage(){return image;}
    public void draw(Graphics2D g){
        if (image != null) {
            resizeImage();
            g.drawImage(image,x,y,width,height,null);
        }
    }
    public void move(Point point){
        x = point.x - image.getWidth()/2;
        y = point.y - image.getHeight()/2;
    }
    public boolean contains(Point point){
        return x <= point.x && point.x <= x + image.getWidth() && y <= point.y && point.y <= y + image.getHeight();
    }
    public void savePrep(){
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try{
            ImageIO.write(image, "jpg", baos);
        }catch(Exception e){

        }
        imageBytes = baos.toByteArray();
    }
    public void loadPrep(){
        ByteArrayInputStream bais= new ByteArrayInputStream(imageBytes);
        try{
            image=ImageIO.read(bais);
        }catch(Exception e){

        }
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
    public void resizeImage(){
        image.getScaledInstance(width,height,Image.SCALE_DEFAULT);
    }
}
