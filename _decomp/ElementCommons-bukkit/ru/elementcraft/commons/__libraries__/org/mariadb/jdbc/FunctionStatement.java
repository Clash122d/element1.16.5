// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameters;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.ParameterList;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.SQLType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import java.sql.CallableStatement;

public class FunctionStatement extends BaseCallableStatement implements CallableStatement
{
    public FunctionStatement(final Connection con, final String databaseName, final String procedureName, final String arguments, final ClosableLock lock, final int resultSetType, final int resultSetConcurrency) throws SQLException {
        super("SELECT " + procedureName + arguments, con, lock, databaseName, procedureName, resultSetType, resultSetConcurrency, 0);
        this.registerOutParameter(1, null);
    }
    
    @Override
    public boolean isFunction() {
        return true;
    }
    
    @Override
    protected void handleParameterOutput() throws SQLException {
        this.outputResultFromRes(1);
    }
    
    @Override
    public void registerOutParameter(final int index, final int sqlType) throws SQLException {
        if (index != 1) {
            throw this.con.getExceptionFactory().of(this).create(String.format("wrong parameter index %s", index));
        }
        super.registerOutParameter(index, sqlType);
    }
    
    @Override
    protected void executeInternal() throws SQLException {
        this.preValidParameters();
        super.executeInternal();
    }
    
    protected void preValidParameters() throws SQLException {
        final Parameters newParameters = new ParameterList(this.parameters.size() - 1);
        for (int i = 0; i < this.parameters.size() - 1; ++i) {
            newParameters.set(i, this.parameters.get(i + 1));
        }
        this.parameters = newParameters;
        super.validParameters();
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("FunctionStatement{sql:'" + this.sql + "'");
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
