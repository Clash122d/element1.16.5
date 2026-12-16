// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc.meta;

import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultRemote;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;

public class DatabaseMetaRemote extends DatabaseMeta
{
    static final int DEFAULT_NULL_ORDERING = 0;
    static final int GET_DATABASE_PRODUCT_VERSION = 1;
    static final int GET_SQL_KEYWORDS = 2;
    static final int GET_NUMERIC_FUNCTIONS = 3;
    static final int GET_STRING_FUNCTIONS = 4;
    static final int GET_SYSTEM_FUNCTIONS = 5;
    static final int GET_TIME_DATE_FUNCTIONS = 6;
    static final int GET_SEARCH_STRING_ESCAPE = 7;
    static final int GET_PROCEDURES_3 = 8;
    static final int GET_PROCEDURE_COLUMNS_4 = 9;
    static final int GET_TABLES_4 = 10;
    static final int GET_SCHEMAS = 11;
    static final int GET_CATALOGS = 12;
    static final int GET_TABLE_TYPES = 13;
    static final int GET_COLUMNS_4 = 14;
    static final int GET_COLUMN_PRIVILEGES_4 = 15;
    static final int GET_TABLE_PRIVILEGES_3 = 16;
    static final int GET_BEST_ROW_IDENTIFIER_5 = 17;
    static final int GET_VERSION_COLUMNS_3 = 18;
    static final int GET_PRIMARY_KEYS_3 = 19;
    static final int GET_IMPORTED_KEYS_3 = 20;
    static final int GET_EXPORTED_KEYS_3 = 21;
    static final int GET_CROSS_REFERENCE_6 = 22;
    static final int GET_TYPE_INFO = 23;
    static final int GET_INDEX_INFO_5 = 24;
    static final int GET_UDTS_4 = 25;
    static final int GET_SUPER_TYPES_3 = 26;
    static final int GET_SUPER_TABLES_3 = 27;
    static final int GET_ATTRIBUTES_4 = 28;
    static final int GET_DATABASE_MAJOR_VERSION = 29;
    static final int GET_DATABASE_MINOR_VERSION = 30;
    static final int GET_SCHEMAS_2 = 31;
    static final int GET_FUNCTIONS_3 = 32;
    static final int GET_FUNCTION_COLUMNS_4 = 33;
    static final int GET_PSEUDO_COLUMNS_4 = 34;
    private final SessionRemote session;
    private final ArrayList<Transfer> transferList;
    
    public DatabaseMetaRemote(final SessionRemote session, final ArrayList<Transfer> transferList) {
        this.session = session;
        this.transferList = transferList;
    }
    
    @Override
    public DefaultNullOrdering defaultNullOrdering() {
        final ResultInterface executeQuery = this.executeQuery(0, new Value[0]);
        executeQuery.next();
        return DefaultNullOrdering.valueOf(executeQuery.currentRow()[0].getInt());
    }
    
    @Override
    public String getDatabaseProductVersion() {
        final ResultInterface executeQuery = this.executeQuery(1, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public String getSQLKeywords() {
        final ResultInterface executeQuery = this.executeQuery(2, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public String getNumericFunctions() {
        final ResultInterface executeQuery = this.executeQuery(3, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public String getStringFunctions() {
        final ResultInterface executeQuery = this.executeQuery(4, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public String getSystemFunctions() {
        final ResultInterface executeQuery = this.executeQuery(5, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public String getTimeDateFunctions() {
        final ResultInterface executeQuery = this.executeQuery(6, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public String getSearchStringEscape() {
        final ResultInterface executeQuery = this.executeQuery(7, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getString();
    }
    
    @Override
    public ResultInterface getProcedures(final String s, final String s2, final String s3) {
        return this.executeQuery(8, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getProcedureColumns(final String s, final String s2, final String s3, final String s4) {
        return this.executeQuery(9, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4));
    }
    
    @Override
    public ResultInterface getTables(final String s, final String s2, final String s3, final String[] array) {
        return this.executeQuery(10, this.getString(s), this.getString(s2), this.getString(s3), this.getStringArray(array));
    }
    
    @Override
    public ResultInterface getSchemas() {
        return this.executeQuery(11, new Value[0]);
    }
    
    @Override
    public ResultInterface getCatalogs() {
        return this.executeQuery(12, new Value[0]);
    }
    
    @Override
    public ResultInterface getTableTypes() {
        return this.executeQuery(13, new Value[0]);
    }
    
    @Override
    public ResultInterface getColumns(final String s, final String s2, final String s3, final String s4) {
        return this.executeQuery(14, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4));
    }
    
    @Override
    public ResultInterface getColumnPrivileges(final String s, final String s2, final String s3, final String s4) {
        return this.executeQuery(15, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4));
    }
    
    @Override
    public ResultInterface getTablePrivileges(final String s, final String s2, final String s3) {
        return this.executeQuery(16, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getBestRowIdentifier(final String s, final String s2, final String s3, final int n, final boolean b) {
        return this.executeQuery(17, this.getString(s), this.getString(s2), this.getString(s3), ValueInteger.get(n), ValueBoolean.get(b));
    }
    
    @Override
    public ResultInterface getVersionColumns(final String s, final String s2, final String s3) {
        return this.executeQuery(18, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getPrimaryKeys(final String s, final String s2, final String s3) {
        return this.executeQuery(19, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getImportedKeys(final String s, final String s2, final String s3) {
        return this.executeQuery(20, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getExportedKeys(final String s, final String s2, final String s3) {
        return this.executeQuery(21, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getCrossReference(final String s, final String s2, final String s3, final String s4, final String s5, final String s6) {
        return this.executeQuery(22, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4), this.getString(s5), this.getString(s6));
    }
    
    @Override
    public ResultInterface getTypeInfo() {
        return this.executeQuery(23, new Value[0]);
    }
    
    @Override
    public ResultInterface getIndexInfo(final String s, final String s2, final String s3, final boolean b, final boolean b2) {
        return this.executeQuery(24, this.getString(s), this.getString(s2), this.getString(s3), ValueBoolean.get(b), ValueBoolean.get(b2));
    }
    
    @Override
    public ResultInterface getUDTs(final String s, final String s2, final String s3, final int[] array) {
        return this.executeQuery(25, this.getString(s), this.getString(s2), this.getString(s3), this.getIntArray(array));
    }
    
    @Override
    public ResultInterface getSuperTypes(final String s, final String s2, final String s3) {
        return this.executeQuery(26, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getSuperTables(final String s, final String s2, final String s3) {
        return this.executeQuery(27, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getAttributes(final String s, final String s2, final String s3, final String s4) {
        return this.executeQuery(28, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4));
    }
    
    @Override
    public int getDatabaseMajorVersion() {
        final ResultInterface executeQuery = this.executeQuery(29, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getInt();
    }
    
    @Override
    public int getDatabaseMinorVersion() {
        final ResultInterface executeQuery = this.executeQuery(30, new Value[0]);
        executeQuery.next();
        return executeQuery.currentRow()[0].getInt();
    }
    
    @Override
    public ResultInterface getSchemas(final String s, final String s2) {
        return this.executeQuery(31, this.getString(s), this.getString(s2));
    }
    
    @Override
    public ResultInterface getFunctions(final String s, final String s2, final String s3) {
        return this.executeQuery(32, this.getString(s), this.getString(s2), this.getString(s3));
    }
    
    @Override
    public ResultInterface getFunctionColumns(final String s, final String s2, final String s3, final String s4) {
        return this.executeQuery(33, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4));
    }
    
    @Override
    public ResultInterface getPseudoColumns(final String s, final String s2, final String s3, final String s4) {
        return this.executeQuery(34, this.getString(s), this.getString(s2), this.getString(s3), this.getString(s4));
    }
    
    private ResultInterface executeQuery(final int n, final Value... array) {
        if (this.session.isClosed()) {
            throw DbException.get(90121);
        }
        synchronized (this.session) {
            final int nextId = this.session.getNextId();
            int i = 0;
            int n2 = 0;
            while (i < this.transferList.size()) {
                final Transfer transfer = this.transferList.get(i);
                try {
                    this.session.traceOperation("GET_META", nextId);
                    final int length = array.length;
                    transfer.writeInt(19).writeInt(n).writeInt(length);
                    for (int j = 0; j < length; ++j) {
                        transfer.writeValue(array[j]);
                    }
                    this.session.done(transfer);
                    return new ResultRemote(this.session, transfer, nextId, transfer.readInt(), Integer.MAX_VALUE);
                }
                catch (final IOException ex) {
                    this.session.removeServer(ex, i--, ++n2);
                    ++i;
                    continue;
                }
                break;
            }
            return null;
        }
    }
    
    private Value getIntArray(final int[] array) {
        if (array == null) {
            return ValueNull.INSTANCE;
        }
        final int length = array.length;
        final Value[] array2 = new Value[length];
        for (int i = 0; i < length; ++i) {
            array2[i] = ValueInteger.get(array[i]);
        }
        return ValueArray.get(TypeInfo.TYPE_INTEGER, array2, this.session);
    }
    
    private Value getStringArray(final String[] array) {
        if (array == null) {
            return ValueNull.INSTANCE;
        }
        final int length = array.length;
        final Value[] array2 = new Value[length];
        for (int i = 0; i < length; ++i) {
            array2[i] = this.getString(array[i]);
        }
        return ValueArray.get(TypeInfo.TYPE_VARCHAR, array2, this.session);
    }
    
    private Value getString(final String s) {
        return (s != null) ? ValueVarchar.get(s, this.session) : ValueNull.INSTANCE;
    }
}
