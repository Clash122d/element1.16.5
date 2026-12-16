// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

public class SqlAliasBaseConstant implements SqlAliasBase
{
    private final String constant;
    
    public SqlAliasBaseConstant(final String constant) {
        this.constant = constant;
    }
    
    @Override
    public String getAliasStem() {
        return this.constant;
    }
    
    @Override
    public String generateNewAlias() {
        return this.constant;
    }
    
    @Override
    public String toString() {
        return "SqlAliasBase(" + this.constant;
    }
}
