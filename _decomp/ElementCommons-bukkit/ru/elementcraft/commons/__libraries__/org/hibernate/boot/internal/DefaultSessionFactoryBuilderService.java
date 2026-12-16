// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryBuilderService;

public final class DefaultSessionFactoryBuilderService implements SessionFactoryBuilderService
{
    protected static final DefaultSessionFactoryBuilderService INSTANCE;
    
    private DefaultSessionFactoryBuilderService() {
    }
    
    @Override
    public SessionFactoryBuilderImplementor createSessionFactoryBuilder(final MetadataImpl metadata, final BootstrapContext bootstrapContext) {
        return new SessionFactoryBuilderImpl(metadata, bootstrapContext);
    }
    
    static {
        INSTANCE = new DefaultSessionFactoryBuilderService();
    }
}
