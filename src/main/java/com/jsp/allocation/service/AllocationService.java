package com.jsp.allocation.service;

import com.jsp.allocation.DTO.AppResponseDTO;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;


public interface AllocationService {


    AppResponseDTO processAllocation(
            List<Map<String, Object>> allocationList
    );
}
