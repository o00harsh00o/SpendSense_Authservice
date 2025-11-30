package com.spendsense.authservice.dto;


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
public class UserRequestDto {

    private String phoneNumber;  // required for signup/login
    private String email;
    private String name;

    private SocialProvider socialProvider; // Enum (GOOGLE / FACEBOOK)
    private String socialId;               // Dynamic provider ID
}
