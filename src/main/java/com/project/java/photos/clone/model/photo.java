package com.project.java.photos.clone.model;
//import javax.validation.constraints.NotEmpty;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

// now mark java class with database table
@Table("PHOTOS") // use annotation to map this class with table name photos
public class photo {
    
    @Id // now mark annotation to map id field as primary key
    private Integer id; // we want to access photo by id so that's why id
    
    //@NotEmpty
    private String fileName; // name of the photo
    
    private String contentType;

    @JsonIgnore // this annotation use for removing the json response of uploaded image
    private byte[] data; // raw data of the photo

    
    // raw data 
    // add getter and setter in this photo class so that every third party dependency in spring boot takes you photos then convert into json foreg:
    
    public void setData(byte[] data) { this.data = data; }

    public byte[] getData() { return data; }

    public Integer getId(){ return id; }

    public void setId(Integer id){ this.id=id; }

    public String getFileName(){ return fileName;}

    public void setFileName(String fileName){ this.fileName=fileName; }

    public String getContentType() { return contentType; }

    public void setContentType(String contentType) { this.contentType = contentType; }

}
