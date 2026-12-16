// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon;

import java.util.List;

public interface ConfigList extends List<ConfigValue>, ConfigValue
{
    List<Object> unwrapped();
    
    ConfigList withOrigin(final ConfigOrigin p0);
}
