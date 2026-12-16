// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.schema;

public final class TypeSystemHolder extends SchemaTypeSystemImpl
{
    public static final TypeSystemHolder typeSystem;
    
    private TypeSystemHolder() {
        super(TypeSystemHolder.class);
    }
    
    static {
        typeSystem = new TypeSystemHolder();
    }
}
