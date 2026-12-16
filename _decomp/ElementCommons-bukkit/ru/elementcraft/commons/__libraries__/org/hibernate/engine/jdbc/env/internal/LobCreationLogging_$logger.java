// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class LobCreationLogging_$logger extends DelegatingBasicLogger implements LobCreationLogging, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public LobCreationLogging_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return LobCreationLogging_$logger.LOCALE;
    }
    
    @Override
    public final void disablingContextualLOBCreation(final String settingName) {
        super.log.logf(LobCreationLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.disablingContextualLOBCreation$str(), settingName);
    }
    
    protected String disablingContextualLOBCreation$str() {
        return "HHH10010001: Disabling contextual LOB creation as %s is true";
    }
    
    @Override
    public final void disablingContextualLOBCreationSinceConnectionNull() {
        super.log.logf(LobCreationLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.disablingContextualLOBCreationSinceConnectionNull$str(), new Object[0]);
    }
    
    protected String disablingContextualLOBCreationSinceConnectionNull$str() {
        return "HHH10010002: Disabling contextual LOB creation as connection was null";
    }
    
    @Override
    public final void nonContextualLobCreationJdbcVersion(final int jdbcMajorVersion) {
        super.log.logf(LobCreationLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.nonContextualLobCreationJdbcVersion$str(), (Object)jdbcMajorVersion);
    }
    
    protected String nonContextualLobCreationJdbcVersion$str() {
        return "HHH10010003: Disabling contextual LOB creation as JDBC driver reported JDBC version [%s] less than 4";
    }
    
    @Override
    public final void nonContextualLobCreationDialect() {
        super.log.logf(LobCreationLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.nonContextualLobCreationDialect$str(), new Object[0]);
    }
    
    protected String nonContextualLobCreationDialect$str() {
        return "HHH10010004: Disabling contextual LOB creation as Dialect reported it is not supported";
    }
    
    @Override
    public final void contextualClobCreationFailed(final Throwable t) {
        super.log.logf(LobCreationLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.contextualClobCreationFailed$str(), t);
    }
    
    protected String contextualClobCreationFailed$str() {
        return "HHH10010005: Disabling contextual LOB creation as createClob() method threw error : %s";
    }
    
    @Override
    public final void contextualNClobCreationFailed(final Throwable t) {
        super.log.logf(LobCreationLogging_$logger.FQCN, Logger.Level.DEBUG, null, this.contextualNClobCreationFailed$str(), t);
    }
    
    protected String contextualNClobCreationFailed$str() {
        return "HHH10010006: Disabling contextual NCLOB creation as createNClob() method threw error : %s";
    }
    
    static {
        FQCN = LobCreationLogging_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
