// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public class CreateTableData
{
    public Schema schema;
    public String tableName;
    public int id;
    public ArrayList<Column> columns;
    public boolean temporary;
    public boolean globalTemporary;
    public boolean persistIndexes;
    public boolean persistData;
    public SessionLocal session;
    public String tableEngine;
    public ArrayList<String> tableEngineParams;
    public boolean isHidden;
    
    public CreateTableData() {
        this.columns = new ArrayList<Column>();
    }
}
