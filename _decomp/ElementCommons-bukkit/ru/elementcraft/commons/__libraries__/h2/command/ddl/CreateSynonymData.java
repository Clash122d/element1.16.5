// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public class CreateSynonymData
{
    public Schema schema;
    public String synonymName;
    public String synonymFor;
    public Schema synonymForSchema;
    public int id;
    public SessionLocal session;
}
