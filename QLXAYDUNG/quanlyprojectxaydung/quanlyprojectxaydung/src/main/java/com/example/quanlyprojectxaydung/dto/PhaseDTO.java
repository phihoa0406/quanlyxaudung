package com.example.quanlyprojectxaydung.dto;

import lombok.Data;
import java.sql.Date;

@Data
public class PhaseDTO {
    private String phaseName;
    private Date startDate;
    private Date endDate;
    private String status;
}
