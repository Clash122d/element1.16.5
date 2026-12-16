// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.expired;

import java.time.Duration;
import ru.cwcode.cwutils.collections.ExpiredSet;

public abstract class RunnableExpiredSet<Element> extends ExpiredSet<Element>
{
    protected abstract void register(final Element p0, final Runnable p1, final Duration p2);
    
    public void setExpired(final Element element, final Runnable runnable, final Duration duration) {
        this.setExpired(element, duration);
        this.register(element, runnable, duration);
    }
    
    protected Runnable getAction(final Element element, final Runnable runnable) {
        return () -> {
            if (!(!this.remove((Element)element))) {
                runnable.run();
            }
        };
    }
}
