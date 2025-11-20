package com.project.java.photos.clone.service;

//import java.util.Collection;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.UUID;

import org.springframework.stereotype.Service;

import com.project.java.photos.clone.model.photo;
import com.project.java.photos.clone.repository.photosRepository;

//@Component
@Service
public class photosService {
    
    // give photosrepository which will automatically injected
    private final photosRepository PhotosRepository;
    public photosService(photosRepository PhotosRepository){
        this.PhotosRepository=PhotosRepository;
    }

    public Iterable<photo> get() {
        // TODO Auto-generated method stub
        return PhotosRepository.findAll();
    }

    public photo get(Integer id) {
        // TODO Auto-generated method stub
        return PhotosRepository.findById(id).orElse(null);
    }

    public void remove(Integer id) {
        // TODO Auto-generated method stub
        PhotosRepository.deleteById(id);
    }

    public photo save(String fileName, String contentType, byte[] data) {
        // TODO Auto-generated method stub
        photo Photo=new photo();
        Photo.setContentType(contentType);
        //Photo.setId(UUID.randomUUID().toString());
        Photo.setFileName(fileName);
        Photo.setData(data);
        PhotosRepository.save(Photo);
        return Photo;
    }
}
