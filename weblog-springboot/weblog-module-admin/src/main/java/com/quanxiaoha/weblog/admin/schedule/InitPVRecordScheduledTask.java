package com.quanxiaoha.weblog.admin.schedule;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.quanxiaoha.weblog.common.domain.dos.StatisticsArticlePVDO;
import com.quanxiaoha.weblog.common.domain.mapper.StatisticsArticlePVMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@Slf4j
public class InitPVRecordScheduledTask {

    @Autowired
    private StatisticsArticlePVMapper articlePVMapper;

    @Scheduled(cron = "0 0 23 * * ?")
    //@Scheduled(cron = "*/1 * * * * ?") // 测试用：每分钟执行一次
    public void execute() {
        log.info("==> 开始执行初始化明日 PV 访问量记录定时任务");
        try {
            LocalDate tomorrowDate = LocalDate.now().plusDays(1);
            
            // 检查记录是否已存在
            StatisticsArticlePVDO existingRecord = articlePVMapper.selectOne(
                    Wrappers.<StatisticsArticlePVDO>lambdaQuery().eq(StatisticsArticlePVDO::getPvDate, tomorrowDate)
            );
            if (existingRecord != null) {
                log.info("==> 明日 PV 记录已存在，无需重复创建，date: {}", tomorrowDate);
                return;
            }
            
            // 预插入次日的 PV 访问记录，初始 PV 计数为 0
            StatisticsArticlePVDO pvDO = StatisticsArticlePVDO.builder()
                    .pvDate(tomorrowDate)
                    .pvCount(0L)
                    .createTime(LocalDateTime.now())
                    .updateTime(LocalDateTime.now())
                    .build();
            
            articlePVMapper.insert(pvDO);
            log.info("==> 初始化明日 PV 访问量记录成功，date: {}, pvCount: {}", tomorrowDate, 0);
        } catch (Exception e) {
            log.error("==> 初始化明日 PV 访问量记录失败", e);
        }
    }
}
