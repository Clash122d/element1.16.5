// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import java.sql.SQLException;
import java.sql.PreparedStatement;

class StatementBatch
{
    public static final int MAX_BATCH_SIZE = 100;
    private final PreparedStatement stmt;
    private final int batchSize;
    private int count;
    
    StatementBatch(final PreparedStatement stmt, final int batchSize) {
        this.count = 0;
        this.stmt = stmt;
        this.batchSize = batchSize;
    }
    
    public void addBatch() throws SQLException {
        this.stmt.addBatch();
        ++this.count;
        if (this.count > this.batchSize) {
            this.stmt.executeBatch();
            this.count = 0;
        }
    }
    
    public void executeRemaining() throws SQLException {
        if (this.count > 0) {
            this.count = 0;
            this.stmt.executeBatch();
        }
    }
}
