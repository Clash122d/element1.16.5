// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.citizensnpcs.Settings;
import java.util.stream.Stream;
import java.util.Optional;
import java.util.Iterator;
import java.util.Comparator;
import net.minecraft.server.v1_16_R3.PathDestination;
import com.google.common.collect.Sets;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.server.v1_16_R3.EntityLiving;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;
import net.minecraft.server.v1_16_R3.PathEntity;
import net.minecraft.server.v1_16_R3.BlockPosition;
import java.util.Set;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.ChunkCache;
import net.minecraft.server.v1_16_R3.PathfinderAbstract;
import net.minecraft.server.v1_16_R3.Path;
import net.minecraft.server.v1_16_R3.PathPoint;
import net.minecraft.server.v1_16_R3.Pathfinder;

public class EntityPathfinder extends Pathfinder
{
    private final PathPoint[] a;
    private final int b;
    private final EntityPathfinderNormal c;
    private final Path d;
    
    public EntityPathfinder(final EntityPathfinderNormal var0, final int var1) {
        super((PathfinderAbstract)var0, var1);
        this.a = new PathPoint[32];
        this.d = new Path();
        this.c = var0;
        this.b = var1;
    }
    
    public PathEntity a(final ChunkCache var0, final EntityInsentient var1, final Set<BlockPosition> var2, final float var3, final int var4, final float var5) {
        this.d.a();
        this.c.a(var0, var1);
        final PathPoint var6 = this.c.b();
        final Map var7 = var2.stream().collect(Collectors.toMap(var0x -> this.c.a(var0x.getX(), var0x.getY(), (double)var0x.getZ()), (Function<? super Object, ?>)Function.identity()));
        final PathEntity var8 = this.a(var6, var7, var3, var4, var5);
        this.c.a();
        return var8;
    }
    
    public PathEntity a(final ChunkCache var0, final EntityLiving var1, final Set<BlockPosition> var2, final float var3, final int var4, final float var5) {
        this.d.a();
        this.c.a(var0, var1);
        final PathPoint var6 = this.c.b();
        final Map var7 = var2.stream().collect(Collectors.toMap(var0x -> this.c.a(var0x.getX(), var0x.getY(), (double)var0x.getZ()), (Function<? super Object, ?>)Function.identity()));
        final PathEntity var8 = this.a(var6, var7, var3, var4, var5);
        this.c.a();
        return var8;
    }
    
    private PathEntity a(final PathPoint var0, final BlockPosition var1, final boolean var2) {
        final List<PathPoint> var3 = Lists.newArrayList();
        PathPoint var4 = var0;
        var3.add(0, var4);
        while (var4.h != null) {
            var4 = var4.h;
            var3.add(0, var4);
        }
        return new PathEntity((List)var3, var1, var2);
    }
    
    private PathEntity a(final PathPoint var0, final Map var1, final float var2, final int var3, final float var4) {
        final Set<PathDestination> var5 = var1.keySet();
        var0.e = 0.0f;
        var0.f = this.a(var0, var5);
        var0.g = var0.f;
        this.d.a();
        this.d.a(var0);
        final ImmutableSet immutableSet = ImmutableSet.of();
        int var6 = 0;
        final Set<PathDestination> var7 = Sets.newHashSetWithExpectedSize(var5.size());
        final int var8 = (int)(this.b * var4);
        while (!this.d.e() && ++var6 < var8) {
            final PathPoint pathPoint = this.d.c();
            pathPoint.i = true;
            for (final PathDestination pathDestination : var5) {
                if (pathPoint.c((PathPoint)pathDestination) <= var3) {
                    pathDestination.e();
                    var7.add(pathDestination);
                }
            }
            if (!var7.isEmpty()) {
                break;
            }
            if (pathPoint.a(var0) >= var2) {
                continue;
            }
            for (int i = this.c.a(this.a, pathPoint), var9 = 0; var9 < i; ++var9) {
                final PathPoint var10 = this.a[var9];
                final float var11 = pathPoint.a(var10);
                final PathPoint pathPoint2 = pathPoint;
                pathPoint2.j += var11;
                final float var12 = pathPoint.e + var11 + var10.k;
                if (var10.j < var2 && (!var10.c() || var12 < var10.e)) {
                    var10.h = pathPoint;
                    var10.e = var12;
                    var10.f = this.a(var10, var5) * 1.5f;
                    if (var10.c()) {
                        this.d.a(var10, var10.e + var10.f);
                    }
                    else {
                        var10.g = var10.e + var10.f;
                        this.d.a(var10);
                    }
                }
            }
        }
        final Optional var13 = var7.isEmpty() ? this.getFallbackDestinations(var1, var5).findFirst() : var7.stream().map(var1x -> this.a(var1x.d(), var1.get(var1x), true)).min(Comparator.comparingInt(PathEntity::e));
        if (!var13.isPresent()) {
            return null;
        }
        final PathEntity var14 = var13.get();
        return var14;
    }
    
    private float a(final PathPoint var0, final Set<PathDestination> var1) {
        float var2 = Float.MAX_VALUE;
        for (final PathDestination var3 : var1) {
            final float var4 = var0.a((PathPoint)var3);
            var3.a(var4, var0);
            var2 = Math.min(var4, var2);
        }
        return var2;
    }
    
    public Stream<PathEntity> getFallbackDestinations(final Map<PathDestination, BlockPosition> var1, final Set<PathDestination> var5) {
        if (Settings.Setting.DISABLE_MC_NAVIGATION_FALLBACK.asBoolean()) {
            return Stream.empty();
        }
        return var5.stream().map(var1x -> this.a(var1x.d(), var1.get(var1x), false)).sorted(Comparator.comparingDouble(PathEntity::n).thenComparingInt(PathEntity::e));
    }
}
