// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.InSubQuery;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.CloseableIterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.GenericRawResults;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.Raw;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.Not;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.IsNotNull;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.IsNull;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.Exists;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.In;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.SimpleComparison;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.Between;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.ManyClause;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.NeedsFutureClause;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.Clause;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;

public class Where<T, ID>
{
    private static final int CLAUSE_STACK_START_SIZE = 4;
    private final TableInfo<T, ID> tableInfo;
    private final StatementBuilder<T, ID> statementBuilder;
    private final FieldType idFieldType;
    private final String idColumnName;
    private final DatabaseType databaseType;
    private Clause[] clauseStack;
    private int clauseStackLevel;
    private NeedsFutureClause needsFuture;
    
    protected Where(final TableInfo<T, ID> tableInfo, final StatementBuilder<T, ID> statementBuilder, final DatabaseType databaseType) {
        this.clauseStack = new Clause[4];
        this.needsFuture = null;
        this.tableInfo = tableInfo;
        this.statementBuilder = statementBuilder;
        this.idFieldType = tableInfo.getIdField();
        if (this.idFieldType == null) {
            this.idColumnName = null;
        }
        else {
            this.idColumnName = this.idFieldType.getColumnName();
        }
        this.databaseType = databaseType;
    }
    
    public Where<T, ID> and() {
        final ManyClause clause = new ManyClause(this.pop("AND"), ManyClause.Operation.AND);
        this.push(clause);
        this.addNeedsFuture(clause);
        return this;
    }
    
    public Where<T, ID> and(final Where<T, ID> first, final Where<T, ID> second) {
        final Clause secondClause = this.pop("AND");
        final Clause firstClause = this.pop("AND");
        this.addClause(new ManyClause(firstClause, secondClause, null, ManyClause.Operation.AND));
        return this;
    }
    
    public Where<T, ID> and(final Where<T, ID> first, final Where<T, ID> second, final Where<T, ID>... others) {
        final Clause[] clauses = this.buildClauseArray(others, "AND");
        final Clause secondClause = this.pop("AND");
        final Clause firstClause = this.pop("AND");
        this.addClause(new ManyClause(firstClause, secondClause, clauses, ManyClause.Operation.AND));
        return this;
    }
    
    public Where<T, ID> and(final int numClauses) {
        if (numClauses == 0) {
            throw new IllegalArgumentException("Must have at least one clause in and(numClauses)");
        }
        final Clause[] clauses = new Clause[numClauses];
        for (int i = numClauses - 1; i >= 0; --i) {
            clauses[i] = this.pop("AND");
        }
        this.addClause(new ManyClause(clauses, ManyClause.Operation.AND));
        return this;
    }
    
    public Where<T, ID> between(final String columnName, final Object low, final Object high) throws SQLException {
        this.addClause(new Between(columnName, this.findColumnFieldType(columnName), low, high));
        return this;
    }
    
    public Where<T, ID> eq(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, "="));
        return this;
    }
    
    public Where<T, ID> ge(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, ">="));
        return this;
    }
    
    public Where<T, ID> gt(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, ">"));
        return this;
    }
    
    public Where<T, ID> in(final String columnName, final Iterable<?> objects) throws SQLException {
        this.addClause(new In(columnName, this.findColumnFieldType(columnName), objects, true));
        return this;
    }
    
    public Where<T, ID> notIn(final String columnName, final Iterable<?> objects) throws SQLException {
        this.addClause(new In(columnName, this.findColumnFieldType(columnName), objects, false));
        return this;
    }
    
    public Where<T, ID> in(final String columnName, final Object... objects) throws SQLException {
        return this.in(true, columnName, objects);
    }
    
    public Where<T, ID> notIn(final String columnName, final Object... objects) throws SQLException {
        return this.in(false, columnName, objects);
    }
    
    public Where<T, ID> in(final String columnName, final QueryBuilder<?, ?> subQueryBuilder) throws SQLException {
        return this.in(true, columnName, subQueryBuilder);
    }
    
    public Where<T, ID> notIn(final String columnName, final QueryBuilder<?, ?> subQueryBuilder) throws SQLException {
        return this.in(false, columnName, subQueryBuilder);
    }
    
    public Where<T, ID> exists(final QueryBuilder<?, ?> subQueryBuilder) {
        subQueryBuilder.enableInnerQuery();
        this.addClause(new Exists(new QueryBuilder.InternalQueryBuilderWrapper(subQueryBuilder)));
        return this;
    }
    
    public Where<T, ID> isNull(final String columnName) throws SQLException {
        this.addClause(new IsNull(columnName, this.findColumnFieldType(columnName)));
        return this;
    }
    
    public Where<T, ID> isNotNull(final String columnName) throws SQLException {
        this.addClause(new IsNotNull(columnName, this.findColumnFieldType(columnName)));
        return this;
    }
    
    public Where<T, ID> le(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, "<="));
        return this;
    }
    
    public Where<T, ID> lt(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, "<"));
        return this;
    }
    
    public Where<T, ID> like(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, "LIKE"));
        return this;
    }
    
    public Where<T, ID> ne(final String columnName, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, "<>"));
        return this;
    }
    
    public Where<T, ID> not() {
        final Not not = new Not();
        this.addClause(not);
        this.addNeedsFuture(not);
        return this;
    }
    
    public Where<T, ID> not(final Where<T, ID> comparison) {
        this.addClause(new Not(this.pop("NOT")));
        return this;
    }
    
    public Where<T, ID> or() {
        final ManyClause clause = new ManyClause(this.pop("OR"), ManyClause.Operation.OR);
        this.push(clause);
        this.addNeedsFuture(clause);
        return this;
    }
    
    public Where<T, ID> or(final Where<T, ID> left, final Where<T, ID> right) {
        final Clause secondClause = this.pop("OR");
        final Clause firstClause = this.pop("OR");
        this.addClause(new ManyClause(firstClause, secondClause, null, ManyClause.Operation.OR));
        return this;
    }
    
    public Where<T, ID> or(final Where<T, ID> left, final Where<T, ID> right, final Where<T, ID>... others) {
        final Clause[] clauses = this.buildClauseArray(others, "OR");
        final Clause secondClause = this.pop("OR");
        final Clause firstClause = this.pop("OR");
        this.addClause(new ManyClause(firstClause, secondClause, clauses, ManyClause.Operation.OR));
        return this;
    }
    
    public Where<T, ID> or(final int numClauses) {
        if (numClauses == 0) {
            throw new IllegalArgumentException("Must have at least one clause in or(numClauses)");
        }
        final Clause[] clauses = new Clause[numClauses];
        for (int i = numClauses - 1; i >= 0; --i) {
            clauses[i] = this.pop("OR");
        }
        this.addClause(new ManyClause(clauses, ManyClause.Operation.OR));
        return this;
    }
    
    public Where<T, ID> idEq(final ID id) throws SQLException {
        if (this.idColumnName == null) {
            throw new SQLException("Object has no id column specified");
        }
        this.addClause(new SimpleComparison(this.idColumnName, this.idFieldType, id, "="));
        return this;
    }
    
    public <OD> Where<T, ID> idEq(final Dao<OD, ?> dataDao, final OD data) throws SQLException {
        if (this.idColumnName == null) {
            throw new SQLException("Object has no id column specified");
        }
        this.addClause(new SimpleComparison(this.idColumnName, this.idFieldType, dataDao.extractId(data), "="));
        return this;
    }
    
    public Where<T, ID> raw(final String rawStatement, final ArgumentHolder... args) {
        for (final ArgumentHolder arg : args) {
            final String columnName = arg.getColumnName();
            if (columnName == null) {
                if (arg.getSqlType() == null) {
                    throw new IllegalArgumentException("Either the column name or SqlType must be set on each argument");
                }
            }
            else {
                arg.setMetaInfo(this.findColumnFieldType(columnName));
            }
        }
        this.addClause(new Raw(rawStatement, args));
        return this;
    }
    
    public Where<T, ID> rawComparison(final String columnName, final String rawOperator, final Object value) throws SQLException {
        this.addClause(new SimpleComparison(columnName, this.findColumnFieldType(columnName), value, rawOperator));
        return this;
    }
    
    public PreparedQuery<T> prepare() throws SQLException {
        return this.statementBuilder.prepareStatement(null, false);
    }
    
    public List<T> query() throws SQLException {
        return this.checkQueryBuilderMethod("query()").query();
    }
    
    public GenericRawResults<String[]> queryRaw() throws SQLException {
        return this.checkQueryBuilderMethod("queryRaw()").queryRaw();
    }
    
    public T queryForFirst() throws SQLException {
        return this.checkQueryBuilderMethod("queryForFirst()").queryForFirst();
    }
    
    public String[] queryRawFirst() throws SQLException {
        return this.checkQueryBuilderMethod("queryRawFirst()").queryRawFirst();
    }
    
    public long countOf() throws SQLException {
        return this.checkQueryBuilderMethod("countOf()").countOf();
    }
    
    public CloseableIterator<T> iterator() throws SQLException {
        return this.checkQueryBuilderMethod("iterator()").iterator();
    }
    
    public Where<T, ID> reset() {
        for (int i = 0; i < this.clauseStackLevel; ++i) {
            this.clauseStack[i] = null;
        }
        this.clauseStackLevel = 0;
        return this;
    }
    
    public String getStatement() throws SQLException {
        final StringBuilder sb = new StringBuilder();
        this.appendSql(null, sb, new ArrayList<ArgumentHolder>());
        return sb.toString();
    }
    
    public QueryBuilder<T, ID> queryBuilder() throws SQLException {
        if (this.statementBuilder instanceof QueryBuilder) {
            return (QueryBuilder)this.statementBuilder;
        }
        throw new SQLException("Cannot cast " + this.statementBuilder.getType() + " to QueryBuilder");
    }
    
    void appendSql(final String tableName, final StringBuilder sb, final List<ArgumentHolder> columnArgList) throws SQLException {
        if (this.clauseStackLevel == 0) {
            throw new IllegalStateException("No where clauses defined.  Did you miss a where operation?");
        }
        if (this.clauseStackLevel != 1) {
            throw new IllegalStateException("Both the \"left-hand\" and \"right-hand\" clauses have been defined.  Did you miss an AND or OR?");
        }
        if (this.needsFuture != null) {
            throw new IllegalStateException("The SQL statement has not been finished since there are previous operations still waiting for clauses.");
        }
        this.peek().appendSql(this.databaseType, tableName, sb, columnArgList, null);
    }
    
    @Override
    public String toString() {
        if (this.clauseStackLevel == 0) {
            return "empty where clause";
        }
        final Clause clause = this.peek();
        return "where clause: " + clause;
    }
    
    private QueryBuilder<T, ID> checkQueryBuilderMethod(final String methodName) throws SQLException {
        if (this.statementBuilder instanceof QueryBuilder) {
            return (QueryBuilder)this.statementBuilder;
        }
        throw new SQLException("Cannot call " + methodName + " on a statement of type " + this.statementBuilder.getType());
    }
    
    private Where<T, ID> in(final boolean in, final String columnName, final Object... objects) throws SQLException {
        if (objects.length == 1) {
            if (objects[0].getClass().isArray()) {
                throw new IllegalArgumentException("Object argument to " + (in ? "IN" : "notId") + " seems to be an array within an array");
            }
            if (objects[0] instanceof Where) {
                throw new IllegalArgumentException("Object argument to " + (in ? "IN" : "notId") + " seems to be a Where object, did you mean the QueryBuilder?");
            }
            if (objects[0] instanceof PreparedStmt) {
                throw new IllegalArgumentException("Object argument to " + (in ? "IN" : "notId") + " seems to be a prepared statement, did you mean the QueryBuilder?");
            }
        }
        this.addClause(new In(columnName, this.findColumnFieldType(columnName), objects, in));
        return this;
    }
    
    private Where<T, ID> in(final boolean in, final String columnName, final QueryBuilder<?, ?> subQueryBuilder) throws SQLException {
        if (subQueryBuilder.getSelectColumnCount() == 1) {
            subQueryBuilder.enableInnerQuery();
            this.addClause(new InSubQuery(columnName, this.findColumnFieldType(columnName), new QueryBuilder.InternalQueryBuilderWrapper(subQueryBuilder), in));
            return this;
        }
        if (subQueryBuilder.getSelectColumnCount() == 0) {
            throw new SQLException("Inner query must have only 1 select column specified instead of *");
        }
        throw new SQLException("Inner query must have only 1 select column specified instead of " + subQueryBuilder.getSelectColumnCount() + ": " + subQueryBuilder.getSelectColumnsAsString());
    }
    
    private Clause[] buildClauseArray(final Where<T, ID>[] others, final String label) {
        if (others == null || others.length == 0) {
            return null;
        }
        final Clause[] clauses = new Clause[others.length];
        for (int i = others.length - 1; i >= 0; --i) {
            clauses[i] = this.pop(label);
        }
        return clauses;
    }
    
    private void addNeedsFuture(final NeedsFutureClause clause) {
        if (this.needsFuture != null) {
            throw new IllegalStateException(this.needsFuture + " is already waiting for a future clause, can't add: " + clause);
        }
        this.needsFuture = clause;
    }
    
    private void addClause(final Clause clause) {
        if (this.needsFuture == null) {
            this.push(clause);
        }
        else {
            this.needsFuture.setMissingClause(clause);
            this.needsFuture = null;
        }
    }
    
    private FieldType findColumnFieldType(final String columnName) {
        return this.tableInfo.getFieldTypeByColumnName(columnName);
    }
    
    private void push(final Clause clause) {
        if (this.clauseStackLevel == this.clauseStack.length) {
            final Clause[] newStack = new Clause[this.clauseStackLevel * 2];
            for (int i = 0; i < this.clauseStackLevel; ++i) {
                newStack[i] = this.clauseStack[i];
                this.clauseStack[i] = null;
            }
            this.clauseStack = newStack;
        }
        this.clauseStack[this.clauseStackLevel++] = clause;
    }
    
    private Clause pop(final String label) {
        if (this.clauseStackLevel == 0) {
            throw new IllegalStateException("Expecting there to be a clause already defined for '" + label + "' operation");
        }
        final Clause[] clauseStack = this.clauseStack;
        final int clauseStackLevel = this.clauseStackLevel - 1;
        this.clauseStackLevel = clauseStackLevel;
        final Clause clause = clauseStack[clauseStackLevel];
        this.clauseStack[this.clauseStackLevel] = null;
        return clause;
    }
    
    private Clause peek() {
        return this.clauseStack[this.clauseStackLevel - 1];
    }
}
