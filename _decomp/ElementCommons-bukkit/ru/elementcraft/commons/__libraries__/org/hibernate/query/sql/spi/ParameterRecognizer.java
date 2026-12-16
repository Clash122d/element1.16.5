// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

public interface ParameterRecognizer
{
    void ordinalParameter(final int p0);
    
    void namedParameter(final String p0, final int p1);
    
    void jpaPositionalParameter(final int p0, final int p1);
    
    void other(final char p0);
    
    default void complete() {
    }
}
