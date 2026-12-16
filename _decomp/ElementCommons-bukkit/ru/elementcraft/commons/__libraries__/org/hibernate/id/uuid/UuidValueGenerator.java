// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid;

import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface UuidValueGenerator
{
    UUID generateUuid(final SharedSessionContractImplementor p0);
}
