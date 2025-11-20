package com.project.java.photos.clone.web;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders; 
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.project.java.photos.clone.model.photo;
import com.project.java.photos.clone.service.photosService;

@RestController
public class DownloadController {
    
    private final photosService PhotosService;

    public DownloadController(photosService PhotosService){ // create contructor to create photo service
        this.PhotosService=PhotosService;
    }
    
    @GetMapping("/download/{id}")
    // method what will do
    public ResponseEntity<byte[]> download(@PathVariable Integer id){
        photo Photo=PhotosService.get(id);
        if(Photo==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        
        byte[] data=Photo.getData();
        HttpHeaders headers=new HttpHeaders();
        headers.setContentType(MediaType.valueOf(Photo.getContentType())); // like img jpg png etc
        ContentDisposition build=ContentDisposition
              .builder("attachment")
              .filename(Photo.getFileName())
              .build();
        headers.setContentDisposition(build);

        return new ResponseEntity<>(data,headers,HttpStatus.OK);
    }
}
