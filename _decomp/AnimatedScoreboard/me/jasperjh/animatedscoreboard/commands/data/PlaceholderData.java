// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

public class PlaceholderData
{
    private Map<String, Object> placeholders;
    
    public void addData(final String key, final Object data) {
        if (this.placeholders == null) {
            this.placeholders = new HashMap<String, Object>();
        }
        this.placeholders.put(key, data);
    }
    
    public <T> Optional<T> getData(final String key, final Class<T> type) {
        if (this.placeholders == null) {
            return Optional.empty();
        }
        final Object object = this.placeholders.get(key);
        if (object == null) {
            return Optional.empty();
        }
        if (!type.isAssignableFrom(object.getClass())) {
            return Optional.empty();
        }
        return Optional.of(object);
    }
    
    public boolean isSet(final String key) {
        return this.placeholders != null && this.placeholders.containsKey(key);
    }
    
    public Map<String, Object> getPlaceholders() {
        return this.placeholders;
    }
}
