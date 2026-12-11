
package com.example.MiniJob.dto;

import com.example.MiniJob.model.PortalUser;

public record UpdateProfileResponse(
        String message,
        String token,
        String tokenType,
        PortalUser user
) {}
