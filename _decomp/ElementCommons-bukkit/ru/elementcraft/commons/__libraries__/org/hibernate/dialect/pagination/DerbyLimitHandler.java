// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination;

import java.util.regex.Pattern;

public class DerbyLimitHandler extends OffsetFetchLimitHandler
{
    private static final Pattern FOR_UPDATE_WITH_LOCK_PATTERN;
    
    public DerbyLimitHandler(final boolean variableLimit) {
        super(variableLimit);
    }
    
    @Override
    protected Pattern getForUpdatePattern() {
        return DerbyLimitHandler.FOR_UPDATE_WITH_LOCK_PATTERN;
    }
    
    static {
        FOR_UPDATE_WITH_LOCK_PATTERN = Pattern.compile("\\s+for\\s+(update|read|fetch)\\b|\\s+with\\s+(rr|rs|cs|ur)\\b|\\s*;?\\s*$");
    }
}
