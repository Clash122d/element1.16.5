// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.io.Serializable;

public interface IntegralDataTypeHolder extends Serializable
{
    IntegralDataTypeHolder initialize(final long p0);
    
    IntegralDataTypeHolder initialize(final ResultSet p0, final long p1) throws SQLException;
    
    void bind(final PreparedStatement p0, final int p1) throws SQLException;
    
    IntegralDataTypeHolder increment();
    
    IntegralDataTypeHolder add(final long p0);
    
    IntegralDataTypeHolder decrement();
    
    IntegralDataTypeHolder subtract(final long p0);
    
    IntegralDataTypeHolder multiplyBy(final IntegralDataTypeHolder p0);
    
    IntegralDataTypeHolder multiplyBy(final long p0);
    
    boolean eq(final IntegralDataTypeHolder p0);
    
    boolean eq(final long p0);
    
    boolean lt(final IntegralDataTypeHolder p0);
    
    boolean lt(final long p0);
    
    boolean gt(final IntegralDataTypeHolder p0);
    
    boolean gt(final long p0);
    
    IntegralDataTypeHolder copy();
    
    Number makeValue();
    
    Number makeValueThenIncrement();
    
    Number makeValueThenAdd(final long p0);
}
