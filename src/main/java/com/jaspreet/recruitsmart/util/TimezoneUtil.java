package com.jaspreet.recruitsmart.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimezoneUtil {

    public static ZonedDateTime convertUtcToZone(Instant utcTime, String timezone) {
        return utcTime.atZone(ZoneId.of(timezone));
    }
}
