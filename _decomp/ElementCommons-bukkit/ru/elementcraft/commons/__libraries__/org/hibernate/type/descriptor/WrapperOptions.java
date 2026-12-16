// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface WrapperOptions
{
    SharedSessionContractImplementor getSession();
    
    SessionFactoryImplementor getSessionFactory();
    
    default Dialect getDialect() {
        return this.getSessionFactory().getJdbcServices().getDialect();
    }
    
    boolean useStreamForLobBinding();
    
    int getPreferredSqlTypeCodeForBoolean();
    
    LobCreator getLobCreator();
    
    TimeZone getJdbcTimeZone();
}
