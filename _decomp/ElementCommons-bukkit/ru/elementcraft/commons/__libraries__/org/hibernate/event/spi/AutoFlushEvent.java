// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import java.util.Set;

public class AutoFlushEvent extends FlushEvent
{
    private Set<String> querySpaces;
    private boolean flushRequired;
    private boolean skipPreFlush;
    
    public AutoFlushEvent(final Set<String> querySpaces, final EventSource source) {
        this(querySpaces, false, source);
    }
    
    public AutoFlushEvent(final Set<String> querySpaces, final boolean skipPreFlush, final EventSource source) {
        super(source);
        this.querySpaces = querySpaces;
        this.skipPreFlush = skipPreFlush;
    }
    
    public Set<String> getQuerySpaces() {
        return this.querySpaces;
    }
    
    public void setQuerySpaces(final Set querySpaces) {
        this.querySpaces = querySpaces;
    }
    
    public boolean isFlushRequired() {
        return this.flushRequired;
    }
    
    public void setFlushRequired(final boolean dirty) {
        this.flushRequired = dirty;
    }
    
    public boolean isSkipPreFlush() {
        return this.skipPreFlush;
    }
}
