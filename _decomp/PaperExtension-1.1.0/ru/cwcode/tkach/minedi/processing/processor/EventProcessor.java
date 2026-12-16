// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.processor;

import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.processing.event.Event;

public abstract class EventProcessor<T extends Event>
{
    final Class<T> handledClass;
    
    public EventProcessor(final Class<T> handledClass) {
        this.handledClass = handledClass;
    }
    
    public abstract void process(final T p0, final DiApplication p1);
    
    public void tryProcess(final Object event, final DiApplication application) {
        if (this.handledClass.isInstance(event)) {
            this.process(this.handledClass.cast(event), application);
        }
    }
    
    public Class<T> getHandledClass() {
        return this.handledClass;
    }
}
