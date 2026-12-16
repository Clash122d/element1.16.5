// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;

public class NameSpaceTablesInformation
{
    private final IdentifierHelper identifierHelper;
    private Map<String, TableInformation> tables;
    
    public NameSpaceTablesInformation(final IdentifierHelper identifierHelper) {
        this.tables = new HashMap<String, TableInformation>();
        this.identifierHelper = identifierHelper;
    }
    
    public void addTableInformation(final TableInformation tableInformation) {
        this.tables.put(tableInformation.getName().getTableName().getText(), tableInformation);
    }
    
    public TableInformation getTableInformation(final Table table) {
        return this.tables.get(this.identifierHelper.toMetaDataObjectName(table.getQualifiedTableName().getTableName()));
    }
    
    public TableInformation getTableInformation(final String tableName) {
        return this.tables.get(tableName);
    }
}
