package com.kaiburr.taskapi.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskExecution {
    private String id;
    private String startTime;   // ISO string
    private String endTime;     // ISO string, can be null if running/pending
    private String output;      // captured output or message
    private String status;      // e.g., "Pending", "Succeeded", "Failed"
}
