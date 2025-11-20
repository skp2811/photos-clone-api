package com.project.java.photos.clone.web;

import java.io.IOException;
//import java.util.Collection;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.UUID;

//import org.springframework.data.relational.core.sql.In;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.project.java.photos.clone.model.photo;
import com.project.java.photos.clone.service.photosService;

@RestController // rest controller and in this shyd method getmapping etc
public class photosController {
    
    // create map // to map photo by id
   /* move this to photos services files
   private Map<String, photo> db=new HashMap<>(){{
        put("1", new photo("1","hello.jpg"));
    }};*/
    
    private final photosService PhotosService;
    public photosController(photosService PhotosService){ // create contructor to craete photo service
        this.PhotosService=PhotosService;
    }

    @GetMapping("/") // method which will execute by spring // can also have post mapping delete mapping etc
    public String hello() {
        return "Hello World";
    }
    
    // for getting the collection of the photo
    @GetMapping("/photos") // to return any photos in database but now no photo in database right // so create above the list
    // now write out what my application will do
    public Iterable<photo> get(){
        return PhotosService.get();
    }

    // for getting specific photo
    @GetMapping("/photos/{id}") // to return any photos in database but now no photo in database right // so create above the list
    // now write out what my application will do
    public photo get(@PathVariable Integer id){
        photo Photo=PhotosService.get(id);
        if(Photo==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND); // condition if photo not found then
        return Photo;
    }

    // now delete mapping to delete photo
    @DeleteMapping("/photos/{id}")
    public void delete (@PathVariable Integer id){
        PhotosService.remove(id);
    }
    
    // post mapping to post new photos
    @PostMapping("/photos") // check @Valid annotation correct or not
    public photo create(@RequestPart("data") MultipartFile file) throws IOException{ // want spring convert json into photo directly on browser // now updatee with multipart
        return PhotosService.save(file.getOriginalFilename(),file.getContentType(), file.getBytes());
    }
}
