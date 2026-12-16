// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import net.minecraft.server.v1_12_R1.IBlockData;
import net.minecraft.server.v1_12_R1.BlockFenceGate;
import net.minecraft.server.v1_12_R1.BlockCobbleWall;
import net.minecraft.server.v1_12_R1.BlockFence;
import net.minecraft.server.v1_12_R1.IBlockState;
import net.minecraft.server.v1_12_R1.BlockDoor;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import java.util.HashSet;
import com.google.common.collect.Sets;
import net.minecraft.server.v1_12_R1.Material;
import net.minecraft.server.v1_12_R1.EnumDirection;
import net.minecraft.server.v1_12_R1.BlockMinecartTrackAbstract;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import java.util.Iterator;
import net.minecraft.server.v1_12_R1.Entity;
import java.util.EnumSet;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.citizensnpcs.nms.v1_12_R1.entity.EntityHumanNPC;
import net.minecraft.server.v1_12_R1.IBlockAccess;
import net.minecraft.server.v1_12_R1.MathHelper;
import net.minecraft.server.v1_12_R1.PathPoint;
import net.minecraft.server.v1_12_R1.PathType;

public class PlayerPathfinderNormal extends PlayerPathfinderAbstract
{
    protected float j;
    
    public void a() {
        this.b.a(PathType.WATER, this.j);
        this.a = null;
        this.b = null;
    }
    
    public PathPoint a(final double paramDouble1, final double paramDouble2, final double paramDouble3) {
        return this.a(MathHelper.floor(paramDouble1), MathHelper.floor(paramDouble2), MathHelper.floor(paramDouble3));
    }
    
    @Override
    public void a(final IBlockAccess paramIBlockAccess, final EntityHumanNPC paramEntityInsentient) {
        super.a(paramIBlockAccess, paramEntityInsentient);
        this.j = paramEntityInsentient.a(PathType.WATER);
    }
    
    public PathType a(final IBlockAccess paramIBlockAccess, final int paramInt1, final int paramInt2, final int paramInt3) {
        PathType localPathType1 = this.pb(paramIBlockAccess, paramInt1, paramInt2, paramInt3);
        if (localPathType1 == PathType.OPEN && paramInt2 >= 1) {
            final Block localBlock = paramIBlockAccess.getType(new BlockPosition(paramInt1, paramInt2 - 1, paramInt3)).getBlock();
            final PathType localPathType2 = this.pb(paramIBlockAccess, paramInt1, paramInt2 - 1, paramInt3);
            localPathType1 = ((localPathType2 == PathType.WALKABLE || localPathType2 == PathType.OPEN || localPathType2 == PathType.WATER || localPathType2 == PathType.LAVA) ? PathType.OPEN : PathType.WALKABLE);
            if (localPathType2 == PathType.DAMAGE_FIRE || localBlock == Blocks.df) {
                localPathType1 = PathType.DAMAGE_FIRE;
            }
            if (localPathType2 == PathType.DAMAGE_CACTUS) {
                localPathType1 = PathType.DAMAGE_CACTUS;
            }
        }
        localPathType1 = this.a(paramIBlockAccess, paramInt1, paramInt2, paramInt3, localPathType1);
        return localPathType1;
    }
    
    public PathType a(final IBlockAccess paramIBlockAccess, final int paramInt1, final int paramInt2, final int paramInt3, final EntityHumanNPC paramEntityInsentient, final int paramInt4, final int paramInt5, final int paramInt6, final boolean paramBoolean1, final boolean paramBoolean2) {
        final EnumSet<PathType> localEnumSet = EnumSet.noneOf(PathType.class);
        PathType localPathType1 = PathType.BLOCKED;
        final BlockPosition localBlockPosition = new BlockPosition((Entity)paramEntityInsentient);
        localPathType1 = this.a(paramIBlockAccess, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6, paramBoolean1, paramBoolean2, localEnumSet, localPathType1, localBlockPosition);
        if (localEnumSet.contains(PathType.FENCE)) {
            return PathType.FENCE;
        }
        Object localObject = PathType.BLOCKED;
        for (final PathType localPathType2 : localEnumSet) {
            if (paramEntityInsentient.a(localPathType2) < 0.0f) {
                return localPathType2;
            }
            if (paramEntityInsentient.a(localPathType2) < paramEntityInsentient.a((PathType)localObject)) {
                continue;
            }
            localObject = localPathType2;
        }
        if (localPathType1 == PathType.OPEN && paramEntityInsentient.a((PathType)localObject) == 0.0f) {
            return PathType.OPEN;
        }
        return (PathType)localObject;
    }
    
    public PathType a(final IBlockAccess paramIBlockAccess, final int paramInt1, final int paramInt2, final int paramInt3, final EntityInsentient paramEntityInsentient, final int paramInt4, final int paramInt5, final int paramInt6, final boolean paramBoolean1, final boolean paramBoolean2) {
        final EnumSet<PathType> localEnumSet = EnumSet.noneOf(PathType.class);
        PathType localPathType1 = PathType.BLOCKED;
        final BlockPosition localBlockPosition = new BlockPosition((Entity)paramEntityInsentient);
        localPathType1 = this.a(paramIBlockAccess, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6, paramBoolean1, paramBoolean2, localEnumSet, localPathType1, localBlockPosition);
        if (localEnumSet.contains(PathType.FENCE)) {
            return PathType.FENCE;
        }
        Object localObject = PathType.BLOCKED;
        for (final PathType localPathType2 : localEnumSet) {
            if (paramEntityInsentient.a(localPathType2) < 0.0f) {
                return localPathType2;
            }
            if (paramEntityInsentient.a(localPathType2) < paramEntityInsentient.a((PathType)localObject)) {
                continue;
            }
            localObject = localPathType2;
        }
        if (localPathType1 == PathType.OPEN && paramEntityInsentient.a((PathType)localObject) == 0.0f) {
            return PathType.OPEN;
        }
        return (PathType)localObject;
    }
    
    public PathType a(final IBlockAccess paramIBlockAccess, final int paramInt1, final int paramInt2, final int paramInt3, final int paramInt4, final int paramInt5, final int paramInt6, final boolean paramBoolean1, final boolean paramBoolean2, final EnumSet<PathType> paramEnumSet, PathType paramPathType, final BlockPosition paramBlockPosition) {
        for (int i = 0; i < paramInt4; ++i) {
            for (int k = 0; k < paramInt5; ++k) {
                for (int m = 0; m < paramInt6; ++m) {
                    final int n = i + paramInt1;
                    final int i2 = k + paramInt2;
                    final int i3 = m + paramInt3;
                    PathType localPathType = this.a(paramIBlockAccess, n, i2, i3);
                    if (localPathType == PathType.DOOR_WOOD_CLOSED && paramBoolean1 && paramBoolean2) {
                        localPathType = PathType.WALKABLE;
                    }
                    if (localPathType == PathType.DOOR_OPEN && !paramBoolean2) {
                        localPathType = PathType.BLOCKED;
                    }
                    if (localPathType == PathType.RAIL && !(paramIBlockAccess.getType(paramBlockPosition).getBlock() instanceof BlockMinecartTrackAbstract) && !(paramIBlockAccess.getType(paramBlockPosition.down()).getBlock() instanceof BlockMinecartTrackAbstract)) {
                        localPathType = PathType.FENCE;
                    }
                    if (i == 0 && k == 0 && m == 0) {
                        paramPathType = localPathType;
                    }
                    paramEnumSet.add(localPathType);
                }
            }
        }
        return paramPathType;
    }
    
    public PathType a(final IBlockAccess paramIBlockAccess, final int paramInt1, final int paramInt2, final int paramInt3, PathType paramPathType) {
        final BlockPosition.PooledBlockPosition localPooledBlockPosition = BlockPosition.PooledBlockPosition.s();
        if (paramPathType == PathType.WALKABLE) {
            for (int i = -1; i <= 1; ++i) {
                for (int k = -1; k <= 1; ++k) {
                    if (i != 0 || k != 0) {
                        final Block localBlock = paramIBlockAccess.getType((BlockPosition)localPooledBlockPosition.f(i + paramInt1, paramInt2, k + paramInt3)).getBlock();
                        if (localBlock == Blocks.CACTUS) {
                            paramPathType = PathType.DANGER_CACTUS;
                        }
                        else if (localBlock == Blocks.FIRE) {
                            paramPathType = PathType.DANGER_FIRE;
                        }
                    }
                }
            }
        }
        localPooledBlockPosition.t();
        return paramPathType;
    }
    
    public int a(final PathPoint[] paramArrayOfPathPoint, final PathPoint paramPathPoint1, final PathPoint paramPathPoint2, final float paramFloat) {
        int i = 0;
        int k = 0;
        final PathType localPathType = this.pa(this.b, paramPathPoint1.a, paramPathPoint1.b + 1, paramPathPoint1.c);
        if (this.b.a(localPathType) >= 0.0f) {
            k = MathHelper.d(Math.max(1.0f, this.b.P));
        }
        final BlockPosition localBlockPosition = new BlockPosition(paramPathPoint1.a, paramPathPoint1.b, paramPathPoint1.c).down();
        final double d = paramPathPoint1.b - (1.0 - this.a.getType(localBlockPosition).e(this.a, localBlockPosition).e);
        final PathPoint localPathPoint1 = this.pa(paramPathPoint1.a, paramPathPoint1.b, paramPathPoint1.c + 1, k, d, EnumDirection.SOUTH);
        final PathPoint localPathPoint2 = this.pa(paramPathPoint1.a - 1, paramPathPoint1.b, paramPathPoint1.c, k, d, EnumDirection.WEST);
        final PathPoint localPathPoint3 = this.pa(paramPathPoint1.a + 1, paramPathPoint1.b, paramPathPoint1.c, k, d, EnumDirection.EAST);
        final PathPoint localPathPoint4 = this.pa(paramPathPoint1.a, paramPathPoint1.b, paramPathPoint1.c - 1, k, d, EnumDirection.NORTH);
        if (localPathPoint1 != null && !localPathPoint1.i && localPathPoint1.a(paramPathPoint2) < paramFloat) {
            paramArrayOfPathPoint[i++] = localPathPoint1;
        }
        if (localPathPoint2 != null && !localPathPoint2.i && localPathPoint2.a(paramPathPoint2) < paramFloat) {
            paramArrayOfPathPoint[i++] = localPathPoint2;
        }
        if (localPathPoint3 != null && !localPathPoint3.i && localPathPoint3.a(paramPathPoint2) < paramFloat) {
            paramArrayOfPathPoint[i++] = localPathPoint3;
        }
        if (localPathPoint4 != null && !localPathPoint4.i && localPathPoint4.a(paramPathPoint2) < paramFloat) {
            paramArrayOfPathPoint[i++] = localPathPoint4;
        }
        final int m = (localPathPoint4 == null || localPathPoint4.m == PathType.OPEN || localPathPoint4.l != 0.0f) ? 1 : 0;
        final int n = (localPathPoint1 == null || localPathPoint1.m == PathType.OPEN || localPathPoint1.l != 0.0f) ? 1 : 0;
        final int i2 = (localPathPoint3 == null || localPathPoint3.m == PathType.OPEN || localPathPoint3.l != 0.0f) ? 1 : 0;
        final int i3 = (localPathPoint2 == null || localPathPoint2.m == PathType.OPEN || localPathPoint2.l != 0.0f) ? 1 : 0;
        if (m != 0 && i3 != 0) {
            final PathPoint localPathPoint5 = this.pa(paramPathPoint1.a - 1, paramPathPoint1.b, paramPathPoint1.c - 1, k, d, EnumDirection.NORTH);
            if (localPathPoint5 != null && !localPathPoint5.i && localPathPoint5.a(paramPathPoint2) < paramFloat) {
                paramArrayOfPathPoint[i++] = localPathPoint5;
            }
        }
        if (m != 0 && i2 != 0) {
            final PathPoint localPathPoint5 = this.pa(paramPathPoint1.a + 1, paramPathPoint1.b, paramPathPoint1.c - 1, k, d, EnumDirection.NORTH);
            if (localPathPoint5 != null && !localPathPoint5.i && localPathPoint5.a(paramPathPoint2) < paramFloat) {
                paramArrayOfPathPoint[i++] = localPathPoint5;
            }
        }
        if (n != 0 && i3 != 0) {
            final PathPoint localPathPoint5 = this.pa(paramPathPoint1.a - 1, paramPathPoint1.b, paramPathPoint1.c + 1, k, d, EnumDirection.SOUTH);
            if (localPathPoint5 != null && !localPathPoint5.i && localPathPoint5.a(paramPathPoint2) < paramFloat) {
                paramArrayOfPathPoint[i++] = localPathPoint5;
            }
        }
        if (n != 0 && i2 != 0) {
            final PathPoint localPathPoint5 = this.pa(paramPathPoint1.a + 1, paramPathPoint1.b, paramPathPoint1.c + 1, k, d, EnumDirection.SOUTH);
            if (localPathPoint5 != null && !localPathPoint5.i && localPathPoint5.a(paramPathPoint2) < paramFloat) {
                paramArrayOfPathPoint[i++] = localPathPoint5;
            }
        }
        return i;
    }
    
    public PathPoint b() {
        int i;
        if (this.e() && this.b.isInWater()) {
            i = (int)this.b.getBoundingBox().b;
            final BlockPosition localObject1 = (BlockPosition)new BlockPosition.MutableBlockPosition(MathHelper.floor(this.b.locX), i, MathHelper.floor(this.b.locZ));
            for (Block localObject2 = this.a.getType(localObject1).getBlock(); localObject2 == Blocks.FLOWING_WATER || localObject2 == Blocks.WATER; localObject2 = this.a.getType(localObject1).getBlock()) {
                ++i;
                ((BlockPosition.MutableBlockPosition)localObject1).c(MathHelper.floor(this.b.locX), i, MathHelper.floor(this.b.locZ));
            }
        }
        else if (this.b.onGround) {
            i = MathHelper.floor(this.b.getBoundingBox().b + 0.5);
        }
        else {
            BlockPosition localObject1;
            for (localObject1 = new BlockPosition((Entity)this.b); (this.a.getType(localObject1).getMaterial() == Material.AIR || this.a.getType(localObject1).getBlock().b(this.a, localObject1)) && localObject1.getY() > 0; localObject1 = localObject1.down()) {}
            i = localObject1.up().getY();
        }
        BlockPosition localObject1 = new BlockPosition((Entity)this.b);
        final Object localObject3 = this.pa(this.b, localObject1.getX(), i, localObject1.getZ());
        if (this.b.a((PathType)localObject3) < 0.0f) {
            final HashSet<BlockPosition> localHashSet = Sets.newHashSet();
            localHashSet.add(new BlockPosition(this.b.getBoundingBox().a, (double)i, this.b.getBoundingBox().c));
            localHashSet.add(new BlockPosition(this.b.getBoundingBox().a, (double)i, this.b.getBoundingBox().f));
            localHashSet.add(new BlockPosition(this.b.getBoundingBox().d, (double)i, this.b.getBoundingBox().c));
            localHashSet.add(new BlockPosition(this.b.getBoundingBox().d, (double)i, this.b.getBoundingBox().f));
            for (final BlockPosition localBlockPosition : localHashSet) {
                final PathType localPathType = this.pa(this.b, localBlockPosition);
                if (this.b.a(localPathType) >= 0.0f) {
                    return this.a(localBlockPosition.getX(), localBlockPosition.getY(), localBlockPosition.getZ());
                }
            }
        }
        return this.a(localObject1.getX(), i, localObject1.getZ());
    }
    
    private PathType pa(final EntityHumanNPC paramEntityInsentient, final BlockPosition paramBlockPosition) {
        return this.pa(paramEntityInsentient, paramBlockPosition.getX(), paramBlockPosition.getY(), paramBlockPosition.getZ());
    }
    
    private PathType pa(final EntityHumanNPC paramEntityInsentient, final int paramInt1, final int paramInt2, final int paramInt3) {
        return this.a(this.a, paramInt1, paramInt2, paramInt3, paramEntityInsentient, this.d, this.e, this.f, this.d(), this.c());
    }
    
    private PathPoint pa(final int paramInt1, int paramInt2, final int paramInt3, final int paramInt4, final double paramDouble, final EnumDirection paramEnumDirection) {
        PathPoint localPathPoint = null;
        final BlockPosition localBlockPosition1 = new BlockPosition(paramInt1, paramInt2, paramInt3);
        final BlockPosition localBlockPosition2 = localBlockPosition1.down();
        final double d1 = paramInt2 - (1.0 - this.a.getType(localBlockPosition2).e(this.a, localBlockPosition2).e);
        if (d1 - paramDouble > 1.125) {
            return null;
        }
        PathType localPathType1 = this.pa(this.b, paramInt1, paramInt2, paramInt3);
        float f = this.b.a(localPathType1);
        final double d2 = this.b.width / 2.0;
        if (f >= 0.0f) {
            localPathPoint = this.a(paramInt1, paramInt2, paramInt3);
            localPathPoint.m = localPathType1;
            localPathPoint.l = Math.max(localPathPoint.l, f);
        }
        if (localPathType1 == PathType.WALKABLE) {
            return localPathPoint;
        }
        if (localPathPoint == null && paramInt4 > 0 && localPathType1 != PathType.FENCE && localPathType1 != PathType.TRAPDOOR) {
            localPathPoint = this.pa(paramInt1, paramInt2 + 1, paramInt3, paramInt4 - 1, paramDouble, paramEnumDirection);
            if (localPathPoint != null && (localPathPoint.m == PathType.OPEN || localPathPoint.m == PathType.WALKABLE) && this.b.width < 1.0f) {
                final double d3 = paramInt1 - paramEnumDirection.getAdjacentX() + 0.5;
                final double d4 = paramInt3 - paramEnumDirection.getAdjacentZ() + 0.5;
                final AxisAlignedBB localAxisAlignedBB1 = new AxisAlignedBB(d3 - d2, paramInt2 + 0.001, d4 - d2, d3 + d2, (double)(paramInt2 + this.b.length), d4 + d2);
                final AxisAlignedBB localAxisAlignedBB2 = this.a.getType(localBlockPosition1).e(this.a, localBlockPosition1);
                final AxisAlignedBB localAxisAlignedBB3 = localAxisAlignedBB1.b(0.0, localAxisAlignedBB2.e - 0.002, 0.0);
                if (this.b.world.a(localAxisAlignedBB3)) {
                    localPathPoint = null;
                }
            }
        }
        if (localPathType1 == PathType.OPEN) {
            final AxisAlignedBB localAxisAlignedBB4 = new AxisAlignedBB(paramInt1 - d2 + 0.5, paramInt2 + 0.001, paramInt3 - d2 + 0.5, paramInt1 + d2 + 0.5, (double)(paramInt2 + this.b.length), paramInt3 + d2 + 0.5);
            if (this.b.world.a(localAxisAlignedBB4)) {
                return null;
            }
            if (this.b.width >= 1.0f) {
                final PathType localPathType2 = this.pa(this.b, paramInt1, paramInt2 - 1, paramInt3);
                if (localPathType2 == PathType.BLOCKED) {
                    localPathPoint = this.a(paramInt1, paramInt2, paramInt3);
                    localPathPoint.m = PathType.WALKABLE;
                    localPathPoint.l = Math.max(localPathPoint.l, f);
                    return localPathPoint;
                }
            }
            int i = 0;
            while (paramInt2 > 0 && localPathType1 == PathType.OPEN) {
                --paramInt2;
                if (i++ >= this.b.bg()) {
                    return null;
                }
                localPathType1 = this.pa(this.b, paramInt1, paramInt2, paramInt3);
                f = this.b.a(localPathType1);
                if (localPathType1 != PathType.OPEN && f >= 0.0f) {
                    localPathPoint = this.a(paramInt1, paramInt2, paramInt3);
                    localPathPoint.m = localPathType1;
                    localPathPoint.l = Math.max(localPathPoint.l, f);
                }
                else {
                    if (f < 0.0f) {
                        return null;
                    }
                    continue;
                }
            }
        }
        return localPathPoint;
    }
    
    protected PathType pb(final IBlockAccess paramIBlockAccess, final int paramInt1, final int paramInt2, final int paramInt3) {
        final BlockPosition localBlockPosition = new BlockPosition(paramInt1, paramInt2, paramInt3);
        final IBlockData localIBlockData = paramIBlockAccess.getType(localBlockPosition);
        final Block localBlock = localIBlockData.getBlock();
        final Material localMaterial = localIBlockData.getMaterial();
        if (localMaterial == Material.AIR) {
            return PathType.OPEN;
        }
        if (localBlock == Blocks.TRAPDOOR || localBlock == Blocks.IRON_TRAPDOOR || localBlock == Blocks.WATERLILY) {
            return PathType.TRAPDOOR;
        }
        if (localBlock == Blocks.FIRE) {
            return PathType.DAMAGE_FIRE;
        }
        if (localBlock == Blocks.CACTUS) {
            return PathType.DAMAGE_CACTUS;
        }
        if (localBlock instanceof BlockDoor && localMaterial == Material.WOOD && !(boolean)localIBlockData.get((IBlockState)BlockDoor.OPEN)) {
            return PathType.DOOR_WOOD_CLOSED;
        }
        if (localBlock instanceof BlockDoor && localMaterial == Material.ORE && !(boolean)localIBlockData.get((IBlockState)BlockDoor.OPEN)) {
            return PathType.DOOR_IRON_CLOSED;
        }
        if (localBlock instanceof BlockDoor && (boolean)localIBlockData.get((IBlockState)BlockDoor.OPEN)) {
            return PathType.DOOR_OPEN;
        }
        if (localBlock instanceof BlockMinecartTrackAbstract) {
            return PathType.RAIL;
        }
        if (localBlock instanceof BlockFence || localBlock instanceof BlockCobbleWall || (localBlock instanceof BlockFenceGate && !(boolean)localIBlockData.get((IBlockState)BlockFenceGate.OPEN))) {
            return PathType.FENCE;
        }
        if (localMaterial == Material.WATER) {
            return PathType.WATER;
        }
        if (localMaterial == Material.LAVA) {
            return PathType.LAVA;
        }
        if (localBlock.b(paramIBlockAccess, localBlockPosition)) {
            return PathType.OPEN;
        }
        return PathType.BLOCKED;
    }
}
