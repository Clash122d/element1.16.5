// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.TableLink;

public class LinkedIndex extends Index
{
    private final TableLink link;
    private final String targetTableName;
    private long rowCount;
    private final int sqlFlags = 1;
    
    public LinkedIndex(final TableLink link, final int n, final IndexColumn[] array, final int n2, final IndexType indexType) {
        super(link, n, null, array, n2, indexType);
        this.link = link;
        this.targetTableName = this.link.getQualifiedTable();
    }
    
    @Override
    public String getCreateSQL() {
        return null;
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    private static boolean isNull(final Value value) {
        return value == null || value == ValueNull.INSTANCE;
    }
    
    @Override
    public void add(final SessionLocal sessionLocal, final Row row) {
        final ArrayList<Object> smallArrayList = (ArrayList<Object>)Utils.newSmallArrayList();
        final StringBuilder sb = new StringBuilder("INSERT INTO ");
        sb.append(this.targetTableName).append(" VALUES(");
        for (int i = 0; i < row.getColumnCount(); ++i) {
            final Value value = row.getValue(i);
            if (i > 0) {
                sb.append(", ");
            }
            if (value == null) {
                sb.append("DEFAULT");
            }
            else if (isNull(value)) {
                sb.append("NULL");
            }
            else {
                sb.append('?');
                smallArrayList.add(value);
            }
        }
        sb.append(')');
        final String string = sb.toString();
        try {
            this.link.execute(string, (ArrayList<Value>)smallArrayList, true, sessionLocal);
            ++this.rowCount;
        }
        catch (final Exception ex) {
            throw TableLink.wrapException(string, ex);
        }
    }
    
    @Override
    public Cursor find(final SessionLocal sessionLocal, final SearchRow searchRow, final SearchRow searchRow2) {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final StringBuilder append = new StringBuilder("SELECT * FROM ").append(this.targetTableName).append(" T");
        int n = 0;
        for (int n2 = 0; searchRow != null && n2 < searchRow.getColumnCount(); ++n2) {
            final Value value = searchRow.getValue(n2);
            if (value != null) {
                append.append((n != 0) ? " AND " : " WHERE ");
                n = 1;
                final Column column = this.table.getColumn(n2);
                this.addColumnName(append, column);
                if (value == ValueNull.INSTANCE) {
                    append.append(" IS NULL");
                }
                else {
                    append.append(">=");
                    this.addParameter(append, column);
                    smallArrayList.add(value);
                }
            }
        }
        for (int n3 = 0; searchRow2 != null && n3 < searchRow2.getColumnCount(); ++n3) {
            final Value value2 = searchRow2.getValue(n3);
            if (value2 != null) {
                append.append((n != 0) ? " AND " : " WHERE ");
                n = 1;
                final Column column2 = this.table.getColumn(n3);
                this.addColumnName(append, column2);
                if (value2 == ValueNull.INSTANCE) {
                    append.append(" IS NULL");
                }
                else {
                    append.append("<=");
                    this.addParameter(append, column2);
                    smallArrayList.add(value2);
                }
            }
        }
        final String string = append.toString();
        try {
            final PreparedStatement execute = this.link.execute(string, (ArrayList<Value>)smallArrayList, false, sessionLocal);
            return new LinkedCursor(this.link, execute.getResultSet(), sessionLocal, string, execute);
        }
        catch (final Exception ex) {
            throw TableLink.wrapException(string, ex);
        }
    }
    
    private void addColumnName(final StringBuilder sb, final Column column) {
        final String identifierQuoteString = this.link.getIdentifierQuoteString();
        final String name = column.getName();
        if (identifierQuoteString == null || identifierQuoteString.isEmpty() || identifierQuoteString.equals(" ")) {
            sb.append(name);
        }
        else if (identifierQuoteString.equals("\"")) {
            sb.append('\"');
            int i = name.indexOf(34);
            if (i < 0) {
                sb.append(name);
            }
            else {
                sb.append(name, 0, ++i).append('\"');
                while (i < name.length()) {
                    final char char1 = name.charAt(i);
                    if (char1 == '\"') {
                        sb.append('\"');
                    }
                    sb.append(char1);
                    ++i;
                }
            }
            sb.append('\"');
        }
        else {
            sb.append(identifierQuoteString).append(name).append(identifierQuoteString);
        }
    }
    
    private void addParameter(final StringBuilder sb, final Column column) {
        final TypeInfo type = column.getType();
        if (type.getValueType() == 1 && this.link.isOracle()) {
            sb.append("CAST(? AS CHAR(").append(type.getPrecision()).append("))");
        }
        else {
            sb.append('?');
        }
    }
    
    @Override
    public double getCost(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return (double)(100L + this.getCostRangeIndex(array, this.rowCount + 1000L, array2, n, sortOrder, false, allColumnsForPlan));
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void truncate(final SessionLocal sessionLocal) {
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("LINKED");
    }
    
    @Override
    public boolean needRebuild() {
        return false;
    }
    
    @Override
    public void remove(final SessionLocal sessionLocal, final Row row) {
        final ArrayList<Object> smallArrayList = (ArrayList<Object>)Utils.newSmallArrayList();
        final StringBuilder append = new StringBuilder("DELETE FROM ").append(this.targetTableName).append(" WHERE ");
        for (int i = 0; i < row.getColumnCount(); ++i) {
            if (i > 0) {
                append.append("AND ");
            }
            final Column column = this.table.getColumn(i);
            this.addColumnName(append, column);
            final Value value = row.getValue(i);
            if (isNull(value)) {
                append.append(" IS NULL ");
            }
            else {
                append.append('=');
                this.addParameter(append, column);
                smallArrayList.add(value);
                append.append(' ');
            }
        }
        final String string = append.toString();
        try {
            final PreparedStatement execute = this.link.execute(string, (ArrayList<Value>)smallArrayList, false, sessionLocal);
            final int executeUpdate = execute.executeUpdate();
            this.link.reusePreparedStatement(execute, string);
            this.rowCount -= executeUpdate;
        }
        catch (final Exception ex) {
            throw TableLink.wrapException(string, ex);
        }
    }
    
    public void update(final Row row, final Row row2, final SessionLocal sessionLocal) {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final StringBuilder append = new StringBuilder("UPDATE ").append(this.targetTableName).append(" SET ");
        for (int i = 0; i < row2.getColumnCount(); ++i) {
            if (i > 0) {
                append.append(", ");
            }
            this.table.getColumn(i).getSQL(append, 1).append('=');
            final Value value = row2.getValue(i);
            if (value == null) {
                append.append("DEFAULT");
            }
            else {
                append.append('?');
                smallArrayList.add(value);
            }
        }
        append.append(" WHERE ");
        for (int j = 0; j < row.getColumnCount(); ++j) {
            final Column column = this.table.getColumn(j);
            if (j > 0) {
                append.append(" AND ");
            }
            this.addColumnName(append, column);
            final Value value2 = row.getValue(j);
            if (isNull(value2)) {
                append.append(" IS NULL");
            }
            else {
                append.append('=');
                smallArrayList.add(value2);
                this.addParameter(append, column);
            }
        }
        final String string = append.toString();
        try {
            this.link.execute(string, (ArrayList<Value>)smallArrayList, true, sessionLocal);
        }
        catch (final Exception ex) {
            throw TableLink.wrapException(string, ex);
        }
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.rowCount;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.rowCount;
    }
}
