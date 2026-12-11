package com.yu.takeout.service.impl;

import com.yu.takeout.service.HiService;
import org.springframework.stereotype.Service;

@Service
public class HiServiceImpl implements HiService {
    @Override
    public String sayHi(){
        return "Service，你好";
    }
}
