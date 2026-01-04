package org.example.fitnes.service;

import lombok.RequiredArgsConstructor;
import org.example.fitnes.dto.ActivityRequest;
import org.example.fitnes.dto.ActivityResponse;
import org.example.fitnes.model.Activity;
import org.example.fitnes.model.User;
import org.example.fitnes.repository.ActivityReposetory;
import org.example.fitnes.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityReposetory activityReposetory;
  private  final UserRepository userRepository;

    public ActivityResponse createActivity(ActivityRequest activityRequest) {


           User user=userRepository.findById(activityRequest.getUser_id())
               .orElseThrow(()->new RuntimeException("invalid use" +activityRequest.getUser_id()));

        Activity activity=Activity.builder()
                .user(user)
                .type(activityRequest.getType())
                .duration(activityRequest.getDuration())
                .caloriesBurned(activityRequest.getCaloriesBurned())
                .startTime(activityRequest.getStartTime())
                .additionalMatrics(activityRequest.getAdditionalMatrics())
                .build();

          Activity saveActivity= activityReposetory.save(activity);

          return mapToResponse(saveActivity);


    }

    private ActivityResponse mapToResponse(Activity saveActivity) {

        ActivityResponse response=new ActivityResponse();
        response.setId(saveActivity.getId());
        response.setUser_id(saveActivity.getUser().getId());
        response.setType(saveActivity.getType());
        response.setDuration(saveActivity.getDuration());
        response.setCaloriesBurned(saveActivity.getCaloriesBurned());
        response.setAdditionalMatrics(saveActivity.getAdditionalMatrics());
        response.setStartTime(saveActivity.getStartTime());
        response.setCreatedAt(saveActivity.getCreatedAt());
        response.setUpdatedAt(saveActivity.getUpdatedAt());

        return  response;
    }

    public List<ActivityResponse> getAllActivity(String user_id) {
        List<Activity>activitiesList= activityReposetory.findByUserId(user_id);

        return activitiesList.stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}
