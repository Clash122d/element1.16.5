// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.google.common.primitives.Longs;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class WrappedSaltedSignature extends AbstractWrapper
{
    private static ConstructorAccessor CONSTRUCTOR;
    private final StructureModifier<Object> modifier;
    
    public WrappedSaltedSignature(final Object handle) {
        super(MinecraftReflection.getSaltedSignatureClass());
        this.setHandle(handle);
        this.modifier = new StructureModifier<Object>(MinecraftReflection.getSaltedSignatureClass()).withTarget(handle);
    }
    
    public WrappedSaltedSignature(final long salt, final byte[] signature) {
        super(MinecraftReflection.getSaltedSignatureClass());
        if (WrappedSaltedSignature.CONSTRUCTOR == null) {
            WrappedSaltedSignature.CONSTRUCTOR = Accessors.getConstructorAccessor(this.getHandleType(), Long.TYPE, byte[].class);
        }
        this.setHandle(WrappedSaltedSignature.CONSTRUCTOR.invoke(salt, signature));
        this.modifier = new StructureModifier<Object>(MinecraftReflection.getSaltedSignatureClass()).withTarget(this.handle);
    }
    
    public boolean isSigned() {
        return this.getSignature().length > 0;
    }
    
    public long getSalt() {
        return this.modifier.withType(Long.TYPE).read(0);
    }
    
    public void setSalt(final long salt) {
        this.modifier.withType(Long.TYPE).write(0, salt);
    }
    
    public byte[] getSignature() {
        return this.modifier.withType(byte[].class).read(0);
    }
    
    public void setSignature(final byte[] signature) {
        this.modifier.withType(byte[].class).write(0, signature);
    }
    
    public byte[] getSaltBytes() {
        return Longs.toByteArray(this.getSalt());
    }
}
