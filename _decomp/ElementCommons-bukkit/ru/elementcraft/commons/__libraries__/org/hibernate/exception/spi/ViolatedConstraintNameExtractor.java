// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi;

import java.sql.SQLException;

@FunctionalInterface
public interface ViolatedConstraintNameExtractor
{
    String extractConstraintName(final SQLException p0);
}
