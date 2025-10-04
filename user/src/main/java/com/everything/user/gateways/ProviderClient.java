package com.everything.user.gateways;



import com.everything.user.entity.ProviderDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "provider-service")
public interface ProviderClient {

    @GetMapping("/providers")
    List<ProviderDTO> getAllProviders();

    @GetMapping("/providers/{id}")
    ProviderDTO getProviderById(@PathVariable Long id);
}
