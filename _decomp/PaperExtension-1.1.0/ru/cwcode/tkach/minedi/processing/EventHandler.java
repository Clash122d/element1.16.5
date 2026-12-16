// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing;

import java.lang.reflect.Method;
import ru.cwcode.tkach.minedi.processing.event.Event;
import ru.cwcode.tkach.minedi.processing.processor.EventProcessor;

public interface EventHandler
{
    void registerProcessor(final EventProcessor<? extends Event> p0);
    
    void registerApplicationEventListener(final Object p0);
    
    void registerApplicationEventListener(final Object p0, final Method p1);
    
     <E extends Event> void handleEvent(final E p0);
}
