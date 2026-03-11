package com.jsp.allocation.entity;

import com.jsp.allocation.DTO.AllocationDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;

import java.util.Date;



@Entity
@Data
@Table(name="Grant_master")
public class AllocationEntity {
@Id
    @Column(name = "alt_key")
    private BigInteger alt_key;

    @Column(name = "grant_id")
    private BigInteger grantId;

    @Column(name = "allocation_number")
    private Double allocationNumber;

    @Column(name = "planned_allocation_date")
    private Date plannedAllocationDate;

    @Column(name = "allocation_year")
    private String allocationYear;

    @Column(name = "status")
    private String status;

    @Column(name = "creation_date")
    private Date creationDate;

    @Column(name = "modifiedDate")
    private Date modifiedDate;

}
