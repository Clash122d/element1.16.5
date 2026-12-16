// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationLogger;

public class SqlAliasBaseImpl implements SqlAliasBase
{
    private final String stem;
    private int aliasCount;
    
    public SqlAliasBaseImpl(final String stem) {
        this.stem = stem;
    }
    
    @Override
    public String getAliasStem() {
        return this.stem;
    }
    
    @Override
    public String generateNewAlias() {
        final String alias = this.stem + "_" + this.aliasCount++;
        SqlTreeCreationLogger.LOGGER.debugf("Created new SQL alias : %s", alias);
        return alias;
    }
    
    @Override
    public String toString() {
        return "SqlAliasBase(" + this.stem + " : " + this.aliasCount;
    }
}
