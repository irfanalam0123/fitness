package org.example.fitnes.repository;

import org.example.fitnes.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityReposetory extends JpaRepository<Activity,String> {
    List<Activity> findByUserId(String userId);

}
