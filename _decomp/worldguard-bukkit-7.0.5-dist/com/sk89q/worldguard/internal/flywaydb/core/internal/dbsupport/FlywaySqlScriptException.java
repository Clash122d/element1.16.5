// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport;

import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;

public class FlywaySqlScriptException extends FlywayException
{
    private final int lineNumber;
    private final String statement;
    
    public FlywaySqlScriptException(final int lineNumber, final String statement, final SQLException sqlException) {
        super("Error executing statement at line " + lineNumber + ": " + statement, sqlException);
        this.lineNumber = lineNumber;
        this.statement = statement;
    }
    
    public int getLineNumber() {
        return this.lineNumber;
    }
    
    public String getStatement() {
        return this.statement;
    }
}
