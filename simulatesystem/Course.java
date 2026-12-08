/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulatesystem1;

/**
 *
 * @author sudeecemcakirbey
 */
public class Course {
 
    private String id;
    private int creditHrs;
    private int maxClassSize;
    private String name;
    private int classSize;
    
    public Course(){
    
}
    public Course(String name, String id,int creditHrs, int maxClassSize){
        this.name=name;
        this.id=id;
        this.creditHrs=creditHrs;
        this.maxClassSize=maxClassSize;
    }
    
    public String getId(){  
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public int getClassSize(){
        return classSize;
    }
    public void setClassSize(int classSize){
        this.classSize=classSize;
    }
    
    public int getMaxClassSize(){
        return maxClassSize;
    }
    
    public int getCreditHrs(){
        return creditHrs;
    }
    
    @Override
    public String toString(){
        return "name:"+name + "id: "+ id + "Credit hours:"+creditHrs +"max class "
                + "size:"+maxClassSize+"class size:"+classSize;
    }
    
}

