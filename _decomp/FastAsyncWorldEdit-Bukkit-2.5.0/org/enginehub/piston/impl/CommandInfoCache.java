// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import org.enginehub.piston.Command;
import com.google.common.cache.LoadingCache;

class CommandInfoCache
{
    private final LoadingCache<Command, CommandInfo> commandCache;
    
    CommandInfoCache() {
        this.commandCache = (LoadingCache<Command, CommandInfo>)CacheBuilder.newBuilder().softValues().build(CacheLoader.from(CommandInfo::from));
    }
    
    public CommandInfo getInfo(final Command command) {
        return (CommandInfo)this.commandCache.getUnchecked((Object)command);
    }
}
