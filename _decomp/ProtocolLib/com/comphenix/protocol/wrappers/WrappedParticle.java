// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import org.bukkit.Color;
import org.joml.Vector3f;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.comphenix.protocol.reflect.StructureModifier;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.data.BlockData;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.bukkit.Particle;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class WrappedParticle<T>
{
    private static Class<?> VECTOR_3FA;
    private static MethodAccessor toBukkit;
    private static MethodAccessor getType;
    private static MethodAccessor toNMS;
    private static MethodAccessor toCraftData;
    private final Particle particle;
    private final T data;
    private final Object handle;
    
    private static void ensureMethods() {
        if (WrappedParticle.toBukkit != null && WrappedParticle.toNMS != null) {
            return;
        }
        final Class<?> particleType = MinecraftReflection.isMojangMapped() ? MinecraftReflection.getParticleTypeClass() : MinecraftReflection.getParticleClass();
        Preconditions.checkNotNull((Object)particleType, (Object)("Cannot find ParticleType class (MojMap: " + MinecraftReflection.isMojangMapped() + ")"));
        FuzzyReflection fuzzy = FuzzyReflection.fromClass(MinecraftReflection.getCraftBukkitClass("CraftParticle"));
        if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
            FuzzyMethodContract contract = FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(Particle.class).parameterExactArray(particleType).build();
            WrappedParticle.toBukkit = Accessors.getMethodAccessor(fuzzy.getMethod(contract));
            final FuzzyReflection particleParam = FuzzyReflection.fromClass(MinecraftReflection.getParticleParam(), false);
            contract = FuzzyMethodContract.newBuilder().returnTypeExact(particleType).parameterCount(0).build();
            WrappedParticle.getType = Accessors.getMethodAccessor(particleParam.getMethod(contract));
        }
        else {
            final FuzzyMethodContract contract = FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(Particle.class).parameterExactType(MinecraftReflection.getParticleParam()).build();
            WrappedParticle.toBukkit = Accessors.getMethodAccessor(fuzzy.getMethod(contract));
        }
        FuzzyMethodContract contract = FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(MinecraftReflection.getParticleParam()).parameterCount(2).build();
        WrappedParticle.toNMS = Accessors.getMethodAccessor(fuzzy.getMethod(contract));
        final Class<?> cbData = MinecraftReflection.getCraftBukkitClass("block.data.CraftBlockData");
        fuzzy = FuzzyReflection.fromClass(cbData);
        contract = FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(cbData).parameterExactArray(MinecraftReflection.getIBlockDataClass()).build();
        WrappedParticle.toCraftData = Accessors.getMethodAccessor(fuzzy.getMethod(contract));
    }
    
    private WrappedParticle(final Object handle, final Particle particle, final T data) {
        this.handle = handle;
        this.particle = particle;
        this.data = data;
    }
    
    public Particle getParticle() {
        return this.particle;
    }
    
    public T getData() {
        return this.data;
    }
    
    public Object getHandle() {
        return this.handle;
    }
    
    public static WrappedParticle fromHandle(final Object handle) {
        ensureMethods();
        Particle bukkit;
        if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
            final Object particle = WrappedParticle.getType.invoke(handle, new Object[0]);
            bukkit = (Particle)WrappedParticle.toBukkit.invoke(null, particle);
        }
        else {
            bukkit = (Particle)WrappedParticle.toBukkit.invoke(null, handle);
        }
        Object data = null;
        final Class<?> dataType = bukkit.getDataType();
        if (dataType == BlockData.class) {
            data = getBlockData(handle);
        }
        else if (dataType == Particle.DustTransition.class) {
            data = getDustTransition(handle);
        }
        else if (dataType == ItemStack.class) {
            data = getItem(handle);
        }
        else if (dataType == Particle.DustOptions.class) {
            data = getRedstone(handle);
        }
        return new WrappedParticle(handle, bukkit, (T)data);
    }
    
    private static WrappedBlockData getBlockData(final Object handle) {
        return (WrappedBlockData)new StructureModifier(handle.getClass()).withTarget(handle).withType(MinecraftReflection.getIBlockDataClass(), BukkitConverters.getWrappedBlockDataConverter()).read(0);
    }
    
    private static Object getItem(final Object handle) {
        return new StructureModifier(handle.getClass()).withTarget(handle).withType(MinecraftReflection.getItemStackClass(), BukkitConverters.getItemStackConverter()).read(0);
    }
    
    private static Object getRedstone(final Object handle) {
        int r;
        int g;
        int b;
        float size;
        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
            final StructureModifier<Object> modifier = new StructureModifier<Object>(handle.getClass()).withTarget(handle);
            final Vector3f rgb = modifier.withType(Vector3f.class).read(0);
            r = (int)(rgb.x() * 255.0f);
            g = (int)(rgb.y() * 255.0f);
            b = (int)(rgb.z() * 255.0f);
            size = modifier.withType(Float.TYPE).read(0);
        }
        else if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
            if (WrappedParticle.VECTOR_3FA == null) {
                WrappedParticle.VECTOR_3FA = MinecraftReflection.getLibraryClass("com.mojang.math.Vector3fa");
            }
            final StructureModifier<Object> modifier = new StructureModifier<Object>(handle.getClass()).withTarget(handle);
            final Object rgb2 = modifier.withType(WrappedParticle.VECTOR_3FA).read(0);
            final StructureModifier<Object> rgbModifier = new StructureModifier<Object>(WrappedParticle.VECTOR_3FA).withTarget(rgb2);
            r = (int)(rgbModifier.withType(Float.TYPE).read(0) * 255.0f);
            g = (int)(rgbModifier.withType(Float.TYPE).read(1) * 255.0f);
            b = (int)(rgbModifier.withType(Float.TYPE).read(2) * 255.0f);
            size = modifier.withType(Float.TYPE).read(0);
        }
        else {
            final StructureModifier<Float> modifier2 = new StructureModifier(handle.getClass()).withTarget(handle).withType(Float.TYPE);
            r = (int)(modifier2.read(0) * 255.0f);
            g = (int)(modifier2.read(1) * 255.0f);
            b = (int)(modifier2.read(2) * 255.0f);
            size = modifier2.read(3);
        }
        return new Particle.DustOptions(Color.fromRGB(r, g, b), size);
    }
    
    private static Object getDustTransition(final Object handle) {
        float size;
        int fromR;
        int fromG;
        int fromB;
        int toR;
        int toG;
        int toB;
        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
            final StructureModifier<Object> modifier = new StructureModifier<Object>(handle.getClass()).withTarget(handle);
            final Vector3f toRGB = modifier.withType(Vector3f.class).read(1);
            final Vector3f fromRGB = modifier.withType(Vector3f.class).read(0);
            size = modifier.withType(Float.TYPE).read(0);
            fromR = (int)(fromRGB.x() * 255.0f);
            fromG = (int)(fromRGB.y() * 255.0f);
            fromB = (int)(fromRGB.z() * 255.0f);
            toR = (int)(toRGB.x() * 255.0f);
            toG = (int)(toRGB.y() * 255.0f);
            toB = (int)(toRGB.z() * 255.0f);
        }
        else if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
            if (WrappedParticle.VECTOR_3FA == null) {
                WrappedParticle.VECTOR_3FA = MinecraftReflection.getLibraryClass("com.mojang.math.Vector3fa");
            }
            final StructureModifier<Object> modifier = new StructureModifier<Object>(handle.getClass()).withTarget(handle);
            final Object toRGB2 = modifier.withType(WrappedParticle.VECTOR_3FA).read(0);
            final Object fromRGB2 = modifier.withType(WrappedParticle.VECTOR_3FA).read(1);
            size = modifier.withType(Float.TYPE).read(0);
            final StructureModifier<Object> rgbModifier = new StructureModifier<Object>(WrappedParticle.VECTOR_3FA).withTarget(fromRGB2);
            final StructureModifier<Object> rgbModifier2 = new StructureModifier<Object>(WrappedParticle.VECTOR_3FA).withTarget(toRGB2);
            fromR = (int)(rgbModifier.withType(Float.TYPE).read(0) * 255.0f);
            fromG = (int)(rgbModifier.withType(Float.TYPE).read(1) * 255.0f);
            fromB = (int)(rgbModifier.withType(Float.TYPE).read(2) * 255.0f);
            toR = (int)(rgbModifier2.withType(Float.TYPE).read(0) * 255.0f);
            toG = (int)(rgbModifier2.withType(Float.TYPE).read(1) * 255.0f);
            toB = (int)(rgbModifier2.withType(Float.TYPE).read(2) * 255.0f);
        }
        else {
            final StructureModifier<Float> modifier2 = new StructureModifier(handle.getClass()).withTarget(handle).withType(Float.TYPE);
            toR = (int)(modifier2.read(0) * 255.0f);
            toG = (int)(modifier2.read(1) * 255.0f);
            toB = (int)(modifier2.read(2) * 255.0f);
            size = modifier2.read(3);
            fromR = (int)(modifier2.read(4) * 255.0f);
            fromG = (int)(modifier2.read(5) * 255.0f);
            fromB = (int)(modifier2.read(6) * 255.0f);
        }
        return new Particle.DustTransition(Color.fromRGB(fromR, fromG, fromB), Color.fromRGB(toR, toG, toB), size);
    }
    
    public static <T> WrappedParticle<T> create(final Particle particle, final T data) {
        ensureMethods();
        Object bukkitData = data;
        if (data instanceof WrappedBlockData) {
            final WrappedBlockData blockData = (WrappedBlockData)data;
            bukkitData = WrappedParticle.toCraftData.invoke(null, blockData.getHandle());
        }
        final Object handle = WrappedParticle.toNMS.invoke(null, particle, bukkitData);
        return new WrappedParticle<T>(handle, particle, data);
    }
}
