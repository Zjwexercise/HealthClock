package com.health.clock.service.impl;

import com.health.clock.entity.ClockRecord;
import com.health.clock.mapper.ClockRecordMapper;
import com.health.clock.service.ClockRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClockRecordServiceImpl implements ClockRecordService {

    @Autowired
    private ClockRecordMapper clockRecordMapper;

    @Override
    public boolean clockIn(ClockRecord record) {
        String temp = record.getTemperature();
        if (temp == null || temp.trim().isEmpty()) {
            return false;
        }
        try {
            double temperature = Double.parseDouble(temp);
            if (temperature < 35.0 || temperature > 42.0) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        if (record.getHealthStatus() == null || record.getHealthStatus().trim().isEmpty()) {
            return false;
        }
        record.setCreateTime(LocalDateTime.now());
        return clockRecordMapper.insertRecord(record) > 0;
    }

    @Override
    public List<ClockRecord> getRecordList(String username) {
        return clockRecordMapper.listByUsername(username);
    }

    @Override
    public boolean deleteRecord(Long id) {
        return clockRecordMapper.deleteById(id) > 0;
    }

    @Override
    public boolean updateRecord(ClockRecord record) {
        return clockRecordMapper.updateRecord(record) > 0;
    }
}
