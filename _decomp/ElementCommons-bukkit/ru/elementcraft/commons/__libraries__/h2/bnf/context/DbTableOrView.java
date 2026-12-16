// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf.context;

import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.sql.ResultSet;

public class DbTableOrView
{
    private final DbSchema schema;
    private final String name;
    private final String quotedName;
    private final boolean isView;
    private DbColumn[] columns;
    
    public DbTableOrView(final DbSchema schema, final ResultSet set) throws SQLException {
        this.schema = schema;
        this.name = set.getString("TABLE_NAME");
        this.isView = "VIEW".equals(set.getString("TABLE_TYPE"));
        this.quotedName = schema.getContents().quoteIdentifier(this.name);
    }
    
    public DbSchema getSchema() {
        return this.schema;
    }
    
    public DbColumn[] getColumns() {
        return this.columns;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isView() {
        return this.isView;
    }
    
    public String getQuotedName() {
        return this.quotedName;
    }
    
    public void readColumns(final DatabaseMetaData databaseMetaData, final PreparedStatement preparedStatement) throws SQLException {
        ResultSet set;
        if (this.schema.getContents().isH2()) {
            preparedStatement.setString(1, this.schema.name);
            preparedStatement.setString(2, this.name);
            set = preparedStatement.executeQuery();
        }
        else {
            set = databaseMetaData.getColumns(null, this.schema.name, this.name, null);
        }
        final ArrayList<DbColumn> list = new ArrayList<DbColumn>();
        while (set.next()) {
            list.add(DbColumn.getColumn(this.schema.getContents(), set));
        }
        set.close();
        this.columns = list.toArray(new DbColumn[0]);
    }
}
