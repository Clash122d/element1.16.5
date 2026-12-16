// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profiler;

import com.google.common.base.Preconditions;
import java.lang.management.ThreadInfo;
import java.util.function.Predicate;

public class ThreadNameFilter implements Predicate<ThreadInfo>
{
    private final String name;
    
    public ThreadNameFilter(final String name) {
        Preconditions.checkNotNull((Object)name, (Object)"name");
        this.name = name;
    }
    
    @Override
    public boolean test(final ThreadInfo threadInfo) {
        return threadInfo.getThreadName().equalsIgnoreCase(this.name);
    }
}
