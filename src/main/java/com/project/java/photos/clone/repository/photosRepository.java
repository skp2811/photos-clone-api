package com.project.java.photos.clone.repository;

import org.springframework.data.repository.CrudRepository;

import com.project.java.photos.clone.model.photo;

public interface photosRepository extends CrudRepository<photo, Integer> {
    
}