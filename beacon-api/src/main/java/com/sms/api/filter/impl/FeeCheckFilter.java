package com.sms.api.filter.impl;

import com.sms.api.filter.CheckFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;



/**
 * 客户端月校验类
 *
 * @author: cifeng
 * @date: 2025-12-19 15:28
 * @version V1.0
 */
@Service(value = "fee")
@Slf4j
public class FeeCheckFilter implements CheckFilter {


    @Override
    public void check(Object obj) {
        log.info("【接口模块-校验客户余额】   校验ing.......");
    }
}
