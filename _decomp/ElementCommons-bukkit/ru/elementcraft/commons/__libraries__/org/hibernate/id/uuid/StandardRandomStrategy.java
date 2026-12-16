// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid;

import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.UUIDGenerationStrategy;

public class StandardRandomStrategy implements UUIDGenerationStrategy, UuidValueGenerator
{
    public static final StandardRandomStrategy INSTANCE;
    
    @Override
    public int getGeneratedVersion() {
        return 4;
    }
    
    @Override
    public UUID generateUUID(final SharedSessionContractImplementor session) {
        return this.generateUuid(session);
    }
    
    @Override
    public UUID generateUuid(final SharedSessionContractImplementor session) {
        return UUID.randomUUID();
    }
    
    static {
        INSTANCE = new StandardRandomStrategy();
    }
}
