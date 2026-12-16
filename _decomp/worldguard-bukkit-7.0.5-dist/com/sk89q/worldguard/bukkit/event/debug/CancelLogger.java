// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.debug;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

public class CancelLogger
{
    private List<CancelAttempt> entries;
    
    public CancelLogger() {
        this.entries = new ArrayList<CancelAttempt>();
    }
    
    public void log(final boolean before, final boolean after, final StackTraceElement[] stackTrace) {
        this.entries.add(new CancelAttempt(before, after, stackTrace));
    }
    
    public List<CancelAttempt> getCancels() {
        return (List<CancelAttempt>)ImmutableList.copyOf((Collection)this.entries);
    }
}
