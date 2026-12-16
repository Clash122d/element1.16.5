// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.util.regex.Pattern;

public class LimitLimitHandler extends AbstractSimpleLimitHandler
{
    public static final LimitLimitHandler INSTANCE;
    private static final Pattern FOR_UPDATE_PATTERN;
    
    @Override
    protected String limitClause(final boolean hasFirstRow) {
        return hasFirstRow ? " limit ?,?" : " limit ?";
    }
    
    @Override
    protected String offsetOnlyClause() {
        return " limit ?,2147483647";
    }
    
    @Override
    protected Pattern getForUpdatePattern() {
        return LimitLimitHandler.FOR_UPDATE_PATTERN;
    }
    
    @Override
    public boolean supportsOffset() {
        return true;
    }
    
    static {
        INSTANCE = new LimitLimitHandler();
        FOR_UPDATE_PATTERN = Pattern.compile("\\s+for\\s+update\\b|\\s+lock\\s+in\\s+shared\\s+mode\\b|\\s*;?\\s*$", 2);
    }
}
