package org.example.fitnes.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.fitnes.dto.RecommedationRequest;
import org.example.fitnes.dto.RecommedationResponse;
import org.example.fitnes.model.Activity;
import org.example.fitnes.model.Recommendation;
import org.example.fitnes.model.User;
import org.example.fitnes.repository.ActivityReposetory;
import org.example.fitnes.repository.RecommendationRepository;
import org.example.fitnes.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private  final RecommendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private  final ActivityReposetory activityReposetory;

    public RecommedationResponse allcreateRecommedation(RecommedationRequest request) {

        User user=userRepository.findById(request.getUser_id())
                .orElseThrow(()->new RuntimeException("user is not found" +request.getUser_id()));

        Activity activity=activityReposetory.findById(request.getActivity_id())
                .orElseThrow(()->new RuntimeException("acitiy is no foun" +request.getActivity_id()));


        Recommendation recommendation=Recommendation.builder()
                .user(user)
                .activity(activity)
                .type(request.getType())
                .recommendation(request.getRecommendation())
                .improvement(request.getImprovement())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety())
                .createdAt(request.getCreatedAt())
                .build();


        Recommendation recommendation1= recommendationRepository.save(recommendation);

        return mapToResponse(recommendation1);

    }

    private RecommedationResponse mapToResponse(Recommendation recommendation1) {

        RecommedationResponse response=new RecommedationResponse();
        response.setUser_id(recommendation1.getUser().getId());
        response.setType(recommendation1.getType());
        response.setActivity_id(recommendation1.getActivity().getId());
        response.setImprovement(recommendation1.getImprovement());
        response.setRecommendation(recommendation1.getRecommendation());
        response.setSuggestions(recommendation1.getSuggestions());
        response.setSafety(recommendation1.getSafety());
        response.setCreatedAt(recommendation1.getCreatedAt());
        response.setUpdatedAt(recommendation1.getUpdatedAt());

        return response;
    }

    public List<Recommendation> getAllrecomedation(String userId) {
        return recommendationRepository.findByUserId(userId);

    }


    public List<Recommendation> getAllrecomedationWithActivity(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
