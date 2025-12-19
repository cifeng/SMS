package com.sms.api.filter.impl;

import com.sms.api.filter.CheckFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * API KEY 校验实现类
 * 
 * @author: cifeng
 * @date: 2025-12-19 15:28
 * @version V1.0
 */

@Service(value = "apikey")
@Slf4j
public class ApiKeyCheckFilter implements CheckFilter {


    @Override
    public void check(Object obj) {
        log.info("【接口模块-校验apikey】   校验ing.......");
    }
}
