// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.parser;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigValue;

public interface ConfigDocument
{
    ConfigDocument withValueText(final String p0, final String p1);
    
    ConfigDocument withValue(final String p0, final ConfigValue p1);
    
    ConfigDocument withoutPath(final String p0);
    
    boolean hasPath(final String p0);
    
    String render();
}
