// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface ConfigurationService extends Service
{
    Map<String, Object> getSettings();
    
     <T> T getSetting(final String p0, final Converter<T> p1);
    
     <T> T getSetting(final String p0, final Converter<T> p1, final T p2);
    
     <T> T getSetting(final String p0, final Class<T> p1, final T p2);
    
    public interface Converter<T>
    {
        T convert(final Object p0);
    }
}
