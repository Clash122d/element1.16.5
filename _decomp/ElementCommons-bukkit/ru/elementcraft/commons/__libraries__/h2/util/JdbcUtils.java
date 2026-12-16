// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.nio.charset.StandardCharsets;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.function.Function;
import java.util.Comparator;
import java.lang.reflect.Method;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.h2.tools.SimpleResultSet;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcPreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.value.ValueUuid;
import java.io.IOException;
import java.io.ObjectStreamClass;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.sql.DriverManager;
import javax.sql.DataSource;
import javax.naming.Context;
import java.sql.Driver;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.util.ArrayList;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;

public class JdbcUtils
{
    public static JavaObjectSerializer serializer;
    private static final String[] DRIVERS;
    private static final byte[] UUID_PREFIX;
    private static boolean allowAllClasses;
    private static HashSet<String> allowedClassNames;
    private static final ArrayList<Utils.ClassFactory> userClassFactories;
    private static String[] allowedClassNamePrefixes;
    
    private JdbcUtils() {
    }
    
    public static void addClassFactory(final Utils.ClassFactory e) {
        JdbcUtils.userClassFactories.add(e);
    }
    
    public static void removeClassFactory(final Utils.ClassFactory o) {
        JdbcUtils.userClassFactories.remove(o);
    }
    
    public static <Z> Class<Z> loadUserClass(final String name) {
        if (JdbcUtils.allowedClassNames == null) {
            final String allowed_CLASSES = SysProperties.ALLOWED_CLASSES;
            final ArrayList list = new ArrayList();
            boolean allowAllClasses = false;
            final HashSet allowedClassNames = new HashSet();
            for (final String e : StringUtils.arraySplit(allowed_CLASSES, ',', true)) {
                if (e.equals("*")) {
                    allowAllClasses = true;
                }
                else if (e.endsWith("*")) {
                    list.add(e.substring(0, e.length() - 1));
                }
                else {
                    allowedClassNames.add(e);
                }
            }
            JdbcUtils.allowedClassNamePrefixes = list.toArray(new String[0]);
            JdbcUtils.allowAllClasses = allowAllClasses;
            JdbcUtils.allowedClassNames = allowedClassNames;
        }
        if (!JdbcUtils.allowAllClasses && !JdbcUtils.allowedClassNames.contains(name)) {
            boolean b = false;
            final String[] allowedClassNamePrefixes = JdbcUtils.allowedClassNamePrefixes;
            for (int length2 = allowedClassNamePrefixes.length, j = 0; j < length2; ++j) {
                if (name.startsWith(allowedClassNamePrefixes[j])) {
                    b = true;
                    break;
                }
            }
            if (!b) {
                throw DbException.get(90134, name);
            }
        }
        for (final Utils.ClassFactory classFactory : JdbcUtils.userClassFactories) {
            if (classFactory.match(name)) {
                try {
                    final Class<?> loadClass = classFactory.loadClass(name);
                    if (loadClass != null) {
                        return (Class<Z>)loadClass;
                    }
                    continue;
                }
                catch (final Exception ex) {
                    throw DbException.get(90086, ex, name);
                }
            }
        }
        try {
            return (Class<Z>)Class.forName(name);
        }
        catch (final ClassNotFoundException ex2) {
            try {
                return (Class<Z>)Class.forName(name, true, Thread.currentThread().getContextClassLoader());
            }
            catch (final Exception ex3) {
                throw DbException.get(90086, ex2, name);
            }
        }
        catch (final NoClassDefFoundError noClassDefFoundError) {
            throw DbException.get(90086, noClassDefFoundError, name);
        }
        catch (final Error error) {
            throw DbException.get(50000, error, name);
        }
    }
    
    public static void closeSilently(final Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            }
            catch (final SQLException ex) {}
        }
    }
    
    public static void closeSilently(final Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            }
            catch (final SQLException ex) {}
        }
    }
    
    public static void closeSilently(final ResultSet set) {
        if (set != null) {
            try {
                set.close();
            }
            catch (final SQLException ex) {}
        }
    }
    
    public static Connection getConnection(final String s, final String s2, final String s3, final String s4) throws SQLException {
        return getConnection(s, s2, s3, s4, null, false);
    }
    
    public static Connection getConnection(final String str, final String s, final String s2, final String s3, final NetworkConnectionInfo networkConnectionInfo, final boolean b) throws SQLException {
        if (s.startsWith("jdbc:h2:")) {
            final JdbcConnection jdbcConnection = new JdbcConnection(s, null, s2, s3, b);
            if (networkConnectionInfo != null) {
                jdbcConnection.getSession().setNetworkConnectionInfo(networkConnectionInfo);
            }
            return jdbcConnection;
        }
        if (StringUtils.isNullOrEmpty(str)) {
            load(s);
        }
        else {
            final Class<Object> loadUserClass = loadUserClass(str);
            try {
                if (Driver.class.isAssignableFrom(loadUserClass)) {
                    final Driver driver = loadUserClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    final Properties properties = new Properties();
                    if (s2 != null) {
                        properties.setProperty("user", s2);
                    }
                    if (s3 != null) {
                        properties.setProperty("password", s3);
                    }
                    final Connection connect = driver.connect(s, properties);
                    if (connect != null) {
                        return connect;
                    }
                    throw new SQLException("Driver " + str + " is not suitable for " + s, "08001");
                }
                else if (Context.class.isAssignableFrom(loadUserClass)) {
                    if (!s.startsWith("java:")) {
                        throw new SQLException("Only java scheme is supported for JNDI lookups", "08001");
                    }
                    final DataSource dataSource = (DataSource)((Context)loadUserClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0])).lookup(s);
                    if (StringUtils.isNullOrEmpty(s2) && StringUtils.isNullOrEmpty(s3)) {
                        return dataSource.getConnection();
                    }
                    return dataSource.getConnection(s2, s3);
                }
            }
            catch (final Exception ex) {
                throw DbException.toSQLException(ex);
            }
        }
        return DriverManager.getConnection(s, s2, s3);
    }
    
    public static String getDriver(String substring) {
        if (substring.startsWith("jdbc:")) {
            substring = substring.substring("jdbc:".length());
            for (int i = 0; i < JdbcUtils.DRIVERS.length; i += 2) {
                if (substring.startsWith(JdbcUtils.DRIVERS[i])) {
                    return JdbcUtils.DRIVERS[i + 1];
                }
            }
        }
        return null;
    }
    
    public static void load(final String s) {
        final String driver = getDriver(s);
        if (driver != null) {
            loadUserClass(driver);
        }
    }
    
    public static byte[] serialize(final Object obj, final JavaObjectSerializer javaObjectSerializer) {
        try {
            if (javaObjectSerializer != null) {
                return javaObjectSerializer.serialize(obj);
            }
            if (JdbcUtils.serializer != null) {
                return JdbcUtils.serializer.serialize(obj);
            }
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            new ObjectOutputStream(out).writeObject(obj);
            return out.toByteArray();
        }
        catch (final Throwable t) {
            throw DbException.get(90026, t, t.toString());
        }
    }
    
    public static Object deserialize(final byte[] buf, final JavaObjectSerializer javaObjectSerializer) {
        try {
            if (javaObjectSerializer != null) {
                return javaObjectSerializer.deserialize(buf);
            }
            if (JdbcUtils.serializer != null) {
                return JdbcUtils.serializer.deserialize(buf);
            }
            final ByteArrayInputStream in = new ByteArrayInputStream(buf);
            ObjectInputStream objectInputStream;
            if (SysProperties.USE_THREAD_CONTEXT_CLASS_LOADER) {
                objectInputStream = new ObjectInputStream(in) {
                    final /* synthetic */ ClassLoader val$loader = Thread.currentThread().getContextClassLoader();
                    
                    @Override
                    protected Class<?> resolveClass(final ObjectStreamClass desc) throws IOException, ClassNotFoundException {
                        try {
                            return Class.forName(desc.getName(), true, this.val$loader);
                        }
                        catch (final ClassNotFoundException ex) {
                            return super.resolveClass(desc);
                        }
                    }
                };
            }
            else {
                objectInputStream = new ObjectInputStream(in);
            }
            return objectInputStream.readObject();
        }
        catch (final Throwable t) {
            throw DbException.get(90027, t, t.toString());
        }
    }
    
    public static ValueUuid deserializeUuid(final byte[] array) {
        if (array.length == 80) {
            for (int i = 0; i < 64; ++i) {
                if (array[i] != JdbcUtils.UUID_PREFIX[i]) {
                    throw DbException.get(90027, "Is not a UUID");
                }
            }
            return ValueUuid.get(Bits.readLong(array, 72), Bits.readLong(array, 64));
        }
        throw DbException.get(90027, "Is not a UUID");
    }
    
    public static void set(final PreparedStatement preparedStatement, final int n, final Value value, final JdbcConnection jdbcConnection) throws SQLException {
        if (preparedStatement instanceof JdbcPreparedStatement) {
            if (value instanceof ValueLob) {
                setLob(preparedStatement, n, (ValueLob)value);
            }
            else {
                preparedStatement.setObject(n, value);
            }
        }
        else {
            setOther(preparedStatement, n, value, jdbcConnection);
        }
    }
    
    private static void setOther(final PreparedStatement preparedStatement, final int n, final Value value, final JdbcConnection jdbcConnection) throws SQLException {
        final int valueType = value.getValueType();
        switch (valueType) {
            case 0: {
                preparedStatement.setNull(n, 0);
                return;
            }
            case 8: {
                preparedStatement.setBoolean(n, value.getBoolean());
                return;
            }
            case 9: {
                preparedStatement.setByte(n, value.getByte());
                return;
            }
            case 10: {
                preparedStatement.setShort(n, value.getShort());
                return;
            }
            case 11: {
                preparedStatement.setInt(n, value.getInt());
                return;
            }
            case 12: {
                preparedStatement.setLong(n, value.getLong());
                return;
            }
            case 13:
            case 16: {
                preparedStatement.setBigDecimal(n, value.getBigDecimal());
                return;
            }
            case 15: {
                preparedStatement.setDouble(n, value.getDouble());
                return;
            }
            case 14: {
                preparedStatement.setFloat(n, value.getFloat());
                return;
            }
            case 18: {
                try {
                    preparedStatement.setObject(n, JSR310Utils.valueToLocalTime(value, null), 92);
                }
                catch (final SQLException ex) {
                    preparedStatement.setTime(n, LegacyDateTimeUtils.toTime(null, null, value));
                }
                return;
            }
            case 17: {
                try {
                    preparedStatement.setObject(n, JSR310Utils.valueToLocalDate(value, null), 91);
                }
                catch (final SQLException ex2) {
                    preparedStatement.setDate(n, LegacyDateTimeUtils.toDate(null, null, value));
                }
                return;
            }
            case 20: {
                try {
                    preparedStatement.setObject(n, JSR310Utils.valueToLocalDateTime(value, null), 93);
                }
                catch (final SQLException ex3) {
                    preparedStatement.setTimestamp(n, LegacyDateTimeUtils.toTimestamp(null, null, value));
                }
                return;
            }
            case 5:
            case 6:
            case 37:
            case 38: {
                preparedStatement.setBytes(n, value.getBytesNoCopy());
                return;
            }
            case 2:
            case 4:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36: {
                preparedStatement.setString(n, value.getString());
                return;
            }
            case 3:
            case 7: {
                setLob(preparedStatement, n, (ValueLob)value);
                return;
            }
            case 40: {
                preparedStatement.setArray(n, preparedStatement.getConnection().createArrayOf("NULL", (Object[])ValueToObjectConverter.valueToDefaultObject(value, jdbcConnection, true)));
                return;
            }
            case 35: {
                preparedStatement.setObject(n, deserialize(value.getBytesNoCopy(), jdbcConnection.getJavaObjectSerializer()), 2000);
                return;
            }
            case 39: {
                preparedStatement.setBytes(n, value.getBytes());
                return;
            }
            case 1: {
                try {
                    preparedStatement.setObject(n, value.getString(), 1);
                }
                catch (final SQLException ex4) {
                    preparedStatement.setString(n, value.getString());
                }
                return;
            }
            case 21: {
                try {
                    preparedStatement.setObject(n, JSR310Utils.valueToOffsetDateTime(value, null), 2014);
                    return;
                }
                catch (final SQLException ex5) {
                    preparedStatement.setString(n, value.getString());
                    return;
                }
            }
            case 19: {
                try {
                    preparedStatement.setObject(n, JSR310Utils.valueToOffsetTime(value, null), 2013);
                    return;
                }
                catch (final SQLException ex6) {
                    preparedStatement.setString(n, value.getString());
                    return;
                }
                break;
            }
        }
        throw DbException.getUnsupportedException(Value.getTypeName(valueType));
    }
    
    private static void setLob(final PreparedStatement preparedStatement, final int n, final ValueLob valueLob) throws SQLException {
        if (valueLob.getValueType() == 7) {
            final long octetLength = valueLob.octetLength();
            preparedStatement.setBinaryStream(n, valueLob.getInputStream(), (octetLength > 2147483647L) ? -1 : ((int)octetLength));
        }
        else {
            final long charLength = valueLob.charLength();
            preparedStatement.setCharacterStream(n, valueLob.getReader(), (charLength > 2147483647L) ? -1 : ((int)charLength));
        }
    }
    
    public static ResultSet getMetaResultSet(final Connection connection, final String s) throws SQLException {
        final DatabaseMetaData metaData = connection.getMetaData();
        if (isBuiltIn(s, "@best_row_identifier")) {
            final String[] split = split(s);
            return metaData.getBestRowIdentifier(split[1], split[2], split[3], (split[4] == null) ? 0 : Integer.parseInt(split[4]), Boolean.parseBoolean(split[5]));
        }
        if (isBuiltIn(s, "@catalogs")) {
            return metaData.getCatalogs();
        }
        if (isBuiltIn(s, "@columns")) {
            final String[] split2 = split(s);
            return metaData.getColumns(split2[1], split2[2], split2[3], split2[4]);
        }
        if (isBuiltIn(s, "@column_privileges")) {
            final String[] split3 = split(s);
            return metaData.getColumnPrivileges(split3[1], split3[2], split3[3], split3[4]);
        }
        if (isBuiltIn(s, "@cross_references")) {
            final String[] split4 = split(s);
            return metaData.getCrossReference(split4[1], split4[2], split4[3], split4[4], split4[5], split4[6]);
        }
        if (isBuiltIn(s, "@exported_keys")) {
            final String[] split5 = split(s);
            return metaData.getExportedKeys(split5[1], split5[2], split5[3]);
        }
        if (isBuiltIn(s, "@imported_keys")) {
            final String[] split6 = split(s);
            return metaData.getImportedKeys(split6[1], split6[2], split6[3]);
        }
        if (isBuiltIn(s, "@index_info")) {
            final String[] split7 = split(s);
            return metaData.getIndexInfo(split7[1], split7[2], split7[3], Boolean.parseBoolean(split7[4]), Boolean.parseBoolean(split7[5]));
        }
        if (isBuiltIn(s, "@primary_keys")) {
            final String[] split8 = split(s);
            return metaData.getPrimaryKeys(split8[1], split8[2], split8[3]);
        }
        if (isBuiltIn(s, "@procedures")) {
            final String[] split9 = split(s);
            return metaData.getProcedures(split9[1], split9[2], split9[3]);
        }
        if (isBuiltIn(s, "@procedure_columns")) {
            final String[] split10 = split(s);
            return metaData.getProcedureColumns(split10[1], split10[2], split10[3], split10[4]);
        }
        if (isBuiltIn(s, "@schemas")) {
            return metaData.getSchemas();
        }
        if (isBuiltIn(s, "@tables")) {
            final String[] split11 = split(s);
            return metaData.getTables(split11[1], split11[2], split11[3], (String[])((split11[4] == null) ? null : StringUtils.arraySplit(split11[4], ',', false)));
        }
        if (isBuiltIn(s, "@table_privileges")) {
            final String[] split12 = split(s);
            return metaData.getTablePrivileges(split12[1], split12[2], split12[3]);
        }
        if (isBuiltIn(s, "@table_types")) {
            return metaData.getTableTypes();
        }
        if (isBuiltIn(s, "@type_info")) {
            return metaData.getTypeInfo();
        }
        if (isBuiltIn(s, "@udts")) {
            final String[] split13 = split(s);
            int[] array;
            if (split13[4] == null) {
                array = null;
            }
            else {
                final String[] arraySplit = StringUtils.arraySplit(split13[4], ',', false);
                array = new int[arraySplit.length];
                for (int i = 0; i < arraySplit.length; ++i) {
                    array[i] = Integer.parseInt(arraySplit[i]);
                }
            }
            return metaData.getUDTs(split13[1], split13[2], split13[3], array);
        }
        if (isBuiltIn(s, "@version_columns")) {
            final String[] split14 = split(s);
            return metaData.getVersionColumns(split14[1], split14[2], split14[3]);
        }
        if (isBuiltIn(s, "@memory")) {
            final SimpleResultSet set = new SimpleResultSet();
            set.addColumn("Type", 12, 0, 0);
            set.addColumn("KB", 12, 0, 0);
            set.addRow("Used Memory", Long.toString(Utils.getMemoryUsed()));
            set.addRow("Free Memory", Long.toString(Utils.getMemoryFree()));
            return set;
        }
        if (isBuiltIn(s, "@info")) {
            final SimpleResultSet set2 = new SimpleResultSet();
            set2.addColumn("KEY", 12, 0, 0);
            set2.addColumn("VALUE", 12, 0, 0);
            set2.addRow("conn.getCatalog", connection.getCatalog());
            set2.addRow("conn.getAutoCommit", Boolean.toString(connection.getAutoCommit()));
            set2.addRow("conn.getTransactionIsolation", Integer.toString(connection.getTransactionIsolation()));
            set2.addRow("conn.getWarnings", String.valueOf(connection.getWarnings()));
            String s2;
            try {
                s2 = String.valueOf(connection.getTypeMap());
            }
            catch (final SQLException ex) {
                s2 = ex.toString();
            }
            set2.addRow("conn.getTypeMap", s2);
            set2.addRow("conn.isReadOnly", Boolean.toString(connection.isReadOnly()));
            set2.addRow("conn.getHoldability", Integer.toString(connection.getHoldability()));
            addDatabaseMetaData(set2, metaData);
            return set2;
        }
        if (isBuiltIn(s, "@attributes")) {
            final String[] split15 = split(s);
            return metaData.getAttributes(split15[1], split15[2], split15[3], split15[4]);
        }
        if (isBuiltIn(s, "@super_tables")) {
            final String[] split16 = split(s);
            return metaData.getSuperTables(split16[1], split16[2], split16[3]);
        }
        if (isBuiltIn(s, "@super_types")) {
            final String[] split17 = split(s);
            return metaData.getSuperTypes(split17[1], split17[2], split17[3]);
        }
        if (isBuiltIn(s, "@pseudo_columns")) {
            final String[] split18 = split(s);
            return metaData.getPseudoColumns(split18[1], split18[2], split18[3], split18[4]);
        }
        return null;
    }
    
    private static void addDatabaseMetaData(final SimpleResultSet set, final DatabaseMetaData obj) {
        final Method[] declaredMethods = DatabaseMetaData.class.getDeclaredMethods();
        Arrays.sort(declaredMethods, Comparator.comparing((Function<? super Method, ? extends Comparable>)Method::toString));
        for (final Method method : declaredMethods) {
            if (method.getParameterTypes().length == 0) {
                try {
                    set.addRow("meta." + method.getName(), String.valueOf(method.invoke(obj, new Object[0])));
                }
                catch (final InvocationTargetException ex) {
                    set.addRow("meta." + method.getName(), ex.getTargetException().toString());
                }
                catch (final Exception ex2) {
                    set.addRow("meta." + method.getName(), ex2.toString());
                }
            }
        }
    }
    
    public static boolean isBuiltIn(final String s, final String other) {
        return s.regionMatches(true, 0, other, 0, other.length());
    }
    
    public static String[] split(final String s) {
        final String[] arraySplit = StringUtils.arraySplit(s, ' ', true);
        final String[] array = new String[Math.max(10, arraySplit.length)];
        System.arraycopy(arraySplit, 0, array, 0, arraySplit.length);
        for (int i = 0; i < array.length; ++i) {
            if ("null".equals(array[i])) {
                array[i] = null;
            }
        }
        return array;
    }
    
    static {
        DRIVERS = new String[] { "h2:", "ru.elementcraft.commons.__libraries__.h2.Driver", "Cache:", "com.intersys.jdbc.CacheDriver", "daffodilDB://", "in.co.daffodil.db.rmi.RmiDaffodilDBDriver", "daffodil", "in.co.daffodil.db.jdbc.DaffodilDBDriver", "db2:", "com.ibm.db2.jcc.DB2Driver", "derby:net:", "org.apache.derby.client.ClientAutoloadedDriver", "derby://", "org.apache.derby.client.ClientAutoloadedDriver", "derby:", "org.apache.derby.iapi.jdbc.AutoloadedDriver", "FrontBase:", "com.frontbase.jdbc.FBJDriver", "firebirdsql:", "org.firebirdsql.jdbc.FBDriver", "hsqldb:", "org.hsqldb.jdbcDriver", "informix-sqli:", "com.informix.jdbc.IfxDriver", "jtds:", "net.sourceforge.jtds.jdbc.Driver", "microsoft:", "com.microsoft.jdbc.sqlserver.SQLServerDriver", "mimer:", "com.mimer.jdbc.Driver", "mysql:", "com.mysql.cj.jdbc.Driver", "mariadb:", "ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver", "odbc:", "sun.jdbc.odbc.JdbcOdbcDriver", "oracle:", "oracle.jdbc.driver.OracleDriver", "pervasive:", "com.pervasive.jdbc.v2.Driver", "pointbase:micro:", "com.pointbase.me.jdbc.jdbcDriver", "pointbase:", "com.pointbase.jdbc.jdbcUniversalDriver", "postgresql:", "org.postgresql.Driver", "sybase:", "com.sybase.jdbc3.jdbc.SybDriver", "sqlserver:", "com.microsoft.sqlserver.jdbc.SQLServerDriver", "teradata:", "com.ncr.teradata.TeraDriver" };
        UUID_PREFIX = "¬\u00ed\u0000\u0005sr\u0000\u000ejava.util.UUID¼\u0099\u0003\u00f7\u0098m\u0085/\u0002\u0000\u0002J\u0000\fleastSigBitsJ\u0000\u000bmostSigBitsxp".getBytes(StandardCharsets.ISO_8859_1);
        userClassFactories = new ArrayList<Utils.ClassFactory>();
        final String java_OBJECT_SERIALIZER = SysProperties.JAVA_OBJECT_SERIALIZER;
        if (java_OBJECT_SERIALIZER != null) {
            try {
                JdbcUtils.serializer = loadUserClass(java_OBJECT_SERIALIZER).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Exception ex) {
                throw DbException.convert(ex);
            }
        }
    }
}
