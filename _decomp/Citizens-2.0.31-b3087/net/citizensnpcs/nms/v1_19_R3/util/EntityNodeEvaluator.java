// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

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
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.world.level.material.FluidTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.entity.EntityInsentient;
import java.util.Iterator;
import java.util.EnumSet;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.core.EnumDirection;
import net.minecraft.world.level.block.BlockMinecartTrackAbstract;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.level.pathfinder.PathPoint;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;

public class EntityNodeEvaluator extends EntityNodeEvaluatorBase
{
    private final Object2BooleanMap collisionCache;
    protected float oldWaterCost;
    private final Long2ObjectMap pathTypesByPosCache;
    private static final double DEFAULT_MOB_JUMP_HEIGHT = 1.125;
    public static final double SPACE_BETWEEN_WALL_POSTS = 0.5;
    
    public EntityNodeEvaluator() {
        this.collisionCache = (Object2BooleanMap)new Object2BooleanOpenHashMap();
        this.pathTypesByPosCache = (Long2ObjectMap)new Long2ObjectOpenHashMap();
    }
    
    private boolean canReachWithoutCollision(final PathPoint var0) {
        AxisAlignedBB var = this.mob.cD();
        Vec3D var2 = new Vec3D(var0.a - this.mob.dl() + var.b() / 2.0, var0.b - this.mob.dn() + var.c() / 2.0, var0.c - this.mob.dr() + var.d() / 2.0);
        final int var3 = MathHelper.c(var2.f() / var.a());
        var2 = var2.a((double)(1.0f / var3));
        for (int var4 = 1; var4 <= var3; ++var4) {
            var = var.c(var2);
            if (this.hasCollisions(var)) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean canStartAt(final BlockPosition var0) {
        final PathType var = this.getBlockPathType(this.mob, var0);
        return var != PathType.b && this.mvmt.getPathfindingMalus(var) >= 0.0f;
    }
    
    @Override
    public void b() {
        this.mvmt.setPathfindingMalus(PathType.j, this.oldWaterCost);
        this.pathTypesByPosCache.clear();
        this.collisionCache.clear();
        super.b();
    }
    
    protected PathType evaluateBlockPathType(final IBlockAccess var0, final BlockPosition var1, PathType var2) {
        final boolean var3 = this.d();
        if (var2 == PathType.s && this.e() && var3) {
            var2 = PathType.d;
        }
        if (var2 == PathType.r && !var3) {
            var2 = PathType.a;
        }
        if (var2 == PathType.l && !(var0.a_(var1).b() instanceof BlockMinecartTrackAbstract) && !(var0.a_(var1.d()).b() instanceof BlockMinecartTrackAbstract)) {
            var2 = PathType.m;
        }
        return var2;
    }
    
    protected PathPoint findAcceptedNode(final int var0, int var1, final int var2, final int var3, final double var4, final EnumDirection var6, final PathType var7) {
        PathPoint var8 = null;
        final BlockPosition.MutableBlockPosition var9 = new BlockPosition.MutableBlockPosition();
        final double var10 = this.getFloorLevel((BlockPosition)var9.d(var0, var1, var2));
        if (var10 - var4 > this.getMobJumpHeight()) {
            return null;
        }
        PathType var11 = this.getCachedBlockType(this.mob, var0, var1, var2);
        float var12 = this.mvmt.getPathfindingMalus(var11);
        final double var13 = this.mob.dc() / 2.0;
        if (var12 >= 0.0f) {
            var8 = this.getNodeAndUpdateCostToMax(var0, var1, var2, var11, var12);
        }
        if (doesBlockHavePartialCollision(var7) && var8 != null && var8.k >= 0.0f && !this.canReachWithoutCollision(var8)) {
            var8 = null;
        }
        if (var11 == PathType.c || (this.isAmphibious() && var11 == PathType.j)) {
            return var8;
        }
        if ((var8 == null || var8.k < 0.0f) && var3 > 0 && (var11 != PathType.h || this.g()) && var11 != PathType.m && var11 != PathType.e && var11 != PathType.f) {
            var8 = this.findAcceptedNode(var0, var1 + 1, var2, var3 - 1, var4, var6, var7);
            if (var8 != null && (var8.l == PathType.b || var8.l == PathType.c) && this.mob.dc() < 1.0f) {
                final double var14 = var0 - var6.j() + 0.5;
                final double var15 = var2 - var6.l() + 0.5;
                final AxisAlignedBB var16 = new AxisAlignedBB(var14 - var13, this.getFloorLevel((BlockPosition)var9.b(var14, (double)(var1 + 1), var15)) + 0.001, var15 - var13, var14 + var13, this.mob.dd() + this.getFloorLevel((BlockPosition)var9.b((double)var8.a, (double)var8.b, (double)var8.c)) - 0.002, var15 + var13);
                if (this.hasCollisions(var16)) {
                    var8 = null;
                }
            }
        }
        if (!this.isAmphibious() && var11 == PathType.j && !this.f()) {
            if (this.getCachedBlockType(this.mob, var0, var1 - 1, var2) != PathType.j) {
                return var8;
            }
            while (var1 > this.mob.H.v_()) {
                --var1;
                var11 = this.getCachedBlockType(this.mob, var0, var1, var2);
                if (var11 != PathType.j) {
                    return var8;
                }
                var8 = this.getNodeAndUpdateCostToMax(var0, var1, var2, var11, this.mvmt.getPathfindingMalus(var11));
            }
        }
        if (var11 == PathType.b) {
            int var17 = 0;
            final int var18 = var1;
            while (var11 == PathType.b) {
                if (--var1 < this.mob.H.v_()) {
                    return this.getBlockedNode(var0, var18, var2);
                }
                if (var17++ >= this.mob.cp()) {
                    return this.getBlockedNode(var0, var1, var2);
                }
                var11 = this.getCachedBlockType(this.mob, var0, var1, var2);
                var12 = this.mvmt.getPathfindingMalus(var11);
                if (var11 != PathType.b && var12 >= 0.0f) {
                    var8 = this.getNodeAndUpdateCostToMax(var0, var1, var2, var11, var12);
                    break;
                }
                if (var12 < 0.0f) {
                    return this.getBlockedNode(var0, var1, var2);
                }
            }
        }
        if (doesBlockHavePartialCollision(var11) && var8 == null) {
            var8 = this.b(var0, var1, var2);
            var8.i = true;
            var8.l = var11;
            var8.k = var11.a();
        }
        return var8;
    }
    
    private PathPoint getBlockedNode(final int var0, final int var1, final int var2) {
        final PathPoint var3 = this.b(var0, var1, var2);
        var3.l = PathType.a;
        var3.k = -1.0f;
        return var3;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3) {
        return getBlockPathTypeStatic(var0, new BlockPosition.MutableBlockPosition(var1, var2, var3));
    }
    
    public PathType getBlockPathType(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityLiving var4) {
        final EnumSet var5 = EnumSet.noneOf(PathType.class);
        PathType var6 = PathType.a;
        var6 = this.getBlockPathTypes(var0, var1, var2, var3, var5, var6, var4.dg());
        if (var5.contains(PathType.h)) {
            return PathType.h;
        }
        if (var5.contains(PathType.m)) {
            return PathType.m;
        }
        PathType var7 = PathType.a;
        for (final PathType varr9 : var5) {
            if (this.mvmt.getPathfindingMalus(varr9) < 0.0f) {
                return varr9;
            }
            if (this.mvmt.getPathfindingMalus(varr9) < this.mvmt.getPathfindingMalus(var7)) {
                continue;
            }
            var7 = varr9;
        }
        if (var6 == PathType.b && this.mvmt.getPathfindingMalus(var7) == 0.0f && this.d <= 1) {
            return PathType.b;
        }
        return var7;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityInsentient var4) {
        final EnumSet var5 = EnumSet.noneOf(PathType.class);
        PathType var6 = PathType.a;
        var6 = this.getBlockPathTypes(var0, var1, var2, var3, var5, var6, var4.dg());
        if (var5.contains(PathType.h)) {
            return PathType.h;
        }
        if (var5.contains(PathType.m)) {
            return PathType.m;
        }
        PathType var7 = PathType.a;
        for (final PathType varr9 : var5) {
            if (var4.a(varr9) < 0.0f) {
                return varr9;
            }
            if (var4.a(varr9) < var4.a(var7)) {
                continue;
            }
            var7 = varr9;
        }
        if (var6 == PathType.b && var4.a(var7) == 0.0f && this.d <= 1) {
            return PathType.b;
        }
        return var7;
    }
    
    protected PathType getBlockPathType(final EntityLiving var0, final BlockPosition var1) {
        return this.getCachedBlockType(var0, var1.u(), var1.v(), var1.w());
    }
    
    public PathType getBlockPathTypes(final IBlockAccess var0, final int var1, final int var2, final int var3, final EnumSet var4, PathType var5, final BlockPosition var6) {
        for (int var7 = 0; var7 < this.d; ++var7) {
            for (int var8 = 0; var8 < this.e; ++var8) {
                for (int var9 = 0; var9 < this.f; ++var9) {
                    final int var10 = var7 + var1;
                    final int var11 = var8 + var2;
                    final int var12 = var9 + var3;
                    PathType var13 = this.a(var0, var10, var11, var12);
                    var13 = this.evaluateBlockPathType(var0, var6, var13);
                    if (var7 == 0 && var8 == 0 && var9 == 0) {
                        var5 = var13;
                    }
                    var4.add(var13);
                }
            }
        }
        return var5;
    }
    
    protected PathType getCachedBlockType(final EntityLiving var0, final int var1, final int var2, final int var3) {
        return (PathType)this.pathTypesByPosCache.computeIfAbsent(BlockPosition.a(var1, var2, var3), var4 -> this.getBlockPathType((IBlockAccess)this.a, var1, var2, var3, var0));
    }
    
    protected double getFloorLevel(final BlockPosition var0) {
        return ((this.f() || this.isAmphibious()) && this.a.b_(var0).a(TagsFluid.a)) ? (var0.v() + 0.5) : getFloorLevel((IBlockAccess)this.a, var0);
    }
    
    public PathDestination a(final double var0, final double var2, final double var4) {
        return this.a(this.b(MathHelper.a(var0), MathHelper.a(var2), MathHelper.a(var4)));
    }
    
    private double getMobJumpHeight() {
        return Math.max(1.125, this.mob.dA());
    }
    
    public int a(final PathPoint[] var0, final PathPoint var1) {
        int var2 = 0;
        int var3 = 0;
        final PathType var4 = this.getCachedBlockType(this.mob, var1.a, var1.b + 1, var1.c);
        final PathType var5 = this.getCachedBlockType(this.mob, var1.a, var1.b, var1.c);
        if (this.mvmt.getPathfindingMalus(var4) >= 0.0f && var5 != PathType.w) {
            var3 = MathHelper.d(Math.max(1.0f, this.mob.dA()));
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
    
    private PathPoint getNodeAndUpdateCostToMax(final int var0, final int var1, final int var2, final PathType var3, final float var4) {
        final PathPoint var5 = this.b(var0, var1, var2);
        var5.l = var3;
        var5.k = Math.max(var5.k, var4);
        return var5;
    }
    
    public PathPoint a() {
        final BlockPosition.MutableBlockPosition var1 = new BlockPosition.MutableBlockPosition();
        int var2 = this.mob.dm();
        IBlockData var3 = this.a.a_((BlockPosition)var1.b(this.mob.dl(), (double)var2, this.mob.dr()));
        if (!this.mob.a(var3.r())) {
            if (this.f() && this.mob.aT()) {
                while (var3.a(Blocks.G) || var3.r() == FluidTypes.c.a(false)) {
                    ++var2;
                    var3 = this.a.a_((BlockPosition)var1.b(this.mob.dl(), (double)var2, this.mob.dr()));
                }
                --var2;
            }
            else if (this.mob.ax()) {
                var2 = MathHelper.a(this.mob.dn() + 0.5);
            }
            else {
                BlockPosition var4;
                for (var4 = this.mob.dg(); (this.a.a_(var4).h() || this.a.a_(var4).a((IBlockAccess)this.a, var4, PathMode.a)) && var4.v() > this.mob.H.v_(); var4 = var4.d()) {}
                var2 = var4.c().v();
            }
        }
        else {
            while (this.mob.a(var3.r())) {
                ++var2;
                var3 = this.a.a_((BlockPosition)var1.b(this.mob.dl(), (double)var2, this.mob.dr()));
            }
            --var2;
        }
        BlockPosition var4 = this.mob.dg();
        if (!this.canStartAt((BlockPosition)var1.d(var4.u(), var2, var4.w()))) {
            final AxisAlignedBB var5 = this.mob.cD();
            if (this.canStartAt((BlockPosition)var1.b(var5.a, (double)var2, var5.c)) || this.canStartAt((BlockPosition)var1.b(var5.a, (double)var2, var5.f)) || this.canStartAt((BlockPosition)var1.b(var5.d, (double)var2, var5.c)) || this.canStartAt((BlockPosition)var1.b(var5.d, (double)var2, var5.f))) {
                return this.getStartNode((BlockPosition)var1);
            }
        }
        return this.getStartNode(new BlockPosition(var4.u(), var2, var4.w()));
    }
    
    protected PathPoint getStartNode(final BlockPosition var0) {
        final PathPoint var = this.b(var0);
        var.l = this.getBlockPathType(this.mob, var.a());
        var.k = this.mvmt.getPathfindingMalus(var.l);
        return var;
    }
    
    private boolean hasCollisions(final AxisAlignedBB var0) {
        return this.collisionCache.computeIfAbsent((Object)var0, var1 -> !this.a.a((Entity)this.mob, var0));
    }
    
    protected boolean isAmphibious() {
        return false;
    }
    
    protected boolean isDiagonalValid(final PathPoint var0, final PathPoint var1, final PathPoint var2, final PathPoint var3) {
        if (var3 == null || var2 == null || var1 == null) {
            return false;
        }
        if (var3.i) {
            return false;
        }
        if (var2.b > var0.b || var1.b > var0.b) {
            return false;
        }
        if (var1.l != PathType.d && var2.l != PathType.d && var3.l != PathType.d) {
            final boolean var4 = var2.l == PathType.h && var1.l == PathType.h && this.mob.dc() < 0.5;
            return var3.k >= 0.0f && (var2.b < var0.b || var2.k >= 0.0f || var4) && (var1.b < var0.b || var1.k >= 0.0f || var4);
        }
        return false;
    }
    
    protected boolean isNeighborValid(final PathPoint var0, final PathPoint var1) {
        return var0 != null && !var0.i && (var0.k >= 0.0f || var1.k < 0.0f);
    }
    
    @Override
    public void prepare(final ChunkCache var0, final EntityLiving var1) {
        super.prepare(var0, var1);
        this.oldWaterCost = this.mvmt.getPathfindingMalus(PathType.j);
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
                        if (var9.a(Blocks.dP) || var9.a(Blocks.oe)) {
                            return PathType.p;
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
    
    private static boolean doesBlockHavePartialCollision(final PathType var0) {
        return var0 == PathType.h || var0 == PathType.s || var0 == PathType.t;
    }
    
    protected static PathType getBlockPathTypeRaw(final IBlockAccess var0, final BlockPosition var1) {
        final IBlockData var2 = var0.a_(var1);
        final Block var3 = var2.b();
        final Material var4 = var2.d();
        if (var2.h()) {
            return PathType.b;
        }
        if (var2.a(TagsBlock.O) || var2.a(Blocks.fl) || var2.a(Blocks.rx)) {
            return PathType.e;
        }
        if (var2.a(Blocks.qy)) {
            return PathType.f;
        }
        if (var2.a(Blocks.dP) || var2.a(Blocks.oe)) {
            return PathType.q;
        }
        if (var2.a(Blocks.pc)) {
            return PathType.w;
        }
        if (var2.a(Blocks.fB)) {
            return PathType.x;
        }
        final Fluid var5 = var0.b_(var1);
        if (var5.a(TagsFluid.b)) {
            return PathType.i;
        }
        if (isBurningBlock(var2)) {
            return PathType.o;
        }
        if (BlockDoor.n(var2) && !(boolean)var2.c((IBlockState)BlockDoor.b)) {
            return PathType.s;
        }
        if (var3 instanceof BlockDoor && var4 == Material.K && !(boolean)var2.c((IBlockState)BlockDoor.b)) {
            return PathType.t;
        }
        if (var3 instanceof BlockDoor && (boolean)var2.c((IBlockState)BlockDoor.b)) {
            return PathType.r;
        }
        if (var3 instanceof BlockMinecartTrackAbstract) {
            return PathType.l;
        }
        if (var3 instanceof BlockLeaves) {
            return PathType.v;
        }
        if (var2.a(TagsBlock.R) || var2.a(TagsBlock.K) || (var3 instanceof BlockFenceGate && !(boolean)var2.c((IBlockState)BlockFenceGate.a))) {
            return PathType.h;
        }
        if (!var2.a(var0, var1, PathMode.a)) {
            return PathType.a;
        }
        return var5.a(TagsFluid.a) ? PathType.j : PathType.b;
    }
    
    public static PathType getBlockPathTypeStatic(final IBlockAccess var0, final BlockPosition.MutableBlockPosition var1) {
        final int var2 = var1.u();
        final int var3 = var1.v();
        final int var4 = var1.w();
        PathType var5 = getBlockPathTypeRaw(var0, (BlockPosition)var1);
        if (var5 == PathType.b && var3 >= var0.v_() + 1) {
            final PathType var6 = getBlockPathTypeRaw(var0, (BlockPosition)var1.d(var2, var3 - 1, var4));
            var5 = ((var6 != PathType.c && var6 != PathType.b && var6 != PathType.j && var6 != PathType.i) ? PathType.c : PathType.b);
            if (var6 == PathType.o) {
                var5 = PathType.o;
            }
            if (var6 == PathType.q) {
                var5 = PathType.q;
            }
            if (var6 == PathType.w) {
                var5 = PathType.w;
            }
            if (var6 == PathType.f) {
                var5 = PathType.g;
            }
        }
        if (var5 == PathType.c) {
            var5 = checkNeighbourBlocks(var0, var1.d(var2, var3, var4), var5);
        }
        return var5;
    }
    
    public static double getFloorLevel(final IBlockAccess var0, final BlockPosition var1) {
        final BlockPosition var2 = var1.d();
        final VoxelShape var3 = var0.a_(var2).k(var0, var2);
        return var2.v() + (var3.b() ? 0.0 : var3.c(EnumDirection.EnumAxis.b));
    }
    
    public static boolean isBurningBlock(final IBlockData var0) {
        return var0.a(TagsBlock.aH) || var0.a(Blocks.H) || var0.a(Blocks.kG) || BlockCampfire.g(var0) || var0.a(Blocks.fu);
    }
}
