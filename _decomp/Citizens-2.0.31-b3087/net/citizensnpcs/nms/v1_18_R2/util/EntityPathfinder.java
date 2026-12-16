// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import java.util.List;
import com.google.common.collect.Lists;
import java.util.stream.Stream;
import java.util.Optional;
import java.util.Iterator;
import java.util.Comparator;
import com.google.common.collect.Sets;
import net.minecraft.util.profiling.metrics.MetricCategory;
import net.minecraft.util.profiling.GameProfilerFiller;
import net.minecraft.world.entity.EntityInsentient;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraft.world.level.pathfinder.PathDestination;
import java.util.Map;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.core.BlockPosition;
import java.util.Set;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.citizensnpcs.Settings;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.Pathfinder;

public class EntityPathfinder extends Pathfinder
{
    private final int maxVisitedNodes;
    private final PathPoint[] neighbors;
    private final EntityNodeEvaluator nodeEvaluator;
    private final Path openSet;
    
    public EntityPathfinder() {
        super((PathfinderAbstract)null, Settings.Setting.MAXIMUM_VISITED_NODES.asInt());
        this.neighbors = new PathPoint[32];
        this.nodeEvaluator = new EntityNodeEvaluator();
        this.openSet = new Path();
        this.maxVisitedNodes = Settings.Setting.MAXIMUM_VISITED_NODES.asInt();
    }
    
    public EntityPathfinder(final EntityNodeEvaluator var0, final int var1) {
        super((PathfinderAbstract)var0, var1);
        this.neighbors = new PathPoint[32];
        this.openSet = new Path();
        this.nodeEvaluator = var0;
        this.maxVisitedNodes = var1;
    }
    
    public PathEntity findPath(final ChunkCache var0, final EntityLiving var1, final Set<BlockPosition> var2, final float var3, final int var4, final float var5) {
        this.openSet.a();
        this.nodeEvaluator.prepare(var0, var1);
        final PathPoint var6 = this.nodeEvaluator.b();
        final Map<PathDestination, BlockPosition> var7 = var2.stream().collect(Collectors.toMap(p -> this.nodeEvaluator.a(p.u(), p.v(), (double)p.w()), (Function<? super Object, ? extends BlockPosition>)Function.identity()));
        final PathEntity var8 = this.findPath(var0.a(), var6, var7, var3, var4, var5);
        this.nodeEvaluator.a();
        return var8;
    }
    
    public PathEntity a(final ChunkCache var0, final EntityInsentient var1, final Set<BlockPosition> var2, final float var3, final int var4, final float var5) {
        this.openSet.a();
        this.nodeEvaluator.a(var0, var1);
        final PathPoint var6 = this.nodeEvaluator.b();
        final Map<PathDestination, BlockPosition> var7 = var2.stream().collect(Collectors.toMap(p -> this.nodeEvaluator.a(p.u(), p.v(), (double)p.w()), (Function<? super Object, ? extends BlockPosition>)Function.identity()));
        final PathEntity var8 = this.findPath(var0.a(), var6, var7, var3, var4, var5);
        this.nodeEvaluator.a();
        return var8;
    }
    
    private PathEntity findPath(final GameProfilerFiller var0, final PathPoint var1, final Map<PathDestination, BlockPosition> var2, final float var3, final int var4, final float var5) {
        var0.a("find_path");
        var0.a(MetricCategory.a);
        final Set<PathDestination> var6 = var2.keySet();
        var1.e = 0.0f;
        var1.f = this.getBestH(var1, var6);
        var1.g = var1.f;
        this.openSet.a();
        this.openSet.a(var1);
        int var7 = 0;
        final Set<PathDestination> var8 = Sets.newHashSetWithExpectedSize(var6.size());
        final int var9 = (int)(this.maxVisitedNodes * var5);
        while (!this.openSet.e() && ++var7 < var9) {
            final PathPoint node = this.openSet.c();
            node.i = true;
            for (final PathDestination target : var6) {
                if (node.c((PathPoint)target) <= var4) {
                    target.e();
                    var8.add(target);
                }
            }
            if (!var8.isEmpty()) {
                break;
            }
            if (node.a(var1) >= var3) {
                continue;
            }
            for (int i = this.nodeEvaluator.a(this.neighbors, node), var10 = 0; var10 < i; ++var10) {
                final PathPoint var11 = this.neighbors[var10];
                final float var12 = node.a(var11);
                final PathPoint pathPoint = node;
                pathPoint.j += var12;
                final float var13 = node.e + var12 + var11.k;
                if (var11.j < var3 && (!var11.c() || var13 < var11.e)) {
                    var11.h = node;
                    var11.e = var13;
                    var11.f = this.getBestH(var11, var6) * 1.5f;
                    if (var11.c()) {
                        this.openSet.a(var11, var11.e + var11.f);
                    }
                    else {
                        var11.g = var11.e + var11.f;
                        this.openSet.a(var11);
                    }
                }
            }
        }
        final Optional<PathEntity> var14 = var8.isEmpty() ? this.getFallbackDestinations(var2, var6).findFirst() : var8.stream().map(p -> this.reconstructPath(p.d(), var2.get(p), true)).min(Comparator.comparingInt(PathEntity::e));
        var0.c();
        if (!var14.isPresent()) {
            return null;
        }
        final PathEntity var15 = var14.get();
        return var15;
    }
    
    private float getBestH(final PathPoint var0, final Set<PathDestination> var1) {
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
        return var5.stream().map(var1x -> this.reconstructPath(var1x.d(), var1.get(var1x), false)).sorted(Comparator.comparingDouble(PathEntity::n).thenComparingInt(PathEntity::e));
    }
    
    private PathEntity reconstructPath(final PathPoint var0, final BlockPosition var1, final boolean var2) {
        final List<PathPoint> var3 = Lists.newArrayList();
        PathPoint var4 = var0;
        var3.add(0, var4);
        while (var4.h != null) {
            var4 = var4.h;
            var3.add(0, var4);
        }
        return new PathEntity((List)var3, var1, var2);
    }
}
