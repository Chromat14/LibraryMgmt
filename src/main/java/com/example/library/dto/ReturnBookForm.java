package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class ReturnBookForm {
    @NotBlank(message = "Code is required")
    private String code;

    @NotNull(message = "Date of return is required")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfReturn;

    @NotBlank(message = "Status is required")
    private String status;

    private String rentStatus;
    private String memberName;
    private LocalDate dateOfRequest;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public LocalDate getDateOfReturn() { return dateOfReturn; }
    public void setDateOfReturn(LocalDate dateOfReturn) { this.dateOfReturn = dateOfReturn; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRentStatus() { return rentStatus; }
    public void setRentStatus(String rentStatus) { this.rentStatus = rentStatus; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public LocalDate getDateOfRequest() { return dateOfRequest; }
    public void setDateOfRequest(LocalDate dateOfRequest) { this.dateOfRequest = dateOfRequest; }
}
