// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public interface Resolvable
{
    boolean resolve(final MetadataBuildingContext p0);
    
    BasicValue.Resolution<?> resolve();
}
