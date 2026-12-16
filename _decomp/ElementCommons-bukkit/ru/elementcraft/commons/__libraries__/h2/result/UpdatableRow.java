// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcResultSet;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;

public class UpdatableRow
{
    private final JdbcConnection conn;
    private final ResultInterface result;
    private final int columnCount;
    private String schemaName;
    private String tableName;
    private ArrayList<String> key;
    private boolean isUpdatable;
    
    public UpdatableRow(final JdbcConnection conn, final ResultInterface result) throws SQLException {
        this.conn = conn;
        this.result = result;
        this.columnCount = result.getVisibleColumnCount();
        if (this.columnCount == 0) {
            return;
        }
        for (int i = 0; i < this.columnCount; ++i) {
            final String tableName = result.getTableName(i);
            final String schemaName = result.getSchemaName(i);
            if (tableName == null || schemaName == null) {
                return;
            }
            if (this.tableName == null) {
                this.tableName = tableName;
            }
            else if (!this.tableName.equals(tableName)) {
                return;
            }
            if (this.schemaName == null) {
                this.schemaName = schemaName;
            }
            else if (!this.schemaName.equals(schemaName)) {
                return;
            }
        }
        String s = "BASE TABLE";
        final Session session = conn.getSession();
        if (session instanceof SessionRemote && ((SessionRemote)session).getClientVersion() <= 19) {
            s = "TABLE";
        }
        final DatabaseMetaData metaData = conn.getMetaData();
        final ResultSet tables = metaData.getTables(null, StringUtils.escapeMetaDataPattern(this.schemaName), StringUtils.escapeMetaDataPattern(this.tableName), new String[] { s });
        if (!tables.next()) {
            return;
        }
        final String string = tables.getString("TABLE_NAME");
        final boolean b = !string.equals(this.tableName) && string.equalsIgnoreCase(this.tableName);
        this.key = Utils.newSmallArrayList();
        final ResultSet primaryKeys = metaData.getPrimaryKeys(null, StringUtils.escapeMetaDataPattern(this.schemaName), this.tableName);
        while (primaryKeys.next()) {
            final String string2 = primaryKeys.getString("COLUMN_NAME");
            this.key.add(b ? StringUtils.toUpperEnglish(string2) : string2);
        }
        if (this.isIndexUsable(this.key)) {
            this.isUpdatable = true;
            return;
        }
        this.key.clear();
        final ResultSet indexInfo = metaData.getIndexInfo(null, StringUtils.escapeMetaDataPattern(this.schemaName), this.tableName, true, true);
        while (indexInfo.next()) {
            if (indexInfo.getShort("ORDINAL_POSITION") == 1) {
                if (this.isIndexUsable(this.key)) {
                    this.isUpdatable = true;
                    return;
                }
                this.key.clear();
            }
            final String string3 = indexInfo.getString("COLUMN_NAME");
            this.key.add(b ? StringUtils.toUpperEnglish(string3) : string3);
        }
        if (this.isIndexUsable(this.key)) {
            this.isUpdatable = true;
            return;
        }
        this.key = null;
    }
    
    private boolean isIndexUsable(final ArrayList<String> list) {
        if (list.isEmpty()) {
            return false;
        }
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (this.findColumnIndex((String)iterator.next()) < 0) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isUpdatable() {
        return this.isUpdatable;
    }
    
    private int findColumnIndex(final String anObject) {
        for (int i = 0; i < this.columnCount; ++i) {
            if (this.result.getColumnName(i).equals(anObject)) {
                return i;
            }
        }
        return -1;
    }
    
    private int getColumnIndex(final String s) {
        final int columnIndex = this.findColumnIndex(s);
        if (columnIndex < 0) {
            throw DbException.get(42122, s);
        }
        return columnIndex;
    }
    
    private void appendColumnList(final StringBuilder sb, final boolean b) {
        for (int i = 0; i < this.columnCount; ++i) {
            if (i > 0) {
                sb.append(',');
            }
            StringUtils.quoteIdentifier(sb, this.result.getColumnName(i));
            if (b) {
                sb.append("=? ");
            }
        }
    }
    
    private void appendKeyCondition(final StringBuilder sb) {
        sb.append(" WHERE ");
        for (int i = 0; i < this.key.size(); ++i) {
            if (i > 0) {
                sb.append(" AND ");
            }
            StringUtils.quoteIdentifier(sb, this.key.get(i)).append("=?");
        }
    }
    
    private void setKey(final PreparedStatement preparedStatement, final int n, final Value[] array) throws SQLException {
        for (int i = 0; i < this.key.size(); ++i) {
            final Value value = array[this.getColumnIndex(this.key.get(i))];
            if (value == null || value == ValueNull.INSTANCE) {
                throw DbException.get(2000);
            }
            JdbcUtils.set(preparedStatement, n + i, value, this.conn);
        }
    }
    
    private void appendTableName(final StringBuilder sb) {
        if (this.schemaName != null && this.schemaName.length() > 0) {
            StringUtils.quoteIdentifier(sb, this.schemaName).append('.');
        }
        StringUtils.quoteIdentifier(sb, this.tableName);
    }
    
    public Value[] readRow(final Value[] array) throws SQLException {
        final StringBuilder sb = new StringBuilder("SELECT ");
        this.appendColumnList(sb, false);
        sb.append(" FROM ");
        this.appendTableName(sb);
        this.appendKeyCondition(sb);
        final PreparedStatement prepareStatement = this.conn.prepareStatement(sb.toString());
        this.setKey(prepareStatement, 1, array);
        final JdbcResultSet set = (JdbcResultSet)prepareStatement.executeQuery();
        if (!set.next()) {
            throw DbException.get(2000);
        }
        final Value[] array2 = new Value[this.columnCount];
        for (int i = 0; i < this.columnCount; ++i) {
            array2[i] = ValueToObjectConverter.readValue(this.conn.getSession(), set, i + 1);
        }
        return array2;
    }
    
    public void deleteRow(final Value[] array) throws SQLException {
        final StringBuilder sb = new StringBuilder("DELETE FROM ");
        this.appendTableName(sb);
        this.appendKeyCondition(sb);
        final PreparedStatement prepareStatement = this.conn.prepareStatement(sb.toString());
        this.setKey(prepareStatement, 1, array);
        if (prepareStatement.executeUpdate() != 1) {
            throw DbException.get(2000);
        }
    }
    
    public void updateRow(final Value[] array, final Value[] array2) throws SQLException {
        final StringBuilder sb = new StringBuilder("UPDATE ");
        this.appendTableName(sb);
        sb.append(" SET ");
        this.appendColumnList(sb, true);
        this.appendKeyCondition(sb);
        final PreparedStatement prepareStatement = this.conn.prepareStatement(sb.toString());
        int n = 1;
        for (int i = 0; i < this.columnCount; ++i) {
            Value value = array2[i];
            if (value == null) {
                value = array[i];
            }
            JdbcUtils.set(prepareStatement, n++, value, this.conn);
        }
        this.setKey(prepareStatement, n, array);
        if (prepareStatement.executeUpdate() != 1) {
            throw DbException.get(2000);
        }
    }
    
    public void insertRow(final Value[] array) throws SQLException {
        final StringBuilder sb = new StringBuilder("INSERT INTO ");
        this.appendTableName(sb);
        sb.append('(');
        this.appendColumnList(sb, false);
        sb.append(")VALUES(");
        for (int i = 0; i < this.columnCount; ++i) {
            if (i > 0) {
                sb.append(',');
            }
            if (array[i] == null) {
                sb.append("DEFAULT");
            }
            else {
                sb.append('?');
            }
        }
        sb.append(')');
        final PreparedStatement prepareStatement = this.conn.prepareStatement(sb.toString());
        int j = 0;
        int n = 0;
        while (j < this.columnCount) {
            final Value value = array[j];
            if (value != null) {
                JdbcUtils.set(prepareStatement, n++ + 1, value, this.conn);
            }
            ++j;
        }
        if (prepareStatement.executeUpdate() != 1) {
            throw DbException.get(2000);
        }
    }
}
