// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BatchKeyAccess;

public class NoBatchKeyAccess implements BatchKeyAccess
{
    public static final NoBatchKeyAccess INSTANCE;
    
    @Override
    public BatchKey getBatchKey() {
        return null;
    }
    
    static {
        INSTANCE = new NoBatchKeyAccess();
    }
}
