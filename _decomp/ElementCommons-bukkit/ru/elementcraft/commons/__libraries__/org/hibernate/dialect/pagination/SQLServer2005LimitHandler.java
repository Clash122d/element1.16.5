// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.LinkedList;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;

public class SQLServer2005LimitHandler extends AbstractLimitHandler
{
    private boolean topAdded;
    
    @Override
    public final boolean supportsLimit() {
        return true;
    }
    
    @Override
    public final boolean useMaxForLimit() {
        return true;
    }
    
    @Override
    public final boolean supportsVariableLimit() {
        return true;
    }
    
    @Override
    public int convertToFirstRowValue(final int zeroBasedFirstResult) {
        return zeroBasedFirstResult + 1;
    }
    
    @Override
    public String processSql(String sql, final Limit limit) {
        sql = sql.trim();
        if (sql.endsWith(";")) {
            sql = sql.substring(0, sql.length() - 1);
        }
        final int selectOffset = Keyword.SELECT.rootOffset(sql);
        final int afterSelectOffset = Keyword.SELECT.endOffset(sql, selectOffset);
        final int fromOffset = Keyword.FROM.rootOffset(sql);
        final boolean hasCommonTables = Keyword.WITH.occursAt(sql, 0);
        final boolean hasOrderBy = Keyword.ORDER_BY.rootOffset(sql) > 0;
        final boolean hasFirstRow = AbstractLimitHandler.hasFirstRow(limit);
        final StringBuilder result = new StringBuilder(sql);
        if (!hasFirstRow || hasOrderBy) {
            result.insert(afterSelectOffset, " top(?)");
            this.topAdded = true;
        }
        if (hasFirstRow) {
            final String aliases = this.selectAliases(sql, afterSelectOffset, fromOffset, result);
            result.insert(selectOffset, (hasCommonTables ? "," : "with") + " query_ as (select row_.*,row_number() over (order by current_timestamp) as rownumber_ from (").append(") row_) select ").append(aliases).append(" from query_ where rownumber_>=? and rownumber_<?");
        }
        return result.toString();
    }
    
    @Override
    public int bindLimitParametersAtStartOfQuery(final Limit limit, final PreparedStatement statement, final int index) throws SQLException {
        if (this.topAdded) {
            statement.setInt(index, this.getMaxOrLimit(limit) - 1);
            return 1;
        }
        return 0;
    }
    
    @Override
    public int bindLimitParametersAtEndOfQuery(final Limit limit, final PreparedStatement statement, final int index) throws SQLException {
        return AbstractLimitHandler.hasFirstRow(limit) ? super.bindLimitParametersAtEndOfQuery(limit, statement, index) : 0;
    }
    
    private String selectAliases(final String sql, final int afterSelectOffset, final int fromOffset, final StringBuilder result) {
        final List<String> aliases = new LinkedList<String>();
        int unique = 0;
        int offset = afterSelectOffset;
        do {
            final int nextOffset = this.nextElement(sql, offset, fromOffset);
            final String selectElement = sql.substring(offset, nextOffset);
            final int asIndex = Keyword.AS.rootOffset(selectElement);
            String expression;
            String alias;
            if (asIndex == 0) {
                expression = selectElement.trim();
                if (expression.equals("*") || expression.endsWith(".*")) {
                    alias = "";
                }
                else {
                    final int aliasIndex = this.getAliasIndex(expression);
                    if (aliasIndex == -1) {
                        alias = StringHelper.generateAlias("col", unique++);
                        int diff = result.length() - sql.length();
                        if (result.charAt() == ' ') {
                            --diff;
                        }
                        result.insert(nextOffset + diff, " as " + alias);
                    }
                    else {
                        alias = expression.substring(aliasIndex).trim();
                        expression = expression.substring(0, aliasIndex).trim();
                    }
                }
            }
            else {
                expression = selectElement.substring(0, asIndex).trim();
                alias = selectElement.substring(asIndex + 2).trim();
            }
            aliases.add(alias);
            if (expression.endsWith("*")) {
                return "*";
            }
            offset = nextOffset + 1;
        } while (offset < fromOffset);
        return String.join(",", aliases);
    }
    
    private int getAliasIndex(final String sql) {
        final int endOffset = -1;
        int depth = 0;
        boolean quoted = false;
        boolean doubleQuoted = false;
        int nextQuote;
        for (int offset = sql.length() - 1; offset > endOffset; offset = nextQuote - 1) {
            nextQuote = sql.lastIndexOf(39, offset);
            if (nextQuote < 0 || nextQuote < endOffset) {
                nextQuote = endOffset;
            }
            if (!quoted) {
                for (int index = offset; index > nextQuote; --index) {
                    final char c = sql.charAt(index);
                    switch (c) {
                        case '(': {
                            --depth;
                            break;
                        }
                        case ')': {
                            ++depth;
                            break;
                        }
                        case '\"': {
                            doubleQuoted = !doubleQuoted;
                            break;
                        }
                        case '[': {
                            doubleQuoted = false;
                            break;
                        }
                        case ']': {
                            doubleQuoted = true;
                            break;
                        }
                        default: {
                            if (Character.isWhitespace(c) && depth == 0 && !doubleQuoted) {
                                return index + 1;
                            }
                            break;
                        }
                    }
                }
            }
            quoted = !quoted;
        }
        return -1;
    }
    
    private int nextElement(final String sql, final int startOffset, final int endOffset) {
        int depth = 0;
        boolean quoted = false;
        boolean doubleQuoted = false;
        int nextQuote;
        for (int offset = startOffset; offset < endOffset; offset = nextQuote + 1) {
            nextQuote = sql.indexOf(39, offset);
            if (nextQuote < 0 || nextQuote > endOffset) {
                nextQuote = endOffset;
            }
            if (!quoted) {
                for (int index = offset; index < nextQuote; ++index) {
                    switch (sql.charAt(index)) {
                        case '(': {
                            ++depth;
                            break;
                        }
                        case ')': {
                            --depth;
                            break;
                        }
                        case '\"': {
                            doubleQuoted = !doubleQuoted;
                            break;
                        }
                        case '[': {
                            doubleQuoted = true;
                            break;
                        }
                        case ']': {
                            doubleQuoted = false;
                            break;
                        }
                        case ',': {
                            if (depth == 0 && !doubleQuoted) {
                                return index;
                            }
                            break;
                        }
                    }
                }
            }
            quoted = !quoted;
        }
        return endOffset;
    }
    
    enum Keyword
    {
        SELECT("select(\\s+(distinct|all))?"), 
        FROM("from"), 
        ORDER_BY("order\\s+by"), 
        AS("as"), 
        WITH("with");
        
        Pattern pattern;
        
        private Keyword(final String keyword) {
            this.pattern = Pattern.compile("^\\b" + keyword + "\\b", 2);
        }
        
        int rootOffset(final String sql) {
            final Matcher matcher = this.pattern.matcher(sql).useTransparentBounds(true);
            int depth = 0;
            boolean quoted = false;
            boolean doubleQuoted = false;
            int nextQuote;
            for (int offset = 0, end = sql.length(); offset < end; offset = nextQuote + 1) {
                nextQuote = sql.indexOf(39, offset);
                if (nextQuote < 0) {
                    nextQuote = end;
                }
                if (!quoted) {
                    for (int index = offset; index < nextQuote; ++index) {
                        switch (sql.charAt(index)) {
                            case '(': {
                                ++depth;
                                break;
                            }
                            case ')': {
                                --depth;
                                break;
                            }
                            case '\"': {
                                doubleQuoted = !doubleQuoted;
                                break;
                            }
                            case '[': {
                                doubleQuoted = true;
                                break;
                            }
                            case ']': {
                                doubleQuoted = false;
                                break;
                            }
                            default: {
                                if (depth != 0 || doubleQuoted) {
                                    break;
                                }
                                matcher.region(index, nextQuote);
                                if (matcher.find()) {
                                    return index;
                                }
                                break;
                            }
                        }
                    }
                }
                quoted = !quoted;
            }
            return 0;
        }
        
        int endOffset(final String sql, final int startOffset) {
            final Matcher matcher = this.pattern.matcher(sql).useTransparentBounds(true);
            matcher.region(startOffset, sql.length());
            matcher.find();
            return matcher.end();
        }
        
        boolean occursAt(final String sql, final int offset) {
            final Matcher matcher = this.pattern.matcher(sql).useTransparentBounds(true);
            matcher.region(offset, sql.length());
            return matcher.find();
        }
    }
}
