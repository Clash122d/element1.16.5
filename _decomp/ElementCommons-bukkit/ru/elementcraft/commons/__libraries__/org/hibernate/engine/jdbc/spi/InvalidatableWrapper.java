// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

public interface InvalidatableWrapper<T> extends JdbcWrapper<T>
{
    void invalidate();
}
