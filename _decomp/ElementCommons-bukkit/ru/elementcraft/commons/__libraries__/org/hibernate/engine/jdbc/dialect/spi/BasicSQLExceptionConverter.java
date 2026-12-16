// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.StandardSQLExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.SQLStateConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class BasicSQLExceptionConverter
{
    private static final CoreMessageLogger LOG;
    public static final BasicSQLExceptionConverter INSTANCE;
    public static final String MSG;
    private static final SQLExceptionConverter CONVERTER;
    
    public JDBCException convert(final SQLException sqlException) {
        return BasicSQLExceptionConverter.CONVERTER.convert(sqlException, BasicSQLExceptionConverter.MSG, null);
    }
    
    static {
        LOG = CoreLogging.messageLogger(BasicSQLExceptionConverter.class);
        INSTANCE = new BasicSQLExceptionConverter();
        MSG = BasicSQLExceptionConverter.LOG.unableToQueryDatabaseMetadata();
        CONVERTER = new StandardSQLExceptionConverter(new SQLExceptionConversionDelegate[] { new SQLStateConversionDelegate(() -> sqle -> "???") });
    }
}
