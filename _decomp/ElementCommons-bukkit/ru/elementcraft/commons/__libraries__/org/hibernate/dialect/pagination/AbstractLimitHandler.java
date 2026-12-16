// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.util.regex.Matcher;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.regex.Pattern;

public abstract class AbstractLimitHandler implements LimitHandler
{
    public static LimitHandler NO_LIMIT;
    private static final Pattern SELECT_PATTERN;
    private static final Pattern SELECT_DISTINCT_PATTERN;
    private static final Pattern END_PATTERN;
    private static final Pattern FOR_UPDATE_PATTERN;
    
    @Override
    public boolean supportsLimit() {
        return false;
    }
    
    @Override
    public boolean supportsOffset() {
        return false;
    }
    
    @Override
    public boolean supportsLimitOffset() {
        return this.supportsLimit();
    }
    
    public boolean supportsVariableLimit() {
        return this.supportsLimit();
    }
    
    public boolean bindLimitParametersInReverseOrder() {
        return false;
    }
    
    public boolean bindLimitParametersFirst() {
        return false;
    }
    
    public boolean useMaxForLimit() {
        return !this.supportsLimitOffset();
    }
    
    public boolean forceLimitUsage() {
        return false;
    }
    
    public int convertToFirstRowValue(final int zeroBasedFirstResult) {
        return zeroBasedFirstResult;
    }
    
    @Override
    public String processSql(final String sql, final Limit limit) {
        throw new UnsupportedOperationException("Paged queries not supported by " + this.getClass().getName());
    }
    
    @Override
    public int bindLimitParametersAtStartOfQuery(final Limit limit, final PreparedStatement statement, final int index) throws SQLException {
        return this.bindLimitParametersFirst() ? this.bindLimitParameters(limit, statement, index) : 0;
    }
    
    @Override
    public int bindLimitParametersAtEndOfQuery(final Limit limit, final PreparedStatement statement, final int index) throws SQLException {
        return this.bindLimitParametersFirst() ? 0 : this.bindLimitParameters(limit, statement, index);
    }
    
    @Override
    public void setMaxRows(final Limit limit, final PreparedStatement statement) throws SQLException {
    }
    
    protected final int bindLimitParameters(final Limit limit, final PreparedStatement statement, final int index) throws SQLException {
        if (!this.supportsVariableLimit()) {
            return 0;
        }
        final boolean hasMaxRows = hasMaxRows(limit);
        final boolean hasFirstRow = hasFirstRow(limit);
        final boolean bindLimit = (hasMaxRows && this.supportsLimit()) || this.forceLimitUsage();
        final boolean bindOffset = (hasFirstRow && this.supportsOffset()) || (hasFirstRow && hasMaxRows && this.supportsLimitOffset());
        if (!bindLimit && !bindOffset) {
            return 0;
        }
        final boolean reverse = this.bindLimitParametersInReverseOrder();
        if (bindOffset) {
            statement.setInt(index + ((reverse && bindLimit) ? 1 : 0), this.getFirstRow(limit));
        }
        if (bindLimit) {
            statement.setInt(index + ((!reverse && bindOffset) ? 1 : 0), this.getMaxOrLimit(limit));
        }
        return (bindOffset && bindLimit) ? 2 : 1;
    }
    
    public static boolean hasMaxRows(final Limit limit) {
        return limit != null && limit.getMaxRows() != null && limit.getMaxRows() > 0;
    }
    
    public static boolean hasFirstRow(final Limit limit) {
        return limit != null && limit.getFirstRow() != null && limit.getFirstRow() > 0;
    }
    
    protected final int getMaxOrLimit(final Limit limit) {
        if (limit == null || limit.getMaxRows() == null) {
            return Integer.MAX_VALUE;
        }
        final int firstRow = this.getFirstRow(limit);
        final int maxRows = limit.getMaxRows();
        final int maxOrLimit = this.useMaxForLimit() ? (maxRows + firstRow) : maxRows;
        return (maxOrLimit < 0) ? Integer.MAX_VALUE : maxOrLimit;
    }
    
    protected final int getFirstRow(final Limit limit) {
        if (limit == null || limit.getFirstRow() == null) {
            return 0;
        }
        return this.convertToFirstRowValue(limit.getFirstRow());
    }
    
    protected static String insertAfterSelect(final String limitOffsetClause, final String sqlStatement) {
        final Matcher selectMatcher = AbstractLimitHandler.SELECT_PATTERN.matcher(sqlStatement);
        if (selectMatcher.find()) {
            return new StringBuilder(sqlStatement).insert(selectMatcher.end(), limitOffsetClause).toString();
        }
        return sqlStatement;
    }
    
    protected static String insertAfterDistinct(final String limitOffsetClause, final String sqlStatement) {
        final Matcher selectDistinctMatcher = AbstractLimitHandler.SELECT_DISTINCT_PATTERN.matcher(sqlStatement);
        if (selectDistinctMatcher.find()) {
            return new StringBuilder(sqlStatement).insert(selectDistinctMatcher.end(), limitOffsetClause).toString();
        }
        return sqlStatement;
    }
    
    protected String insertAtEnd(final String limitOffsetClause, final String sqlStatement) {
        final Matcher endMatcher = AbstractLimitHandler.END_PATTERN.matcher(sqlStatement);
        if (endMatcher.find()) {
            return new StringBuilder(sqlStatement).insert(endMatcher.start(), limitOffsetClause).toString();
        }
        return sqlStatement;
    }
    
    protected Pattern getForUpdatePattern() {
        return AbstractLimitHandler.FOR_UPDATE_PATTERN;
    }
    
    protected String insertBeforeForUpdate(final String limitOffsetClause, final String sqlStatement) {
        final Matcher forUpdateMatcher = this.getForUpdatePattern().matcher(sqlStatement);
        if (forUpdateMatcher.find()) {
            return new StringBuilder(sqlStatement).insert(forUpdateMatcher.start(), limitOffsetClause).toString();
        }
        return sqlStatement;
    }
    
    static {
        AbstractLimitHandler.NO_LIMIT = new AbstractLimitHandler() {};
        SELECT_PATTERN = Pattern.compile("^\\s*select\\b", 2);
        SELECT_DISTINCT_PATTERN = Pattern.compile("^\\s*select(\\s+(distinct|all))?\\b", 2);
        END_PATTERN = Pattern.compile("\\s*;?\\s*$", 2);
        FOR_UPDATE_PATTERN = Pattern.compile("\\s+for\\s+update\\b|\\s*;?\\s*$", 2);
    }
}
