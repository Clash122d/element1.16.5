// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;

@Deprecated(since = "6.0")
public interface UUIDGenerationStrategy extends Serializable
{
    int getGeneratedVersion();
    
    UUID generateUUID(final SharedSessionContractImplementor p0);
}
