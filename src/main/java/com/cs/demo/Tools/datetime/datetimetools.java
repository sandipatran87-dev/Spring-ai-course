package com.cs.demo.Tools.datetime;

import java.time.LocalDateTime;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;

public class datetimetools {
	@Tool(description = "Get the current date and time in the user's timezone")
    String getCurrentDateTime() {

        return LocalDateTime.now()
                .atZone(LocaleContextHolder.getTimeZone().toZoneId())
                .toString();
        
        
	}

}
