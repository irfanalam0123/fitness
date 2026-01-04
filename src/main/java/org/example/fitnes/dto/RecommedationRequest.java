package org.example.fitnes.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.fitnes.model.Activity;
import org.example.fitnes.model.User;

import java.time.LocalDateTime;
import java.util.List;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RecommedationRequest {

    private String user_id;
    private String activity_id;
    private  String type;
    private String recommendation;
    private List<String> improvement;
    private List<String>suggestions;
    private List<String>safety;
    private LocalDateTime createdAt;

}
