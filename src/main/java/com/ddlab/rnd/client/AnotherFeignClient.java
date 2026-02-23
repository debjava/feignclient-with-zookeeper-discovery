package com.ddlab.rnd.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


// Below is the name of the application to be invoked by Feign Client
@FeignClient(name = "spring-cloud-service-discovery-zookeeper")
public interface AnotherFeignClient {

    @GetMapping("/hello/{id}")
    String getHelloFromService(@PathVariable("id") String id);
}
