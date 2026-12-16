// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import ru.elementcraft.commons.__libraries__.jodd.exception.UncheckedException;
import java.util.concurrent.Callable;

@FunctionalInterface
public interface Task
{
    default Task of(final Runnable runnable) {
        return runnable::run;
    }
    
    default Task of(final Callable callable) {
        return callable::call;
    }
    
    default Runnable toRunnable() {
        return () -> {
            try {
                this.run();
            }
            catch (final Exception e) {
                throw new UncheckedException(e);
            }
        };
    }
    
    default Callable toCallable() {
        return () -> {
            this.run();
            return null;
        };
    }
    
    void run() throws Exception;
}
