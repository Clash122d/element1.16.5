// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;

@Internal
public class SessionFactoryBasedWrapperOptions implements WrapperOptions
{
    private final SessionFactoryImplementor factory;
    
    public SessionFactoryBasedWrapperOptions(final SessionFactoryImplementor factory) {
        this.factory = factory;
    }
    
    @Override
    public SharedSessionContractImplementor getSession() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.factory;
    }
    
    @Override
    public boolean useStreamForLobBinding() {
        return this.factory.getFastSessionServices().useStreamForLobBinding();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.factory.getFastSessionServices().getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public LobCreator getLobCreator() {
        return this.factory.getJdbcServices().getLobCreator(this.getSession());
    }
    
    @Override
    public TimeZone getJdbcTimeZone() {
        return this.factory.getSessionFactoryOptions().getJdbcTimeZone();
    }
}
