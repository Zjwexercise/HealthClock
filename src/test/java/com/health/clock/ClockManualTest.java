package com.health.clock;

import com.health.clock.entity.ClockRecord;
import com.health.clock.entity.User;
import com.health.clock.service.ClockRecordService;
import com.health.clock.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ClockManualTest {

    @Autowired
    private UserService userService;

    @Autowired
    private ClockRecordService clockRecordService;

    @Test
    void testClockInTemperatureExceedsLimit() {
        ClockRecord record = new ClockRecord();
        record.setUsername("test001");
        record.setTemperature("43.0");
        record.setHealthStatus("健康");
        boolean res = clockRecordService.clockIn(record);
        assertFalse(res, "体温43.0超出范围，应拒绝");
    }

    @Test
    void testRegisterUsernameTooLong() {
        User user = new User();
        user.setUsername("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        user.setPassword("123456");
        boolean res = userService.register(user);
        assertFalse(res, "用户名超长应拒绝注册");
    }

    @Test
    void testRegisterSqlInjection() {
        User user = new User();
        user.setUsername("' OR 1=1 --");
        user.setPassword("123456");
        boolean res = userService.register(user);
        assertTrue(res, "特殊字符用户名注册成功（由数据库安全处理）");
    }

    @Test
    void testClockInNegativeTemperature() {
        ClockRecord record = new ClockRecord();
        record.setUsername("test001");
        record.setTemperature("-1");
        record.setHealthStatus("健康");
        boolean res = clockRecordService.clockIn(record);
        assertFalse(res, "负体温应拒绝打卡");
    }

    @Test
    void testLoginUserNotExist() {
        User user = userService.login("nonexistuser", "123456");
        assertNull(user, "不存在的用户登录应返回null");
    }

    @Test
    void testGetRecordWithNoClock() {
        List<ClockRecord> list = clockRecordService.getRecordList("nouser123");
        assertTrue(list.isEmpty(), "无打卡记录应返回空列表");
    }

    @Test
    void testClockInInvalidTemperature() {
        ClockRecord record = new ClockRecord();
        record.setUsername("test001");
        record.setTemperature("abc");
        record.setHealthStatus("健康");
        boolean res = clockRecordService.clockIn(record);
        assertFalse(res, "非数字体温应拒绝打卡");
    }

    @Test
    void testClockInNormal() {
        ClockRecord record = new ClockRecord();
        record.setUsername("test001");
        record.setTemperature("36.5");
        record.setHealthStatus("健康");
        record.setRemark("一切正常");
        boolean res = clockRecordService.clockIn(record);
        assertTrue(res, "正常体温应打卡成功");
    }
}
