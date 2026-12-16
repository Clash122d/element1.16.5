// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.State;
import java.util.function.Consumer;

@FunctionalInterface
public interface ConsumerService<Context> extends SideEffectService<Context>, Consumer<Context>
{
    default void interrupt() throws PipeBurst {
        throw new PipeBurst();
    }
    
    default State handle(final Context context) {
        try {
            this.accept(context);
        }
        catch (final PipeBurst burst) {
            return State.ACCEPTED;
        }
        return State.REJECTED;
    }
    
    void accept(final Context context);
    
    public static final class PipeBurst extends RuntimeException
    {
        private PipeBurst() {
        }
        
        @Override
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
        
        @Override
        public synchronized Throwable initCause(final Throwable cause) {
            return this;
        }
    }
}
