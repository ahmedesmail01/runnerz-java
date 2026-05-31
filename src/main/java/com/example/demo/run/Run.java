package com.example.demo.run;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

import java.time.LocalDateTime;

public record Run(
                @Id
                Integer id,
                @NotBlank String title,
                LocalDateTime startedOn,
                LocalDateTime completedOn,
                @Positive Integer miles,
                Location location,
                @Version
                Integer version) {

        public Run(Integer id, String title, LocalDateTime startedOn, LocalDateTime completedOn, Integer miles, Location location) {
                this(id, title, startedOn, completedOn, miles, location, null);
        }

        public Run {
                if (completedOn != null && startedOn != null && !completedOn.isAfter(startedOn)) {
                        throw new IllegalArgumentException("the completedOn must be after the startedOn");
                }
        }
}
