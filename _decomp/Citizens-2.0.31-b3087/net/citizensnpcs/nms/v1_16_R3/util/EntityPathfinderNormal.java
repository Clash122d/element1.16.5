// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.Fluid;
import net.minecraft.server.v1_16_R3.Block;
import net.minecraft.server.v1_16_R3.BlockFenceGate;
import net.minecraft.server.v1_16_R3.BlockLeaves;
import net.minecraft.server.v1_16_R3.Material;
import net.minecraft.server.v1_16_R3.IBlockState;
import net.minecraft.server.v1_16_R3.BlockDoor;
import net.minecraft.server.v1_16_R3.VoxelShape;
import net.minecraft.server.v1_16_R3.BlockCampfire;
import net.minecraft.server.v1_16_R3.TagsBlock;
import net.minecraft.server.v1_16_R3.Tag;
import net.minecraft.server.v1_16_R3.TagsFluid;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.PathMode;
import net.minecraft.server.v1_16_R3.FluidTypes;
import net.minecraft.server.v1_16_R3.Blocks;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.PathPoint;
import net.minecraft.server.v1_16_R3.EnumDirection;
import java.util.Iterator;
import java.util.EnumSet;
import net.minecraft.server.v1_16_R3.BlockMinecartTrackAbstract;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.MathHelper;
import net.minecraft.server.v1_16_R3.PathDestination;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.ChunkCache;
import net.minecraft.server.v1_16_R3.Entity;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import net.minecraft.server.v1_16_R3.PathType;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.longs.Long2ObjectMap;

public class EntityPathfinderNormal extends EntityPathfinderAbstract
{
    protected float j;
    private final Long2ObjectMap<PathType> k;
    private final Object2BooleanMap<AxisAlignedBB> l;
    
    public EntityPathfinderNormal() {
        this.k = (Long2ObjectMap<PathType>)new Long2ObjectOpenHashMap();
        this.l = (Object2BooleanMap<AxisAlignedBB>)new Object2BooleanOpenHashMap();
    }
    
    @Override
    public void a() {
        this.mvmt.setPathfindingMalus(PathType.WATER, this.j);
        this.k.clear();
        this.l.clear();
        super.a();
    }
    
    private boolean a(final AxisAlignedBB var0) {
        return (boolean)this.l.computeIfAbsent((Object)var0, var1 -> !this.a.getCubes((Entity)this.b, var0));
    }
    
    public void a(final ChunkCache var0, final EntityInsentient var1) {
        super.a(var0, var1);
        this.j = var1.a(PathType.WATER);
    }
    
    @Override
    public void a(final ChunkCache var0, final EntityLiving var1) {
        super.a(var0, var1);
        this.j = this.mvmt.getPathfindingMalus(PathType.WATER);
    }
    
    public PathDestination a(final double var0, final double var2, final double var4) {
        return new PathDestination(this.a(MathHelper.floor(var0), MathHelper.floor(var2), MathHelper.floor(var4)));
    }
    
    private PathType a(final EntityLiving var0, final BlockPosition var1) {
        return this.a(var0, var1.getX(), var1.getY(), var1.getZ());
    }
    
    private PathType a(final EntityLiving var0, final int var1, final int var2, final int var3) {
        return (PathType)this.k.computeIfAbsent(BlockPosition.a(var1, var2, var3), var4 -> this.a((IBlockAccess)this.a, var1, var2, var3, var0, this.d, this.e, this.f, this.d(), this.c()));
    }
    
    protected PathType a(final IBlockAccess var0, final boolean var1, final boolean var2, final BlockPosition var3, PathType var4) {
        if (var4 == PathType.DOOR_WOOD_CLOSED && var1 && var2) {
            var4 = PathType.WALKABLE;
        }
        if (var4 == PathType.DOOR_OPEN && !var2) {
            var4 = PathType.BLOCKED;
        }
        if (var4 == PathType.RAIL && !(var0.getType(var3).getBlock() instanceof BlockMinecartTrackAbstract) && !(var0.getType(var3.down()).getBlock() instanceof BlockMinecartTrackAbstract)) {
            var4 = PathType.UNPASSABLE_RAIL;
        }
        if (var4 == PathType.LEAVES) {
            var4 = PathType.BLOCKED;
        }
        return var4;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3) {
        return a(var0, new BlockPosition.MutableBlockPosition(var1, var2, var3));
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityInsentient var4, final int var5, final int var6, final int var7, final boolean var8, final boolean var9) {
        final EnumSet<PathType> var10 = EnumSet.noneOf(PathType.class);
        PathType var11 = PathType.BLOCKED;
        final BlockPosition var12 = var4.getChunkCoordinates();
        var11 = this.a(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12);
        if (var10.contains(PathType.FENCE)) {
            return PathType.FENCE;
        }
        if (var10.contains(PathType.UNPASSABLE_RAIL)) {
            return PathType.UNPASSABLE_RAIL;
        }
        PathType var13 = PathType.BLOCKED;
        for (final PathType var14 : var10) {
            if (this.mvmt.getPathfindingMalus(var14) < 0.0f) {
                return var14;
            }
            if (this.mvmt.getPathfindingMalus(var14) < this.mvmt.getPathfindingMalus(var13)) {
                continue;
            }
            var13 = var14;
        }
        if (var11 == PathType.OPEN && this.mvmt.getPathfindingMalus(var13) == 0.0f && var5 <= 1) {
            return PathType.OPEN;
        }
        return var13;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3, final EntityLiving var4, final int var5, final int var6, final int var7, final boolean var8, final boolean var9) {
        final EnumSet<PathType> var10 = EnumSet.noneOf(PathType.class);
        PathType var11 = PathType.BLOCKED;
        final BlockPosition var12 = var4.getChunkCoordinates();
        var11 = this.a(var0, var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12);
        if (var10.contains(PathType.FENCE)) {
            return PathType.FENCE;
        }
        if (var10.contains(PathType.UNPASSABLE_RAIL)) {
            return PathType.UNPASSABLE_RAIL;
        }
        PathType var13 = PathType.BLOCKED;
        for (final PathType var14 : var10) {
            if (this.mvmt.getPathfindingMalus(var14) < 0.0f) {
                return var14;
            }
            if (this.mvmt.getPathfindingMalus(var14) < this.mvmt.getPathfindingMalus(var13)) {
                continue;
            }
            var13 = var14;
        }
        if (var11 == PathType.OPEN && this.mvmt.getPathfindingMalus(var13) == 0.0f && var5 <= 1) {
            return PathType.OPEN;
        }
        return var13;
    }
    
    public PathType a(final IBlockAccess var0, final int var1, final int var2, final int var3, final int var4, final int var5, final int var6, final boolean var7, final boolean var8, final EnumSet<PathType> var9, PathType var10, final BlockPosition var11) {
        for (int var12 = 0; var12 < var4; ++var12) {
            for (int var13 = 0; var13 < var5; ++var13) {
                for (int var14 = 0; var14 < var6; ++var14) {
                    final int var15 = var12 + var1;
                    final int var16 = var13 + var2;
                    final int var17 = var14 + var3;
                    PathType var18 = this.a(var0, var15, var16, var17);
                    var18 = this.a(var0, var7, var8, var11, var18);
                    if (var12 == 0 && var13 == 0 && var14 == 0) {
                        var10 = var18;
                    }
                    var9.add(var18);
                }
            }
        }
        return var10;
    }
    
    private PathPoint a(final int var0, int var1, final int var2, final int var3, final double var4, final EnumDirection var6, final PathType var7) {
        PathPoint var8 = null;
        final BlockPosition.MutableBlockPosition var9 = new BlockPosition.MutableBlockPosition();
        final double var10 = aa((IBlockAccess)this.a, (BlockPosition)var9.d(var0, var1, var2));
        if (var10 - var4 > 1.125) {
            return null;
        }
        PathType var11 = this.a(this.b, var0, var1, var2);
        float var12 = this.mvmt.getPathfindingMalus(var11);
        final double var13 = this.b.getWidth() / 2.0;
        if (var12 >= 0.0f) {
            var8 = this.a(var0, var1, var2);
            var8.l = var11;
            var8.k = Math.max(var8.k, var12);
        }
        if (var7 == PathType.FENCE && var8 != null && var8.k >= 0.0f && !this.a(var8)) {
            var8 = null;
        }
        if (var11 == PathType.WALKABLE) {
            return var8;
        }
        if ((var8 == null || var8.k < 0.0f) && var3 > 0 && var11 != PathType.FENCE && var11 != PathType.UNPASSABLE_RAIL && var11 != PathType.TRAPDOOR) {
            var8 = this.a(var0, var1 + 1, var2, var3 - 1, var4, var6, var7);
            if (var8 != null && (var8.l == PathType.OPEN || var8.l == PathType.WALKABLE) && this.b.getWidth() < 1.0f) {
                final double var14 = var0 - var6.getAdjacentX() + 0.5;
                final double var15 = var2 - var6.getAdjacentZ() + 0.5;
                final AxisAlignedBB var16 = new AxisAlignedBB(var14 - var13, aa((IBlockAccess)this.a, (BlockPosition)var9.c(var14, (double)(var1 + 1), var15)) + 0.001, var15 - var13, var14 + var13, this.b.getHeight() + aa((IBlockAccess)this.a, (BlockPosition)var9.c((double)var8.a, (double)var8.b, (double)var8.c)) - 0.002, var15 + var13);
                if (this.a(var16)) {
                    var8 = null;
                }
            }
        }
        if (var11 == PathType.WATER && !this.e()) {
            if (this.a(this.b, var0, var1 - 1, var2) != PathType.WATER) {
                return var8;
            }
            while (var1 > 0) {
                --var1;
                var11 = this.a(this.b, var0, var1, var2);
                if (var11 != PathType.WATER) {
                    return var8;
                }
                var8 = this.a(var0, var1, var2);
                var8.l = var11;
                var8.k = Math.max(var8.k, this.mvmt.getPathfindingMalus(var11));
            }
        }
        if (var11 == PathType.OPEN) {
            int var17 = 0;
            final int var18 = var1;
            while (var11 == PathType.OPEN) {
                if (--var1 < 0) {
                    final PathPoint var19 = this.a(var0, var18, var2);
                    var19.l = PathType.BLOCKED;
                    var19.k = -1.0f;
                    return var19;
                }
                if (var17++ >= this.b.bP()) {
                    final PathPoint var19 = this.a(var0, var1, var2);
                    var19.l = PathType.BLOCKED;
                    var19.k = -1.0f;
                    return var19;
                }
                var11 = this.a(this.b, var0, var1, var2);
                var12 = this.mvmt.getPathfindingMalus(var11);
                if (var11 != PathType.OPEN && var12 >= 0.0f) {
                    var8 = this.a(var0, var1, var2);
                    var8.l = var11;
                    var8.k = Math.max(var8.k, var12);
                    break;
                }
                if (var12 < 0.0f) {
                    final PathPoint var19 = this.a(var0, var1, var2);
                    var19.l = PathType.BLOCKED;
                    var19.k = -1.0f;
                    return var19;
                }
            }
        }
        if (var11 == PathType.FENCE) {
            var8 = this.a(var0, var1, var2);
            var8.i = true;
            var8.l = var11;
            var8.k = var11.a();
        }
        return var8;
    }
    
    private boolean a(final PathPoint var0) {
        Vec3D var = new Vec3D(var0.a - this.b.locX(), var0.b - this.b.locY(), var0.c - this.b.locZ());
        AxisAlignedBB var2 = this.b.getBoundingBox();
        final int var3 = MathHelper.f(var.f() / var2.a());
        var = var.a(1.0f / var3);
        for (int var4 = 1; var4 <= var3; ++var4) {
            var2 = var2.c(var);
            if (this.a(var2)) {
                return false;
            }
        }
        return true;
    }
    
    private boolean a(final PathPoint var0, final PathPoint var1) {
        return var0 != null && !var0.i && (var0.k >= 0.0f || var1.k < 0.0f);
    }
    
    private boolean a(final PathPoint var0, final PathPoint var1, final PathPoint var2, final PathPoint var3) {
        if (var3 == null || var2 == null || var1 == null || var3.i) {
            return false;
        }
        if (var2.b > var0.b || var1.b > var0.b) {
            return false;
        }
        if (var1.l == PathType.WALKABLE_DOOR || var2.l == PathType.WALKABLE_DOOR || var3.l == PathType.WALKABLE_DOOR) {
            return false;
        }
        final boolean var4 = var2.l == PathType.FENCE && var1.l == PathType.FENCE && this.b.getWidth() < 0.5;
        return var3.k >= 0.0f && (var2.b < var0.b || var2.k >= 0.0f || var4) && (var1.b < var0.b || var1.k >= 0.0f || var4);
    }
    
    public int a(final PathPoint[] var0, final PathPoint var1) {
        int var2 = 0;
        int var3 = 0;
        final PathType var4 = this.a(this.b, var1.a, var1.b + 1, var1.c);
        final PathType var5 = this.a(this.b, var1.a, var1.b, var1.c);
        if (this.mvmt.getPathfindingMalus(var4) >= 0.0f && var5 != PathType.STICKY_HONEY) {
            var3 = MathHelper.d(Math.max(1.0f, this.b.G));
        }
        final double var6 = aa((IBlockAccess)this.a, new BlockPosition(var1.a, var1.b, var1.c));
        final PathPoint var7 = this.a(var1.a, var1.b, var1.c + 1, var3, var6, EnumDirection.SOUTH, var5);
        if (this.a(var7, var1)) {
            var0[var2++] = var7;
        }
        final PathPoint var8 = this.a(var1.a - 1, var1.b, var1.c, var3, var6, EnumDirection.WEST, var5);
        if (this.a(var8, var1)) {
            var0[var2++] = var8;
        }
        final PathPoint var9 = this.a(var1.a + 1, var1.b, var1.c, var3, var6, EnumDirection.EAST, var5);
        if (this.a(var9, var1)) {
            var0[var2++] = var9;
        }
        final PathPoint var10 = this.a(var1.a, var1.b, var1.c - 1, var3, var6, EnumDirection.NORTH, var5);
        if (this.a(var10, var1)) {
            var0[var2++] = var10;
        }
        final PathPoint var11 = this.a(var1.a - 1, var1.b, var1.c - 1, var3, var6, EnumDirection.NORTH, var5);
        if (this.a(var1, var8, var10, var11)) {
            var0[var2++] = var11;
        }
        final PathPoint var12 = this.a(var1.a + 1, var1.b, var1.c - 1, var3, var6, EnumDirection.NORTH, var5);
        if (this.a(var1, var9, var10, var12)) {
            var0[var2++] = var12;
        }
        final PathPoint var13 = this.a(var1.a - 1, var1.b, var1.c + 1, var3, var6, EnumDirection.SOUTH, var5);
        if (this.a(var1, var8, var7, var13)) {
            var0[var2++] = var13;
        }
        final PathPoint var14 = this.a(var1.a + 1, var1.b, var1.c + 1, var3, var6, EnumDirection.SOUTH, var5);
        if (this.a(var1, var9, var7, var14)) {
            var0[var2++] = var14;
        }
        return var2;
    }
    
    public PathPoint b() {
        final BlockPosition.MutableBlockPosition var1 = new BlockPosition.MutableBlockPosition();
        int var2 = MathHelper.floor(this.b.locY());
        IBlockData var3 = this.a.getType((BlockPosition)var1.c(this.b.locX(), (double)var2, this.b.locZ()));
        if (this.b.a(var3.getFluid().getType())) {
            while (this.b.a(var3.getFluid().getType())) {
                ++var2;
                var3 = this.a.getType((BlockPosition)var1.c(this.b.locX(), (double)var2, this.b.locZ()));
            }
            --var2;
        }
        else if (this.e() && this.b.isInWater()) {
            while (var3.getBlock() == Blocks.WATER || var3.getFluid() == FluidTypes.WATER.a(false)) {
                ++var2;
                var3 = this.a.getType((BlockPosition)var1.c(this.b.locX(), (double)var2, this.b.locZ()));
            }
            --var2;
        }
        else if (this.b.isOnGround()) {
            var2 = MathHelper.floor(this.b.locY() + 0.5);
        }
        else {
            BlockPosition blockPosition;
            for (blockPosition = this.b.getChunkCoordinates(); (this.a.getType(blockPosition).isAir() || this.a.getType(blockPosition).a((IBlockAccess)this.a, blockPosition, PathMode.LAND)) && blockPosition.getY() > 0; blockPosition = blockPosition.down()) {}
            var2 = blockPosition.up().getY();
        }
        final BlockPosition var4 = this.b.getChunkCoordinates();
        final PathType var5 = this.a(this.b, var4.getX(), var2, var4.getZ());
        if (this.mvmt.getPathfindingMalus(var5) < 0.0f) {
            final AxisAlignedBB axisAlignedBB = this.b.getBoundingBox();
            if (this.b((BlockPosition)var1.c(axisAlignedBB.minX, (double)var2, axisAlignedBB.minZ)) || this.b((BlockPosition)var1.c(axisAlignedBB.minX, (double)var2, axisAlignedBB.maxZ)) || this.b((BlockPosition)var1.c(axisAlignedBB.maxX, (double)var2, axisAlignedBB.minZ)) || this.b((BlockPosition)var1.c(axisAlignedBB.maxX, (double)var2, axisAlignedBB.maxZ))) {
                final PathPoint var6 = this.a((BlockPosition)var1);
                var6.l = this.a(this.b, var6.a());
                var6.k = this.mvmt.getPathfindingMalus(var6.l);
                return var6;
            }
        }
        final PathPoint var7 = this.a(var4.getX(), var2, var4.getZ());
        var7.l = this.a(this.b, var7.a());
        var7.k = this.mvmt.getPathfindingMalus(var7.l);
        return var7;
    }
    
    private boolean b(final BlockPosition var0) {
        final PathType var = this.a(this.b, var0);
        return this.mvmt.getPathfindingMalus(var) >= 0.0f;
    }
    
    public static PathType a(final IBlockAccess var0, final BlockPosition.MutableBlockPosition var1) {
        final int var2 = var1.getX();
        final int var3 = var1.getY();
        final int var4 = var1.getZ();
        PathType var5 = b(var0, (BlockPosition)var1);
        if (var5 == PathType.OPEN && var3 >= 1) {
            final PathType var6 = b(var0, (BlockPosition)var1.d(var2, var3 - 1, var4));
            var5 = ((var6 == PathType.WALKABLE || var6 == PathType.OPEN || var6 == PathType.WATER || var6 == PathType.LAVA) ? PathType.OPEN : PathType.WALKABLE);
            if (var6 == PathType.DAMAGE_FIRE) {
                var5 = PathType.DAMAGE_FIRE;
            }
            if (var6 == PathType.DAMAGE_CACTUS) {
                var5 = PathType.DAMAGE_CACTUS;
            }
            if (var6 == PathType.DAMAGE_OTHER) {
                var5 = PathType.DAMAGE_OTHER;
            }
            if (var6 == PathType.STICKY_HONEY) {
                var5 = PathType.STICKY_HONEY;
            }
        }
        if (var5 == PathType.WALKABLE) {
            var5 = a(var0, var1.d(var2, var3, var4), var5);
        }
        return var5;
    }
    
    public static PathType a(final IBlockAccess var0, final BlockPosition.MutableBlockPosition var1, final PathType var2) {
        final int var3 = var1.getX();
        final int var4 = var1.getY();
        final int var5 = var1.getZ();
        for (int var6 = -1; var6 <= 1; ++var6) {
            for (int var7 = -1; var7 <= 1; ++var7) {
                for (int var8 = -1; var8 <= 1; ++var8) {
                    if (var6 != 0 || var8 != 0) {
                        var1.d(var3 + var6, var4 + var7, var5 + var8);
                        final IBlockData var9 = var0.getType((BlockPosition)var1);
                        if (var9.a(Blocks.CACTUS)) {
                            return PathType.DANGER_CACTUS;
                        }
                        if (var9.a(Blocks.SWEET_BERRY_BUSH)) {
                            return PathType.DANGER_OTHER;
                        }
                        if (a(var9)) {
                            return PathType.DANGER_FIRE;
                        }
                        if (var0.getFluid((BlockPosition)var1).a((Tag)TagsFluid.WATER)) {
                            return PathType.WATER_BORDER;
                        }
                    }
                }
            }
        }
        return var2;
    }
    
    private static boolean a(final IBlockData var0) {
        return var0.a((Tag)TagsBlock.FIRE) || var0.a(Blocks.LAVA) || var0.a(Blocks.MAGMA_BLOCK) || BlockCampfire.g(var0);
    }
    
    public static double aa(final IBlockAccess var0, final BlockPosition var1) {
        final BlockPosition var2 = var1.down();
        final VoxelShape var3 = var0.getType(var2).getCollisionShape(var0, var2);
        return var2.getY() + (var3.isEmpty() ? 0.0 : var3.c(EnumDirection.EnumAxis.Y));
    }
    
    protected static PathType b(final IBlockAccess var0, final BlockPosition var1) {
        final IBlockData var2 = var0.getType(var1);
        final Block var3 = var2.getBlock();
        final Material var4 = var2.getMaterial();
        if (var2.isAir()) {
            return PathType.OPEN;
        }
        if (var2.a((Tag)TagsBlock.TRAPDOORS) || var2.a(Blocks.LILY_PAD)) {
            return PathType.TRAPDOOR;
        }
        if (var2.a(Blocks.CACTUS)) {
            return PathType.DAMAGE_CACTUS;
        }
        if (var2.a(Blocks.SWEET_BERRY_BUSH)) {
            return PathType.DAMAGE_OTHER;
        }
        if (var2.a(Blocks.HONEY_BLOCK)) {
            return PathType.STICKY_HONEY;
        }
        if (var2.a(Blocks.COCOA)) {
            return PathType.COCOA;
        }
        final Fluid var5 = var0.getFluid(var1);
        if (var5.a((Tag)TagsFluid.WATER)) {
            return PathType.WATER;
        }
        if (var5.a((Tag)TagsFluid.LAVA)) {
            return PathType.LAVA;
        }
        if (a(var2)) {
            return PathType.DAMAGE_FIRE;
        }
        if (BlockDoor.l(var2) && !(boolean)var2.get((IBlockState)BlockDoor.OPEN)) {
            return PathType.DOOR_WOOD_CLOSED;
        }
        if (var3 instanceof BlockDoor && var4 == Material.ORE && !(boolean)var2.get((IBlockState)BlockDoor.OPEN)) {
            return PathType.DOOR_IRON_CLOSED;
        }
        if (var3 instanceof BlockDoor && (boolean)var2.get((IBlockState)BlockDoor.OPEN)) {
            return PathType.DOOR_OPEN;
        }
        if (var3 instanceof BlockMinecartTrackAbstract) {
            return PathType.RAIL;
        }
        if (var3 instanceof BlockLeaves) {
            return PathType.LEAVES;
        }
        if (var3.a((Tag)TagsBlock.FENCES) || var3.a((Tag)TagsBlock.WALLS) || (var3 instanceof BlockFenceGate && !(boolean)var2.get((IBlockState)BlockFenceGate.OPEN))) {
            return PathType.FENCE;
        }
        if (!var2.a(var0, var1, PathMode.LAND)) {
            return PathType.BLOCKED;
        }
        return PathType.OPEN;
    }
}
