package com.spendsense.authservice.dto;

import java.time.LocalDateTime;

import com.spendsense.authservice.Enum.SocialProvider;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {
	private Long id;
	private String phoneNumber;
	private String email;
	private String name;

	private SocialProvider socialProvider; // Enum
	private String socialId; // Dynamic value

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
