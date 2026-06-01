
package com.examly.springapp.service;

import com.examly.springapp.dto.FolderDTO;
import com.examly.springapp.model.Folder;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.FolderRepo;
import com.examly.springapp.repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FolderService {

    @Autowired
    private FolderRepo folderRepo;

    @Autowired
    private UserRepo userRepo;

    // --- Mapping ---
    private FolderDTO mapToDTO(Folder folder) {
        return new FolderDTO(
                folder.getFol_id(),
                folder.getFol_name(),
                folder.getOwner() != null ? folder.getOwner().getId() : null,
                folder.getCreatedAt(),
                folder.getDescription()
        );
    }

    private Folder mapToEntity(FolderDTO dto) {
        Folder folder = new Folder();
        folder.setFol_id(dto.getFol_id());
        folder.setFol_name(dto.getFol_name());
        folder.setDescription(dto.getDescription());
        folder.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : LocalDate.now());

        if (dto.getOwnerId() != null) {
            User owner = userRepo.findById(dto.getOwnerId())
                    .orElseThrow(() -> new RuntimeException("User not found with id " + dto.getOwnerId()));
            folder.setOwner(owner);
        }
        return folder;
    }

    // --- CRUD with DTOs ---
    public List<FolderDTO> getAllFolders(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<Folder> folders = folderRepo.findAll(pageable);
        return folders.getContent().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public FolderDTO saveFolder(FolderDTO dto) {
        Folder folder = mapToEntity(dto);
        Folder saved = folderRepo.save(folder);
        return mapToDTO(saved);
    }

    public FolderDTO updateFolder(Long fol_id, FolderDTO dto) {
        Folder folder = mapToEntity(dto);
        folder.setFol_id(fol_id); // ensure ID is correct
        Folder updated = folderRepo.save(folder);
        return mapToDTO(updated);
    }

    public void deleteFolder(Long fol_id) {
        folderRepo.deleteById(fol_id);
    }

    public Optional<FolderDTO> getFolderById(Long id) {
        return folderRepo.findById(id).map(this::mapToDTO);
    }
    public Folder getFolderEntityById(Long id) {
    return folderRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Folder not found with id: " + id));
}

}

