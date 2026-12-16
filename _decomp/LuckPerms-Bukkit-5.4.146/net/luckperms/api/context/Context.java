// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

public interface Context
{
    default boolean isValidKey(final String key) {
        if (key == null || key.isEmpty()) {
            return false;
        }
        for (int i = 0, n = key.length(); i < n; ++i) {
            if (key.charAt(i) != ' ') {
                return true;
            }
        }
        return false;
    }
    
    default boolean isValidValue(final String value) {
        return isValidKey(value);
    }
    
    String getKey();
    
    String getValue();
}
