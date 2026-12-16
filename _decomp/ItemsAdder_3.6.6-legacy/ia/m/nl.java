// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.Filter$Result;
import org.apache.logging.log4j.message.Message;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.Logger;
import org.apache.logging.log4j.core.filter.AbstractFilter;

public final class nL extends AbstractFilter
{
    private static final String MW = "Tried to load unrecognized recipe: {} removed now.";
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final Message message, final Throwable t) {
        return message.getFormat().equals("Tried to load unrecognized recipe: {} removed now.") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final LogEvent logEvent) {
        return "Tried to load unrecognized recipe: {} removed now.".equals(logEvent.getMessage().getFormat()) ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4, final Object o5, final Object o6, final Object o7, final Object o8) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final Object o, final Throwable t) {
        return Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object... array) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4, final Object o5) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4, final Object o5, final Object o6) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4, final Object o5, final Object o6, final Object o7) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4, final Object o5, final Object o6, final Object o7, final Object o8, final Object o9) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
    
    public Filter$Result filter(final Logger logger, final Level level, final Marker marker, final String s, final Object o, final Object o2, final Object o3, final Object o4, final Object o5, final Object o6, final Object o7, final Object o8, final Object o9, final Object o10) {
        return s.startsWith("Tried to load unrecognized recipe: ") ? Filter$Result.DENY : Filter$Result.NEUTRAL;
    }
}
