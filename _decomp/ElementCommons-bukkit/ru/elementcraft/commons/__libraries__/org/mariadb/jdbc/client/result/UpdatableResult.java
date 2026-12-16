// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result;

import java.sql.SQLType;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ClobCodec;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.BlobCodec;
import java.sql.Blob;
import java.sql.PreparedStatement;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.rowdecoder.BinaryRowDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ReaderCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.StreamCodec;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.TimestampCodec;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.FloatArrayCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.array.FloatArray;
import java.sql.Array;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.TimeCodec;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.DateCodec;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.BigDecimalCodec;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.DoubleCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.FloatCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.IntCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ShortCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ByteCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.BooleanCodec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.codec.Parameter;
import java.sql.SQLDataException;
import java.util.List;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Column;
import java.util.ArrayList;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.ParameterList;

public class UpdatableResult extends CompleteResult
{
    private static final int STATE_STANDARD = 0;
    private static final int STATE_UPDATE = 1;
    private static final int STATE_UPDATED = 2;
    private static final int STATE_INSERT = 3;
    private static final int STATE_INSERTED = 4;
    private String database;
    private String table;
    private boolean canInsert;
    private boolean canUpdate;
    private String sqlStateError;
    private boolean isAutoincrementPk;
    private int savedRowPointer;
    private String changeError;
    private int state;
    private ParameterList parameters;
    private String[] primaryCols;
    
    public UpdatableResult(final Statement stmt, final boolean binaryProtocol, final long maxRows, final ColumnDecoder[] metadataList, final Reader reader, final Context context, final int resultSetType, final boolean closeOnCompletion, final boolean traceEnable) throws IOException, SQLException {
        super(stmt, binaryProtocol, maxRows, metadataList, reader, context, resultSetType, closeOnCompletion, traceEnable, false);
        this.sqlStateError = "HY000";
        this.state = 0;
        this.checkIfUpdatable();
        this.parameters = new ParameterList(metadataList.length);
    }
    
    private void checkIfUpdatable() throws SQLException {
        this.isAutoincrementPk = false;
        this.canInsert = true;
        this.canUpdate = true;
        this.database = null;
        this.table = null;
        for (final Column columnDefinition : this.metadataList) {
            if (columnDefinition.getTable().isEmpty()) {
                this.cannotUpdateInsertRow("The result-set contains fields without without any database/table information");
                this.sqlStateError = "0A000";
                return;
            }
            if (this.database != null && !this.database.equals(columnDefinition.getSchema())) {
                this.cannotUpdateInsertRow("The result-set contains more than one database");
                this.sqlStateError = "0A000";
                return;
            }
            this.database = columnDefinition.getSchema();
            if (this.table != null && !this.table.equals(columnDefinition.getTable())) {
                this.cannotUpdateInsertRow("The result-set contains fields on different tables");
                this.sqlStateError = "0A000";
                return;
            }
            this.table = columnDefinition.getTable();
        }
        for (final Column col : this.metadataList) {
            if (col.isPrimaryKey()) {
                this.isAutoincrementPk = col.isAutoIncrement();
                if (this.isAutoincrementPk) {
                    this.primaryCols = new String[] { col.getColumnName() };
                    return;
                }
            }
        }
        final ResultSet rs = this.statement.getConnection().createStatement().executeQuery("SHOW COLUMNS FROM `" + this.database + "`.`" + this.table + "`");
        final List<String> primaryColumns = new ArrayList<String>();
        while (rs.next()) {
            if ("PRI".equals(rs.getString("Key"))) {
                primaryColumns.add(rs.getString("Field"));
                boolean keyPresent = false;
                for (final Column col2 : this.metadataList) {
                    if (rs.getString("Field").equals(col2.getColumnName())) {
                        keyPresent = true;
                    }
                }
                final boolean canBeNull = "YES".equals(rs.getString("Null"));
                final boolean hasDefault = rs.getString("Default") != null;
                final boolean generated = rs.getString("Extra") != null && !rs.getString("Extra").isEmpty();
                this.isAutoincrementPk = (rs.getString("Extra") != null && rs.getString("Extra").contains("auto_increment"));
                if (!keyPresent && !canBeNull && !hasDefault && !generated) {
                    this.canInsert = false;
                    this.changeError = String.format("primary field `%s` is not present in query", rs.getString("Field"));
                }
                if (keyPresent) {
                    continue;
                }
                this.canUpdate = false;
                this.changeError = String.format("Cannot update rows, since primary field %s is not present in query", rs.getString("Field"));
            }
        }
        if (primaryColumns.isEmpty()) {
            this.canUpdate = false;
            this.changeError = "Cannot update rows, since no primary field is present in query";
        }
        else {
            this.primaryCols = primaryColumns.toArray(new String[0]);
        }
    }
    
    private void cannotUpdateInsertRow(final String reason) {
        this.changeError = reason;
        this.canUpdate = false;
        this.canInsert = false;
    }
    
    private void checkUpdatable(final int position) throws SQLException {
        if (position <= 0 || position > this.metadataList.length) {
            throw this.exceptionFactory.create("No such column: " + position, "22023");
        }
        if (this.state == 0 || this.state == 2) {
            this.state = 1;
        }
        if (this.state == 1) {
            if (this.rowPointer <= -1) {
                throw new SQLDataException("Current position is before the first row", "22023");
            }
            if (this.rowPointer >= this.dataSize) {
                throw new SQLDataException("Current position is after the last row", "22023");
            }
            if (!this.canUpdate) {
                throw this.exceptionFactory.create("ResultSet cannot be updated. " + this.changeError, this.sqlStateError);
            }
        }
    }
    
    @Override
    public boolean rowUpdated() {
        return this.state == 2;
    }
    
    @Override
    public boolean rowInserted() {
        return this.state == 4;
    }
    
    @Override
    public boolean rowDeleted() {
        return false;
    }
    
    @Override
    public void updateNull(final int columnIndex) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, Parameter.NULL_PARAMETER);
    }
    
    @Override
    public void updateBoolean(final int columnIndex, final boolean x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(BooleanCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateByte(final int columnIndex, final byte x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ByteCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateShort(final int columnIndex, final short x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ShortCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateInt(final int columnIndex, final int x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(IntCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateLong(final int columnIndex, final long x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(LongCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateFloat(final int columnIndex, final float x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(FloatCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateDouble(final int columnIndex, final double x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(DoubleCodec.INSTANCE, (Object)x));
    }
    
    @Override
    public void updateBigDecimal(final int columnIndex, final BigDecimal x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(BigDecimalCodec.INSTANCE, x));
    }
    
    @Override
    public void updateString(final int columnIndex, final String x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StringCodec.INSTANCE, x));
    }
    
    @Override
    public void updateBytes(final int columnIndex, final byte[] x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ByteArrayCodec.INSTANCE, x));
    }
    
    @Override
    public void updateDate(final int columnIndex, final Date x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(DateCodec.INSTANCE, x));
    }
    
    @Override
    public void updateTime(final int columnIndex, final Time x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(TimeCodec.INSTANCE, x));
    }
    
    @Override
    public void updateArray(final int columnIndex, final Array x) throws SQLException {
        this.checkUpdatable(columnIndex);
        if (x instanceof FloatArray) {
            this.parameters.set(columnIndex - 1, new Parameter<Object>(FloatArrayCodec.INSTANCE, x.getArray()));
            return;
        }
        throw this.exceptionFactory.notSupported(String.format("this type of Array parameter %s is not supported", x.getClass()));
    }
    
    @Override
    public void updateTimestamp(final int columnIndex, final Timestamp x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(TimestampCodec.INSTANCE, x));
    }
    
    @Override
    public void updateAsciiStream(final int columnIndex, final InputStream x, final int length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x, (long)length));
    }
    
    @Override
    public void updateBinaryStream(final int columnIndex, final InputStream x, final int length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x, (long)length));
    }
    
    @Override
    public void updateCharacterStream(final int columnIndex, final java.io.Reader x, final int length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ReaderCodec.INSTANCE, x, (long)length));
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x, final int scaleOrLength) throws SQLException {
        this.updateInternalObject(columnIndex, x, (long)scaleOrLength);
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x) throws SQLException {
        this.updateInternalObject(columnIndex, x, null);
    }
    
    @Override
    public void updateNull(final String columnLabel) throws SQLException {
        this.updateNull(this.findColumn(columnLabel));
    }
    
    @Override
    public void updateBoolean(final String columnLabel, final boolean x) throws SQLException {
        this.updateBoolean(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateByte(final String columnLabel, final byte x) throws SQLException {
        this.updateByte(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateShort(final String columnLabel, final short x) throws SQLException {
        this.updateShort(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateInt(final String columnLabel, final int x) throws SQLException {
        this.updateInt(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateLong(final String columnLabel, final long x) throws SQLException {
        this.updateLong(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateFloat(final String columnLabel, final float x) throws SQLException {
        this.updateFloat(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateDouble(final String columnLabel, final double x) throws SQLException {
        this.updateDouble(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateBigDecimal(final String columnLabel, final BigDecimal x) throws SQLException {
        this.updateBigDecimal(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateString(final String columnLabel, final String x) throws SQLException {
        this.updateString(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateBytes(final String columnLabel, final byte[] x) throws SQLException {
        this.updateBytes(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateDate(final String columnLabel, final Date x) throws SQLException {
        this.updateDate(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateTime(final String columnLabel, final Time x) throws SQLException {
        this.updateTime(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateTimestamp(final String columnLabel, final Timestamp x) throws SQLException {
        this.updateTimestamp(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateAsciiStream(final String columnLabel, final InputStream x, final int length) throws SQLException {
        this.updateAsciiStream(this.findColumn(columnLabel), x, length);
    }
    
    @Override
    public void updateBinaryStream(final String columnLabel, final InputStream x, final int length) throws SQLException {
        this.updateBinaryStream(this.findColumn(columnLabel), x, length);
    }
    
    @Override
    public void updateCharacterStream(final String columnLabel, final java.io.Reader reader, final int length) throws SQLException {
        this.updateCharacterStream(this.findColumn(columnLabel), reader, length);
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x, final int scaleOrLength) throws SQLException {
        this.updateObject(this.findColumn(columnLabel), x, scaleOrLength);
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x) throws SQLException {
        this.updateObject(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void insertRow() throws SQLException {
        if (this.state == 3 || this.state == 4) {
            final String insertSql = this.buildInsertQuery();
            try (final PreparedStatement insertPreparedStatement = ((Connection)this.statement.getConnection()).prepareInternal(insertSql, 1, 1003, 1007, this.rowDecoder instanceof BinaryRowDecoder)) {
                int paramPos = 0;
                for (int pos = 0; pos < this.metadataList.length; ++pos) {
                    final Column colInfo = this.metadataList[pos];
                    final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter param = (this.parameters.size() > pos) ? this.parameters.get(pos) : null;
                    if (param != null) {
                        ((BasePreparedStatement)insertPreparedStatement).setParameter(paramPos++, param);
                    }
                    else if (!Arrays.asList(this.primaryCols).contains(colInfo.getColumnName()) && !colInfo.hasDefault()) {
                        ((BasePreparedStatement)insertPreparedStatement).setParameter(paramPos++, Parameter.NULL_PARAMETER);
                    }
                }
                insertPreparedStatement.execute();
                if (this.context.getVersion().isMariaDBServer() && this.context.getVersion().versionGreaterOrEqual(10, 5, 1)) {
                    final ResultSet insertRs = insertPreparedStatement.getResultSet();
                    if (insertRs.next()) {
                        final byte[] rowByte = ((Result)insertRs).getCurrentRowData();
                        this.addRowData(rowByte);
                    }
                }
                else if (this.isAutoincrementPk) {
                    final ResultSet rsKey = insertPreparedStatement.getGeneratedKeys();
                    if (rsKey.next()) {
                        try (final PreparedStatement refreshPreparedStatement = this.prepareRefreshStmt()) {
                            refreshPreparedStatement.setObject(1, rsKey.getObject(1));
                            final Result rs = (Result)refreshPreparedStatement.executeQuery();
                            if (rs.next()) {
                                this.addRowData(rs.getCurrentRowData());
                            }
                        }
                    }
                }
                else {
                    this.addRowData(this.refreshRawData());
                }
            }
            this.parameters = new ParameterList(this.parameters.size());
            this.state = 4;
        }
    }
    
    private String buildInsertQuery() throws SQLException {
        final StringBuilder insertSql = new StringBuilder("INSERT `" + this.database + "`.`" + this.table + "` ( ");
        final StringBuilder valueClause = new StringBuilder();
        final StringBuilder returningClause = new StringBuilder();
        boolean firstParam = true;
        for (int pos = 0; pos < this.metadataList.length; ++pos) {
            final Column colInfo = this.metadataList[pos];
            if (pos != 0) {
                returningClause.append(", ");
            }
            returningClause.append("`").append(colInfo.getColumnName()).append("`");
            final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter param = (this.parameters.size() > pos) ? this.parameters.get(pos) : null;
            if (param != null) {
                if (!firstParam) {
                    insertSql.append(",");
                    valueClause.append(", ");
                }
                insertSql.append("`").append(colInfo.getColumnName()).append("`");
                valueClause.append("?");
                firstParam = false;
            }
            else if (Arrays.asList(this.primaryCols).contains(colInfo.getColumnName())) {
                final boolean isAutoIncrement = colInfo.isAutoIncrement() || (this.primaryCols.length == 1 && this.isAutoincrementPk);
                if (!isAutoIncrement && !colInfo.hasDefault()) {
                    throw this.exceptionFactory.create(String.format("Cannot call insertRow() not setting value for primary key %s", colInfo.getColumnName()));
                }
                if (!isAutoIncrement && (!this.context.getVersion().isMariaDBServer() || !this.context.getVersion().versionGreaterOrEqual(10, 5, 1))) {
                    throw this.exceptionFactory.create(String.format("Cannot call insertRow() not setting value for primary key %s with default value before server 10.5", colInfo.getColumnName()));
                }
            }
            else if (!colInfo.hasDefault()) {
                if (!firstParam) {
                    insertSql.append(",");
                    valueClause.append(", ");
                }
                firstParam = false;
                insertSql.append("`").append(colInfo.getColumnName()).append("`");
                valueClause.append("?");
            }
        }
        insertSql.append(") VALUES (").append((CharSequence)valueClause).append(")");
        if (this.context.getVersion().isMariaDBServer() && this.context.getVersion().versionGreaterOrEqual(10, 5, 1)) {
            insertSql.append(" RETURNING ").append((CharSequence)returningClause);
        }
        return insertSql.toString();
    }
    
    private String refreshStmt() {
        final StringBuilder selectSql = new StringBuilder("SELECT ");
        final StringBuilder whereClause = new StringBuilder(" WHERE ");
        boolean firstPrimary = true;
        for (int pos = 0; pos < this.metadataList.length; ++pos) {
            final Column colInfo = this.metadataList[pos];
            if (pos != 0) {
                selectSql.append(",");
            }
            selectSql.append("`").append(colInfo.getColumnName()).append("`");
            if (Arrays.asList(this.primaryCols).contains(colInfo.getColumnName())) {
                if (!firstPrimary) {
                    whereClause.append("AND ");
                }
                firstPrimary = false;
                whereClause.append("`").append(colInfo.getColumnName()).append("` = ? ");
            }
        }
        selectSql.append(" FROM `").append(this.database).append("`.`").append(this.table).append("`").append((CharSequence)whereClause);
        return selectSql.toString();
    }
    
    private PreparedStatement prepareRefreshStmt() throws SQLException {
        return ((Connection)this.statement.getConnection()).prepareInternal(this.refreshStmt(), 1, 1003, 1007, this.rowDecoder instanceof BinaryRowDecoder);
    }
    
    private byte[] refreshRawData() throws SQLException {
        int fieldsPrimaryIndex = 0;
        try (final PreparedStatement refreshPreparedStatement = this.prepareRefreshStmt()) {
            for (int pos = 0; pos < this.metadataList.length; ++pos) {
                final Column colInfo = this.metadataList[pos];
                if (Arrays.asList(this.primaryCols).contains(colInfo.getColumnName())) {
                    if (this.state != 0 && this.parameters.size() > pos && this.parameters.get(pos) != null) {
                        final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter value = this.parameters.get(pos);
                        ((BasePreparedStatement)refreshPreparedStatement).setParameter(fieldsPrimaryIndex++, value);
                    }
                    else {
                        refreshPreparedStatement.setObject(++fieldsPrimaryIndex, this.getObject(pos + 1));
                    }
                }
            }
            final Result rs = (Result)refreshPreparedStatement.executeQuery();
            rs.next();
            return rs.getCurrentRowData();
        }
    }
    
    private String updateQuery() {
        final StringBuilder updateSql = new StringBuilder("UPDATE `" + this.database + "`.`" + this.table + "` SET ");
        final StringBuilder whereClause = new StringBuilder(" WHERE ");
        boolean firstUpdate = true;
        for (int pos = 0; pos < this.primaryCols.length; ++pos) {
            final String key = this.primaryCols[pos];
            if (pos != 0) {
                whereClause.append("AND ");
            }
            whereClause.append("`").append(key).append("` = ? ");
        }
        for (int pos = 0; pos < this.metadataList.length; ++pos) {
            final Column colInfo = this.metadataList[pos];
            if (this.parameters.size() > pos && this.parameters.get(pos) != null) {
                if (!firstUpdate) {
                    updateSql.append(",");
                }
                firstUpdate = false;
                updateSql.append("`").append(colInfo.getColumnName()).append("` = ? ");
            }
        }
        if (firstUpdate) {
            return null;
        }
        return updateSql.append((CharSequence)whereClause).toString();
    }
    
    @Override
    public void updateRow() throws SQLException {
        if (this.state == 3) {
            throw this.exceptionFactory.create("Cannot call updateRow() when inserting a new row");
        }
        if (this.rowPointer < 0) {
            throw this.exceptionFactory.create("Current position is before the first row", "22023");
        }
        if (this.rowPointer >= this.dataSize) {
            throw this.exceptionFactory.create("Current position is after the last row", "22023");
        }
        if (this.state == 1 || this.state == 2) {
            final String updateQuery = this.updateQuery();
            if (updateQuery != null) {
                try (final PreparedStatement preparedStatement = ((Connection)this.statement.getConnection()).prepareInternal(updateQuery, 1, 1003, 1007, this.rowDecoder instanceof BinaryRowDecoder)) {
                    int fieldsIndex = 0;
                    for (int pos = 0; pos < this.metadataList.length; ++pos) {
                        if (this.parameters.size() > pos) {
                            final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter param = this.parameters.get(pos);
                            if (param != null) {
                                ((BasePreparedStatement)preparedStatement).setParameter(fieldsIndex++, param);
                            }
                        }
                    }
                    for (int pos = 0; pos < this.metadataList.length; ++pos) {
                        final Column colInfo = this.metadataList[pos];
                        if (Arrays.asList(this.primaryCols).contains(colInfo.getColumnName())) {
                            preparedStatement.setObject(++fieldsIndex, this.getObject(pos + 1));
                        }
                    }
                    preparedStatement.execute();
                }
                this.refreshRow();
            }
            this.parameters = new ParameterList(this.parameters.size());
            this.state = 2;
        }
    }
    
    @Override
    public void deleteRow() throws SQLException {
        if (this.state == 3) {
            throw this.exceptionFactory.create("Cannot call deleteRow() when inserting a new row");
        }
        if (!this.canUpdate) {
            throw this.exceptionFactory.create("ResultSet cannot be updated. " + this.changeError, this.sqlStateError);
        }
        if (this.rowPointer < 0) {
            throw new SQLDataException("Current position is before the first row", "22023");
        }
        if (this.rowPointer >= this.dataSize) {
            throw new SQLDataException("Current position is after the last row", "22023");
        }
        final StringBuilder deleteSql = new StringBuilder("DELETE FROM `" + this.database + "`.`" + this.table + "` WHERE ");
        boolean firstPrimary = true;
        for (final Column colInfo : this.metadataList) {
            if (Arrays.asList(this.primaryCols).contains(colInfo.getColumnName())) {
                if (!firstPrimary) {
                    deleteSql.append("AND ");
                }
                firstPrimary = false;
                deleteSql.append("`").append(colInfo.getColumnName()).append("` = ? ");
            }
        }
        try (final PreparedStatement deletePreparedStatement = ((Connection)this.statement.getConnection()).prepareInternal(deleteSql.toString(), 1, 1003, 1007, false)) {
            int fieldsPrimaryIndex = 1;
            for (int pos = 0; pos < this.metadataList.length; ++pos) {
                final Column colInfo = this.metadataList[pos];
                if (Arrays.asList(this.primaryCols).contains(colInfo.getColumnName())) {
                    deletePreparedStatement.setObject(fieldsPrimaryIndex++, this.getObject(pos + 1));
                }
            }
            deletePreparedStatement.executeUpdate();
            System.arraycopy(this.data, this.rowPointer + 1, this.data, this.rowPointer, this.dataSize - 1 - this.rowPointer);
            this.data[this.dataSize - 1] = null;
            --this.dataSize;
            this.previous();
        }
    }
    
    @Override
    public void refreshRow() throws SQLException {
        if (this.state == 3) {
            throw this.exceptionFactory.create("Cannot call refreshRow() when inserting a new row");
        }
        if (this.rowPointer < 0) {
            throw this.exceptionFactory.create("Current position is before the first row", "22023");
        }
        if (this.rowPointer >= this.data.length) {
            throw this.exceptionFactory.create("Current position is after the last row", "22023");
        }
        if (this.canUpdate) {
            this.updateRowData(this.refreshRawData());
        }
    }
    
    @Override
    public void cancelRowUpdates() {
        this.parameters = new ParameterList(this.parameters.size());
        this.state = 0;
    }
    
    @Override
    public void moveToInsertRow() throws SQLException {
        if (!this.canInsert) {
            throw this.exceptionFactory.create("No row can be inserted. " + this.changeError, this.sqlStateError);
        }
        this.parameters = new ParameterList(this.parameters.size());
        this.state = 3;
        this.savedRowPointer = this.rowPointer;
    }
    
    @Override
    public void moveToCurrentRow() {
        this.state = 0;
        this.resetToRowPointer();
    }
    
    @Override
    public void updateBlob(final int columnIndex, final Blob x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(BlobCodec.INSTANCE, x));
    }
    
    @Override
    public void updateBlob(final String columnLabel, final Blob x) throws SQLException {
        this.updateBlob(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateClob(final int columnIndex, final Clob x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ClobCodec.INSTANCE, x));
    }
    
    @Override
    public void updateClob(final String columnLabel, final Clob x) throws SQLException {
        this.updateClob(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateNString(final int columnIndex, final String nString) throws SQLException {
        this.updateString(columnIndex, nString);
    }
    
    @Override
    public void updateNString(final String columnLabel, final String nString) throws SQLException {
        this.updateString(columnLabel, nString);
    }
    
    @Override
    public void updateNClob(final int columnIndex, final NClob nClob) throws SQLException {
        this.updateClob(columnIndex, nClob);
    }
    
    @Override
    public void updateNClob(final String columnLabel, final NClob nClob) throws SQLException {
        this.updateClob(columnLabel, nClob);
    }
    
    @Override
    public void updateNCharacterStream(final int columnIndex, final java.io.Reader x, final long length) throws SQLException {
        this.updateCharacterStream(columnIndex, x, length);
    }
    
    @Override
    public void updateNCharacterStream(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        this.updateCharacterStream(columnLabel, reader, length);
    }
    
    @Override
    public void updateAsciiStream(final int columnIndex, final InputStream x, final long length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x, length));
    }
    
    @Override
    public void updateBinaryStream(final int columnIndex, final InputStream x, final long length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x, length));
    }
    
    @Override
    public void updateCharacterStream(final int columnIndex, final java.io.Reader x, final long length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ReaderCodec.INSTANCE, x, length));
    }
    
    @Override
    public void updateAsciiStream(final String columnLabel, final InputStream x, final long length) throws SQLException {
        this.updateAsciiStream(this.findColumn(columnLabel), x, length);
    }
    
    @Override
    public void updateBinaryStream(final String columnLabel, final InputStream x, final long length) throws SQLException {
        this.updateBinaryStream(this.findColumn(columnLabel), x, length);
    }
    
    @Override
    public void updateCharacterStream(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        this.updateCharacterStream(this.findColumn(columnLabel), reader, length);
    }
    
    @Override
    public void updateBlob(final int columnIndex, final InputStream x, final long length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x, length));
    }
    
    @Override
    public void updateBlob(final String columnLabel, final InputStream inputStream, final long length) throws SQLException {
        this.updateBlob(this.findColumn(columnLabel), inputStream, length);
    }
    
    @Override
    public void updateClob(final int columnIndex, final java.io.Reader x, final long length) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ReaderCodec.INSTANCE, x, length));
    }
    
    @Override
    public void updateClob(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        this.updateClob(this.findColumn(columnLabel), reader, length);
    }
    
    @Override
    public void updateNClob(final int columnIndex, final java.io.Reader reader, final long length) throws SQLException {
        this.updateClob(columnIndex, reader, length);
    }
    
    @Override
    public void updateNClob(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        this.updateClob(columnLabel, reader, length);
    }
    
    @Override
    public void updateNCharacterStream(final int columnIndex, final java.io.Reader x) throws SQLException {
        this.updateCharacterStream(columnIndex, x);
    }
    
    @Override
    public void updateNCharacterStream(final String columnLabel, final java.io.Reader reader) throws SQLException {
        this.updateCharacterStream(columnLabel, reader);
    }
    
    @Override
    public void updateAsciiStream(final int columnIndex, final InputStream x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x));
    }
    
    @Override
    public void updateBinaryStream(final int columnIndex, final InputStream x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x));
    }
    
    @Override
    public void updateCharacterStream(final int columnIndex, final java.io.Reader x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ReaderCodec.INSTANCE, x));
    }
    
    @Override
    public void updateAsciiStream(final String columnLabel, final InputStream x) throws SQLException {
        this.updateAsciiStream(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateBinaryStream(final String columnLabel, final InputStream x) throws SQLException {
        this.updateBinaryStream(this.findColumn(columnLabel), x);
    }
    
    @Override
    public void updateCharacterStream(final String columnLabel, final java.io.Reader reader) throws SQLException {
        this.updateCharacterStream(this.findColumn(columnLabel), reader);
    }
    
    @Override
    public void updateBlob(final int columnIndex, final InputStream x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(StreamCodec.INSTANCE, x));
    }
    
    @Override
    public void updateBlob(final String columnLabel, final InputStream inputStream) throws SQLException {
        this.updateBlob(this.findColumn(columnLabel), inputStream);
    }
    
    @Override
    public void updateClob(final int columnIndex, final java.io.Reader x) throws SQLException {
        this.checkUpdatable(columnIndex);
        this.parameters.set(columnIndex - 1, new Parameter<Object>(ReaderCodec.INSTANCE, x));
    }
    
    @Override
    public void updateClob(final String columnLabel, final java.io.Reader reader) throws SQLException {
        this.updateClob(this.findColumn(columnLabel), reader);
    }
    
    @Override
    public void updateNClob(final int columnIndex, final java.io.Reader reader) throws SQLException {
        this.updateClob(columnIndex, reader);
    }
    
    @Override
    public void updateNClob(final String columnLabel, final java.io.Reader reader) throws SQLException {
        this.updateClob(columnLabel, reader);
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        this.updateInternalObject(columnIndex, x, (long)scaleOrLength);
    }
    
    private void updateInternalObject(final int columnIndex, final Object x, final Long scaleOrLength) throws SQLException {
        this.checkUpdatable(columnIndex);
        if (x == null) {
            this.parameters.set(columnIndex - 1, Parameter.NULL_PARAMETER);
            return;
        }
        for (final Codec<?> codec : this.context.getConf().codecs()) {
            if (codec.canEncode(x)) {
                final Parameter p = new Parameter((Codec<T>)codec, (T)x, scaleOrLength);
                this.parameters.set(columnIndex - 1, p);
                return;
            }
        }
        throw new SQLException(String.format("Type %s not supported type", x.getClass().getName()));
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        this.updateObject(this.findColumn(columnLabel), x, targetSqlType, scaleOrLength);
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x, final SQLType targetSqlType) throws SQLException {
        this.updateInternalObject(columnIndex, x, null);
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x, final SQLType targetSqlType) throws SQLException {
        this.updateObject(this.findColumn(columnLabel), x, targetSqlType);
    }
    
    @Override
    public int getConcurrency() {
        return 1008;
    }
    
    private void resetToRowPointer() {
        this.rowPointer = this.savedRowPointer;
        if (this.rowPointer != -1 && this.rowPointer < this.dataSize - 1) {
            this.setRow(this.data[this.rowPointer]);
        }
        else {
            this.setNullRowBuf();
        }
        this.savedRowPointer = -1;
    }
    
    @Override
    public void beforeFirst() throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        super.beforeFirst();
    }
    
    @Override
    public boolean first() throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        return super.first();
    }
    
    @Override
    public boolean last() throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        return super.last();
    }
    
    @Override
    public void afterLast() throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        super.afterLast();
    }
    
    @Override
    public boolean absolute(final int row) throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        return super.absolute(row);
    }
    
    @Override
    public boolean relative(final int rows) throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        return super.relative(rows);
    }
    
    @Override
    public boolean next() throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        return super.next();
    }
    
    @Override
    public boolean previous() throws SQLException {
        if (this.state == 3) {
            this.resetToRowPointer();
        }
        this.state = 0;
        return super.previous();
    }
}
