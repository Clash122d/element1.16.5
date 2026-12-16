// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.common;

import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import java.util.List;

public interface ConfigInterface
{
    Object get(final String p0);
    
    Integer getInt(final String p0);
    
    String getString(final String p0);
    
    List<String> getStringList(final String p0);
    
    boolean getBoolean(final String p0);
    
    double getDouble(final String p0);
    
    void reload() throws ConfigurateException;
}
