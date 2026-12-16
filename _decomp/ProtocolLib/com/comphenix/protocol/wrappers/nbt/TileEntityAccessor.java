// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.nbt;

import java.util.HashMap;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.jar.asm.ClassVisitor;
import com.comphenix.net.bytebuddy.jar.asm.ClassReader;
import com.comphenix.net.bytebuddy.jar.asm.Type;
import java.io.IOException;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.bukkit.block.BlockState;

class TileEntityAccessor<T extends BlockState>
{
    private static final boolean BLOCK_DATA_INCL;
    private static final TileEntityAccessor<BlockState> EMPTY_ACCESSOR;
    private static final Map<Class<?>, TileEntityAccessor<?>> cachedAccessors;
    private static Constructor<?> nbtCompoundParserConstructor;
    private FieldAccessor tileEntityField;
    private MethodAccessor readCompound;
    private MethodAccessor writeCompound;
    
    TileEntityAccessor() {
    }
    
    private TileEntityAccessor(final FieldAccessor tileEntityField, final T state) {
        if (tileEntityField != null) {
            this.tileEntityField = tileEntityField;
            final Class<?> type = tileEntityField.getField().getType();
            this.findMethods(type, state);
        }
    }
    
    public static <T extends BlockState> TileEntityAccessor<T> getAccessor(final T state) {
        final Class<?> craftBlockState = state.getClass();
        TileEntityAccessor<?> accessor = TileEntityAccessor.cachedAccessors.get(craftBlockState);
        if (accessor == null) {
            TileEntityAccessor<?> created = null;
            FieldAccessor field = null;
            try {
                field = Accessors.getFieldAccessor(craftBlockState, MinecraftReflection.getTileEntityClass(), true);
            }
            catch (final Exception e) {
                created = TileEntityAccessor.EMPTY_ACCESSOR;
            }
            if (field != null) {
                created = new TileEntityAccessor<Object>(field, state);
            }
            accessor = TileEntityAccessor.cachedAccessors.putIfAbsent(craftBlockState, created);
            if (accessor == null) {
                accessor = created;
            }
        }
        return (TileEntityAccessor<T>)((accessor != TileEntityAccessor.EMPTY_ACCESSOR) ? accessor : null);
    }
    
    void findMethods(final Class<?> type, final T state) {
        if (TileEntityAccessor.BLOCK_DATA_INCL) {
            final Class<?> tileEntityClass = MinecraftReflection.getTileEntityClass();
            final Class<?> iBlockData = MinecraftReflection.getIBlockDataClass();
            final Class<?> nbtCompound = MinecraftReflection.getNBTCompoundClass();
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(tileEntityClass, false);
            this.writeCompound = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeVoid().parameterExactArray(iBlockData, nbtCompound).build()));
            this.readCompound = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnTypeExact(nbtCompound).parameterExactArray(nbtCompound).build()));
        }
        try {
            this.findMethodsUsingASM();
        }
        catch (final IOException exception) {
            throw new RuntimeException("Cannot find read/write methods in " + type, exception);
        }
        if (this.readCompound == null) {
            throw new RuntimeException("Unable to find read method in " + type);
        }
        if (this.writeCompound == null) {
            throw new RuntimeException("Unable to find write method in " + type);
        }
    }
    
    private void findMethodsUsingASM() throws IOException {
        final Class<?> tileEntityClass = MinecraftReflection.getTileEntityClass();
        final Class<?> nbtCompoundClass = MinecraftReflection.getNBTCompoundClass();
        final String tagCompoundName = Type.getInternalName(nbtCompoundClass);
        final String expectedDesc = "(L" + tagCompoundName + ";)";
        final ClassReader reader = new ClassReader(tileEntityClass.getCanonicalName());
        reader.accept(new ClassVisitor(589824) {
            @Override
            public MethodVisitor visitMethod(final int access, final String name, final String desc, final String signature, final String[] exceptions) {
                if (desc.startsWith(expectedDesc)) {
                    return new MethodVisitor(589824) {
                        private int readMethods;
                        private int writeMethods;
                        
                        @Override
                        public void visitMethodInsn(final int opcode, final String owner, final String name, final String desc, final boolean isInterface) {
                            if (opcode == 182 && tagCompoundName.equals(owner) && desc.startsWith("(Ljava/lang/String")) {
                                if (desc.endsWith(")V")) {
                                    ++this.writeMethods;
                                }
                                else {
                                    ++this.readMethods;
                                }
                            }
                        }
                        
                        @Override
                        public void visitEnd() {
                            if (this.readMethods > this.writeMethods) {
                                TileEntityAccessor.this.readCompound = Accessors.getMethodAccessor(tileEntityClass, name, nbtCompoundClass);
                            }
                            else if (this.writeMethods > this.readMethods) {
                                TileEntityAccessor.this.writeCompound = Accessors.getMethodAccessor(tileEntityClass, name, nbtCompoundClass);
                            }
                            super.visitEnd();
                        }
                    };
                }
                return null;
            }
        }, 0);
    }
    
    public NbtCompound readBlockState(final T state) {
        final NbtCompound output = NbtFactory.ofCompound("");
        final Object tileEntity = this.tileEntityField.get(state);
        this.writeCompound.invoke(tileEntity, NbtFactory.fromBase((NbtBase<Object>)output).getHandle());
        return output;
    }
    
    public void writeBlockState(final T state, final NbtCompound compound) {
        final Object tileEntity = this.tileEntityField.get(state);
        if (TileEntityAccessor.BLOCK_DATA_INCL) {
            final Object blockData = BukkitUnwrapper.getInstance().unwrapItem(state);
            this.readCompound.invoke(tileEntity, blockData, NbtFactory.fromBase((NbtBase<Object>)compound).getHandle());
        }
        else {
            this.readCompound.invoke(tileEntity, NbtFactory.fromBase((NbtBase<Object>)compound).getHandle());
        }
    }
    
    static {
        BLOCK_DATA_INCL = (MinecraftVersion.NETHER_UPDATE.atOrAbove() && !MinecraftVersion.CAVES_CLIFFS_1.atOrAbove());
        EMPTY_ACCESSOR = new TileEntityAccessor<BlockState>();
        cachedAccessors = new HashMap<Class<?>, TileEntityAccessor<?>>();
    }
}
