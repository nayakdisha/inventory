package com.example.supplier.Config;

import java.util.Optional;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware; // Ye import zaroori hai
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Configuration
@Component("auditorProvider")
public class AuditConfig implements AuditorAware<String> { // Implements zaroori hai
	  @Override
	    public Optional<String> getCurrentAuditor() {

	        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

	        if (authentication == null || !authentication.isAuthenticated()
	                || authentication instanceof AnonymousAuthenticationToken) {
	            return Optional.of("SYSTEM"); // fallback for non-logged-in/background processes
	        }

	        return Optional.of(authentication.getName()); // returns logged-in username
	    }
	}