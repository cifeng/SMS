package com.sms.api.filter.impl;

import com.sms.api.filter.CheckFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


/**
 * 签名校验实现类
 *
 * @author: cifeng
 * @date: 2025-12-19 15:29
 * @version V1.0
 */
@Service(value = "sign")
@Slf4j
public class SignCheckFilter implements CheckFilter {


    @Override
    public void check(Object obj) {
        log.info("【接口模块-校验签名】   校验ing.......");
    }
}
