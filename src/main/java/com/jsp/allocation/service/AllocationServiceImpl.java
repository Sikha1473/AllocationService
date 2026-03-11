package com.jsp.allocation.service;

import com.jsp.allocation.DTO.AppResponseDTO;
import com.jsp.allocation.entity.AllocationEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AllocationServiceImpl implements AllocationService {

    @Override
    public AppResponseDTO processAllocation(List<Map<String,Object>>allocationList) {
        List<AllocationEntity> allocationEntityList =
                allocationList.stream()
                        .flatMap( map -> {

                    int frequency = map.get("frequency") != null
                            ? (Integer) map.get("frequency")
                            : 5;

                    LocalDate date = (LocalDate) map.get("grantDate");

                    return IntStream.range(0, frequency).mapToObj( i ->{
                        AllocationEntity entity = new AllocationEntity();
                        entity.setStatus("PENDING");
                        LocalDate newDate = date.plusYears(i + 1);

                        entity.setPlannedAllocationDate(newDate);
                        entity.setAllocationYear(newDate.getYear());
                        entity.setCreationDate(new Date());

                        return entity;

                    });
                }).collect(Collectors.toList());

        return null;
    }

}