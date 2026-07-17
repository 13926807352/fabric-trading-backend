package com.jinzhu.service.test;

import com.jinzhu.dto.Statistics2DTO;
import com.jinzhu.service.StatisticsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

// ... existing code ...
@SpringBootTest
class StatisticsServiceImplTest {

    @Autowired
    StatisticsService statisticsService;

    @Test
    void getGoodsAndOrderStatistics() {
        Statistics2DTO goodsAndOrderStatistics = statisticsService.getGoodsAndOrderStatistics();
        System.out.println(goodsAndOrderStatistics.toString());
    }
}

