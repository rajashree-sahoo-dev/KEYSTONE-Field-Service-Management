package com.key_stone.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class StatusChangeRequest {

	public String status;
	public String note;
	
}
