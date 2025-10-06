package com.zosh.payload.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingSlotDTO {

	private LocalDateTime startTime;
	private LocalDateTime endTime;
	public BookingSlotDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public BookingSlotDTO(LocalDateTime startTime, LocalDateTime endTime) {
		super();
		this.startTime = startTime;
		this.endTime = endTime;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}
	
	
}
