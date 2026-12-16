// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import net.citizensnpcs.api.util.DataKey;

public interface Persistable
{
    void load(final DataKey p0);
    
    void save(final DataKey p0);
}
