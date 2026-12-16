// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.text;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.SystemProperties;
import java.util.Objects;
import java.util.Map;

@Deprecated
public abstract class StrLookup<V>
{
    private static final StrLookup<String> NONE_LOOKUP;
    private static final StrLookup<String> SYSTEM_PROPERTIES_LOOKUP;
    
    public static <V> StrLookup<V> mapLookup(final Map<String, V> map) {
        return new MapStrLookup<V>(map);
    }
    
    public static StrLookup<?> noneLookup() {
        return StrLookup.NONE_LOOKUP;
    }
    
    public static StrLookup<String> systemPropertiesLookup() {
        return StrLookup.SYSTEM_PROPERTIES_LOOKUP;
    }
    
    protected StrLookup() {
    }
    
    public abstract String lookup(final String p0);
    
    static {
        NONE_LOOKUP = new MapStrLookup<String>(null);
        SYSTEM_PROPERTIES_LOOKUP = new SystemPropertiesStrLookup();
    }
    
    static class MapStrLookup<V> extends StrLookup<V>
    {
        private final Map<String, V> map;
        
        MapStrLookup(final Map<String, V> map) {
            this.map = map;
        }
        
        @Override
        public String lookup(final String key) {
            if (this.map == null) {
                return null;
            }
            return Objects.toString(this.map.get(key), null);
        }
    }
    
    private static final class SystemPropertiesStrLookup extends StrLookup<String>
    {
        @Override
        public String lookup(final String key) {
            return SystemProperties.getProperty(key);
        }
    }
}
