// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

public class StaticFilterAliasGenerator implements FilterAliasGenerator
{
    private final String alias;
    
    public StaticFilterAliasGenerator(final String alias) {
        this.alias = alias;
    }
    
    @Override
    public String getAlias(final String table) {
        return this.alias;
    }
}
