// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcStatement;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcResultSet;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.tools.TriggerAdapter;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.h2.util.SourceCompiler;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.api.Trigger;
import ru.elementcraft.commons.__libraries__.h2.table.Table;

public final class TriggerObject extends SchemaObject
{
    public static final int DEFAULT_QUEUE_SIZE = 1024;
    private boolean insteadOf;
    private boolean before;
    private int typeMask;
    private boolean rowBased;
    private boolean onRollback;
    private int queueSize;
    private boolean noWait;
    private Table table;
    private String triggerClassName;
    private String triggerSource;
    private Trigger triggerCallback;
    
    public TriggerObject(final Schema schema, final int n, final String s, final Table table) {
        super(schema, n, s, 12);
        this.queueSize = 1024;
        this.table = table;
        this.setTemporary(table.isTemporary());
    }
    
    public void setBefore(final boolean before) {
        this.before = before;
    }
    
    public boolean isInsteadOf() {
        return this.insteadOf;
    }
    
    public void setInsteadOf(final boolean insteadOf) {
        this.insteadOf = insteadOf;
    }
    
    private synchronized void load() {
        if (this.triggerCallback != null) {
            return;
        }
        try {
            final JdbcConnection connection = this.database.getSystemSession().createConnection(false);
            Trigger trigger;
            if (this.triggerClassName != null) {
                trigger = JdbcUtils.loadUserClass(this.triggerClassName).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            else {
                trigger = this.loadFromSource();
            }
            (this.triggerCallback = trigger).init(connection, this.getSchema().getName(), this.getName(), this.table.getName(), this.before, this.typeMask);
        }
        catch (final Throwable t) {
            this.triggerCallback = null;
            throw DbException.get(90043, t, this.getName(), (this.triggerClassName != null) ? this.triggerClassName : "..source..", t.toString());
        }
    }
    
    private Trigger loadFromSource() {
        final SourceCompiler compiler = this.database.getCompiler();
        synchronized (compiler) {
            final String string = "ru.elementcraft.commons.__libraries__.h2.dynamic.trigger." + this.getName();
            compiler.setSource(string, this.triggerSource);
            try {
                if (SourceCompiler.isJavaxScriptSource(this.triggerSource)) {
                    return (Trigger)compiler.getCompiledScript(string).eval();
                }
                final Method method = compiler.getMethod(string);
                if (method.getParameterTypes().length > 0) {
                    throw new IllegalStateException("No parameters are allowed for a trigger");
                }
                return (Trigger)method.invoke(null, new Object[0]);
            }
            catch (final DbException ex) {
                throw ex;
            }
            catch (final Exception ex2) {
                throw DbException.get(42000, ex2, this.triggerSource);
            }
        }
    }
    
    public void setTriggerClassName(final String s, final boolean b) {
        this.setTriggerAction(s, null, b);
    }
    
    public void setTriggerSource(final String s, final boolean b) {
        this.setTriggerAction(null, s, b);
    }
    
    private void setTriggerAction(final String triggerClassName, final String triggerSource, final boolean b) {
        this.triggerClassName = triggerClassName;
        this.triggerSource = triggerSource;
        try {
            this.load();
        }
        catch (final DbException ex) {
            if (!b) {
                throw ex;
            }
        }
    }
    
    public void fire(final SessionLocal sessionLocal, final int n, final boolean b) {
        if (this.rowBased || this.before != b || (this.typeMask & n) == 0x0) {
            return;
        }
        this.load();
        final JdbcConnection connection = sessionLocal.createConnection(false);
        boolean setCommitOrRollbackDisabled = false;
        if (n != 8) {
            setCommitOrRollbackDisabled = sessionLocal.setCommitOrRollbackDisabled(true);
        }
        final Value lastIdentity = sessionLocal.getLastIdentity();
        try {
            if (this.triggerCallback instanceof TriggerAdapter) {
                ((TriggerAdapter)this.triggerCallback).fire(connection, null, (ResultSet)null);
            }
            else {
                this.triggerCallback.fire(connection, null, null);
            }
        }
        catch (final Throwable t) {
            throw this.getErrorExecutingTrigger(t);
        }
        finally {
            sessionLocal.setLastIdentity(lastIdentity);
            if (n != 8) {
                sessionLocal.setCommitOrRollbackDisabled(setCommitOrRollbackDisabled);
            }
        }
    }
    
    private static Object[] convertToObjectList(final Row row, final JdbcConnection jdbcConnection) {
        if (row == null) {
            return null;
        }
        final int columnCount = row.getColumnCount();
        final Object[] array = new Object[columnCount];
        for (int i = 0; i < columnCount; ++i) {
            array[i] = ValueToObjectConverter.valueToDefaultObject(row.getValue(i), jdbcConnection, false);
        }
        return array;
    }
    
    public boolean fireRow(final SessionLocal sessionLocal, final Table table, final Row row, final Row row2, final boolean b, final boolean b2) {
        if (!this.rowBased || this.before != b) {
            return false;
        }
        if (b2 && !this.onRollback) {
            return false;
        }
        this.load();
        boolean b3 = false;
        if ((this.typeMask & 0x1) != 0x0 && row == null && row2 != null) {
            b3 = true;
        }
        if ((this.typeMask & 0x2) != 0x0 && row != null && row2 != null) {
            b3 = true;
        }
        if ((this.typeMask & 0x4) != 0x0 && row != null && row2 == null) {
            b3 = true;
        }
        if (!b3) {
            return false;
        }
        final JdbcConnection connection = sessionLocal.createConnection(false);
        final boolean autoCommit = sessionLocal.getAutoCommit();
        final boolean setCommitOrRollbackDisabled = sessionLocal.setCommitOrRollbackDisabled(true);
        final Value lastIdentity = sessionLocal.getLastIdentity();
        try {
            sessionLocal.setAutoCommit(false);
            if (this.triggerCallback instanceof TriggerAdapter) {
                final JdbcResultSet set = (row != null) ? createResultSet(connection, table, row, false) : null;
                final JdbcResultSet set2 = (row2 != null) ? createResultSet(connection, table, row2, this.before) : null;
                try {
                    ((TriggerAdapter)this.triggerCallback).fire(connection, set, set2);
                }
                catch (final Throwable t) {
                    throw this.getErrorExecutingTrigger(t);
                }
                if (set2 != null) {
                    final Value[] updateRow = set2.getUpdateRow();
                    if (updateRow != null) {
                        boolean b4 = false;
                        for (int i = 0; i < updateRow.length; ++i) {
                            final Value value = updateRow[i];
                            if (value != null) {
                                b4 = true;
                                row2.setValue(i, value);
                            }
                        }
                        if (b4) {
                            table.convertUpdateRow(sessionLocal, row2, true);
                        }
                    }
                }
            }
            else {
                final Object[] convertToObjectList = convertToObjectList(row, connection);
                final Object[] convertToObjectList2 = convertToObjectList(row2, connection);
                final Object[] array = (Object[])((this.before && convertToObjectList2 != null) ? Arrays.copyOf(convertToObjectList2, convertToObjectList2.length) : null);
                try {
                    this.triggerCallback.fire(connection, convertToObjectList, convertToObjectList2);
                }
                catch (final Throwable t2) {
                    throw this.getErrorExecutingTrigger(t2);
                }
                if (array != null) {
                    boolean b5 = false;
                    for (int j = 0; j < convertToObjectList2.length; ++j) {
                        final Object o = convertToObjectList2[j];
                        if (o != array[j]) {
                            b5 = true;
                            row2.setValue(j, ValueToObjectConverter.objectToValue(sessionLocal, o, -1));
                        }
                    }
                    if (b5) {
                        table.convertUpdateRow(sessionLocal, row2, true);
                    }
                }
            }
        }
        catch (final Exception ex) {
            if (!this.onRollback) {
                throw DbException.convert(ex);
            }
        }
        finally {
            sessionLocal.setLastIdentity(lastIdentity);
            sessionLocal.setCommitOrRollbackDisabled(setCommitOrRollbackDisabled);
            sessionLocal.setAutoCommit(autoCommit);
        }
        return this.insteadOf;
    }
    
    private static JdbcResultSet createResultSet(final JdbcConnection jdbcConnection, final Table table, final Row row, final boolean b) throws SQLException {
        final SimpleResult simpleResult = new SimpleResult(table.getSchema().getName(), table.getName());
        for (final Column column : table.getColumns()) {
            simpleResult.addColumn(column.getName(), column.getType());
        }
        simpleResult.addRow(row.getValueList());
        simpleResult.addRow(row.getValueList());
        final JdbcResultSet set = new JdbcResultSet(jdbcConnection, null, null, simpleResult, -1, false, false, b);
        set.next();
        return set;
    }
    
    private DbException getErrorExecutingTrigger(final Throwable t) {
        if (t instanceof DbException) {
            return (DbException)t;
        }
        if (t instanceof SQLException) {
            return DbException.convert(t);
        }
        return DbException.get(90044, t, this.getName(), (this.triggerClassName != null) ? this.triggerClassName : "..source..", t.toString());
    }
    
    public int getTypeMask() {
        return this.typeMask;
    }
    
    public void setTypeMask(final int typeMask) {
        this.typeMask = typeMask;
    }
    
    public void setRowBased(final boolean rowBased) {
        this.rowBased = rowBased;
    }
    
    public boolean isRowBased() {
        return this.rowBased;
    }
    
    public void setQueueSize(final int queueSize) {
        this.queueSize = queueSize;
    }
    
    public int getQueueSize() {
        return this.queueSize;
    }
    
    public void setNoWait(final boolean noWait) {
        this.noWait = noWait;
    }
    
    public boolean isNoWait() {
        return this.noWait;
    }
    
    public void setOnRollback(final boolean onRollback) {
        this.onRollback = onRollback;
    }
    
    public boolean isOnRollback() {
        return this.onRollback;
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String str) {
        final StringBuilder sb = new StringBuilder("CREATE FORCE TRIGGER ");
        sb.append(str);
        if (this.insteadOf) {
            sb.append(" INSTEAD OF ");
        }
        else if (this.before) {
            sb.append(" BEFORE ");
        }
        else {
            sb.append(" AFTER ");
        }
        this.getTypeNameList(sb).append(" ON ");
        table.getSQL(sb, 0);
        if (this.rowBased) {
            sb.append(" FOR EACH ROW");
        }
        if (this.noWait) {
            sb.append(" NOWAIT");
        }
        else {
            sb.append(" QUEUE ").append(this.queueSize);
        }
        if (this.triggerClassName != null) {
            StringUtils.quoteStringSQL(sb.append(" CALL "), this.triggerClassName);
        }
        else {
            StringUtils.quoteStringSQL(sb.append(" AS "), this.triggerSource);
        }
        return sb.toString();
    }
    
    public StringBuilder getTypeNameList(final StringBuilder sb) {
        int n = 0;
        if ((this.typeMask & 0x1) != 0x0) {
            n = 1;
            sb.append("INSERT");
        }
        if ((this.typeMask & 0x2) != 0x0) {
            if (n != 0) {
                sb.append(", ");
            }
            n = 1;
            sb.append("UPDATE");
        }
        if ((this.typeMask & 0x4) != 0x0) {
            if (n != 0) {
                sb.append(", ");
            }
            n = 1;
            sb.append("DELETE");
        }
        if ((this.typeMask & 0x8) != 0x0) {
            if (n != 0) {
                sb.append(", ");
            }
            n = 1;
            sb.append("SELECT");
        }
        if (this.onRollback) {
            if (n != 0) {
                sb.append(", ");
            }
            sb.append("ROLLBACK");
        }
        return sb;
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQLForCopy(this.table, this.getSQL(0));
    }
    
    @Override
    public int getType() {
        return 4;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.table.removeTrigger(this);
        this.database.removeMeta(sessionLocal, this.getId());
        if (this.triggerCallback != null) {
            try {
                this.triggerCallback.remove();
            }
            catch (final SQLException ex) {
                throw DbException.convert(ex);
            }
        }
        this.table = null;
        this.triggerClassName = null;
        this.triggerSource = null;
        this.triggerCallback = null;
        this.invalidate();
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public boolean isBefore() {
        return this.before;
    }
    
    public String getTriggerClassName() {
        return this.triggerClassName;
    }
    
    public String getTriggerSource() {
        return this.triggerSource;
    }
    
    public void close() throws SQLException {
        if (this.triggerCallback != null) {
            this.triggerCallback.close();
        }
    }
    
    public boolean isSelectTrigger() {
        return (this.typeMask & 0x8) != 0x0;
    }
}
