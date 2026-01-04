package org.example.fitnes.controller;

import lombok.RequiredArgsConstructor;
import org.example.fitnes.dto.ActivityRequest;
import org.example.fitnes.dto.ActivityResponse;
import org.example.fitnes.service.ActivityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/activity")
public class AuthActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest activityRequest){
        return  ResponseEntity.ok(activityService.createActivity(activityRequest));
    }

    @GetMapping
    public  ResponseEntity<List<ActivityResponse>> getActivity(@RequestHeader (value = "X-USER-ID") String user_id){
        return ResponseEntity.ok(activityService.getAllActivity(user_id));
    }


}
