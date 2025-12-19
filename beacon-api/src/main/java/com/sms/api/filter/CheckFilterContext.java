package com.sms.api.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 策略模式的上下文对象
 *
 * @author: cifeng
 * @date: 2025-12-19 15:32
 * @version V1.0
 */
@Component
@RefreshScope
public class CheckFilterContext {

    @Autowired
    private Map<String,CheckFilter> checkFilterMap;

    @Value("${filters:apikey,ip,sign,template}")
    private String filters;

    public void check(Object obj){
        if(checkFilterMap!=null&&filters!=null){
            String[] filterArray = filters.split(",");
            for (String key : filterArray) {
                checkFilterMap.get(key).check(obj);
            }
        }
    }
}
