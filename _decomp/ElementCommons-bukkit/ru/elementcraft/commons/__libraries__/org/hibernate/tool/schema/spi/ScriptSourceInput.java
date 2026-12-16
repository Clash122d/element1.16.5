// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import java.net.URL;
import java.util.List;
import java.io.Reader;
import java.util.function.Function;

public interface ScriptSourceInput
{
    default String getScriptDescription() {
        return this.toString();
    }
    
    List<String> extract(final Function<Reader, List<String>> p0);
    
    default boolean containsScript(final URL url) {
        return false;
    }
    
    default boolean exists() {
        return true;
    }
}
