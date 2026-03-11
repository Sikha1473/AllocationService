package com.jsp.allocation.controller;

import com.jsp.allocation.DTO.AppResponseDTO;
import com.jsp.allocation.service.AllocationService;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/allocation")
public class AllocationController {



    @GetMapping(value = "/processAllocation")
    public AppResponseDTO processAllocation(
            @RequestBody List<BigInteger> altKeyList){
        return AllocationService.processAllocation(altKeyList);
    }
}
