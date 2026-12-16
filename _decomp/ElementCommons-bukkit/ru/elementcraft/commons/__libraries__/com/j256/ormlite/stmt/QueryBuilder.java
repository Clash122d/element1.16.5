// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.CloseableIterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.GenericRawResults;
import java.util.Iterator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.OrderBy;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt.query.ColumnNameOrRawSql;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class QueryBuilder<T, ID> extends StatementBuilder<T, ID>
{
    private final FieldType idField;
    private FieldType[] resultFieldTypes;
    private boolean distinct;
    private boolean selectIdColumn;
    private List<ColumnNameOrRawSql> selectList;
    private List<OrderBy> orderByList;
    private List<ColumnNameOrRawSql> groupByList;
    private boolean isInnerQuery;
    private String alias;
    private String countOfQuery;
    private String having;
    private Long limit;
    private Long offset;
    private List<JoinInfo> joinList;
    
    public QueryBuilder(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final Dao<T, ID> dao) {
        super(databaseType, tableInfo, dao, StatementType.SELECT);
        this.idField = tableInfo.getIdField();
        this.selectIdColumn = (this.idField != null);
    }
    
    void enableInnerQuery() {
        this.isInnerQuery = true;
    }
    
    int getSelectColumnCount() {
        if (this.countOfQuery != null) {
            return 1;
        }
        if (this.selectList == null) {
            return 0;
        }
        return this.selectList.size();
    }
    
    String getSelectColumnsAsString() {
        if (this.countOfQuery != null) {
            return "COUNT(" + this.countOfQuery + ")";
        }
        if (this.selectList == null) {
            return "";
        }
        return this.selectList.toString();
    }
    
    public PreparedQuery<T> prepare() throws SQLException {
        final boolean cacheStore = this.selectList == null;
        return super.prepareStatement(this.limit, cacheStore);
    }
    
    public QueryBuilder<T, ID> selectColumns(final String... columns) {
        for (final String column : columns) {
            this.addSelectColumnToList(column);
        }
        return this;
    }
    
    public QueryBuilder<T, ID> selectColumns(final Iterable<String> columns) {
        for (final String column : columns) {
            this.addSelectColumnToList(column);
        }
        return this;
    }
    
    public QueryBuilder<T, ID> selectRaw(final String... columns) {
        for (final String column : columns) {
            this.addSelectToList(ColumnNameOrRawSql.withRawSql(column));
        }
        return this;
    }
    
    public QueryBuilder<T, ID> groupBy(final String columnName) {
        final FieldType fieldType = this.verifyColumnName(columnName);
        if (fieldType.isForeignCollection()) {
            throw new IllegalArgumentException("Can't groupBy foreign collection field: " + columnName);
        }
        this.addGroupBy(ColumnNameOrRawSql.withColumnName(columnName));
        return this;
    }
    
    public QueryBuilder<T, ID> groupByRaw(final String rawSql) {
        this.addGroupBy(ColumnNameOrRawSql.withRawSql(rawSql));
        return this;
    }
    
    public QueryBuilder<T, ID> orderBy(final String columnName, final boolean ascending) {
        final FieldType fieldType = this.verifyColumnName(columnName);
        if (fieldType.isForeignCollection()) {
            throw new IllegalArgumentException("Can't orderBy foreign collection field: " + columnName);
        }
        this.addOrderBy(new OrderBy(columnName, ascending));
        return this;
    }
    
    public QueryBuilder<T, ID> orderByNullsFirst(final String columnName, final boolean ascending) {
        this.addOrderBy(new OrderBy(columnName, ascending, true));
        return this;
    }
    
    public QueryBuilder<T, ID> orderByNullsLast(final String columnName, final boolean ascending) {
        this.addOrderBy(new OrderBy(columnName, ascending, false));
        return this;
    }
    
    public QueryBuilder<T, ID> orderByRaw(final String rawSql) {
        this.addOrderBy(new OrderBy(rawSql, null));
        return this;
    }
    
    public QueryBuilder<T, ID> orderByRaw(final String rawSql, final ArgumentHolder... args) {
        this.addOrderBy(new OrderBy(rawSql, args));
        return this;
    }
    
    public QueryBuilder<T, ID> distinct() {
        this.distinct = true;
        this.selectIdColumn = false;
        return this;
    }
    
    public QueryBuilder<T, ID> limit(final Long maxRows) {
        this.limit = maxRows;
        return this;
    }
    
    public QueryBuilder<T, ID> offset(final Long startRow) throws SQLException {
        if (this.databaseType.isOffsetSqlSupported()) {
            this.offset = startRow;
            return this;
        }
        throw new SQLException("Offset is not supported by this database");
    }
    
    public QueryBuilder<T, ID> setCountOf(final boolean countOf) {
        return this.setCountOf("*");
    }
    
    public QueryBuilder<T, ID> setCountOf(final String countOfQuery) {
        this.countOfQuery = countOfQuery;
        return this;
    }
    
    public QueryBuilder<T, ID> having(final String having) {
        this.having = having;
        return this;
    }
    
    public QueryBuilder<T, ID> join(final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        this.addJoinInfo(JoinType.INNER, null, null, joinedQueryBuilder, JoinWhereOperation.AND);
        return this;
    }
    
    public QueryBuilder<T, ID> join(final QueryBuilder<?, ?> joinedQueryBuilder, final JoinType type, final JoinWhereOperation operation) throws SQLException {
        this.addJoinInfo(type, null, null, joinedQueryBuilder, operation);
        return this;
    }
    
    public QueryBuilder<T, ID> joinOr(final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        this.addJoinInfo(JoinType.INNER, null, null, joinedQueryBuilder, JoinWhereOperation.OR);
        return this;
    }
    
    public QueryBuilder<T, ID> leftJoin(final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        this.addJoinInfo(JoinType.LEFT, null, null, joinedQueryBuilder, JoinWhereOperation.AND);
        return this;
    }
    
    public QueryBuilder<T, ID> leftJoinOr(final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        this.addJoinInfo(JoinType.LEFT, null, null, joinedQueryBuilder, JoinWhereOperation.OR);
        return this;
    }
    
    public QueryBuilder<T, ID> join(final String localColumnName, final String joinedColumnName, final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        this.addJoinInfo(JoinType.INNER, localColumnName, joinedColumnName, joinedQueryBuilder, JoinWhereOperation.AND);
        return this;
    }
    
    public QueryBuilder<T, ID> join(final String localColumnName, final String joinedColumnName, final QueryBuilder<?, ?> joinedQueryBuilder, final JoinType type, final JoinWhereOperation operation) throws SQLException {
        this.addJoinInfo(type, localColumnName, joinedColumnName, joinedQueryBuilder, operation);
        return this;
    }
    
    public List<T> query() throws SQLException {
        return this.dao.query(this.prepare());
    }
    
    public GenericRawResults<String[]> queryRaw() throws SQLException {
        return this.dao.queryRaw(this.prepareStatementString(), new String[0]);
    }
    
    public T queryForFirst() throws SQLException {
        return this.dao.queryForFirst(this.prepare());
    }
    
    public String[] queryRawFirst() throws SQLException {
        return this.dao.queryRaw(this.prepareStatementString(), new String[0]).getFirstResult();
    }
    
    public CloseableIterator<T> iterator() throws SQLException {
        return this.dao.iterator(this.prepare());
    }
    
    public long countOf() throws SQLException {
        final String countOfQuerySave = this.countOfQuery;
        try {
            this.setCountOf(true);
            return this.dao.countOf(this.prepare());
        }
        finally {
            this.setCountOf(countOfQuerySave);
        }
    }
    
    public long countOf(final String countOfQuery) throws SQLException {
        final String countOfQuerySave = this.countOfQuery;
        try {
            this.setCountOf(countOfQuery);
            return this.dao.countOf(this.prepare());
        }
        finally {
            this.setCountOf(countOfQuerySave);
        }
    }
    
    public QueryBuilder<T, ID> setAlias(final String alias) {
        this.alias = alias;
        return this;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.distinct = false;
        this.selectIdColumn = (this.idField != null);
        if (this.selectList != null) {
            this.selectList.clear();
            this.selectList = null;
        }
        if (this.orderByList != null) {
            this.orderByList.clear();
            this.orderByList = null;
        }
        if (this.groupByList != null) {
            this.groupByList.clear();
            this.groupByList = null;
        }
        this.isInnerQuery = false;
        this.countOfQuery = null;
        this.having = null;
        this.limit = null;
        this.offset = null;
        if (this.joinList != null) {
            this.joinList.clear();
            this.joinList = null;
        }
        this.addTableName = false;
        this.alias = null;
    }
    
    @Override
    protected void appendStatementStart(final StringBuilder sb, final List<ArgumentHolder> argList) {
        if (this.joinList == null) {
            this.setAddTableName(false);
        }
        else {
            this.setAddTableName(true);
        }
        sb.append("SELECT ");
        if (this.databaseType.isLimitAfterSelect()) {
            this.appendLimit(sb);
        }
        if (this.distinct) {
            sb.append("DISTINCT ");
        }
        if (this.countOfQuery == null) {
            this.appendSelects(sb);
        }
        else {
            this.type = StatementType.SELECT_LONG;
            sb.append("COUNT(").append(this.countOfQuery).append(") ");
        }
        sb.append("FROM ");
        if (this.tableInfo.getSchemaName() != null && this.tableInfo.getSchemaName().length() > 0) {
            this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getSchemaName());
            sb.append('.');
        }
        this.databaseType.appendEscapedEntityName(sb, this.tableName);
        if (this.alias != null) {
            this.appendAlias(sb);
        }
        sb.append(' ');
        if (this.joinList != null) {
            this.appendJoinSql(sb);
        }
    }
    
    @Override
    protected FieldType[] getResultFieldTypes() {
        return this.resultFieldTypes;
    }
    
    @Override
    protected boolean appendWhereStatement(final StringBuilder sb, final List<ArgumentHolder> argList, WhereOperation operation) throws SQLException {
        boolean first = operation == WhereOperation.FIRST;
        if (this.where != null) {
            first = super.appendWhereStatement(sb, argList, operation);
        }
        if (this.joinList != null) {
            for (final JoinInfo joinInfo : this.joinList) {
                if (first) {
                    operation = WhereOperation.FIRST;
                }
                else {
                    operation = joinInfo.operation.whereOperation;
                }
                first = joinInfo.queryBuilder.appendWhereStatement(sb, argList, operation);
            }
        }
        return first;
    }
    
    @Override
    protected void appendStatementEnd(final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
        this.maybeAppendGroupBys(sb, true);
        this.maybeAppendHaving(sb);
        this.maybeAppendOrderBys(sb, argList, true);
        if (!this.databaseType.isLimitAfterSelect()) {
            this.appendLimit(sb);
        }
        this.appendOffset(sb);
        this.setAddTableName(false);
    }
    
    @Override
    protected boolean shouldPrependTableNameToColumns() {
        return this.joinList != null;
    }
    
    protected void appendTableQualifier(final StringBuilder sb) {
        if (this.tableInfo.getSchemaName() != null && this.tableInfo.getSchemaName().length() > 0) {
            this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getSchemaName());
            sb.append('.');
        }
        this.databaseType.appendEscapedEntityName(sb, this.getTableName());
    }
    
    @Override
    protected String getTableName() {
        return (this.alias == null) ? this.tableName : this.alias;
    }
    
    private void addOrderBy(final OrderBy orderBy) {
        if (this.orderByList == null) {
            this.orderByList = new ArrayList<OrderBy>();
        }
        this.orderByList.add(orderBy);
    }
    
    private void addGroupBy(final ColumnNameOrRawSql groupBy) {
        if (this.groupByList == null) {
            this.groupByList = new ArrayList<ColumnNameOrRawSql>();
        }
        this.groupByList.add(groupBy);
        this.selectIdColumn = false;
    }
    
    private void setAddTableName(final boolean addTableName) {
        this.addTableName = addTableName;
        if (this.joinList != null) {
            for (final JoinInfo joinInfo : this.joinList) {
                joinInfo.queryBuilder.setAddTableName(addTableName);
            }
        }
    }
    
    private void addJoinInfo(final JoinType type, final String localColumnName, final String joinedColumnName, final QueryBuilder<?, ?> joinedQueryBuilder, final JoinWhereOperation operation) throws SQLException {
        final JoinInfo joinInfo = new JoinInfo(type, joinedQueryBuilder, operation);
        if (localColumnName == null) {
            this.matchJoinedFields(joinInfo, joinedQueryBuilder);
        }
        else {
            this.matchJoinedFieldsByName(joinInfo, localColumnName, joinedColumnName, joinedQueryBuilder);
        }
        if (this.joinList == null) {
            this.joinList = new ArrayList<JoinInfo>();
        }
        this.joinList.add(joinInfo);
    }
    
    private void matchJoinedFieldsByName(final JoinInfo joinInfo, final String localColumnName, final String joinedColumnName, final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        joinInfo.localField = this.tableInfo.getFieldTypeByColumnName(localColumnName);
        if (joinInfo.localField == null) {
            throw new SQLException("Could not find field in " + this.tableInfo.getDataClass() + " that has column-name '" + localColumnName + "'");
        }
        joinInfo.remoteField = joinedQueryBuilder.tableInfo.getFieldTypeByColumnName(joinedColumnName);
        if (joinInfo.remoteField == null) {
            throw new SQLException("Could not find field in " + joinedQueryBuilder.tableInfo.getDataClass() + " that has column-name '" + joinedColumnName + "'");
        }
    }
    
    private void matchJoinedFields(final JoinInfo joinInfo, final QueryBuilder<?, ?> joinedQueryBuilder) throws SQLException {
        for (final FieldType fieldType : this.tableInfo.getFieldTypes()) {
            final FieldType foreignRefField = fieldType.getForeignRefField();
            if (fieldType.isForeign() && foreignRefField.equals(joinedQueryBuilder.tableInfo.getIdField())) {
                joinInfo.localField = fieldType;
                joinInfo.remoteField = foreignRefField;
                return;
            }
        }
        for (final FieldType fieldType : joinedQueryBuilder.tableInfo.getFieldTypes()) {
            if (fieldType.isForeign() && fieldType.getForeignIdField().equals(this.idField)) {
                joinInfo.localField = this.idField;
                joinInfo.remoteField = fieldType;
                return;
            }
        }
        throw new SQLException("Could not find a foreign " + this.tableInfo.getDataClass() + " field in " + joinedQueryBuilder.tableInfo.getDataClass() + " or vice versa");
    }
    
    private void addSelectColumnToList(final String columnName) {
        this.verifyColumnName(columnName);
        this.addSelectToList(ColumnNameOrRawSql.withColumnName(columnName));
    }
    
    private void addSelectToList(final ColumnNameOrRawSql select) {
        if (this.selectList == null) {
            this.selectList = new ArrayList<ColumnNameOrRawSql>();
        }
        this.selectList.add(select);
    }
    
    private void appendJoinSql(final StringBuilder sb) {
        for (final JoinInfo joinInfo : this.joinList) {
            sb.append(joinInfo.type.sql).append(" JOIN ");
            if (joinInfo.queryBuilder.tableInfo.getSchemaName() != null && joinInfo.queryBuilder.tableInfo.getSchemaName().length() > 0) {
                this.databaseType.appendEscapedEntityName(sb, joinInfo.queryBuilder.tableInfo.getSchemaName());
                sb.append('.');
            }
            this.databaseType.appendEscapedEntityName(sb, joinInfo.queryBuilder.tableName);
            if (joinInfo.queryBuilder.alias != null) {
                joinInfo.queryBuilder.appendAlias(sb);
            }
            sb.append(" ON ");
            this.appendTableQualifier(sb);
            sb.append('.');
            this.databaseType.appendEscapedEntityName(sb, joinInfo.localField.getColumnName());
            sb.append(" = ");
            joinInfo.queryBuilder.appendTableQualifier(sb);
            sb.append('.');
            this.databaseType.appendEscapedEntityName(sb, joinInfo.remoteField.getColumnName());
            sb.append(' ');
            if (joinInfo.queryBuilder.joinList != null) {
                joinInfo.queryBuilder.appendJoinSql(sb);
            }
        }
    }
    
    private void appendSelects(final StringBuilder sb) {
        this.type = StatementType.SELECT;
        if (this.selectList == null) {
            if (this.addTableName) {
                this.appendTableQualifier(sb);
                sb.append('.');
            }
            sb.append("* ");
            this.resultFieldTypes = this.tableInfo.getFieldTypes();
            return;
        }
        boolean first = true;
        boolean hasId = this.isInnerQuery;
        final List<FieldType> fieldTypeList = new ArrayList<FieldType>(this.selectList.size() + 1);
        for (final ColumnNameOrRawSql select : this.selectList) {
            if (select.getRawSql() != null) {
                this.type = StatementType.SELECT_RAW;
                if (first) {
                    first = false;
                }
                else {
                    sb.append(", ");
                }
                sb.append(select.getRawSql());
            }
            else {
                final FieldType fieldType = this.tableInfo.getFieldTypeByColumnName(select.getColumnName());
                if (fieldType.isForeignCollection()) {
                    fieldTypeList.add(fieldType);
                }
                else {
                    if (first) {
                        first = false;
                    }
                    else {
                        sb.append(", ");
                    }
                    this.appendFieldColumnName(sb, fieldType, fieldTypeList);
                    if (fieldType != this.idField) {
                        continue;
                    }
                    hasId = true;
                }
            }
        }
        if (this.type != StatementType.SELECT_RAW) {
            if (!hasId && this.selectIdColumn) {
                if (!first) {
                    sb.append(',');
                }
                this.appendFieldColumnName(sb, this.idField, fieldTypeList);
            }
            this.resultFieldTypes = fieldTypeList.toArray(new FieldType[fieldTypeList.size()]);
        }
        sb.append(' ');
    }
    
    private void appendFieldColumnName(final StringBuilder sb, final FieldType fieldType, final List<FieldType> fieldTypeList) {
        this.appendColumnName(sb, fieldType.getColumnName());
        if (fieldTypeList != null) {
            fieldTypeList.add(fieldType);
        }
    }
    
    private void appendLimit(final StringBuilder sb) {
        if (this.limit != null && this.databaseType.isLimitSqlSupported()) {
            this.databaseType.appendLimitValue(sb, this.limit, this.offset);
        }
    }
    
    private void appendOffset(final StringBuilder sb) throws SQLException {
        if (this.offset == null) {
            return;
        }
        if (this.databaseType.isOffsetLimitArgument()) {
            if (this.limit == null) {
                throw new SQLException("If the offset is specified, limit must also be specified with this database");
            }
        }
        else {
            this.databaseType.appendOffsetValue(sb, this.offset);
        }
    }
    
    private boolean maybeAppendGroupBys(final StringBuilder sb, boolean first) {
        if (this.groupByList != null) {
            this.appendGroupBys(sb, first);
            first = false;
        }
        if (this.joinList != null) {
            for (final JoinInfo joinInfo : this.joinList) {
                first = joinInfo.queryBuilder.maybeAppendGroupBys(sb, first);
            }
        }
        return first;
    }
    
    private void appendGroupBys(final StringBuilder sb, boolean first) {
        if (first) {
            sb.append("GROUP BY ");
        }
        for (final ColumnNameOrRawSql groupBy : this.groupByList) {
            if (first) {
                first = false;
            }
            else {
                sb.append(',');
            }
            if (groupBy.getRawSql() == null) {
                this.appendColumnName(sb, groupBy.getColumnName());
            }
            else {
                sb.append(groupBy.getRawSql());
            }
        }
        sb.append(' ');
    }
    
    private boolean maybeAppendOrderBys(final StringBuilder sb, final List<ArgumentHolder> argList, boolean first) {
        if (this.orderByList != null && !this.orderByList.isEmpty()) {
            this.appendOrderBys(sb, first, argList);
            first = false;
        }
        if (this.joinList != null) {
            for (final JoinInfo joinInfo : this.joinList) {
                first = joinInfo.queryBuilder.maybeAppendOrderBys(sb, argList, first);
            }
        }
        return first;
    }
    
    private void appendOrderBys(final StringBuilder sb, boolean first, final List<ArgumentHolder> argList) {
        if (first) {
            sb.append("ORDER BY ");
        }
        for (final OrderBy orderBy : this.orderByList) {
            if (first) {
                first = false;
            }
            else {
                sb.append(',');
            }
            if (orderBy.getRawSql() == null) {
                this.appendColumnName(sb, orderBy.getColumnName());
                if (!orderBy.isAscending()) {
                    sb.append(" DESC");
                }
                if (orderBy.isNullsFirst()) {
                    sb.append(" NULLS FIRST");
                }
                else {
                    if (!orderBy.isNullsLast()) {
                        continue;
                    }
                    sb.append(" NULLS LAST");
                }
            }
            else {
                sb.append(orderBy.getRawSql());
                if (orderBy.getOrderByArgs() == null) {
                    continue;
                }
                for (final ArgumentHolder arg : orderBy.getOrderByArgs()) {
                    argList.add(arg);
                }
            }
        }
        sb.append(' ');
    }
    
    private void appendColumnName(final StringBuilder sb, final String columnName) {
        if (this.addTableName) {
            this.appendTableQualifier(sb);
            sb.append('.');
        }
        this.databaseType.appendEscapedEntityName(sb, columnName);
    }
    
    private void maybeAppendHaving(final StringBuilder sb) {
        if (this.having != null) {
            sb.append("HAVING ").append(this.having).append(' ');
        }
    }
    
    private void appendAlias(final StringBuilder sb) {
        sb.append(" AS ");
        this.databaseType.appendEscapedEntityName(sb, this.alias);
    }
    
    private static class JoinInfo
    {
        final JoinType type;
        final QueryBuilder<?, ?> queryBuilder;
        FieldType localField;
        FieldType remoteField;
        JoinWhereOperation operation;
        
        public JoinInfo(final JoinType type, final QueryBuilder<?, ?> queryBuilder, final JoinWhereOperation operation) {
            this.type = type;
            this.queryBuilder = queryBuilder;
            this.operation = operation;
        }
    }
    
    public static class InternalQueryBuilderWrapper
    {
        private final QueryBuilder<?, ?> queryBuilder;
        
        InternalQueryBuilderWrapper(final QueryBuilder<?, ?> queryBuilder) {
            this.queryBuilder = queryBuilder;
        }
        
        public void appendStatementString(final StringBuilder sb, final List<ArgumentHolder> argList) throws SQLException {
            this.queryBuilder.appendStatementString(sb, argList);
        }
        
        public FieldType[] getResultFieldTypes() {
            return this.queryBuilder.getResultFieldTypes();
        }
    }
    
    public enum JoinType
    {
        INNER("INNER"), 
        LEFT("LEFT");
        
        final String sql;
        
        private JoinType(final String sql) {
            this.sql = sql;
        }
    }
    
    public enum JoinWhereOperation
    {
        AND(WhereOperation.AND), 
        OR(WhereOperation.OR);
        
        final WhereOperation whereOperation;
        
        private JoinWhereOperation(final WhereOperation whereOperation) {
            this.whereOperation = whereOperation;
        }
    }
}
