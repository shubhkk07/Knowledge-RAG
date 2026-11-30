package com.unify.voiceagent.voiceagent.security.util;

import com.unify.voiceagent.voiceagent.entity.Users;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    private SecurityUtils(){}

    public static Long getUserId(){

        System.out.println(SecurityContextHolder.getContext().getAuthentication());
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return user.getId();
    }
}
