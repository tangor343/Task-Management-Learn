package com.kaibar.task_management_learn;

import com.kaibar.task_management_learn.tasks.Task;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class AppConfig {

    @Bean
    public Map<Long, Task> taskRepositoryMap(){
        return new HashMap<>();
    }

}
