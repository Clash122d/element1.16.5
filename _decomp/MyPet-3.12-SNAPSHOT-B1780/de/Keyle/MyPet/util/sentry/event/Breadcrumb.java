// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import java.util.Objects;
import java.util.Map;
import java.util.Date;
import java.io.Serializable;

public class Breadcrumb implements Serializable
{
    private final Type type;
    private final Date timestamp;
    private final Level level;
    private final String message;
    private final String category;
    private final Map<String, String> data;
    
    Breadcrumb(final Type type, Date timestamp, final Level level, final String message, final String category, final Map<String, String> data) {
        if (timestamp == null) {
            timestamp = new Date();
        }
        if (message == null && (data == null || data.size() < 1)) {
            throw new IllegalArgumentException("one of 'message' or 'data' must be set");
        }
        this.type = type;
        this.timestamp = timestamp;
        this.level = level;
        this.message = message;
        this.category = category;
        this.data = data;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public Date getTimestamp() {
        return this.timestamp;
    }
    
    public Level getLevel() {
        return this.level;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public String getCategory() {
        return this.category;
    }
    
    public Map<String, String> getData() {
        return this.data;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Breadcrumb that = (Breadcrumb)o;
        return this.type == that.type && Objects.equals(this.timestamp, that.timestamp) && this.level == that.level && Objects.equals(this.message, that.message) && Objects.equals(this.category, that.category) && Objects.equals(this.data, that.data);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.timestamp, this.level, this.message, this.category, this.data);
    }
    
    public enum Level
    {
        DEBUG("debug"), 
        INFO("info"), 
        WARNING("warning"), 
        ERROR("error"), 
        CRITICAL("critical");
        
        private final String value;
        
        private Level(final String value) {
            this.value = value;
        }
        
        public String getValue() {
            return this.value;
        }
    }
    
    public enum Type
    {
        DEFAULT("default"), 
        HTTP("http"), 
        NAVIGATION("navigation"), 
        USER("user");
        
        private final String value;
        
        private Type(final String value) {
            this.value = value;
        }
        
        public String getValue() {
            return this.value;
        }
    }
}
