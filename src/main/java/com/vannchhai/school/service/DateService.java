package com.vannchhai.school.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

@Service
public class DateService {
    
    public String getLocalDateTime() {
        return LocalDateTime.now().toString();
    }
}
