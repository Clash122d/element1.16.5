// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.nbt.io;

import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.wrappers.nbt.NbtList;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import com.comphenix.protocol.reflect.FieldAccessException;
import com.comphenix.protocol.wrappers.nbt.NbtWrapper;
import java.io.DataInput;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import java.io.DataOutput;
import com.comphenix.protocol.wrappers.nbt.NbtBase;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.lang.reflect.Method;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class NbtBinarySerializer
{
    public static final NbtBinarySerializer DEFAULT;
    private static final Class<?> NBT_BASE_CLASS;
    private static CodecMethod codecMethod;
    
    private static MethodAccessor getNbtLoadMethod(final Class<?>... parameters) {
        final Method method = getUtilityClass().getMethodByReturnTypeAndParameters("load", NbtBinarySerializer.NBT_BASE_CLASS, parameters);
        return Accessors.getMethodAccessor(method);
    }
    
    private static FuzzyReflection getUtilityClass() {
        return FuzzyReflection.fromClass(MinecraftReflection.getNbtCompressedStreamToolsClass(), true);
    }
    
    private static CodecMethod getCodecMethod() {
        if (NbtBinarySerializer.codecMethod == null) {
            if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                NbtBinarySerializer.codecMethod = new LoadMethodConfigPhaseUpdate();
            }
            else {
                NbtBinarySerializer.codecMethod = new LoadMethodSkinUpdate();
            }
        }
        return NbtBinarySerializer.codecMethod;
    }
    
    public <T> void serialize(final NbtBase<T> value, final DataOutput destination) {
        getCodecMethod().writeNbt(NbtFactory.fromBase(value).getHandle(), destination);
    }
    
    public <TType> NbtWrapper<TType> deserialize(final DataInput source) {
        try {
            return NbtFactory.fromNMS(getCodecMethod().loadNbt(source), null);
        }
        catch (final Exception e) {
            throw new FieldAccessException("Unable to read NBT from " + source, e);
        }
    }
    
    public NbtCompound deserializeCompound(final DataInput source) {
        return (NbtCompound)this.deserialize(source);
    }
    
    public <T> NbtList<T> deserializeList(final DataInput source) {
        return (NbtList)this.deserialize(source);
    }
    
    static {
        DEFAULT = new NbtBinarySerializer();
        NBT_BASE_CLASS = MinecraftReflection.getNBTBaseClass();
    }
    
    private static class LoadMethodSkinUpdate implements CodecMethod
    {
        private final Class<?> readLimitClass;
        private final Object readLimiter;
        private final MethodAccessor readNbt;
        private final MethodAccessor writeNBT;
        
        private LoadMethodSkinUpdate() {
            this.readLimitClass = MinecraftReflection.getNBTReadLimiterClass();
            this.readLimiter = FuzzyReflection.fromClass(this.readLimitClass).getSingleton();
            this.readNbt = getNbtLoadMethod((Class<?>[])new Class[] { DataInput.class, Integer.TYPE, this.readLimitClass });
            this.writeNBT = Accessors.getMethodAccessor(getUtilityClass().getMethodByParameters("writeNBT", MinecraftReflection.getNBTBaseClass(), DataOutput.class));
        }
        
        @Override
        public Object loadNbt(final DataInput input) {
            return this.readNbt.invoke(null, input, 0, this.readLimiter);
        }
        
        @Override
        public void writeNbt(final Object nbt, final DataOutput target) {
            this.writeNBT.invoke(null, nbt, target);
        }
    }
    
    private static class LoadMethodConfigPhaseUpdate implements CodecMethod
    {
        private final Class<?> readLimitClass;
        private final Object readLimiter;
        private final MethodAccessor readNbt;
        private final MethodAccessor writeNbt;
        
        public LoadMethodConfigPhaseUpdate() {
            this.readLimitClass = MinecraftReflection.getNBTReadLimiterClass();
            this.readLimiter = FuzzyReflection.fromClass(this.readLimitClass).getSingleton();
            final String readNbtMethodName = MinecraftReflection.isMojangMapped() ? "readAnyTag" : "b";
            final String writeNbtMethodName = MinecraftReflection.isMojangMapped() ? "writeAnyTag" : "a";
            final Method readNbtMethod = getUtilityClass().getMethod(FuzzyMethodContract.newBuilder().nameExact(readNbtMethodName).returnTypeExact(MinecraftReflection.getNBTBaseClass()).parameterExactArray(DataInput.class, this.readLimitClass).build());
            this.readNbt = Accessors.getMethodAccessor(readNbtMethod);
            final Method writeNbtMethod = getUtilityClass().getMethod(FuzzyMethodContract.newBuilder().nameExact(writeNbtMethodName).parameterExactArray(MinecraftReflection.getNBTBaseClass(), DataOutput.class).build());
            this.writeNbt = Accessors.getMethodAccessor(writeNbtMethod);
        }
        
        @Override
        public Object loadNbt(final DataInput input) {
            return this.readNbt.invoke(null, input, this.readLimiter);
        }
        
        @Override
        public void writeNbt(final Object nbt, final DataOutput target) {
            this.writeNbt.invoke(null, nbt, target);
        }
    }
    
    private interface CodecMethod
    {
        Object loadNbt(final DataInput p0);
        
        void writeNbt(final Object p0, final DataOutput p1);
    }
}
