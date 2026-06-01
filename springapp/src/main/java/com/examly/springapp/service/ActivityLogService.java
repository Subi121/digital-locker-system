// package com.examly.springapp.service;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.model.ActivityLog;
// import com.examly.springapp.repository.ActivityLogRepo;

// @Service
// public class ActivityLogService {
//      @Autowired private ActivityLogRepo activityLogRepo;
//      // Activity Logs CRUD
//     public List<ActivityLog> getAllLogs() { return activityLogRepo.findAll(); }
//     public ActivityLog saveLog(ActivityLog log) { return activityLogRepo.save(log); }
//     public void deleteLog(Long act_id) { activityLogRepo.deleteById(act_id); }
// }
// package com.examly.springapp.service;

// import java.util.List;
// import java.util.stream.Collectors;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.examly.springapp.dto.ActivityLogDTO;
// import com.examly.springapp.model.ActivityLog;
// import com.examly.springapp.repository.ActivityLogRepo;

// @Service
// public class ActivityLogService {

//     @Autowired
//     private ActivityLogRepo activityLogRepo;

//     // Fetch all logs and convert to DTO
//     public List<ActivityLogDTO> getAllLogs() {
//         return activityLogRepo.findAll().stream()
//                 .map(log -> new ActivityLogDTO(
//                         log.getAct_id(),
//                         log.getUser().getId(),
//                         log.getDocument().getDoc_id(),
//                         log.getAction(),
//                         log.getTimestamp()
//                 ))
//                 .collect(Collectors.toList());
//     }

//     // Save log from DTO
//     public ActivityLogDTO saveLog(ActivityLogDTO logDTO) {
//         ActivityLog log = new ActivityLog();
//         log.setAction(logDTO.getAction());
//         log.setTimestamp(logDTO.getTimestamp());
//         // You should set User and Document entities here
//         // log.setUser(userRepository.findById(logDTO.getUserId()).orElseThrow(...));
//         // log.setDocument(documentRepository.findById(logDTO.getDocumentId()).orElseThrow(...));
//         ActivityLog savedLog = activityLogRepo.save(log);
//         return new ActivityLogDTO(
//                 savedLog.getAct_id(),
//                 savedLog.getUser().getId(),
//                 savedLog.getDocument().getDoc_id(),
//                 savedLog.getAction(),
//                 savedLog.getTimestamp()
//         );
//     }

//     // Delete log
//     public void deleteLog(Long act_id) {
//         activityLogRepo.deleteById(act_id);
//     }
// }
package com.examly.springapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.dto.ActivityLogDTO;
import com.examly.springapp.model.ActivityLog;
import com.examly.springapp.model.Document;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ActivityLogRepo;
import com.examly.springapp.repository.DocumentRepository;
import com.examly.springapp.repository.UserRepo;

@Service
public class ActivityLogService {

    @Autowired
    private ActivityLogRepo activityLogRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private DocumentRepository documentRepo;

    // Fetch all logs as DTOs
    public List<ActivityLogDTO> getAllLogs() {
        return activityLogRepo.findAll().stream()
                .map(log -> new ActivityLogDTO(
                        log.getAct_id(),
                        log.getUser().getId(),
                        log.getDocument().getDoc_id(),
                        log.getAction(),
                        log.getTimestamp()
                ))
                .collect(Collectors.toList());
    }

    // Create new log from DTO
    public ActivityLogDTO saveLog(ActivityLogDTO logDTO) {
        ActivityLog log = new ActivityLog();
        log.setAction(logDTO.getAction());
        log.setTimestamp(logDTO.getTimestamp());

        // Set User
        User user = userRepo.findById(logDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        log.setUser(user);

        // Set Document
        Document doc = documentRepo.findById(logDTO.getDocumentId())
                .orElseThrow(() -> new RuntimeException("Document not found"));
        log.setDocument(doc);

        ActivityLog savedLog = activityLogRepo.save(log);

        return new ActivityLogDTO(
                savedLog.getAct_id(),
                savedLog.getUser().getId(),
                savedLog.getDocument().getDoc_id(),
                savedLog.getAction(),
                savedLog.getTimestamp()
        );
    }

    // Delete log by ID
    public void deleteLog(Long act_id) {
        activityLogRepo.deleteById(act_id);
    }
}
