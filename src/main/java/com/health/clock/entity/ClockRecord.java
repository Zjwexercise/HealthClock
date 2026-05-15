package com.health.clock.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ClockRecord {
    private Long id;
    private String username;
    private String temperature;
    private String healthStatus;
    private String remark;
    private LocalDateTime createTime;
}
