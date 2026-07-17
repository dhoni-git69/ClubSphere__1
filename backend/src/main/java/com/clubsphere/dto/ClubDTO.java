package com.clubsphere.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClubDTO {

    private Long id;

    // Supports both DB and frontend models
    private String clubName;
    private String name;

    private String description;

    @NotBlank(message = "Category is required")
    private String category;

    private String facultyAdvisor;

    private LocalDateTime createdAt;

    private String bannerUrl;

    private String status;

    private Long creatorId;

    private String creatorName;

    private Integer membersCount;

    // Helper getter/setter to bind name to clubName for JPA mapping
    public String getName() {
        return name != null ? name : clubName;
    }

    public String getClubName() {
        return clubName != null ? clubName : name;
    }
}
