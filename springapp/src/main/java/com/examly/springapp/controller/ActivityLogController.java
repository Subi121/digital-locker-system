
// // package com.examly.springapp.controller;

// // import com.examly.springapp.model.ActivityLog;
// // //import com.examly.springapp.service.AppService;

// // import org.springframework.beans.factory.annotation.Autowired;
// // import org.springframework.http.ResponseEntity;
// // import org.springframework.web.bind.annotation.*;

// // import java.util.List;

// // import com.examly.springapp.service.ActivityLogService;

// // @RestController
// // @RequestMapping("/activity-logs")
// // @CrossOrigin(origins = "*")
// // public class ActivityLogController {

// //     @Autowired
// //     private ActivityLogService appService;

// //     // Get all activity logs
// //     @GetMapping("/fetch")
// //     public ResponseEntity<List<ActivityLog>> getAllLogs() {
// //         return ResponseEntity.ok(appService.getAllLogs());
// //     }

// //     // Create new activity log
// //     @PostMapping("/create")
// //     public ResponseEntity<ActivityLog> createLog(@RequestBody ActivityLog log) {
// //         return ResponseEntity.ok(appService.saveLog(log));
// //     }

// //     // Delete activity log by ID
// //     @DeleteMapping("/delete/{id}")
// //     public ResponseEntity<String> deleteLog(@PathVariable Long id) {
// //         appService.deleteLog(id);
// //         return ResponseEntity.ok("Activity log deleted successfully!");
// //     }
// // }
// package com.examly.springapp.controller;

// import com.examly.springapp.dto.ActivityLogDTO;
// import com.examly.springapp.service.ActivityLogService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/activity-logs")
// @CrossOrigin(origins = "*")
// public class ActivityLogController {

//     @Autowired
//     private ActivityLogService activityLogService;

//     // Fetch all logs
//     @GetMapping("/fetch")
//     public ResponseEntity<List<ActivityLogDTO>> getAllLogs() {
//         List<ActivityLogDTO> logs = activityLogService.getAllLogs();
//         return ResponseEntity.ok(logs);
//     }

//     // Create log
//     @PostMapping("/create")
//     public ResponseEntity<ActivityLogDTO> createLog(@RequestBody ActivityLogDTO logDTO) {
//         ActivityLogDTO savedLog = activityLogService.saveLog(logDTO);
//         return ResponseEntity.ok(savedLog);
//     }

//     // Delete log
//     @DeleteMapping("/delete/{id}")
//     public ResponseEntity<String> deleteLog(@PathVariable Long id) {
//         activityLogService.deleteLog(id);
//         return ResponseEntity.ok("Activity log deleted successfully!");
//     }
// }
package com.examly.springapp.controller;

import com.examly.springapp.dto.ActivityLogDTO;
import com.examly.springapp.service.ActivityLogService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activity-logs")
@CrossOrigin(origins = "*")
public class ActivityLogController {

    @Autowired
    private ActivityLogService activityLogService;

    // Get all logs
    @GetMapping("/fetch")
    public ResponseEntity<List<ActivityLogDTO>> getAllLogs() {
        List<ActivityLogDTO> logs = activityLogService.getAllLogs();
        return ResponseEntity.ok(logs);
    }

    // Create new log
    @PostMapping("/create")
    public ResponseEntity<ActivityLogDTO> createLog(@RequestBody ActivityLogDTO logDTO) {
        ActivityLogDTO savedLog = activityLogService.saveLog(logDTO);
        return ResponseEntity.ok(savedLog);
    }

    // Delete log by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteLog(@PathVariable Long id) {
        activityLogService.deleteLog(id);
        return ResponseEntity.ok("Activity log deleted successfully!");
    }
}
