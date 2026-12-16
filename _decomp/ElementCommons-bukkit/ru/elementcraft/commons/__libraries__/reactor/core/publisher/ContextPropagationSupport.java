// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;

final class ContextPropagationSupport
{
    static final Logger LOGGER;
    static final boolean isContextPropagationOnClasspath;
    static final boolean isContextPropagation103OnClasspath;
    static final boolean isContextPropagation101OnClasspath;
    static boolean propagateContextToThreadLocals;
    
    static boolean isContextPropagationAvailable() {
        return ContextPropagationSupport.isContextPropagationOnClasspath;
    }
    
    static boolean isContextPropagation101Available() {
        return ContextPropagationSupport.isContextPropagation101OnClasspath;
    }
    
    static boolean isContextPropagation103Available() {
        return ContextPropagationSupport.isContextPropagation103OnClasspath;
    }
    
    static boolean shouldPropagateContextToThreadLocals() {
        return ContextPropagationSupport.isContextPropagationOnClasspath && ContextPropagationSupport.propagateContextToThreadLocals;
    }
    
    static boolean shouldWrapPublisher(final Publisher<?> publisher) {
        return shouldPropagateContextToThreadLocals() && !Scannable.from(publisher).scanOrDefault(InternalProducerAttr.INSTANCE, false);
    }
    
    static boolean shouldRestoreThreadLocalsInSomeOperators() {
        return ContextPropagationSupport.isContextPropagationOnClasspath && !ContextPropagationSupport.propagateContextToThreadLocals;
    }
    
    static {
        LOGGER = Loggers.getLogger(ContextPropagationSupport.class);
        ContextPropagationSupport.propagateContextToThreadLocals = false;
        boolean contextPropagation = false;
        boolean contextPropagation2 = false;
        boolean contextPropagation3 = false;
        try {
            Class.forName("io.micrometer.context.ContextRegistry");
            contextPropagation = true;
            Class.forName("io.micrometer.context.ThreadLocalAccessor").getDeclaredMethod("restore", Object.class);
            contextPropagation3 = true;
            Class.forName("io.micrometer.context.ContextSnapshotFactory");
            contextPropagation2 = true;
        }
        catch (final ClassNotFoundException ex) {}
        catch (final NoSuchMethodException ex2) {}
        catch (final LinkageError linkageError) {}
        catch (final Throwable err) {
            ContextPropagationSupport.LOGGER.error("Unexpected exception while detecting ContextPropagation feature. The feature is considered disabled due to this:", err);
        }
        isContextPropagationOnClasspath = contextPropagation;
        isContextPropagation101OnClasspath = contextPropagation3;
        isContextPropagation103OnClasspath = contextPropagation2;
        if (ContextPropagationSupport.isContextPropagationOnClasspath && !ContextPropagationSupport.isContextPropagation103OnClasspath) {
            ContextPropagationSupport.LOGGER.warn("context-propagation version below 1.0.3 can cause memory leaks when working with scope-based ThreadLocalAccessors, please upgrade!");
        }
    }
}
