// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.List;
import java.sql.SQLException;
import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcResultSet;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.index.LinkedIndex;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.util.HashMap;

public class TableLink extends Table
{
    private static final int MAX_RETRY = 2;
    private static final long ROW_COUNT_APPROXIMATION = 100000L;
    private final String originalSchema;
    private String driver;
    private String url;
    private String user;
    private String password;
    private String originalTable;
    private String qualifiedTableName;
    private TableLinkConnection conn;
    private HashMap<String, PreparedStatement> preparedMap;
    private final ArrayList<Index> indexes;
    private final boolean emitUpdates;
    private LinkedIndex linkedIndex;
    private DbException connectException;
    private boolean storesLowerCase;
    private boolean storesMixedCase;
    private boolean storesMixedCaseQuoted;
    private boolean supportsMixedCaseIdentifiers;
    private String identifierQuoteString;
    private boolean globalTemporary;
    private boolean readOnly;
    private final boolean targetsMySql;
    private int fetchSize;
    private boolean autocommit;
    
    public TableLink(final Schema schema, final int n, final String s, final String driver, final String url, final String user, final String password, final String originalSchema, final String originalTable, final boolean emitUpdates, final boolean b) {
        super(schema, n, s, false, true);
        this.preparedMap = new HashMap<String, PreparedStatement>();
        this.indexes = Utils.newSmallArrayList();
        this.fetchSize = 0;
        this.autocommit = true;
        this.driver = driver;
        this.url = url;
        this.user = user;
        this.password = password;
        this.originalSchema = originalSchema;
        this.originalTable = originalTable;
        this.emitUpdates = emitUpdates;
        this.targetsMySql = isMySqlUrl(this.url);
        try {
            this.connect();
        }
        catch (final DbException ex) {
            if (!b) {
                throw ex;
            }
            final Column[] columns = new Column[0];
            this.setColumns(columns);
            this.linkedIndex = new LinkedIndex(this, n, IndexColumn.wrap(columns), 0, IndexType.createNonUnique(false));
            this.indexes.add(this.linkedIndex);
        }
    }
    
    private void connect() {
        this.connectException = null;
        int n = 0;
        while (true) {
            try {
                (this.conn = this.database.getLinkConnection(this.driver, this.url, this.user, this.password)).setAutoCommit(this.autocommit);
                synchronized (this.conn) {
                    try {
                        this.readMetaData();
                    }
                    catch (final Exception ex) {
                        this.conn.close(true);
                        this.conn = null;
                        throw DbException.convert(ex);
                    }
                }
            }
            catch (final DbException connectException) {
                if (n >= 2) {
                    throw this.connectException = connectException;
                }
                ++n;
                continue;
            }
            break;
        }
    }
    
    private void readMetaData() throws SQLException {
        final DatabaseMetaData metaData = this.conn.getConnection().getMetaData();
        this.storesLowerCase = metaData.storesLowerCaseIdentifiers();
        this.storesMixedCase = metaData.storesMixedCaseIdentifiers();
        this.storesMixedCaseQuoted = metaData.storesMixedCaseQuotedIdentifiers();
        this.supportsMixedCaseIdentifiers = metaData.supportsMixedCaseIdentifiers();
        this.identifierQuoteString = metaData.getIdentifierQuoteString();
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final HashMap hashMap = new HashMap();
        String s = null;
        final boolean startsWith = this.originalTable.startsWith("(");
        if (!startsWith) {
            try (final ResultSet tables = metaData.getTables(null, this.originalSchema, this.originalTable, null)) {
                if (tables.next() && tables.next()) {
                    throw DbException.get(90080, this.originalTable);
                }
            }
            try (final ResultSet columns = metaData.getColumns(null, this.originalSchema, this.originalTable, null)) {
                int n = 0;
                Object a = null;
                while (columns.next()) {
                    final String string = columns.getString("TABLE_CAT");
                    if (a == null) {
                        a = string;
                    }
                    final String string2 = columns.getString("TABLE_SCHEM");
                    if (s == null) {
                        s = string2;
                    }
                    if (!Objects.equals(a, string) || !Objects.equals(s, string2)) {
                        hashMap.clear();
                        smallArrayList.clear();
                        break;
                    }
                    final String convertColumnName = this.convertColumnName(columns.getString("COLUMN_NAME"));
                    final int int1 = columns.getInt("DATA_TYPE");
                    final Column column = new Column(convertColumnName, TypeInfo.getTypeInfo(DataType.convertSQLTypeToValueType(int1, columns.getString("TYPE_NAME")), convertPrecision(int1, columns.getInt("COLUMN_SIZE")), convertScale(int1, columns.getInt("DECIMAL_DIGITS")), null), this, n++);
                    smallArrayList.add(column);
                    hashMap.put(convertColumnName, column);
                }
            }
        }
        if (this.originalTable.indexOf(46) < 0 && !StringUtils.isNullOrEmpty(s)) {
            this.qualifiedTableName = s + '.' + this.originalTable;
        }
        else {
            this.qualifiedTableName = this.originalTable;
        }
        try (final Statement statement = this.conn.getConnection().createStatement();
             final ResultSet executeQuery = statement.executeQuery("SELECT * FROM " + this.qualifiedTableName + " T WHERE 1=0")) {
            if (executeQuery instanceof JdbcResultSet) {
                final ResultInterface result = ((JdbcResultSet)executeQuery).getResult();
                smallArrayList.clear();
                hashMap.clear();
                int i = 0;
                while (i < result.getVisibleColumnCount()) {
                    final String columnName = result.getColumnName(i);
                    final Column column2 = new Column(columnName, result.getColumnType(i), this, ++i);
                    smallArrayList.add(column2);
                    hashMap.put(columnName, column2);
                }
            }
            else if (smallArrayList.isEmpty()) {
                final ResultSetMetaData metaData2 = executeQuery.getMetaData();
                int j = 0;
                while (j < metaData2.getColumnCount()) {
                    final String convertColumnName2 = this.convertColumnName(metaData2.getColumnName(j + 1));
                    final int columnType = metaData2.getColumnType(j + 1);
                    final Column column3 = new Column(convertColumnName2, TypeInfo.getTypeInfo(DataType.getValueTypeFromResultSet(metaData2, j + 1), convertPrecision(columnType, metaData2.getPrecision(j + 1)), convertScale(columnType, metaData2.getScale(j + 1)), null), this, j++);
                    smallArrayList.add(column3);
                    hashMap.put(convertColumnName2, column3);
                }
            }
        }
        catch (final Exception obj) {
            throw DbException.get(42102, obj, this.originalTable + '(' + obj + ')');
        }
        final Column[] columns2 = smallArrayList.toArray(new Column[0]);
        this.setColumns(columns2);
        this.linkedIndex = new LinkedIndex(this, this.getId(), IndexColumn.wrap(columns2), 0, IndexType.createNonUnique(false));
        this.indexes.add(this.linkedIndex);
        if (!startsWith) {
            this.readIndexes(metaData, hashMap);
        }
    }
    
    private void readIndexes(final DatabaseMetaData databaseMetaData, final HashMap<String, Column> hashMap) {
        String primaryKey = null;
        try (final ResultSet primaryKeys = databaseMetaData.getPrimaryKeys(null, this.originalSchema, this.originalTable)) {
            if (primaryKeys.next()) {
                primaryKey = this.readPrimaryKey(primaryKeys, hashMap);
            }
        }
        catch (final Exception ex) {}
        try (final ResultSet indexInfo = databaseMetaData.getIndexInfo(null, this.originalSchema, this.originalTable, false, true)) {
            this.readIndexes(indexInfo, hashMap, primaryKey);
        }
        catch (final Exception ex2) {}
    }
    
    private String readPrimaryKey(final ResultSet set, final HashMap<String, Column> hashMap) throws SQLException {
        String string = null;
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            final int int1 = set.getInt("KEY_SEQ");
            if (StringUtils.isNullOrEmpty(string)) {
                string = set.getString("PK_NAME");
            }
            while (smallArrayList.size() < int1) {
                smallArrayList.add(null);
            }
            final Column column = hashMap.get(this.convertColumnName(set.getString("COLUMN_NAME")));
            if (int1 == 0) {
                smallArrayList.add(column);
            }
            else {
                smallArrayList.set(int1 - 1, column);
            }
        } while (set.next());
        this.addIndex((List<Column>)smallArrayList, smallArrayList.size(), IndexType.createPrimaryKey(false, false));
        return string;
    }
    
    private void readIndexes(final ResultSet set, final HashMap<String, Column> hashMap, final String s) throws SQLException {
        String s2 = null;
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        int n = 0;
        IndexType indexType = null;
        while (set.next()) {
            if (set.getShort("TYPE") == 0) {
                continue;
            }
            final String string = set.getString("INDEX_NAME");
            if (s != null && s.equals(string)) {
                continue;
            }
            if (s2 != null && !s2.equals(string)) {
                this.addIndex((List<Column>)smallArrayList, n, indexType);
                n = 0;
                s2 = null;
            }
            if (s2 == null) {
                s2 = string;
                smallArrayList.clear();
            }
            if (!set.getBoolean("NON_UNIQUE")) {
                ++n;
            }
            indexType = ((n > 0) ? IndexType.createUnique(false, false) : IndexType.createNonUnique(false));
            smallArrayList.add(hashMap.get(this.convertColumnName(set.getString("COLUMN_NAME"))));
        }
        if (s2 != null) {
            this.addIndex((List<Column>)smallArrayList, n, indexType);
        }
    }
    
    private static long convertPrecision(final int n, long b) {
        switch (n) {
            case 2:
            case 3: {
                if (b == 0L) {
                    b = 65535L;
                    break;
                }
                break;
            }
            case 91: {
                b = Math.max(10L, b);
                break;
            }
            case 93: {
                b = Math.max(29L, b);
                break;
            }
            case 92: {
                b = Math.max(18L, b);
                break;
            }
        }
        return b;
    }
    
    private static int convertScale(final int n, int n2) {
        switch (n) {
            case 2:
            case 3: {
                if (n2 < 0) {
                    n2 = 32767;
                    break;
                }
                break;
            }
        }
        return n2;
    }
    
    private String convertColumnName(String s) {
        if (this.targetsMySql) {
            s = StringUtils.toUpperEnglish(s);
        }
        else if ((this.storesMixedCase || this.storesLowerCase) && s.equals(StringUtils.toLowerEnglish(s))) {
            s = StringUtils.toUpperEnglish(s);
        }
        else if (this.storesMixedCase && !this.supportsMixedCaseIdentifiers) {
            s = StringUtils.toUpperEnglish(s);
        }
        else if (this.storesMixedCase && this.storesMixedCaseQuoted) {
            s = StringUtils.toUpperEnglish(s);
        }
        return s;
    }
    
    private void addIndex(List<Column> subList, final int n, final IndexType indexType) {
        final int index = subList.indexOf(null);
        if (index == 0) {
            this.trace.info("Omitting linked index - no recognized columns.");
            return;
        }
        if (index > 0) {
            this.trace.info("Unrecognized columns in linked index. Registering the index against the leading {0} recognized columns of {1} total columns.", index, subList.size());
            subList = subList.subList(0, index);
        }
        this.indexes.add(new LinkedIndex(this, 0, IndexColumn.wrap(subList.toArray(new Column[0])), n, indexType));
    }
    
    @Override
    public String getDropSQL() {
        return this.getSQL(new StringBuilder("DROP TABLE IF EXISTS "), 0).toString();
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("CREATE FORCE ");
        if (this.isTemporary()) {
            if (this.globalTemporary) {
                sb.append("GLOBAL ");
            }
            else {
                sb.append("LOCAL ");
            }
            sb.append("TEMPORARY ");
        }
        sb.append("LINKED TABLE ");
        this.getSQL(sb, 0);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        sb.append('(');
        StringUtils.quoteStringSQL(sb, this.driver).append(", ");
        StringUtils.quoteStringSQL(sb, this.url).append(", ");
        StringUtils.quoteStringSQL(sb, this.user).append(", ");
        StringUtils.quoteStringSQL(sb, this.password).append(", ");
        StringUtils.quoteStringSQL(sb, this.originalTable).append(')');
        if (this.emitUpdates) {
            sb.append(" EMIT UPDATES");
        }
        if (this.readOnly) {
            sb.append(" READONLY");
        }
        if (this.fetchSize != 0) {
            sb.append(" FETCH_SIZE ").append(this.fetchSize);
        }
        if (!this.autocommit) {
            sb.append(" AUTOCOMMIT OFF");
        }
        sb.append(" /*").append("--hide--").append("*/");
        return sb.toString();
    }
    
    @Override
    public Index addIndex(final SessionLocal sessionLocal, final String s, final int n, final IndexColumn[] array, final int n2, final IndexType indexType, final boolean b, final String s2) {
        throw DbException.getUnsupportedException("LINK");
    }
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal) {
        return this.linkedIndex;
    }
    
    @Override
    public boolean isInsertable() {
        return !this.readOnly;
    }
    
    private void checkReadOnly() {
        if (this.readOnly) {
            throw DbException.get(90097);
        }
    }
    
    @Override
    public void removeRow(final SessionLocal sessionLocal, final Row row) {
        this.checkReadOnly();
        this.getScanIndex(sessionLocal).remove(sessionLocal, row);
    }
    
    @Override
    public void addRow(final SessionLocal sessionLocal, final Row row) {
        this.checkReadOnly();
        this.getScanIndex(sessionLocal).add(sessionLocal, row);
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
        if (this.conn != null) {
            try {
                this.conn.close(false);
            }
            finally {
                this.conn = null;
            }
        }
    }
    
    @Override
    public synchronized long getRowCount(final SessionLocal sessionLocal) {
        final String string = "SELECT COUNT(*) FROM " + this.qualifiedTableName + " as foo";
        try {
            final PreparedStatement execute = this.execute(string, null, false, sessionLocal);
            final ResultSet resultSet = execute.getResultSet();
            resultSet.next();
            final long long1 = resultSet.getLong(1);
            resultSet.close();
            this.reusePreparedStatement(execute, string);
            return long1;
        }
        catch (final Exception ex) {
            throw wrapException(string, ex);
        }
    }
    
    public static DbException wrapException(final String s, final Exception ex) {
        final SQLException sqlException = DbException.toSQLException(ex);
        return DbException.get(90111, sqlException, s, sqlException.toString());
    }
    
    public String getQualifiedTable() {
        return this.qualifiedTableName;
    }
    
    public PreparedStatement execute(final String s, final ArrayList<Value> list, final boolean b, final SessionLocal sessionLocal) {
        if (this.conn == null) {
            throw this.connectException;
        }
        int n = 0;
        while (true) {
            try {
                synchronized (this.conn) {
                    PreparedStatement prepareStatement = this.preparedMap.remove(s);
                    if (prepareStatement == null) {
                        prepareStatement = this.conn.getConnection().prepareStatement(s);
                        if (this.fetchSize != 0) {
                            prepareStatement.setFetchSize(this.fetchSize);
                        }
                    }
                    if (this.trace.isDebugEnabled()) {
                        final StringBuilder append = new StringBuilder(this.getName()).append(":\n").append(s);
                        if (list != null && !list.isEmpty()) {
                            append.append(" {");
                            int i = 0;
                            while (i < list.size()) {
                                final Value value = list.get(i);
                                if (i > 0) {
                                    append.append(", ");
                                }
                                append.append(++i).append(": ");
                                value.getSQL(append, 0);
                            }
                            append.append('}');
                        }
                        append.append(';');
                        this.trace.debug(append.toString());
                    }
                    if (list != null) {
                        final JdbcConnection connection = sessionLocal.createConnection(false);
                        for (int j = 0; j < list.size(); ++j) {
                            JdbcUtils.set(prepareStatement, j + 1, (Value)list.get(j), connection);
                        }
                    }
                    prepareStatement.execute();
                    if (b) {
                        this.reusePreparedStatement(prepareStatement, s);
                        return null;
                    }
                    return prepareStatement;
                }
            }
            catch (final SQLException ex) {
                if (n >= 2) {
                    throw DbException.convert(ex);
                }
                this.conn.close(true);
                this.connect();
                ++n;
                continue;
            }
            break;
        }
    }
    
    @Override
    public void checkSupportAlter() {
        throw DbException.getUnsupportedException("LINK");
    }
    
    @Override
    public long truncate(final SessionLocal sessionLocal) {
        throw DbException.getUnsupportedException("LINK");
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return true;
    }
    
    @Override
    public boolean canDrop() {
        return true;
    }
    
    @Override
    public TableType getTableType() {
        return TableType.TABLE_LINK;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        super.removeChildrenAndResources(sessionLocal);
        this.close(sessionLocal);
        this.database.removeMeta(sessionLocal, this.getId());
        this.driver = null;
        final String s = null;
        this.originalTable = s;
        this.password = s;
        this.user = s;
        this.url = s;
        this.preparedMap = null;
        this.invalidate();
    }
    
    public boolean isOracle() {
        return this.url.startsWith("jdbc:oracle:");
    }
    
    private static boolean isMySqlUrl(final String s) {
        return s.startsWith("jdbc:mysql:") || s.startsWith("jdbc:mariadb:");
    }
    
    @Override
    public ArrayList<Index> getIndexes() {
        return this.indexes;
    }
    
    @Override
    public long getMaxDataModificationId() {
        return Long.MAX_VALUE;
    }
    
    @Override
    public void updateRows(final Prepared prepared, final SessionLocal sessionLocal, final LocalResult localResult) {
        this.checkReadOnly();
        if (this.emitUpdates) {
            while (localResult.next()) {
                prepared.checkCanceled();
                final Row currentRowForTable = localResult.currentRowForTable();
                localResult.next();
                this.linkedIndex.update(currentRowForTable, localResult.currentRowForTable(), sessionLocal);
            }
        }
        else {
            super.updateRows(prepared, sessionLocal, localResult);
        }
    }
    
    public void setGlobalTemporary(final boolean globalTemporary) {
        this.globalTemporary = globalTemporary;
    }
    
    public void setReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return 100000L;
    }
    
    public void reusePreparedStatement(final PreparedStatement value, final String key) {
        synchronized (this.conn) {
            this.preparedMap.put(key, value);
        }
    }
    
    @Override
    public boolean isDeterministic() {
        return false;
    }
    
    @Override
    public void checkWritingAllowed() {
    }
    
    @Override
    public void convertInsertRow(final SessionLocal sessionLocal, final Row row, final Boolean b) {
        this.convertRow(sessionLocal, row);
    }
    
    @Override
    public void convertUpdateRow(final SessionLocal sessionLocal, final Row row, final boolean b) {
        this.convertRow(sessionLocal, row);
    }
    
    private void convertRow(final SessionLocal sessionLocal, final Row row) {
        for (int i = 0; i < this.columns.length; ++i) {
            final Value value = row.getValue(i);
            if (value != null) {
                final Value validateConvertUpdateSequence = this.columns[i].validateConvertUpdateSequence(sessionLocal, value, row);
                if (validateConvertUpdateSequence != value) {
                    row.setValue(i, validateConvertUpdateSequence);
                }
            }
        }
    }
    
    public void setFetchSize(final int fetchSize) {
        this.fetchSize = fetchSize;
    }
    
    public void setAutoCommit(final boolean autocommit) {
        this.autocommit = autocommit;
    }
    
    public boolean getAutocommit() {
        return this.autocommit;
    }
    
    public int getFetchSize() {
        return this.fetchSize;
    }
    
    public String getIdentifierQuoteString() {
        return this.identifierQuoteString;
    }
}
