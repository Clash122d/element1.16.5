// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;

public class LegacyOracleLimitHandler extends AbstractLimitHandler
{
    private final DatabaseVersion version;
    
    public LegacyOracleLimitHandler(final DatabaseVersion version) {
        this.version = version;
    }
    
    @Override
    public String processSql(String sql, final Limit limit) {
        final boolean hasOffset = AbstractLimitHandler.hasFirstRow(limit);
        sql = sql.trim();
        String forUpdateClause = null;
        final Matcher forUpdateMatcher = this.getForUpdatePattern().matcher(sql);
        if (forUpdateMatcher.find()) {
            final int forUpdateIndex = forUpdateMatcher.start();
            forUpdateClause = sql.substring(forUpdateIndex);
            sql = sql.substring(0, forUpdateIndex);
        }
        final StringBuilder pagingSelect = new StringBuilder(sql.length() + 100);
        if (hasOffset) {
            pagingSelect.append("select * from (select row_.*,rownum rownum_ from (").append(sql);
            if (this.version.isBefore(9)) {
                pagingSelect.append(") row_) where rownum_<=? and rownum_>?");
            }
            else {
                pagingSelect.append(") row_ where rownum<=?) where rownum_>?");
            }
        }
        else {
            pagingSelect.append("select * from (").append(sql).append(") where rownum<=?");
        }
        if (forUpdateClause != null) {
            pagingSelect.append(forUpdateClause);
        }
        return pagingSelect.toString();
    }
    
    @Override
    public boolean supportsLimit() {
        return true;
    }
    
    @Override
    public boolean supportsOffset() {
        return true;
    }
    
    @Override
    public boolean forceLimitUsage() {
        return true;
    }
    
    @Override
    public boolean bindLimitParametersInReverseOrder() {
        return true;
    }
    
    @Override
    public boolean useMaxForLimit() {
        return true;
    }
}
