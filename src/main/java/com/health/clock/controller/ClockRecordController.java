package com.health.clock.controller;

import com.health.clock.entity.ClockRecord;
import com.health.clock.service.ClockRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/clock")
public class ClockRecordController {

    @Autowired
    private ClockRecordService clockRecordService;

    @PostMapping("/add")
    public Map<String, Object> addClock(@RequestBody ClockRecord record) {
        Map<String, Object> map = new HashMap<>();
        boolean res = clockRecordService.clockIn(record);
        if (res) {
            map.put("code", 200);
            map.put("msg", "打卡成功");
        } else {
            map.put("code", 500);
            map.put("msg", "打卡失败，请检查输入（体温范围35.0~42.0）");
        }
        return map;
    }

    @GetMapping("/list")
    public Map<String, Object> listClock(@RequestParam String username) {
        Map<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("data", clockRecordService.getRecordList(username));
        return map;
    }
}
