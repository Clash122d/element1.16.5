// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb;

import net.skinsrestorer.shadow.mariadb.client.util.Parameter;
import net.skinsrestorer.shadow.mariadb.client.result.Result;
import net.skinsrestorer.shadow.mariadb.client.Completion;
import java.sql.SQLException;
import java.util.concurrent.locks.ReentrantLock;
import java.sql.CallableStatement;

public class ProcedureStatement extends BaseCallableStatement implements CallableStatement
{
    public ProcedureStatement(final Connection con, final String sql, final String databaseName, final String procedureName, final ReentrantLock lock, final boolean canUseServerTimeout, final boolean canUseServerMaxRows, final boolean canCachePrepStmts, final int resultSetType, final int resultSetConcurrency) throws SQLException {
        super(sql, con, lock, databaseName, procedureName, canUseServerTimeout, canUseServerMaxRows, canCachePrepStmts, resultSetType, resultSetConcurrency, 0);
    }
    
    @Override
    public boolean isFunction() {
        return false;
    }
    
    @Override
    protected void handleParameterOutput() throws SQLException {
        for (int i = 1; i <= Math.min(this.results.size(), 2); ++i) {
            final Completion compl = this.results.get(this.results.size() - i);
            if (compl instanceof Result && ((Result)compl).isOutputParameter()) {
                this.outputResultFromRes(i);
            }
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("ProcedureStatement{sql:'" + this.sql + "'");
        sb.append(", parameters:[");
        for (int i = 0; i < this.parameters.size(); ++i) {
            final Parameter param = this.parameters.get(i);
            if (this.outputParameters.contains(i + 1)) {
                sb.append("<OUT>");
            }
            if (param == null) {
                sb.append("null");
            }
            else {
                sb.append(param.bestEffortStringValue(this.con.getContext()));
            }
            if (i != this.parameters.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]}");
        return sb.toString();
    }
}
