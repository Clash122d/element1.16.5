// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptionsAdapter;

public class SimpleQueryOptions extends QueryOptionsAdapter
{
    private final LockOptions lockOptions;
    private final Boolean readOnlyEnabled;
    
    public SimpleQueryOptions(final LockOptions lockOptions, final Boolean readOnlyEnabled) {
        this.lockOptions = lockOptions;
        this.readOnlyEnabled = readOnlyEnabled;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    @Override
    public Boolean isReadOnly() {
        return this.readOnlyEnabled;
    }
}
