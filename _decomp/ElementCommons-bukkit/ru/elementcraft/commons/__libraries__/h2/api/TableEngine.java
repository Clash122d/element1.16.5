// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;

public interface TableEngine
{
    Table createTable(final CreateTableData p0);
}
