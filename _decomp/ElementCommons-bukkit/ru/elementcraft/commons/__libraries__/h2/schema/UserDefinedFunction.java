// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public abstract class UserDefinedFunction extends SchemaObject
{
    String className;
    
    UserDefinedFunction(final Schema schema, final int n, final String s, final int n2) {
        super(schema, n, s, n2);
    }
    
    @Override
    public final void checkRename() {
        throw DbException.getUnsupportedException("RENAME");
    }
    
    public final String getJavaClassName() {
        return this.className;
    }
}
