// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

import java.util.function.Supplier;
import com.sk89q.worldedit.math.Vector3;
import java.util.concurrent.ThreadLocalRandom;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.HashMultimap;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Doubles;
import java.lang.invoke.MethodType;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.MethodHandles;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.noise.RidgedMultiFractalNoise;
import com.sk89q.worldedit.math.noise.VoronoiNoise;
import com.sk89q.worldedit.math.noise.PerlinNoise;
import com.google.common.collect.SetMultimap;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMap;
import java.lang.invoke.MethodHandle;

public final class Functions
{
    private static final MethodHandle DOUBLE_VALUE;
    private static final Int2ObjectMap<double[]> globalMegaBuffer;
    private final Int2ObjectMap<double[]> megaBuffer;
    private final SetMultimap<String, MethodHandle> map;
    private ExpressionEnvironment environment;
    private static final ThreadLocal<PerlinNoise> localPerlin;
    private static final ThreadLocal<VoronoiNoise> localVoronoi;
    private static final ThreadLocal<RidgedMultiFractalNoise> localRidgedMulti;
    
    static Functions create() {
        return new Functions();
    }
    
    private static MethodHandle clean(MethodHandle handle) {
        final boolean wasVarargs = handle.isVarargsCollector();
        handle = handle.asType(handle.type().wrap());
        if (handle.type().returnType() != Double.class) {
            Preconditions.checkState(Number.class.isAssignableFrom(handle.type().returnType()), (Object)"Function does not return a number");
            handle = handle.asType(handle.type().changeReturnType((Class<?>)Number.class));
            handle = MethodHandles.filterReturnValue(handle, Functions.DOUBLE_VALUE);
        }
        if (wasVarargs) {
            handle = handle.asVarargsCollector(handle.type().parameterType(handle.type().parameterCount() - 1));
        }
        return handle;
    }
    
    private static void addMathHandles(final SetMultimap<String, MethodHandle> map, final MethodHandles.Lookup lookup) throws NoSuchMethodException, IllegalAccessException {
        for (final String name : ImmutableList.of((Object)"sin", (Object)"cos", (Object)"tan", (Object)"asin", (Object)"acos", (Object)"atan", (Object)"sinh", (Object)"cosh", (Object)"tanh", (Object)"sqrt", (Object)"cbrt", (Object)"abs", (Object[])new String[] { "ceil", "floor", "rint", "exp", "log", "log10" })) {
            map.put((Object)name, (Object)lookup.findStatic(Math.class, name, MethodType.methodType(Double.TYPE, Double.TYPE)));
        }
        map.put((Object)"ln", (Object)lookup.findStatic(Math.class, "log", MethodType.methodType(Double.TYPE, Double.TYPE)));
        map.put((Object)"round", (Object)lookup.findStatic(Math.class, "round", MethodType.methodType(Long.TYPE, Double.TYPE)));
        map.put((Object)"atan2", (Object)lookup.findStatic(Math.class, "atan2", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE)));
        map.put((Object)"min", (Object)lookup.findStatic(Doubles.class, "min", MethodType.methodType(Double.TYPE, double[].class)).asVarargsCollector(double[].class));
        map.put((Object)"max", (Object)lookup.findStatic(Doubles.class, "max", MethodType.methodType(Double.TYPE, double[].class)).asVarargsCollector(double[].class));
    }
    
    private static void addStaticFunctionHandles(final SetMultimap<String, MethodHandle> map, final MethodHandles.Lookup lookup) throws NoSuchMethodException, IllegalAccessException {
        map.put((Object)"rotate", (Object)lookup.findStatic(Functions.class, "rotate", MethodType.methodType(Double.TYPE, LocalSlot.Variable.class, LocalSlot.Variable.class, Double.TYPE)));
        map.put((Object)"swap", (Object)lookup.findStatic(Functions.class, "swap", MethodType.methodType(Double.TYPE, LocalSlot.Variable.class, LocalSlot.Variable.class)));
        map.put((Object)"gmegabuf", (Object)lookup.findStatic(Functions.class, "gmegabuf", MethodType.methodType(Double.TYPE, Double.TYPE)));
        map.put((Object)"gmegabuf", (Object)lookup.findStatic(Functions.class, "gmegabuf", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE)));
        map.put((Object)"gclosest", (Object)lookup.findStatic(Functions.class, "gclosest", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE)));
        map.put((Object)"random", (Object)lookup.findStatic(Functions.class, "random", MethodType.methodType(Double.TYPE)));
        map.put((Object)"randint", (Object)lookup.findStatic(Functions.class, "randint", MethodType.methodType(Double.TYPE, Double.TYPE)));
        map.put((Object)"perlin", (Object)lookup.findStatic(Functions.class, "perlin", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE)));
        map.put((Object)"voronoi", (Object)lookup.findStatic(Functions.class, "voronoi", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE)));
        map.put((Object)"ridgedmulti", (Object)lookup.findStatic(Functions.class, "ridgedmulti", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE)));
    }
    
    private void addInstanceFunctionHandles(final SetMultimap<String, MethodHandle> map, final MethodHandles.Lookup lookup) throws NoSuchMethodException, IllegalAccessException {
        map.put((Object)"megabuf", (Object)lookup.findSpecial(Functions.class, "megabuf", MethodType.methodType(Double.TYPE, Double.TYPE), Functions.class).bindTo(this));
        map.put((Object)"megabuf", (Object)lookup.findSpecial(Functions.class, "megabuf", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE), Functions.class).bindTo(this));
        map.put((Object)"closest", (Object)lookup.findSpecial(Functions.class, "closest", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE), Functions.class).bindTo(this));
        map.put((Object)"query", (Object)lookup.findSpecial(Functions.class, "query", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, LocalSlot.class, LocalSlot.class), Functions.class).bindTo(this));
        map.put((Object)"queryAbs", (Object)lookup.findSpecial(Functions.class, "queryAbs", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, LocalSlot.class, LocalSlot.class), Functions.class).bindTo(this));
        map.put((Object)"queryRel", (Object)lookup.findSpecial(Functions.class, "queryRel", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, LocalSlot.class, LocalSlot.class), Functions.class).bindTo(this));
    }
    
    private static double rotate(final LocalSlot.Variable x, final LocalSlot.Variable y, final double angle) {
        final double cosF = Math.cos(angle);
        final double sinF = Math.sin(angle);
        final double xOld = x.getValue();
        final double yOld = y.getValue();
        x.setValue(xOld * cosF - yOld * sinF);
        y.setValue(xOld * sinF + yOld * cosF);
        return 0.0;
    }
    
    private static double swap(final LocalSlot.Variable x, final LocalSlot.Variable y) {
        final double tmp = x.getValue();
        x.setValue(y.getValue());
        y.setValue(tmp);
        return 0.0;
    }
    
    private Functions() {
        this.megaBuffer = new Int2ObjectOpenHashMap<double[]>();
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        final SetMultimap<String, MethodHandle> map = (SetMultimap<String, MethodHandle>)HashMultimap.create();
        try {
            addMathHandles(map, lookup);
            addStaticFunctionHandles(map, lookup);
            this.addInstanceFunctionHandles(map, lookup);
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
        this.map = (SetMultimap<String, MethodHandle>)ImmutableSetMultimap.copyOf(Multimaps.transformValues((Multimap)map, Functions::clean));
    }
    
    public SetMultimap<String, MethodHandle> getMap() {
        return this.map;
    }
    
    public ExpressionEnvironment getEnvironment() {
        return this.environment;
    }
    
    public void setEnvironment(final ExpressionEnvironment environment) {
        this.environment = environment;
    }
    
    private static double[] getSubBuffer(final Int2ObjectMap<double[]> megabuf, final int key) {
        return megabuf.computeIfAbsent(key, k -> new double[1024]);
    }
    
    private static double getBufferItem(final Int2ObjectMap<double[]> megabuf, final int index) {
        return getSubBuffer(megabuf, index & 0xFFFFFC00)[index & 0x3FF];
    }
    
    private static double setBufferItem(final Int2ObjectMap<double[]> megabuf, final int index, final double value) {
        return getSubBuffer(megabuf, index & 0xFFFFFC00)[index & 0x3FF] = value;
    }
    
    private static double gmegabuf(final double index) {
        return getBufferItem(Functions.globalMegaBuffer, (int)index);
    }
    
    private static double gmegabuf(final double index, final double value) {
        return setBufferItem(Functions.globalMegaBuffer, (int)index, value);
    }
    
    private double megabuf(final double index) {
        return getBufferItem(this.megaBuffer, (int)index);
    }
    
    private double megabuf(final double index, final double value) {
        return setBufferItem(this.megaBuffer, (int)index, value);
    }
    
    private double closest(final double x, final double y, final double z, final double index, final double count, final double stride) {
        return findClosest(this.megaBuffer, x, y, z, (int)index, (int)count, (int)stride);
    }
    
    private static double gclosest(final double x, final double y, final double z, final double index, final double count, final double stride) {
        return findClosest(Functions.globalMegaBuffer, x, y, z, (int)index, (int)count, (int)stride);
    }
    
    private static double findClosest(final Int2ObjectMap<double[]> megabuf, final double x, final double y, final double z, int index, final int count, final int stride) {
        int closestIndex = -1;
        double minDistanceSquared = Double.MAX_VALUE;
        for (int i = 0; i < count; ++i) {
            final double currentX = getBufferItem(megabuf, index) - x;
            final double currentY = getBufferItem(megabuf, index + 1) - y;
            final double currentZ = getBufferItem(megabuf, index + 2) - z;
            final double currentDistanceSquared = currentX * currentX + currentY * currentY + currentZ * currentZ;
            if (currentDistanceSquared < minDistanceSquared) {
                minDistanceSquared = currentDistanceSquared;
                closestIndex = index;
            }
            index += stride;
        }
        return closestIndex;
    }
    
    private static double random() {
        return ThreadLocalRandom.current().nextDouble();
    }
    
    private static double randint(final double max) {
        return ThreadLocalRandom.current().nextInt((int)Math.floor(max));
    }
    
    private static double perlin(final double seed, final double x, final double y, final double z, final double frequency, final double octaves, final double persistence) {
        final PerlinNoise perlin = Functions.localPerlin.get();
        try {
            perlin.setSeed((int)seed);
            perlin.setFrequency(frequency);
            perlin.setOctaveCount((int)octaves);
            perlin.setPersistence(persistence);
        }
        catch (final IllegalArgumentException e) {
            throw new EvaluationException(0, "Perlin noise error: " + e.getMessage());
        }
        return perlin.noise();
    }
    
    private static double voronoi(final double seed, final double x, final double y, final double z, final double frequency) {
        final VoronoiNoise voronoi = Functions.localVoronoi.get();
        try {
            voronoi.setSeed((int)seed);
            voronoi.setFrequency(frequency);
        }
        catch (final IllegalArgumentException e) {
            throw new EvaluationException(0, "Voronoi error: " + e.getMessage());
        }
        return voronoi.noise();
    }
    
    private static double ridgedmulti(final double seed, final double x, final double y, final double z, final double frequency, final double octaves) {
        final RidgedMultiFractalNoise ridgedMulti = Functions.localRidgedMulti.get();
        try {
            ridgedMulti.setSeed((int)seed);
            ridgedMulti.setFrequency(frequency);
            ridgedMulti.setOctaveCount((int)octaves);
        }
        catch (final IllegalArgumentException e) {
            throw new EvaluationException(0, "Ridged multi error: " + e.getMessage());
        }
        return ridgedMulti.noise();
    }
    
    private static double queryInternal(final LocalSlot type, final LocalSlot data, final double typeId, final double dataValue) {
        final double ret = ((type.getValue() == -1.0 || typeId == type.getValue()) && (data.getValue() == -1.0 || dataValue == data.getValue())) ? 1.0 : 0.0;
        if (type instanceof final LocalSlot.Variable variable) {
            variable.setValue(typeId);
        }
        if (data instanceof final LocalSlot.Variable variable2) {
            variable2.setValue(dataValue);
        }
        return ret;
    }
    
    private double query(final double x, final double y, final double z, final LocalSlot type, final LocalSlot data) {
        final double typeId = this.environment.getBlockType(x, y, z);
        final double dataValue = this.environment.getBlockData(x, y, z);
        return queryInternal(type, data, typeId, dataValue);
    }
    
    private double queryAbs(final double x, final double y, final double z, final LocalSlot type, final LocalSlot data) {
        final double typeId = this.environment.getBlockTypeAbs(x, y, z);
        final double dataValue = this.environment.getBlockDataAbs(x, y, z);
        return queryInternal(type, data, typeId, dataValue);
    }
    
    private double queryRel(final double x, final double y, final double z, final LocalSlot type, final LocalSlot data) {
        final double typeId = this.environment.getBlockTypeRel(x, y, z);
        final double dataValue = this.environment.getBlockDataRel(x, y, z);
        return queryInternal(type, data, typeId, dataValue);
    }
    
    static {
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        try {
            DOUBLE_VALUE = lookup.findVirtual(Number.class, "doubleValue", MethodType.methodType(Double.TYPE));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
        globalMegaBuffer = new Int2ObjectOpenHashMap<double[]>();
        localPerlin = ThreadLocal.withInitial((Supplier<? extends PerlinNoise>)PerlinNoise::new);
        localVoronoi = ThreadLocal.withInitial((Supplier<? extends VoronoiNoise>)VoronoiNoise::new);
        localRidgedMulti = ThreadLocal.withInitial((Supplier<? extends RidgedMultiFractalNoise>)RidgedMultiFractalNoise::new);
    }
}
