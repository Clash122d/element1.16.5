// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.message;

import java.util.Map;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicIntegerArray;

public abstract class TraceObject
{
    protected static final int CALLABLE_STATEMENT = 0;
    protected static final int CONNECTION = 1;
    protected static final int DATABASE_META_DATA = 2;
    protected static final int PREPARED_STATEMENT = 3;
    protected static final int RESULT_SET = 4;
    protected static final int RESULT_SET_META_DATA = 5;
    protected static final int SAVEPOINT = 6;
    protected static final int STATEMENT = 8;
    protected static final int BLOB = 9;
    protected static final int CLOB = 10;
    protected static final int PARAMETER_META_DATA = 11;
    protected static final int DATA_SOURCE = 12;
    protected static final int XA_DATA_SOURCE = 13;
    protected static final int XID = 15;
    protected static final int ARRAY = 16;
    protected static final int SQLXML = 17;
    private static final int LAST = 18;
    private static final AtomicIntegerArray ID;
    private static final String[] PREFIX;
    private static final SQLException SQL_OOME;
    protected Trace trace;
    private int traceType;
    private int id;
    
    protected void setTrace(final Trace trace, final int traceType, final int id) {
        this.trace = trace;
        this.traceType = traceType;
        this.id = id;
    }
    
    public int getTraceId() {
        return this.id;
    }
    
    public String getTraceObjectName() {
        return TraceObject.PREFIX[this.traceType] + this.id;
    }
    
    protected static int getNextId(final int i) {
        return TraceObject.ID.getAndIncrement(i);
    }
    
    protected final boolean isDebugEnabled() {
        return this.trace.isDebugEnabled();
    }
    
    protected final boolean isInfoEnabled() {
        return this.trace.isInfoEnabled();
    }
    
    protected final void debugCodeAssign(final String str, final int n, final int i, final String str2) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debugCode(str + ' ' + TraceObject.PREFIX[n] + i + " = " + this.getTraceObjectName() + '.' + str2 + ';');
        }
    }
    
    protected final void debugCodeCall(final String str) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debugCode(this.getTraceObjectName() + '.' + str + "();");
        }
    }
    
    protected final void debugCodeCall(final String str, final long lng) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debugCode(this.getTraceObjectName() + '.' + str + '(' + lng + ");");
        }
    }
    
    protected final void debugCodeCall(final String str, final String s) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debugCode(this.getTraceObjectName() + '.' + str + '(' + quote(s) + ");");
        }
    }
    
    protected final void debugCode(final String str) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debugCode(this.getTraceObjectName() + '.' + str + ';');
        }
    }
    
    protected static String quote(final String s) {
        return StringUtils.quoteJavaString(s);
    }
    
    protected static String quoteTime(final Time time) {
        if (time == null) {
            return "null";
        }
        return "Time.valueOf(\"" + time.toString() + "\")";
    }
    
    protected static String quoteTimestamp(final Timestamp timestamp) {
        if (timestamp == null) {
            return "null";
        }
        return "Timestamp.valueOf(\"" + timestamp.toString() + "\")";
    }
    
    protected static String quoteDate(final Date date) {
        if (date == null) {
            return "null";
        }
        return "Date.valueOf(\"" + date.toString() + "\")";
    }
    
    protected static String quoteBigDecimal(final BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return "null";
        }
        return "new BigDecimal(\"" + bigDecimal.toString() + "\")";
    }
    
    protected static String quoteBytes(final byte[] array) {
        if (array == null) {
            return "null";
        }
        return StringUtils.convertBytesToHex(new StringBuilder(array.length * 2 + 45).append("ru.elementcraft.commons.__libraries__.h2.util.StringUtils.convertHexToBytes(\""), array).append("\")").toString();
    }
    
    protected static String quoteArray(final String[] array) {
        return StringUtils.quoteJavaStringArray(array);
    }
    
    protected static String quoteIntArray(final int[] array) {
        return StringUtils.quoteJavaIntArray(array);
    }
    
    protected static String quoteMap(final Map<String, Class<?>> map) {
        if (map == null) {
            return "null";
        }
        if (map.size() == 0) {
            return "new Map()";
        }
        return "new Map() /* " + map.toString() + " */";
    }
    
    protected SQLException logAndConvert(final Throwable cause) {
        SQLException sqlException = null;
        try {
            sqlException = DbException.toSQLException(cause);
            if (this.trace == null) {
                DbException.traceThrowable(sqlException);
            }
            else {
                final int errorCode = sqlException.getErrorCode();
                if (errorCode >= 23000 && errorCode < 24000) {
                    this.trace.info(sqlException, "exception");
                }
                else {
                    this.trace.error(sqlException, "exception");
                }
            }
        }
        catch (final Throwable exception) {
            if (sqlException == null) {
                try {
                    sqlException = new SQLException("GeneralError", "HY000", 50000, cause);
                }
                catch (final OutOfMemoryError | NoClassDefFoundError outOfMemoryError | NoClassDefFoundError) {
                    return TraceObject.SQL_OOME;
                }
            }
            sqlException.addSuppressed(exception);
        }
        return sqlException;
    }
    
    protected SQLException unsupported(final String s) {
        try {
            throw DbException.getUnsupportedException(s);
        }
        catch (final Exception ex) {
            return this.logAndConvert(ex);
        }
    }
    
    static {
        ID = new AtomicIntegerArray(18);
        PREFIX = new String[] { "call", "conn", "dbMeta", "prep", "rs", "rsMeta", "sp", "ex", "stat", "blob", "clob", "pMeta", "ds", "xads", "xares", "xid", "ar", "sqlxml" };
        SQL_OOME = DbException.SQL_OOME;
    }
}
