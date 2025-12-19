package com.sms.api.filter.impl;

import com.sms.api.filter.CheckFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * ip校验实现类
 *
 * @author: cifeng
 * @date: 2025-12-19 15:28
 * @version V1.0
 */
@Service(value = "ip")
@Slf4j
public class IPCheckFilter implements CheckFilter {


    @Override
    public void check(Object obj) {
        log.info("【接口模块-校验ip】   校验ing.......");
    }
}
