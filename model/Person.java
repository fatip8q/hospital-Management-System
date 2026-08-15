package model;
import java.io.Serializable;

public abstract class Person implements Serializable{
    private static final long serialVersionUID = 1L;
    public String id;
    public String name;
    public String family;

    public Person(String id , String name , String family){
        this.id = id;
        this.name = name;
        this.family = family;
        
    }

    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getFamily(){
        return family;
    }
    public void setId(String id){
        this.id=id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setFamily(String family){
        this.family=family;
    }

    @Override
    public String toString(){
        return "id: " + id + " name: " + name + " family: " + family;
    }

}