package com.health.clock.service;

import com.health.clock.entity.ClockRecord;
import java.util.List;

public interface ClockRecordService {
    boolean clockIn(ClockRecord record);
    List<ClockRecord> getRecordList(String username);
    boolean deleteRecord(Long id);
    boolean updateRecord(ClockRecord record);
}