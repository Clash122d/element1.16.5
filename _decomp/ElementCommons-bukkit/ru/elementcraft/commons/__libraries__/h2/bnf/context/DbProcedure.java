// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf.context;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.sql.ResultSet;

public class DbProcedure
{
    private final DbSchema schema;
    private final String name;
    private final String quotedName;
    private final boolean returnsResult;
    private DbColumn[] parameters;
    
    public DbProcedure(final DbSchema schema, final ResultSet set) throws SQLException {
        this.schema = schema;
        this.name = set.getString("PROCEDURE_NAME");
        this.returnsResult = (set.getShort("PROCEDURE_TYPE") == 2);
        this.quotedName = schema.getContents().quoteIdentifier(this.name);
    }
    
    public DbSchema getSchema() {
        return this.schema;
    }
    
    public DbColumn[] getParameters() {
        return this.parameters;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getQuotedName() {
        return this.quotedName;
    }
    
    public boolean isReturnsResult() {
        return this.returnsResult;
    }
    
    void readParameters(final DatabaseMetaData databaseMetaData) throws SQLException {
        final ResultSet procedureColumns = databaseMetaData.getProcedureColumns(null, this.schema.name, this.name, null);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        while (procedureColumns.next()) {
            final DbColumn procedureColumn = DbColumn.getProcedureColumn(this.schema.getContents(), procedureColumns);
            if (procedureColumn.getPosition() > 0) {
                smallArrayList.add(procedureColumn);
            }
        }
        procedureColumns.close();
        this.parameters = new DbColumn[smallArrayList.size()];
        for (int i = 0; i < this.parameters.length; ++i) {
            final DbColumn dbColumn = smallArrayList.get(i);
            if (dbColumn.getPosition() > 0 && dbColumn.getPosition() <= this.parameters.length) {
                this.parameters[dbColumn.getPosition() - 1] = dbColumn;
            }
        }
    }
}
