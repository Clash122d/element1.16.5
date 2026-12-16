// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.bind", description = "Logging of JDBC parameter value binding")
public interface JdbcBindingLogging
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.bind";
    public static final Logger LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.bind");
    
    default void logBinding(final int jdbcPosition, final int typeCode, final Object value) {
        if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
            JdbcBindingLogging.LOGGER.tracef("binding parameter (%s:%s) <- [%s]", jdbcPosition, JdbcTypeNameMapper.getTypeName(typeCode), value);
        }
    }
    
    default void logNullBinding(final int jdbcPosition, final int typeCode) {
        if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
            JdbcBindingLogging.LOGGER.tracef("binding parameter (%s:%s) <- [null]", jdbcPosition, JdbcTypeNameMapper.getTypeName(typeCode));
        }
    }
    
    default void logBinding(final String callableParameterName, final int typeCode, final Object value) {
        if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
            JdbcBindingLogging.LOGGER.tracef("binding parameter (%s:%s) <- [%s]", callableParameterName, JdbcTypeNameMapper.getTypeName(typeCode), value);
        }
    }
    
    default void logNullBinding(final String callableParameterName, final int typeCode) {
        if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
            JdbcBindingLogging.LOGGER.tracef("binding parameter (%s:%s) <- [null]", callableParameterName, JdbcTypeNameMapper.getTypeName(typeCode));
        }
    }
}
