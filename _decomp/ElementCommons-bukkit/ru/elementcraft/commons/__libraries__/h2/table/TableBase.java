// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import java.util.List;

public abstract class TableBase extends Table
{
    private final String tableEngine;
    private final List<String> tableEngineParams;
    private final boolean globalTemporary;
    
    public static int getMainIndexColumn(final IndexType indexType, final IndexColumn[] array) {
        if (!indexType.isPrimaryKey() || array.length != 1) {
            return -1;
        }
        final IndexColumn indexColumn = array[0];
        if ((indexColumn.sortType & 0x1) != 0x0) {
            return -1;
        }
        switch (indexColumn.column.getType().getValueType()) {
            case 9:
            case 10:
            case 11:
            case 12: {
                return indexColumn.column.getColumnId();
            }
            default: {
                return -1;
            }
        }
    }
    
    public TableBase(final CreateTableData createTableData) {
        super(createTableData.schema, createTableData.id, createTableData.tableName, createTableData.persistIndexes, createTableData.persistData);
        this.tableEngine = createTableData.tableEngine;
        this.globalTemporary = createTableData.globalTemporary;
        if (createTableData.tableEngineParams != null) {
            this.tableEngineParams = createTableData.tableEngineParams;
        }
        else {
            this.tableEngineParams = Collections.emptyList();
        }
        this.setTemporary(createTableData.temporary);
        this.setColumns(createTableData.columns.toArray(new Column[0]));
    }
    
    @Override
    public String getDropSQL() {
        final StringBuilder sb = new StringBuilder("DROP TABLE IF EXISTS ");
        this.getSQL(sb, 0).append(" CASCADE");
        return sb.toString();
    }
    
    @Override
    public String getCreateSQLForMeta() {
        return this.getCreateSQL(true);
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQL(false);
    }
    
    private String getCreateSQL(final boolean b) {
        final Database database = this.getDatabase();
        if (database == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder("CREATE ");
        if (this.isTemporary()) {
            if (this.isGlobalTemporary()) {
                sb.append("GLOBAL ");
            }
            else {
                sb.append("LOCAL ");
            }
            sb.append("TEMPORARY ");
        }
        else if (this.isPersistIndexes()) {
            sb.append("CACHED ");
        }
        else {
            sb.append("MEMORY ");
        }
        sb.append("TABLE ");
        if (this.isHidden) {
            sb.append("IF NOT EXISTS ");
        }
        this.getSQL(sb, 0);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        sb.append("(\n    ");
        for (int i = 0; i < this.columns.length; ++i) {
            if (i > 0) {
                sb.append(",\n    ");
            }
            sb.append(this.columns[i].getCreateSQL(b));
        }
        sb.append("\n)");
        if (this.tableEngine != null) {
            final String defaultTableEngine = database.getSettings().defaultTableEngine;
            if (defaultTableEngine == null || !this.tableEngine.endsWith(defaultTableEngine)) {
                sb.append("\nENGINE ");
                StringUtils.quoteIdentifier(sb, this.tableEngine);
            }
        }
        if (!this.tableEngineParams.isEmpty()) {
            sb.append("\nWITH ");
            for (int j = 0; j < this.tableEngineParams.size(); ++j) {
                if (j > 0) {
                    sb.append(", ");
                }
                StringUtils.quoteIdentifier(sb, this.tableEngineParams.get(j));
            }
        }
        if (!this.isPersistIndexes() && !this.isPersistData()) {
            sb.append("\nNOT PERSISTENT");
        }
        if (this.isHidden) {
            sb.append("\nHIDDEN");
        }
        return sb.toString();
    }
    
    @Override
    public boolean isGlobalTemporary() {
        return this.globalTemporary;
    }
}
