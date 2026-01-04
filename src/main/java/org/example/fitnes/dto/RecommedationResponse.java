package org.example.fitnes.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;



@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class RecommedationResponse {

    private String user_id;
    private String activity_id;
    private  String type;
    private String recommendation;
    private List<String> improvement;
    private List<String>suggestions;
    private List<String>safety;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
