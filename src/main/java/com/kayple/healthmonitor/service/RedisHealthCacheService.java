//package com.kayple.healthmonitor.service;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.kayple.healthmonitor.dto.ProjectHealthRedisLogDto;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.stereotype.Service;
//
//import java.util.Collections;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class RedisHealthCacheService {
//
//    private final RedisTemplate<String, Object> redisTemplate;
//    private static final String LOGS_KEY_PREFIX = "project-health:";
//    private final ObjectMapper objectMapper;
//
//
//    public void saveLatestStatus(String code, ProjectHealthRedisLogDto dto) {
//
//        String logKey = LOGS_KEY_PREFIX + code;
//        redisTemplate.opsForList().leftPush(logKey, dto);
//        redisTemplate.opsForList().trim(logKey, 0, 9);
//    }
//
//    public List<ProjectHealthRedisLogDto> getHealthLogs(String projectCode) {
//        String key = LOGS_KEY_PREFIX + projectCode;
//        List<Object> rawObjects = redisTemplate.opsForList().range(key, 0, 9);
//
//        return rawObjects == null ? Collections.emptyList() :
//                rawObjects.stream()
//                        .map(obj -> objectMapper.convertValue(obj, ProjectHealthRedisLogDto.class))
//                        .collect(Collectors.toList());
//    }
//}