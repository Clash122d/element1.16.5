// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import java.util.Iterator;
import java.util.Collections;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableMap;
import com.google.common.base.Preconditions;
import java.util.Map;

public final class PostResult
{
    private static final PostResult SUCCESS;
    private final Map<EventSubscriber<?>, Throwable> exceptions;
    
    public static PostResult success() {
        return PostResult.SUCCESS;
    }
    
    public static PostResult failure(final Map<EventSubscriber<?>, Throwable> exceptions) {
        Preconditions.checkState(!exceptions.isEmpty(), (Object)"no exceptions present");
        return new PostResult((Map<EventSubscriber<?>, Throwable>)ImmutableMap.copyOf((Map)exceptions));
    }
    
    private PostResult(final Map<EventSubscriber<?>, Throwable> exceptions) {
        this.exceptions = exceptions;
    }
    
    public boolean wasSuccessful() {
        return this.exceptions.isEmpty();
    }
    
    public Map<EventSubscriber<?>, Throwable> exceptions() {
        return this.exceptions;
    }
    
    public void raise() throws CompositeException {
        if (!this.wasSuccessful()) {
            throw new CompositeException(this);
        }
    }
    
    @Override
    public String toString() {
        if (this.wasSuccessful()) {
            return MoreObjects.toStringHelper((Object)this).add("type", (Object)"success").toString();
        }
        return MoreObjects.toStringHelper((Object)this).add("type", (Object)"failure").add("exceptions", (Object)this.exceptions().values()).toString();
    }
    
    static {
        SUCCESS = new PostResult(Collections.emptyMap());
    }
    
    public static final class CompositeException extends Exception
    {
        private final PostResult result;
        
        CompositeException(final PostResult result) {
            super("Exceptions occurred whilst posting to subscribers");
            this.result = result;
        }
        
        public PostResult result() {
            return this.result;
        }
        
        public void printAllStackTraces() {
            this.printStackTrace();
            for (final Throwable exception : this.result.exceptions().values()) {
                exception.printStackTrace();
            }
        }
    }
}
