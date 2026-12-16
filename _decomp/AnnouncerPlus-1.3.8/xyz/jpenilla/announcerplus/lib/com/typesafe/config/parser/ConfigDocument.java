// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config.parser;

import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigValue;

public interface ConfigDocument
{
    ConfigDocument withValueText(final String p0, final String p1);
    
    ConfigDocument withValue(final String p0, final ConfigValue p1);
    
    ConfigDocument withoutPath(final String p0);
    
    boolean hasPath(final String p0);
    
    String render();
}
