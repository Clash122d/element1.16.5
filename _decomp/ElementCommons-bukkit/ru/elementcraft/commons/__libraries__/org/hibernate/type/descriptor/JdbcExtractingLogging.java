// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.extract", description = "Logging of JDBC value extraction")
public interface JdbcExtractingLogging
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.extract";
    public static final Logger LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.extract");
    
    default void logExtracted(final int jdbcPosition, final int typeCode, final Object value) {
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.LOGGER.tracef("extracted value (%s:%s) -> [%s]", jdbcPosition, JdbcTypeNameMapper.getTypeName(typeCode), value);
        }
    }
    
    default void logNullExtracted(final int jdbcPosition, final int typeCode) {
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.LOGGER.tracef("extracted value (%s:%s) -> [null]", jdbcPosition, JdbcTypeNameMapper.getTypeName(typeCode));
        }
    }
    
    default void logExtracted(final String callableParamName, final int typeCode, final Object value) {
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.LOGGER.tracef("extracted value (%s:%s) -> [%s]", callableParamName, JdbcTypeNameMapper.getTypeName(typeCode), value);
        }
    }
    
    default void logNullExtracted(final String callableParamName, final int typeCode) {
        if (JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
            JdbcExtractingLogging.LOGGER.tracef("extracted value (%s:%s) -> [null]", callableParamName, JdbcTypeNameMapper.getTypeName(typeCode));
        }
    }
}
