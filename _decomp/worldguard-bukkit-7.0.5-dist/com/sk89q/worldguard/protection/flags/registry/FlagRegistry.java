// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags.registry;

import java.util.Map;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Collection;
import com.sk89q.worldguard.protection.flags.Flag;

public interface FlagRegistry extends Iterable<Flag<?>>
{
    void register(final Flag<?> p0) throws FlagConflictException;
    
    void registerAll(final Collection<Flag<?>> p0);
    
    @Nullable
    Flag<?> get(final String p0);
    
    List<Flag<?>> getAll();
    
    Map<Flag<?>, Object> unmarshal(final Map<String, Object> p0, final boolean p1);
    
    int size();
}
