// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public interface AdjustableJdbcType extends JdbcType
{
    JdbcType resolveIndicatedType(final JdbcTypeIndicators p0, final JavaType<?> p1);
}
