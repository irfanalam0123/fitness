package org.example.fitnes.controller;
import org.example.fitnes.dto.RecommedationRequest;
import org.example.fitnes.dto.RecommedationResponse;
import org.example.fitnes.model.Activity;
import org.example.fitnes.model.Recommendation;
import org.example.fitnes.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @PostMapping("/generate")
    public ResponseEntity<RecommedationResponse> createRecommendation(@RequestBody RecommedationRequest request){
        return ResponseEntity.ok(recommendationService.allcreateRecommedation(request));
    }


    // Fechin the all use in the arrau ot use this

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getRecomedation(@PathVariable String userId){
        List<Recommendation>recommendationList=recommendationService.getAllrecomedation(userId);
        return ResponseEntity.ok(recommendationList);
    }



    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getActivityWithRecomedation(@PathVariable String activityId){
        List<Recommendation>recommendationList=recommendationService.getAllrecomedationWithActivity(activityId);
        return ResponseEntity.ok(recommendationList);
    }

}
