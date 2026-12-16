// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function.table;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class LinkSchemaFunction extends TableFunction
{
    public LinkSchemaFunction() {
        super(new Expression[6]);
    }
    
    @Override
    public ResultInterface getValue(final SessionLocal sessionLocal) {
        sessionLocal.getUser().checkAdmin();
        final String value = this.getValue(sessionLocal, 0);
        final String value2 = this.getValue(sessionLocal, 1);
        final String value3 = this.getValue(sessionLocal, 2);
        final String value4 = this.getValue(sessionLocal, 3);
        final String value5 = this.getValue(sessionLocal, 4);
        final String value6 = this.getValue(sessionLocal, 5);
        if (value == null || value2 == null || value3 == null || value4 == null || value5 == null || value6 == null) {
            return this.getValueTemplate(sessionLocal);
        }
        final JdbcConnection connection = sessionLocal.createConnection(false);
        Connection connection2 = null;
        Statement statement = null;
        ResultSet set = null;
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        try {
            connection2 = JdbcUtils.getConnection(value2, value3, value4, value5);
            statement = connection.createStatement();
            statement.execute(StringUtils.quoteIdentifier(new StringBuilder("CREATE SCHEMA IF NOT EXISTS "), value).toString());
            if (value3.startsWith("jdbc:postgresql:")) {
                set = connection2.getMetaData().getTables(null, value6, null, new String[] { "TABLE", "LINKED TABLE", "VIEW", "EXTERNAL" });
            }
            else {
                set = connection2.getMetaData().getTables(null, value6, null, null);
            }
            while (set.next()) {
                final String string = set.getString("TABLE_NAME");
                final StringBuilder sb = new StringBuilder();
                sb.append("DROP TABLE IF EXISTS ");
                StringUtils.quoteIdentifier(sb, value).append('.');
                StringUtils.quoteIdentifier(sb, string);
                statement.execute(sb.toString());
                sb.setLength();
                sb.append("CREATE LINKED TABLE ");
                StringUtils.quoteIdentifier(sb, value).append('.');
                StringUtils.quoteIdentifier(sb, string).append('(');
                StringUtils.quoteStringSQL(sb, value2).append(", ");
                StringUtils.quoteStringSQL(sb, value3).append(", ");
                StringUtils.quoteStringSQL(sb, value4).append(", ");
                StringUtils.quoteStringSQL(sb, value5).append(", ");
                StringUtils.quoteStringSQL(sb, value6).append(", ");
                StringUtils.quoteStringSQL(sb, string).append(')');
                statement.execute(sb.toString());
                simpleResult.addRow(ValueVarchar.get(string, sessionLocal));
            }
        }
        catch (final SQLException ex) {
            simpleResult.close();
            throw DbException.convert(ex);
        }
        finally {
            JdbcUtils.closeSilently(set);
            JdbcUtils.closeSilently(connection2);
            JdbcUtils.closeSilently(statement);
        }
        return simpleResult;
    }
    
    private String getValue(final SessionLocal sessionLocal, final int n) {
        return this.args[n].getValue(sessionLocal).getString();
    }
    
    @Override
    public void optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        if (this.args.length != 6) {
            throw DbException.get(7001, this.getName(), "6");
        }
    }
    
    @Override
    public ResultInterface getValueTemplate(final SessionLocal sessionLocal) {
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("TABLE_NAME", TypeInfo.TYPE_VARCHAR);
        return simpleResult;
    }
    
    @Override
    public String getName() {
        return "LINK_SCHEMA";
    }
    
    @Override
    public boolean isDeterministic() {
        return false;
    }
}
