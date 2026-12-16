// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import net.citizensnpcs.api.util.DataKey;

public interface Persister<T>
{
    T create(final DataKey p0);
    
    void save(final T p0, final DataKey p1);
}
