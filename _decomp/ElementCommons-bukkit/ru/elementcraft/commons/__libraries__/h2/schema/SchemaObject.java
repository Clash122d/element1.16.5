// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;

public abstract class SchemaObject extends DbObject
{
    private final Schema schema;
    
    protected SchemaObject(final Schema schema, final int n, final String s, final int n2) {
        super(schema.getDatabase(), n, s, n2);
        this.schema = schema;
    }
    
    public final Schema getSchema() {
        return this.schema;
    }
    
    @Override
    public String getSQL(final int n) {
        return this.getSQL(new StringBuilder(), n).toString();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        this.schema.getSQL(sb, n).append('.');
        return super.getSQL(sb, n);
    }
    
    public boolean isHidden() {
        return false;
    }
}
