// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config;

import java.util.List;

public interface ConfigList extends List<ConfigValue>, ConfigValue
{
    List<Object> unwrapped();
    
    ConfigList withOrigin(final ConfigOrigin p0);
}
