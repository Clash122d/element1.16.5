// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.BlockCampfire;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BlockFenceGate;
import net.minecraft.world.level.block.BlockLeaves;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.block.BlockDoor;
import net.minecraft.tags.TagsBlock;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.world.level.material.FluidTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.entity.EntityInsentient;
import java.util.Iterator;
import java.util.EnumSet;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.block.BlockMinecartTrackAbstract;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.util.MathHelper;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.level.pathfinder.PathPoint;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.world.phys.AxisAlignedBB;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import net.minecraft.world.level.pathfinder.PathType;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;

public class EntityNodeEvaluator extends EntityNodeEvaluatorBase
{
    private final Long2ObjectMap<PathType> l;
    private final Object2BooleanMap<AxisAlignedBB> m;
    protected float oldWaterCost;
    
    public EntityNodeEvaluator() {
        this.l = (Long2ObjectMap<PathType>)new Long2ObjectOpenHashMap();
        this.m = (Object2BooleanMap<AxisAlignedBB>)new Object2BooleanOpenHashMap();
    }
    
    private boolean canReachWithoutCollision(final PathPoint var0) {
        Vec3D var = new Vec3D(var0.a - this.mob.dc(), var0.b - this.mob.de(), var0.c - this.mob.di());
        AxisAlignedBB var2 = this.mob.cw();
        final int var3 = MathHelper.e(var.f() / var2.a());
        var = var.a((double)(1.0f / var3));
        for (int var4 = 1; var4 <= var3; ++var4) {
            var2 = var2.c(var);
            if (this.hasCollisions(var2)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void a() {
        this.mvmt.setPathfindingMalus(PathType.j, this.oldWaterCost);
        this.l.clear();
        this.m.clear();
        super.a();
    }
    
    protected PathType evaluateBlockPathType(final IBlockAccess var0, final boolean var1, final boolean var2, final BlockPosition var3, PathType var4) {
        if (var4 == PathType.u && var1 && var2) {
            var4 = PathType.d;
        }
        if (var4 == PathType.t && !var2) {
            var4 = PathType.a;
        }
        if (var4 == PathType.l && !(var0.a_(var3).b() instanceof BlockMinecartTrackAbstract) && !(var0.a_(var3.c()).b() instanceof BlockMinecartTrackAbstract)) {
            var4 = PathType.m;
        }
        if (var4 == PathType.x) {
            var4 = PathType.a;
        }
        return var4;
    }
    
    protected PathPoint findAcceptedNode(final int var0, int var1, final int var2, final int var3, final double var4, final EnumDirection var6, final PathType var7) {
        PathPoint var8 = null;
        final BlockPosition.MutableBlockPosition var9 = new BlockPosition.MutableBlockPosition();
        final double var10 = this.getFloorLevel((BlockPosition)var9.d(var0, var1, var2));
        if (var10 - var4 > 1.125) {
            return null;
        }
        PathType var11 = this.getCachedBlockType(this.mob, var0, var1, var2);
        float var12 = this.mvmt.getPathfindingMalus(var11);
        final double var13 = this.mob.cT() / 2.0;
        if (var12 >= 0.0f) {
            var8 = this.a(var0, var1, var2);
            var8.l = var11;
            var8.k = Math.max(var8.k, var12);
        }
        if (var7 == PathType.h && var8 != null && var8.k >= 0.0f && !this.canReachWithoutCollision(var8)) {
            var8 = null;
        }
        if (var11 == PathType.c || (this.isAmphibious() && var11 == PathType.j)) {
            return var8;
        }
        if ((var8 == null || var8.k < 0.0f) && var3 > 0 && var11 != PathType.h && var11 != PathType.m && var11 != PathType.e && var11 != PathType.f) {
            var8 = this.findAcceptedNode(var0, var1 + 1, var2, var3 - 1, var4, var6, var7);
            if (var8 != null && (var8.l == PathType.b || var8.l == PathType.c) && this.mob.cT() < 1.0f) {
                final double var14 = var0 - var6.i() + 0.5;
                final double var15 = var2 - var6.k() + 0.5;
                final AxisAlignedBB var16 = new AxisAlignedBB(var14 - var13, getFloorLevel((IBlockAccess)this.a, (BlockPosition)var9.c(var14, (double)(var1 + 1), var15)) + 0.001, var15 - var13, var14 + var13, this.mob.cU() + getFloorLevel((IBlockAccess)this.a, (BlockPosition)var9.d(var8.a, var8.b, var8.c)) - 0.002, var15 + var13);
                if (this.hasCollisions(var16)) {
                    var8 = null;
                }
            }
        }
        if (!this.isAmphibious() && var11 == PathType.j && !this.f()) {
            if (this.getCachedBlockType(this.mob, var0, var1 - 1, var2) != PathType.j) {
                return var8;
            }
            while (var1 > this.mob.s.u_()) {
                --var1;
                var11 = this.getCachedBlockType(this.mob, var0, var1, var2);
                if (var11 != PathType.j) {
                    return var8;
                }
                var8 = this.a(var0, var1, var2);
                var8.l = var11;
                var8.k = Math.max(var8.k, this.mvmt.getPathfindingMalus(var11));
            }
        }
        if (var11 == PathType.b) {
            int var17 = 0;
            final int var18 = var1;
            while (var11 == PathType.b) {
                if (--var1 < this.mob.s.u_()) {
                    final PathPoint var19 = this.a(var0, var18, var2);
                    var19.l = PathType.a;
                    var19.k = -1.0f;
                    return var19;
                }
                if (var17++ >= this.mob.cj()) {
                    final PathPoint var19 = this.a(var0, var1, var2);
                    var19.l = PathType.a;
                    var19.k = -1.0f;
                    return var19;
                }
                var11 = this.getCachedBlockType(this.mob, var0, var1, var2);
                var12 = this.mvmt.getPathfindingMalus(var11);
                if (var11 != PathType.b && var12 >= 0.0f) {
                    var8 = this.a(var0, var1, var2);
                    var8.l = var11;
                    var8.k = Math.max(var8.k, var12);
                    break;
                }
                if (var12 < 0.0f) {
                    final PathPoint var19 = this.a(var0, var1, var2);
                    var19.l = PathType.a;
                    var19.k = -1.0f;
                    return var19;
                }
            }
        }
        if (var11 == PathType.h) {
            var8 = this.a(var0, var1, var2);
            var8.i = true;
            var8.l = var11;
            var8.k = var11.a();
        }
        return var8;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3) {
        return getBlockPathTypeStatic(var0, new BlockPosition.MutableBlockPosition(var1, var2, var3));
    }
    
    public PathType getBlockPathType(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityLiving var4, final int var5, final int var6, final int var7, final boolean var8, final boolean var9) {
        final EnumSet<PathType> var10 = EnumSet.noneOf(PathType.class);
        PathType var11 = PathType.a;
        final BlockPosition var12 = var4.cW();
        var11 = this.getBlockPathTypes(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12);
        if (var10.contains(PathType.h)) {
            return PathType.h;
        }
        if (var10.contains(PathType.m)) {
            return PathType.m;
        }
        PathType var13 = PathType.a;
        for (final PathType var14 : var10) {
            if (this.mvmt.getPathfindingMalus(var14) < 0.0f) {
                return var14;
            }
            if (this.mvmt.getPathfindingMalus(var14) < this.mvmt.getPathfindingMalus(var13)) {
                continue;
            }
            var13 = var14;
        }
        if (var11 == PathType.b && this.mvmt.getPathfindingMalus(var13) == 0.0f && var5 <= 1) {
            return PathType.b;
        }
        return var13;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityInsentient var4, final int var5, final int var6, final int var7, final boolean var8, final boolean var9) {
        final EnumSet<PathType> var10 = EnumSet.noneOf(PathType.class);
        PathType var11 = PathType.a;
        final BlockPosition var12 = var4.cW();
        var11 = this.getBlockPathTypes(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12);
        if (var10.contains(PathType.h)) {
            return PathType.h;
        }
        if (var10.contains(PathType.m)) {
            return PathType.m;
        }
        PathType var13 = PathType.a;
        for (final PathType var14 : var10) {
            if (var4.a(var14) < 0.0f) {
                return var14;
            }
            if (var4.a(var14) < var4.a(var13)) {
                continue;
            }
            var13 = var14;
        }
        if (var11 == PathType.b && var4.a(var13) == 0.0f && var5 <= 1) {
            return PathType.b;
        }
        return var13;
    }
    
    private PathType getBlockPathType(final EntityLiving var0, final BlockPosition var1) {
        return this.getCachedBlockType(var0, var1.u(), var1.v(), var1.w());
    }
    
    public PathType getBlockPathTypee(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityLiving var4, final int var5, final int var6, final int var7, final boolean var8, final boolean var9) {
        final EnumSet<PathType> var10 = EnumSet.noneOf(PathType.class);
        PathType var11 = PathType.a;
        final BlockPosition var12 = var4.cW();
        var11 = this.getBlockPathTypes(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12);
        if (var10.contains(PathType.h)) {
            return PathType.h;
        }
        if (var10.contains(PathType.m)) {
            return PathType.m;
        }
        PathType var13 = PathType.a;
        for (final PathType var14 : var10) {
            if (this.mvmt.getPathfindingMalus(var14) < 0.0f) {
                return var14;
            }
            if (this.mvmt.getPathfindingMalus(var14) < this.mvmt.getPathfindingMalus(var13)) {
                continue;
            }
            var13 = var14;
        }
        if (var11 == PathType.b && this.mvmt.getPathfindingMalus(var13) == 0.0f && var5 <= 1) {
            return PathType.b;
        }
        return var13;
    }
    
    public PathType getBlockPathTypes(final IBlockAccess var0, final int var1, final int var2, final int var3, final int var4, final int var5, final int var6, final boolean var7, final boolean var8, final EnumSet<PathType> var9, PathType var10, final BlockPosition var11) {
        for (int var12 = 0; var12 < var4; ++var12) {
            for (int var13 = 0; var13 < var5; ++var13) {
                for (int var14 = 0; var14 < var6; ++var14) {
                    final int var15 = var12 + var1;
                    final int var16 = var13 + var2;
                    final int var17 = var14 + var3;
                    PathType var18 = this.a(var0, var15, var16, var17);
                    var18 = this.evaluateBlockPathType(var0, var7, var8, var11, var18);
                    if (var12 == 0 && var13 == 0 && var14 == 0) {
                        var10 = var18;
                    }
                    var9.add(var18);
                }
            }
        }
        return var10;
    }
    
    protected PathType getCachedBlockType(final EntityLiving var0, final int var1, final int var2, final int var3) {
        return (PathType)this.l.computeIfAbsent(BlockPosition.a(var1, var2, var3), var4 -> this.getBlockPathType((IBlockAccess)this.a, var1, var2, var3, var0, this.d, this.e, this.f, this.e(), this.d()));
    }
    
    protected PathType getCachedBlockType(final EntityInsentient var0, final int var1, final int var2, final int var3) {
        return (PathType)this.l.computeIfAbsent(BlockPosition.a(var1, var2, var3), var4 -> this.a((IBlockAccess)this.a, var1, var2, var3, var0, this.d, this.e, this.f, this.e(), this.d()));
    }
    
    protected double getFloorLevel(final BlockPosition var0) {
        return getFloorLevel((IBlockAccess)this.a, var0);
    }
    
    public PathDestination a(final double var0, final double var2, final double var4) {
        return new PathDestination(this.a(MathHelper.b(var0), MathHelper.b(var2), MathHelper.b(var4)));
    }
    
    public int a(final PathPoint[] var0, final PathPoint var1) {
        int var2 = 0;
        int var3 = 0;
        final PathType var4 = this.getCachedBlockType(this.mob, var1.a, var1.b + 1, var1.c);
        final PathType var5 = this.getCachedBlockType(this.mob, var1.a, var1.b, var1.c);
        if (this.mvmt.getPathfindingMalus(var4) >= 0.0f && var5 != PathType.y) {
            var3 = MathHelper.d(Math.max(1.0f, this.mob.P));
        }
        final double var6 = this.getFloorLevel(new BlockPosition(var1.a, var1.b, var1.c));
        final PathPoint var7 = this.findAcceptedNode(var1.a, var1.b, var1.c + 1, var3, var6, EnumDirection.d, var5);
        if (this.isNeighborValid(var7, var1)) {
            var0[var2++] = var7;
        }
        final PathPoint var8 = this.findAcceptedNode(var1.a - 1, var1.b, var1.c, var3, var6, EnumDirection.e, var5);
        if (this.isNeighborValid(var8, var1)) {
            var0[var2++] = var8;
        }
        final PathPoint var9 = this.findAcceptedNode(var1.a + 1, var1.b, var1.c, var3, var6, EnumDirection.f, var5);
        if (this.isNeighborValid(var9, var1)) {
            var0[var2++] = var9;
        }
        final PathPoint var10 = this.findAcceptedNode(var1.a, var1.b, var1.c - 1, var3, var6, EnumDirection.c, var5);
        if (this.isNeighborValid(var10, var1)) {
            var0[var2++] = var10;
        }
        final PathPoint var11 = this.findAcceptedNode(var1.a - 1, var1.b, var1.c - 1, var3, var6, EnumDirection.c, var5);
        if (this.isDiagonalValid(var1, var8, var10, var11)) {
            var0[var2++] = var11;
        }
        final PathPoint var12 = this.findAcceptedNode(var1.a + 1, var1.b, var1.c - 1, var3, var6, EnumDirection.c, var5);
        if (this.isDiagonalValid(var1, var9, var10, var12)) {
            var0[var2++] = var12;
        }
        final PathPoint var13 = this.findAcceptedNode(var1.a - 1, var1.b, var1.c + 1, var3, var6, EnumDirection.d, var5);
        if (this.isDiagonalValid(var1, var8, var7, var13)) {
            var0[var2++] = var13;
        }
        final PathPoint var14 = this.findAcceptedNode(var1.a + 1, var1.b, var1.c + 1, var3, var6, EnumDirection.d, var5);
        if (this.isDiagonalValid(var1, var9, var7, var14)) {
            var0[var2++] = var14;
        }
        return var2;
    }
    
    public PathPoint b() {
        final BlockPosition.MutableBlockPosition var1 = new BlockPosition.MutableBlockPosition();
        int var2 = this.mob.dd();
        IBlockData var3 = this.a.a_((BlockPosition)var1.c(this.mob.dc(), (double)var2, this.mob.di()));
        if (this.mob.a(var3.o())) {
            while (this.mob.a(var3.o())) {
                ++var2;
                var3 = this.a.a_((BlockPosition)var1.c(this.mob.dc(), (double)var2, this.mob.di()));
            }
            --var2;
        }
        else if (this.f() && this.mob.aQ()) {
            while (var3.a(Blocks.A) || var3.o() == FluidTypes.c.a(false)) {
                ++var2;
                var3 = this.a.a_((BlockPosition)var1.c(this.mob.dc(), (double)var2, this.mob.di()));
            }
            --var2;
        }
        else if (this.mob.aw()) {
            var2 = MathHelper.b(this.mob.de() + 0.5);
        }
        else {
            BlockPosition blockPos;
            for (blockPos = this.mob.cW(); (this.a.a_(blockPos).g() || this.a.a_(blockPos).a((IBlockAccess)this.a, blockPos, PathMode.a)) && blockPos.v() > this.mob.s.u_(); blockPos = blockPos.c()) {}
            var2 = blockPos.b().v();
        }
        final BlockPosition var4 = this.mob.cW();
        final PathType var5 = this.getCachedBlockType(this.mob, var4.u(), var2, var4.w());
        if (this.mvmt.getPathfindingMalus(var5) < 0.0f) {
            final AxisAlignedBB aABB = this.mob.cw();
            if (this.hasPositiveMalus((BlockPosition)var1.c(aABB.a, (double)var2, aABB.c)) || this.hasPositiveMalus((BlockPosition)var1.c(aABB.a, (double)var2, aABB.f)) || this.hasPositiveMalus((BlockPosition)var1.c(aABB.d, (double)var2, aABB.c)) || this.hasPositiveMalus((BlockPosition)var1.c(aABB.d, (double)var2, aABB.f))) {
                final PathPoint var6 = this.b((BlockPosition)var1);
                var6.l = this.getBlockPathType(this.mob, var6.a());
                var6.k = this.mvmt.getPathfindingMalus(var6.l);
                return var6;
            }
        }
        final PathPoint var7 = this.a(var4.u(), var2, var4.w());
        var7.l = this.getBlockPathType(this.mob, var7.a());
        var7.k = this.mvmt.getPathfindingMalus(var7.l);
        return var7;
    }
    
    private boolean hasCollisions(final AxisAlignedBB var0) {
        return this.m.computeIfAbsent((Object)var0, var1 -> !this.a.a((Entity)this.mob, var0));
    }
    
    private boolean hasPositiveMalus(final BlockPosition var0) {
        final PathType var = this.getBlockPathType(this.mob, var0);
        return this.mvmt.getPathfindingMalus(var) >= 0.0f;
    }
    
    protected boolean isAmphibious() {
        return false;
    }
    
    protected boolean isDiagonalValid(final PathPoint var0, final PathPoint var1, final PathPoint var2, final PathPoint var3) {
        if (var3 == null || var2 == null || var1 == null || var3.i) {
            return false;
        }
        if (var2.b > var0.b || var1.b > var0.b) {
            return false;
        }
        if (var1.l == PathType.d || var2.l == PathType.d || var3.l == PathType.d) {
            return false;
        }
        final boolean var4 = var2.l == PathType.h && var1.l == PathType.h && this.mob.cT() < 0.5;
        return var3.k >= 0.0f && (var2.b < var0.b || var2.k >= 0.0f || var4) && (var1.b < var0.b || var1.k >= 0.0f || var4);
    }
    
    protected boolean isNeighborValid(final PathPoint var0, final PathPoint var1) {
        return var0 != null && !var0.i && (var0.k >= 0.0f || var1.k < 0.0f);
    }
    
    @Override
    public void a(final ChunkCache var0, final EntityInsentient var1) {
        super.a(var0, var1);
        this.oldWaterCost = var1.a(PathType.j);
    }
    
    public static PathType checkNeighbourBlocks(final IBlockAccess var0, final BlockPosition.MutableBlockPosition var1, final PathType var2) {
        final int var3 = var1.u();
        final int var4 = var1.v();
        final int var5 = var1.w();
        for (int var6 = -1; var6 <= 1; ++var6) {
            for (int var7 = -1; var7 <= 1; ++var7) {
                for (int var8 = -1; var8 <= 1; ++var8) {
                    if (var6 != 0 || var8 != 0) {
                        var1.d(var3 + var6, var4 + var7, var5 + var8);
                        final IBlockData var9 = var0.a_((BlockPosition)var1);
                        if (var9.a(Blocks.cN)) {
                            return PathType.p;
                        }
                        if (var9.a(Blocks.mu)) {
                            return PathType.r;
                        }
                        if (isBurningBlock(var9)) {
                            return PathType.n;
                        }
                        if (var0.b_((BlockPosition)var1).a(TagsFluid.a)) {
                            return PathType.k;
                        }
                    }
                }
            }
        }
        return var2;
    }
    
    protected static PathType getBlockPathTypeRaw(final IBlockAccess var0, final BlockPosition var1) {
        final IBlockData var2 = var0.a_(var1);
        final Block var3 = var2.b();
        final Material var4 = var2.c();
        if (var2.g()) {
            return PathType.b;
        }
        if (var2.a(TagsBlock.I) || var2.a(Blocks.ed) || var2.a(Blocks.pI)) {
            return PathType.e;
        }
        if (var2.a(Blocks.oO)) {
            return PathType.f;
        }
        if (var2.a(Blocks.cN)) {
            return PathType.q;
        }
        if (var2.a(Blocks.mu)) {
            return PathType.s;
        }
        if (var2.a(Blocks.ns)) {
            return PathType.y;
        }
        if (var2.a(Blocks.et)) {
            return PathType.z;
        }
        final Fluid var5 = var0.b_(var1);
        if (var5.a(TagsFluid.b)) {
            return PathType.i;
        }
        if (isBurningBlock(var2)) {
            return PathType.o;
        }
        if (BlockDoor.n(var2) && !(boolean)var2.c((IBlockState)BlockDoor.b)) {
            return PathType.u;
        }
        if (var3 instanceof BlockDoor && var4 == Material.K && !(boolean)var2.c((IBlockState)BlockDoor.b)) {
            return PathType.v;
        }
        if (var3 instanceof BlockDoor && (boolean)var2.c((IBlockState)BlockDoor.b)) {
            return PathType.t;
        }
        if (var3 instanceof BlockMinecartTrackAbstract) {
            return PathType.l;
        }
        if (var3 instanceof BlockLeaves) {
            return PathType.x;
        }
        if (var2.a(TagsBlock.L) || var2.a(TagsBlock.E) || (var3 instanceof BlockFenceGate && !(boolean)var2.c((IBlockState)BlockFenceGate.a))) {
            return PathType.h;
        }
        if (!var2.a(var0, var1, PathMode.a)) {
            return PathType.a;
        }
        if (var5.a(TagsFluid.a)) {
            return PathType.j;
        }
        return PathType.b;
    }
    
    public static PathType getBlockPathTypeStatic(final IBlockAccess var0, final BlockPosition.MutableBlockPosition var1) {
        final int var2 = var1.u();
        final int var3 = var1.v();
        final int var4 = var1.w();
        PathType var5 = getBlockPathTypeRaw(var0, (BlockPosition)var1);
        if (var5 == PathType.b && var3 >= var0.u_() + 1) {
            final PathType var6 = getBlockPathTypeRaw(var0, (BlockPosition)var1.d(var2, var3 - 1, var4));
            var5 = ((var6 == PathType.c || var6 == PathType.b || var6 == PathType.j || var6 == PathType.i) ? PathType.b : PathType.c);
            if (var6 == PathType.o) {
                var5 = PathType.o;
            }
            if (var6 == PathType.q) {
                var5 = PathType.q;
            }
            if (var6 == PathType.s) {
                var5 = PathType.s;
            }
            if (var6 == PathType.y) {
                var5 = PathType.y;
            }
        }
        if (var5 == PathType.c) {
            var5 = checkNeighbourBlocks(var0, var1.d(var2, var3, var4), var5);
        }
        return var5;
    }
    
    public static double getFloorLevel(final IBlockAccess var0, final BlockPosition var1) {
        final BlockPosition var2 = var1.c();
        final VoxelShape var3 = var0.a_(var2).k(var0, var2);
        return var2.v() + (var3.b() ? 0.0 : var3.c(EnumDirection.EnumAxis.b));
    }
    
    public static boolean isBurningBlock(final IBlockData var0) {
        return var0.a(TagsBlock.aw) || var0.a(Blocks.B) || var0.a(Blocks.iX) || BlockCampfire.g(var0) || var0.a(Blocks.em);
    }
}
