// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.CompiledStatement;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseConnection;

public interface PreparedStmt<T> extends GenericRowMapper<T>
{
    CompiledStatement compile(final DatabaseConnection p0, final StatementBuilder.StatementType p1) throws SQLException;
    
    CompiledStatement compile(final DatabaseConnection p0, final StatementBuilder.StatementType p1, final int p2) throws SQLException;
    
    String getStatement() throws SQLException;
    
    StatementBuilder.StatementType getType();
    
    void setArgumentHolderValue(final int p0, final Object p1) throws SQLException;
    
    int getNumArgs();
}
