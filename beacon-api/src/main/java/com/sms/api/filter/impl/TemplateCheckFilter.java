package com.sms.api.filter.impl;

import com.sms.api.filter.CheckFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;



/**
 * 模板校验实现类
 *
 * @author: cifeng
 * @date: 2025-12-19 15:29
 * @version V1.0
 */
@Service(value = "template")
@Slf4j
public class TemplateCheckFilter implements CheckFilter {


    @Override
    public void check(Object obj) {
        log.info("【接口模块-校验模板】   校验ing.......");
    }
}
