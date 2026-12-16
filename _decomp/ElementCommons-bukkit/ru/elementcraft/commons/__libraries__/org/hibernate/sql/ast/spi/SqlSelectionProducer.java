// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public interface SqlSelectionProducer
{
    SqlSelection createSqlSelection(final int p0, final int p1, final JavaType p2, final boolean p3, final TypeConfiguration p4);
}
