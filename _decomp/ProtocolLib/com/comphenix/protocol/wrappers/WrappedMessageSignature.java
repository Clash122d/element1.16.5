// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class WrappedMessageSignature extends AbstractWrapper
{
    private static final Class<?> HANDLE_TYPE;
    private static ConstructorAccessor CONSTRUCTOR;
    private StructureModifier<Object> modifier;
    
    public WrappedMessageSignature(final Object handle) {
        super(WrappedMessageSignature.HANDLE_TYPE);
        this.setHandle(handle);
    }
    
    public WrappedMessageSignature(final byte[] bytes) {
        super(WrappedMessageSignature.HANDLE_TYPE);
        if (WrappedMessageSignature.CONSTRUCTOR == null) {
            WrappedMessageSignature.CONSTRUCTOR = Accessors.getConstructorAccessor(WrappedMessageSignature.HANDLE_TYPE, byte[].class);
        }
        this.setHandle(WrappedMessageSignature.CONSTRUCTOR.invoke(bytes));
    }
    
    @Override
    protected void setHandle(final Object handle) {
        super.setHandle(handle);
        this.modifier = new StructureModifier<Object>(WrappedMessageSignature.HANDLE_TYPE).withTarget(handle);
    }
    
    public byte[] getBytes() {
        return this.modifier.withType(byte[].class).read(0);
    }
    
    public void setBytes(final byte[] bytes) {
        this.modifier.withType(byte[].class).write(0, bytes);
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getMessageSignatureClass();
    }
}
