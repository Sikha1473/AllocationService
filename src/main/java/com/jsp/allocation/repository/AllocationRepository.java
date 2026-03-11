package com.jsp.allocation.repository;

import com.jsp.allocation.entity.AllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface AllocationRepository extends JpaRepository<AllocationEntity, BigInteger> {


}
