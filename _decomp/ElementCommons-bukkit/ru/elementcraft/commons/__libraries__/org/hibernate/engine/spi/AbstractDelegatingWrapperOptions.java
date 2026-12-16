// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;

public abstract class AbstractDelegatingWrapperOptions implements WrapperOptions
{
    protected abstract SessionImplementor delegate();
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.delegate().getSessionFactory();
    }
    
    @Override
    public boolean useStreamForLobBinding() {
        return this.delegate().useStreamForLobBinding();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.delegate().getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public LobCreator getLobCreator() {
        return this.delegate().getLobCreator();
    }
    
    @Override
    public TimeZone getJdbcTimeZone() {
        return this.delegate().getJdbcTimeZone();
    }
}
