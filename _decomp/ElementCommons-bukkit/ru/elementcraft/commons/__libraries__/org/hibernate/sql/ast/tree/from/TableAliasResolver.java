// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

@FunctionalInterface
public interface TableAliasResolver
{
    String resolveAlias(final String p0, final String p1);
}
