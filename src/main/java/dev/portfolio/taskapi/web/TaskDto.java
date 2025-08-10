
package dev.portfolio.taskapi.web;

import dev.portfolio.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;

public class TaskDto {
    @NotBlank
    public String title;
    public String description;
    public TaskStatus status;
}
