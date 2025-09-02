package com.examly.springapp.repository;

import com.examly.springapp.model.Document;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Folder;
@Repository
public interface FolderRepo extends JpaRepository<Folder, Long> {

}