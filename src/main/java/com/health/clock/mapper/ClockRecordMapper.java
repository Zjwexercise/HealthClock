package com.health.clock.mapper;

import com.health.clock.entity.ClockRecord;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ClockRecordMapper {
    int insertRecord(ClockRecord record);
    int countTodayClock(@Param("username") String username, @Param("today") String today);
    List<ClockRecord> listByUsername(@Param("username") String username);
    int deleteById(@Param("id") Long id);
    int updateRecord(ClockRecord record);
}