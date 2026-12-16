// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.index.QueryExpressionIndex;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class TableView extends QueryExpressionTable
{
    private String querySQL;
    private Column[] columnTemplates;
    private boolean allowRecursive;
    private DbException createException;
    private ResultInterface recursiveResult;
    private boolean isRecursiveQueryDetected;
    private boolean isTableExpression;
    
    public TableView(final Schema schema, final int n, final String s, final String s2, final ArrayList<Parameter> list, final Column[] array, final SessionLocal sessionLocal, final boolean b, final boolean b2, final boolean b3, final boolean temporary) {
        super(schema, n, s);
        this.setTemporary(temporary);
        this.init(s2, list, array, sessionLocal, b, b2, b3);
    }
    
    public void replace(final String s, final Column[] array, final SessionLocal sessionLocal, final boolean b, final boolean b2, final boolean b3) {
        final String querySQL = this.querySQL;
        final Column[] columnTemplates = this.columnTemplates;
        final boolean allowRecursive = this.allowRecursive;
        this.init(s, null, array, sessionLocal, b, b3, this.isTableExpression);
        final DbException recompile = this.recompile(sessionLocal, b2, true);
        if (recompile != null) {
            this.init(querySQL, null, columnTemplates, sessionLocal, allowRecursive, b3, this.isTableExpression);
            this.recompile(sessionLocal, true, false);
            throw recompile;
        }
    }
    
    private synchronized void init(final String querySQL, final ArrayList<Parameter> list, final Column[] columnTemplates, final SessionLocal sessionLocal, final boolean allowRecursive, final boolean b, final boolean isTableExpression) {
        this.querySQL = querySQL;
        this.columnTemplates = columnTemplates;
        this.allowRecursive = allowRecursive;
        this.isRecursiveQueryDetected = false;
        this.isTableExpression = isTableExpression;
        this.index = new QueryExpressionIndex(this, querySQL, list, allowRecursive);
        this.initColumnsAndTables(sessionLocal, b);
    }
    
    private Query compileViewQuery(final SessionLocal sessionLocal, final String s, final boolean b) {
        sessionLocal.setParsingCreateView(true);
        Prepared prepare;
        try {
            prepare = sessionLocal.prepare(s, false, b);
        }
        finally {
            sessionLocal.setParsingCreateView(false);
        }
        if (!(prepare instanceof Query)) {
            throw DbException.getSyntaxError(s, 0);
        }
        final Query query = (Query)prepare;
        if (this.isTableExpression && this.allowRecursive) {
            query.setNeverLazy(true);
        }
        return query;
    }
    
    public synchronized DbException recompile(final SessionLocal sessionLocal, final boolean b, final boolean b2) {
        try {
            this.compileViewQuery(sessionLocal, this.querySQL, false);
        }
        catch (final DbException ex) {
            if (!b) {
                return ex;
            }
        }
        final ArrayList list = new ArrayList(this.getDependentViews());
        this.initColumnsAndTables(sessionLocal, false);
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            final DbException recompile = ((TableView)iterator.next()).recompile(sessionLocal, b, false);
            if (recompile != null && !b) {
                return recompile;
            }
        }
        if (b2) {
            clearIndexCaches(this.database);
        }
        return b ? null : this.createException;
    }
    
    private void initColumnsAndTables(final SessionLocal sessionLocal, final boolean b) {
        this.removeCurrentViewFromOtherTables();
        this.setTableExpression(this.isTableExpression);
        Column[] initColumns;
        try {
            final Query compileViewQuery = this.compileViewQuery(sessionLocal, this.querySQL, b);
            this.querySQL = compileViewQuery.getPlanSQL(0);
            this.tables = new ArrayList<Table>(compileViewQuery.getTables());
            initColumns = this.initColumns(sessionLocal, this.columnTemplates, compileViewQuery, false);
            this.createException = null;
            this.viewQuery = compileViewQuery;
        }
        catch (final DbException createException) {
            if (createException.getErrorCode() == 90156) {
                throw createException;
            }
            createException.addSQL(this.getCreateSQL());
            this.createException = createException;
            if (this.isRecursiveQueryExceptionDetected(this.createException)) {
                this.isRecursiveQueryDetected = true;
            }
            this.tables = Utils.newSmallArrayList();
            initColumns = new Column[0];
            if (this.allowRecursive && this.columnTemplates != null) {
                initColumns = new Column[this.columnTemplates.length];
                for (int i = 0; i < this.columnTemplates.length; ++i) {
                    initColumns[i] = this.columnTemplates[i].getClone();
                }
                this.index.setRecursive(true);
                this.createException = null;
            }
        }
        this.setColumns(initColumns);
        if (this.getId() != 0) {
            this.addDependentViewToTables();
        }
    }
    
    public boolean isInvalid() {
        return this.createException != null;
    }
    
    @Override
    public Query getTopQuery() {
        return null;
    }
    
    @Override
    public String getDropSQL() {
        return this.getSQL(new StringBuilder("DROP VIEW IF EXISTS "), 0).append(" CASCADE").toString();
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String s) {
        return this.getCreateSQL(false, true, s);
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQL(false, true);
    }
    
    public String getCreateSQL(final boolean b, final boolean b2) {
        return this.getCreateSQL(b, b2, this.getSQL(0));
    }
    
    private String getCreateSQL(final boolean b, final boolean b2, final String str) {
        final StringBuilder sb = new StringBuilder("CREATE ");
        if (b) {
            sb.append("OR REPLACE ");
        }
        if (b2) {
            sb.append("FORCE ");
        }
        sb.append("VIEW ");
        if (this.isTableExpression) {
            sb.append("TABLE_EXPRESSION ");
        }
        sb.append(str);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        if (this.columns != null && this.columns.length > 0) {
            sb.append('(');
            Column.writeColumns(sb, this.columns, 0);
            sb.append(')');
        }
        else if (this.columnTemplates != null) {
            sb.append('(');
            Column.writeColumns(sb, this.columnTemplates, 0);
            sb.append(')');
        }
        return sb.append(" AS\n").append(this.querySQL).toString();
    }
    
    @Override
    public boolean canDrop() {
        return true;
    }
    
    @Override
    public TableType getTableType() {
        return TableType.VIEW;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.removeCurrentViewFromOtherTables();
        super.removeChildrenAndResources(sessionLocal);
        this.database.removeMeta(sessionLocal, this.getId());
        this.querySQL = null;
        this.index = null;
        clearIndexCaches(this.database);
        this.invalidate();
    }
    
    public static void clearIndexCaches(final Database database) {
        final SessionLocal[] sessions = database.getSessions(true);
        for (int length = sessions.length, i = 0; i < length; ++i) {
            sessions[i].clearViewIndexCache();
        }
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if (this.isTemporary() && this.querySQL != null) {
            sb.append("(\n");
            return StringUtils.indent(sb, this.querySQL, 4, true).append(')');
        }
        return super.getSQL(sb, n);
    }
    
    public String getQuerySQL() {
        return this.querySQL;
    }
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        if (this.createException != null) {
            throw DbException.get(90109, this.createException, this.getTraceSQL(), this.createException.getMessage());
        }
        return super.getScanIndex(sessionLocal, array, array2, n, sortOrder, allColumnsForPlan);
    }
    
    @Override
    public long getMaxDataModificationId() {
        if (this.createException != null || this.viewQuery == null) {
            return Long.MAX_VALUE;
        }
        return super.getMaxDataModificationId();
    }
    
    private void removeCurrentViewFromOtherTables() {
        if (this.tables != null) {
            final Iterator<Table> iterator = this.tables.iterator();
            while (iterator.hasNext()) {
                iterator.next().removeDependentView(this);
            }
            this.tables.clear();
        }
    }
    
    private void addDependentViewToTables() {
        final Iterator<Table> iterator = this.tables.iterator();
        while (iterator.hasNext()) {
            iterator.next().addDependentView(this);
        }
    }
    
    public boolean isRecursive() {
        return this.allowRecursive;
    }
    
    @Override
    public boolean isDeterministic() {
        return !this.allowRecursive && this.viewQuery != null && super.isDeterministic();
    }
    
    public void setRecursiveResult(final ResultInterface recursiveResult) {
        if (this.recursiveResult != null) {
            this.recursiveResult.close();
        }
        this.recursiveResult = recursiveResult;
    }
    
    public ResultInterface getRecursiveResult() {
        return this.recursiveResult;
    }
    
    public boolean isRecursiveQueryDetected() {
        return this.isRecursiveQueryDetected;
    }
    
    private boolean isRecursiveQueryExceptionDetected(final DbException ex) {
        if (ex == null) {
            return false;
        }
        final int errorCode = ex.getErrorCode();
        return (errorCode == 42102 || errorCode == 42104 || errorCode == 42103) && ex.getMessage().contains("\"" + this.getName() + "\"");
    }
    
    public List<Table> getTables() {
        return this.tables;
    }
    
    public static TableView createTableViewMaybeRecursive(final Schema schema, final int n, final String s, final String s2, final ArrayList<Parameter> list, final Column[] a, final SessionLocal session, final boolean b, final boolean b2, final boolean b3, final Database database) {
        final Table shadowTableForRecursiveTableExpression = createShadowTableForRecursiveTableExpression(b3, session, s, schema, Arrays.asList(a), database);
        final String[] array = { null };
        final ArrayList list2 = new ArrayList();
        for (int length = a.length, i = 0; i < length; ++i) {
            list2.add(a[i].getName());
        }
        List<Column> queryColumnTemplateList;
        try {
            final Prepared prepare = session.prepare(s2, false, false);
            if (!b3) {
                prepare.setSession(session);
            }
            queryColumnTemplateList = QueryExpressionTable.createQueryColumnTemplateList(list2.toArray(new String[1]), (Query)prepare, array);
        }
        finally {
            destroyShadowTableForRecursiveExpression(b3, session, shadowTableForRecursiveTableExpression);
        }
        TableView tableView = new TableView(schema, n, s, s2, list, queryColumnTemplateList.toArray(a), session, true, b, b2, b3);
        if (!tableView.isRecursiveQueryDetected()) {
            if (!b3) {
                database.addSchemaObject(session, tableView);
                tableView.lock(session, 2);
                session.getDatabase().removeSchemaObject(session, tableView);
                tableView.removeChildrenAndResources(session);
            }
            else {
                session.removeLocalTempTable(tableView);
            }
            tableView = new TableView(schema, n, s, s2, list, a, session, false, b, b2, b3);
        }
        return tableView;
    }
    
    public static Table createShadowTableForRecursiveTableExpression(final boolean temporary, final SessionLocal session, final String tableName, final Schema schema, final List<Column> c, final Database database) {
        final CreateTableData createTableData = new CreateTableData();
        createTableData.id = database.allocateObjectId();
        createTableData.columns = new ArrayList<Column>(c);
        createTableData.tableName = tableName;
        createTableData.temporary = temporary;
        createTableData.persistData = true;
        createTableData.persistIndexes = !temporary;
        createTableData.session = session;
        final Table table = schema.createTable(createTableData);
        if (!temporary) {
            database.unlockMeta(session);
            synchronized (session) {
                database.addSchemaObject(session, table);
            }
        }
        else {
            session.addLocalTempTable(table);
        }
        return table;
    }
    
    public static void destroyShadowTableForRecursiveExpression(final boolean b, final SessionLocal sessionLocal, final Table table) {
        if (table != null) {
            if (!b) {
                table.lock(sessionLocal, 2);
                sessionLocal.getDatabase().removeSchemaObject(sessionLocal, table);
            }
            else {
                sessionLocal.removeLocalTempTable(table);
            }
            sessionLocal.getDatabase().unlockMeta(sessionLocal);
        }
    }
}
