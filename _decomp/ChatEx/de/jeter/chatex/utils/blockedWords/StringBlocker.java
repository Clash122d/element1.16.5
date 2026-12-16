// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils.blockedWords;

public class StringBlocker implements Blocker
{
    private final String blocking;
    
    public StringBlocker(final String blocking) {
        this.blocking = blocking.toLowerCase();
    }
    
    @Override
    public boolean test(final String s) {
        return s.toLowerCase().contains(this.blocking);
    }
}
