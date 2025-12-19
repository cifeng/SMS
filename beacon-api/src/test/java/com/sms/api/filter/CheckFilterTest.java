package com.sms.api.filter;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
public class CheckFilterTest {

    @Autowired
    private CheckFilterContext checkFilterContext;


    @Test
    public void check() {

        checkFilterContext.check(new Object());

    }
}