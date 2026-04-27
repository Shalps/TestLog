package ru.netology.testlog.service;

import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.stream.LongStream;

@Service
@Log4j2

public class LogGenerator {
    public void generate(int count){
        log.info("Start generating logs");
        LongStream.range(0,count).forEach(i->log.info("log{}",i));
    }
}
