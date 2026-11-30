package com.unify.voiceagent.voiceagent.entity.dto;

import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

@Getter
@Setter
public class SignUpDto {

    @NotNull
    private String username;

    @NotNull
    private String password;

    private String name;
}
