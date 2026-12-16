// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.message;

import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.util.SortedProperties;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.DriverManager;
import java.io.PrintStream;
import java.io.PrintWriter;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLTransientException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLTimeoutException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLFeatureNotSupportedException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLTransactionRollbackException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLInvalidAuthorizationSpecException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLIntegrityConstraintViolationException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLDataException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLNonTransientConnectionException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLSyntaxErrorException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLNonTransientException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.h2.api.ErrorCode;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.text.MessageFormat;
import java.sql.SQLException;
import java.util.Properties;

public class DbException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    public static final String HIDE_SQL = "--hide--";
    private static final Properties MESSAGES;
    public static final SQLException SQL_OOME;
    private static final DbException OOME;
    private Object source;
    
    private DbException(final SQLException cause) {
        super(cause.getMessage(), cause);
    }
    
    private static String translate(final String s, final String... array) {
        String pattern = DbException.MESSAGES.getProperty(s);
        if (pattern == null) {
            pattern = "(Message " + s + " not found)";
        }
        if (array != null) {
            for (int i = 0; i < array.length; ++i) {
                final String s2 = array[i];
                if (s2 != null && s2.length() > 0) {
                    array[i] = quote(s2);
                }
            }
            pattern = MessageFormat.format(pattern, (Object[])array);
        }
        return pattern;
    }
    
    private static String quote(final String s) {
        final int length = s.length();
        final StringBuilder append = new StringBuilder(length + 2).append('\"');
        int i = 0;
        while (i < length) {
            final int codePoint = s.codePointAt(i);
            i += Character.charCount(codePoint);
            final int type = Character.getType(codePoint);
            if (type == 0 || (type >= 12 && type <= 19 && codePoint != 32)) {
                if (codePoint <= 65535) {
                    StringUtils.appendHex(append.append('\\'), codePoint, 2);
                }
                else {
                    StringUtils.appendHex(append.append("\\+"), codePoint, 3);
                }
            }
            else {
                if (codePoint == 34 || codePoint == 92) {
                    append.append((char)codePoint);
                }
                append.appendCodePoint(codePoint);
            }
        }
        return append.append('\"').toString();
    }
    
    public SQLException getSQLException() {
        return (SQLException)this.getCause();
    }
    
    public int getErrorCode() {
        return this.getSQLException().getErrorCode();
    }
    
    public DbException addSQL(final String s) {
        final SQLException sqlException = this.getSQLException();
        if (sqlException instanceof JdbcException) {
            final JdbcException ex = (JdbcException)sqlException;
            if (ex.getSQL() == null) {
                ex.setSQL(filterSQL(s));
            }
            return this;
        }
        return new DbException(getJdbcSQLException(sqlException.getMessage(), s, sqlException.getSQLState(), sqlException.getErrorCode(), sqlException, null));
    }
    
    public static DbException get(final int n) {
        return get(n, (String)null);
    }
    
    public static DbException get(final int n, final String s) {
        return get(n, new String[] { s });
    }
    
    public static DbException get(final int n, final Throwable t, final String... array) {
        return new DbException(getJdbcSQLException(n, t, array));
    }
    
    public static DbException get(final int n, final String... array) {
        return new DbException(getJdbcSQLException(n, null, array));
    }
    
    public static DbException fromUser(final String s, final String s2) {
        return new DbException(getJdbcSQLException(s2, null, s, 0, null, null));
    }
    
    public static DbException getSyntaxError(String addAsterisk, final int n) {
        addAsterisk = StringUtils.addAsterisk(addAsterisk, n);
        return get(42000, addAsterisk);
    }
    
    public static DbException getSyntaxError(String addAsterisk, final int n, final String s) {
        addAsterisk = StringUtils.addAsterisk(addAsterisk, n);
        return new DbException(getJdbcSQLException(42001, null, addAsterisk, s));
    }
    
    public static DbException getSyntaxError(final int n, String addAsterisk, final int n2, final String... array) {
        addAsterisk = StringUtils.addAsterisk(addAsterisk, n2);
        final String state = ErrorCode.getState(n);
        return new DbException(getJdbcSQLException(translate(state, array), addAsterisk, state, n, null, null));
    }
    
    public static DbException getUnsupportedException(final String s) {
        return get(50100, s);
    }
    
    public static DbException getInvalidValueException(final String s, final Object o) {
        return get(90008, (o == null) ? "null" : o.toString(), s);
    }
    
    public static DbException getValueTooLongException(final String s, final String s2, final long lng) {
        final int length = s2.length();
        final int n = (lng >= 0L) ? 22 : 0;
        final StringBuilder sb = (length > 80) ? new StringBuilder(83 + n).append(s2, 0, 80).append("...") : new StringBuilder(length + n).append(s2);
        if (lng >= 0L) {
            sb.append(" (").append(lng).append(')');
        }
        return get(22001, s, sb.toString());
    }
    
    public static DbException getFileVersionError(final String str) {
        return get(90048, "Old database: " + str + " - please convert the database to a SQL script and re-create it.");
    }
    
    public static RuntimeException getInternalError(final String message) {
        final RuntimeException ex = new RuntimeException(message);
        traceThrowable(ex);
        return ex;
    }
    
    public static RuntimeException getInternalError() {
        return getInternalError("Unexpected code path");
    }
    
    public static SQLException toSQLException(final Throwable t) {
        if (t instanceof SQLException) {
            return (SQLException)t;
        }
        return convert(t).getSQLException();
    }
    
    public static DbException convert(final Throwable cause) {
        try {
            if (cause instanceof DbException) {
                return (DbException)cause;
            }
            if (cause instanceof SQLException) {
                return new DbException((SQLException)cause);
            }
            if (cause instanceof InvocationTargetException) {
                return convertInvocation((InvocationTargetException)cause, null);
            }
            if (cause instanceof IOException) {
                return get(90028, cause, cause.toString());
            }
            if (cause instanceof OutOfMemoryError) {
                return get(90108, cause, new String[0]);
            }
            if (cause instanceof StackOverflowError || cause instanceof LinkageError) {
                return get(50000, cause, cause.toString());
            }
            if (cause instanceof Error) {
                throw (Error)cause;
            }
            return get(50000, cause, cause.toString());
        }
        catch (final OutOfMemoryError outOfMemoryError) {
            return DbException.OOME;
        }
        catch (final Throwable exception) {
            try {
                final DbException ex = new DbException(new SQLException("GeneralError", "HY000", 50000, cause));
                ex.addSuppressed(exception);
                return ex;
            }
            catch (final OutOfMemoryError outOfMemoryError2) {
                return DbException.OOME;
            }
        }
    }
    
    public static DbException convertInvocation(final InvocationTargetException ex, String str) {
        final Throwable targetException = ex.getTargetException();
        if (targetException instanceof SQLException || targetException instanceof DbException) {
            return convert(targetException);
        }
        str = ((str == null) ? targetException.getMessage() : (str + ": " + targetException.getMessage()));
        return get(90105, targetException, str);
    }
    
    public static DbException convertIOException(final IOException ex, final String s) {
        if (s != null) {
            return get(90031, ex, ex.toString(), s);
        }
        final Throwable cause = ex.getCause();
        if (cause instanceof DbException) {
            return (DbException)cause;
        }
        return get(90028, ex, ex.toString());
    }
    
    public static SQLException getJdbcSQLException(final int n) {
        return getJdbcSQLException(n, null, new String[0]);
    }
    
    public static SQLException getJdbcSQLException(final int n, final String s) {
        return getJdbcSQLException(n, null, s);
    }
    
    public static SQLException getJdbcSQLException(final int n, final Throwable t, final String... array) {
        final String state = ErrorCode.getState(n);
        return getJdbcSQLException(translate(state, array), null, state, n, t, null);
    }
    
    public static SQLException getJdbcSQLException(final String s, String filterSQL, final String s2, final int n, final Throwable t, final String s3) {
        filterSQL = filterSQL(filterSQL);
        switch (n / 1000) {
            case 2: {
                return new JdbcSQLNonTransientException(s, filterSQL, s2, n, t, s3);
            }
            case 7:
            case 21:
            case 42:
            case 54: {
                return new JdbcSQLSyntaxErrorException(s, filterSQL, s2, n, t, s3);
            }
            case 8: {
                return new JdbcSQLNonTransientConnectionException(s, filterSQL, s2, n, t, s3);
            }
            case 22: {
                return new JdbcSQLDataException(s, filterSQL, s2, n, t, s3);
            }
            case 23: {
                return new JdbcSQLIntegrityConstraintViolationException(s, filterSQL, s2, n, t, s3);
            }
            case 28: {
                return new JdbcSQLInvalidAuthorizationSpecException(s, filterSQL, s2, n, t, s3);
            }
            case 40: {
                return new JdbcSQLTransactionRollbackException(s, filterSQL, s2, n, t, s3);
            }
            default: {
                switch (n) {
                    case 50000:
                    case 50004:
                    case 90001:
                    case 90002:
                    case 90006:
                    case 90007:
                    case 90019:
                    case 90021:
                    case 90024:
                    case 90025:
                    case 90028:
                    case 90029:
                    case 90031:
                    case 90034:
                    case 90040:
                    case 90044:
                    case 90058:
                    case 90062:
                    case 90063:
                    case 90064:
                    case 90065:
                    case 90096:
                    case 90097:
                    case 90101:
                    case 90102:
                    case 90103:
                    case 90104:
                    case 90105:
                    case 90111:
                    case 90124:
                    case 90125:
                    case 90126:
                    case 90127:
                    case 90128:
                    case 90130:
                    case 90134:
                    case 90140:
                    case 90148: {
                        return new JdbcSQLNonTransientException(s, filterSQL, s2, n, t, s3);
                    }
                    case 50100: {
                        return new JdbcSQLFeatureNotSupportedException(s, filterSQL, s2, n, t, s3);
                    }
                    case 50200:
                    case 57014:
                    case 90039: {
                        return new JdbcSQLTimeoutException(s, filterSQL, s2, n, t, s3);
                    }
                    case 90000:
                    case 90005:
                    case 90015:
                    case 90016:
                    case 90017:
                    case 90022:
                    case 90023:
                    case 90032:
                    case 90033:
                    case 90035:
                    case 90036:
                    case 90037:
                    case 90038:
                    case 90041:
                    case 90042:
                    case 90043:
                    case 90045:
                    case 90052:
                    case 90054:
                    case 90057:
                    case 90059:
                    case 90068:
                    case 90069:
                    case 90070:
                    case 90071:
                    case 90072:
                    case 90073:
                    case 90074:
                    case 90075:
                    case 90076:
                    case 90077:
                    case 90078:
                    case 90079:
                    case 90080:
                    case 90081:
                    case 90082:
                    case 90083:
                    case 90084:
                    case 90085:
                    case 90086:
                    case 90087:
                    case 90089:
                    case 90090:
                    case 90091:
                    case 90106:
                    case 90107:
                    case 90109:
                    case 90110:
                    case 90114:
                    case 90115:
                    case 90116:
                    case 90118:
                    case 90119:
                    case 90120:
                    case 90122:
                    case 90123:
                    case 90129:
                    case 90132:
                    case 90136:
                    case 90137:
                    case 90139:
                    case 90141:
                    case 90145:
                    case 90150:
                    case 90151:
                    case 90152:
                    case 90153:
                    case 90154:
                    case 90155:
                    case 90156:
                    case 90157: {
                        return new JdbcSQLSyntaxErrorException(s, filterSQL, s2, n, t, s3);
                    }
                    case 90003:
                    case 90004:
                    case 90008:
                    case 90009:
                    case 90010:
                    case 90012:
                    case 90014:
                    case 90026:
                    case 90027:
                    case 90053:
                    case 90056:
                    case 90095:
                    case 90142: {
                        return new JdbcSQLDataException(s, filterSQL, s2, n, t, s3);
                    }
                    case 90011:
                    case 90013:
                    case 90018:
                    case 90020:
                    case 90030:
                    case 90046:
                    case 90047:
                    case 90048:
                    case 90049:
                    case 90050:
                    case 90055:
                    case 90060:
                    case 90061:
                    case 90066:
                    case 90067:
                    case 90088:
                    case 90093:
                    case 90094:
                    case 90098:
                    case 90099:
                    case 90108:
                    case 90113:
                    case 90117:
                    case 90121:
                    case 90133:
                    case 90135:
                    case 90138:
                    case 90144:
                    case 90146:
                    case 90147:
                    case 90149: {
                        return new JdbcSQLNonTransientConnectionException(s, filterSQL, s2, n, t, s3);
                    }
                    case 90112:
                    case 90131:
                    case 90143: {
                        return new JdbcSQLTransientException(s, filterSQL, s2, n, t, s3);
                    }
                    default: {
                        return new JdbcSQLException(s, filterSQL, s2, n, t, s3);
                    }
                }
                break;
            }
        }
    }
    
    private static String filterSQL(final String s) {
        return (s == null || !s.contains("--hide--")) ? s : "-";
    }
    
    public static String buildMessageForException(final JdbcException ex) {
        final String originalMessage = ex.getOriginalMessage();
        final StringBuilder sb = new StringBuilder((originalMessage != null) ? originalMessage : "- ");
        final String sql = ex.getSQL();
        if (sql != null) {
            sb.append("; SQL statement:\n").append(sql);
        }
        sb.append(" [").append(ex.getErrorCode()).append('-').append(214).append(']');
        return sb.toString();
    }
    
    public static void printNextExceptions(SQLException nextException, final PrintWriter printWriter) {
        int n = 0;
        while ((nextException = nextException.getNextException()) != null) {
            if (n++ == 100) {
                printWriter.println("(truncated)");
                return;
            }
            printWriter.println(nextException.toString());
        }
    }
    
    public static void printNextExceptions(SQLException nextException, final PrintStream printStream) {
        int n = 0;
        while ((nextException = nextException.getNextException()) != null) {
            if (n++ == 100) {
                printStream.println("(truncated)");
                return;
            }
            printStream.println(nextException.toString());
        }
    }
    
    public Object getSource() {
        return this.source;
    }
    
    public void setSource(final Object source) {
        this.source = source;
    }
    
    public static void traceThrowable(final Throwable t) {
        final PrintWriter logWriter = DriverManager.getLogWriter();
        if (logWriter != null) {
            t.printStackTrace(logWriter);
        }
    }
    
    static {
        MESSAGES = new Properties();
        SQL_OOME = new SQLException("OutOfMemoryError", "HY000", 90108, new OutOfMemoryError());
        OOME = new DbException(DbException.SQL_OOME);
        try {
            final byte[] resource = Utils.getResource("/ru/elementcraft/commons/__libraries__/h2/res/_messages_en.prop");
            if (resource != null) {
                DbException.MESSAGES.load(new ByteArrayInputStream(resource));
            }
            final String language = Locale.getDefault().getLanguage();
            if (!"en".equals(language)) {
                final byte[] resource2 = Utils.getResource("/ru/elementcraft/commons/__libraries__/h2/res/_messages_" + language + ".prop");
                if (resource2 != null) {
                    for (final Map.Entry entry : SortedProperties.fromLines(new String(resource2, StandardCharsets.UTF_8)).entrySet()) {
                        final String s = (String)entry.getKey();
                        final String str = (String)entry.getValue();
                        if (str != null && !str.startsWith("#")) {
                            DbException.MESSAGES.put(s, str + "\n" + DbException.MESSAGES.getProperty(s));
                        }
                    }
                }
            }
        }
        catch (final OutOfMemoryError | IOException ex) {
            traceThrowable((Throwable)ex);
        }
    }
}
