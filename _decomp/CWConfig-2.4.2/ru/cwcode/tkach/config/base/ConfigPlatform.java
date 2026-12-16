// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.base;

import java.nio.file.Path;
import java.time.Duration;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import java.util.List;

public interface ConfigPlatform
{
    List<Module> additionalJacksonModules();
    
    void info(final String p0);
    
    void warning(final String p0);
    
    void runAsync(final Runnable p0);
    
    void schedule(final Runnable p0, final Duration p1, final boolean p2);
    
    Path dataFolder();
    
    void disable();
    
    String name();
}
