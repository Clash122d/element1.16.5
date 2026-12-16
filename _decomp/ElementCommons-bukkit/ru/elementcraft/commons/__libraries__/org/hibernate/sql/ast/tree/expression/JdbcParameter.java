// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;

public interface JdbcParameter extends Expression
{
    JdbcParameterBinder getParameterBinder();
}
