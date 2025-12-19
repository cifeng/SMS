package com.sms.api.filter;

/**
 * 校验逻辑-策略模式-父接口
 *
 * @author: cifeng
 * @date: 2025-12-19 14:51
 * @version V1.0
 */
public interface CheckFilter {

    /**
     * 校验
     * @param obj
     */
    void check(Object obj);


}
