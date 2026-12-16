// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.PathEntity;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.citizensnpcs.nms.v1_12_R1.entity.EntityHumanNPC;
import net.minecraft.server.v1_12_R1.IBlockAccess;
import com.google.common.collect.Sets;
import net.minecraft.server.v1_12_R1.PathfinderAbstract;
import net.minecraft.server.v1_12_R1.PathPoint;
import java.util.Set;
import net.minecraft.server.v1_12_R1.Path;
import net.minecraft.server.v1_12_R1.Pathfinder;

public class PlayerPathfinder extends Pathfinder
{
    private final Path a;
    private final Set<PathPoint> b;
    private final PathPoint[] c;
    private final PlayerPathfinderNormal d;
    
    public PlayerPathfinder(final PlayerPathfinderNormal paramPathfinderAbstract) {
        super((PathfinderAbstract)paramPathfinderAbstract);
        this.a = new Path();
        this.b = Sets.newHashSet();
        this.c = new PathPoint[32];
        this.d = paramPathfinderAbstract;
    }
    
    public PathEntity a(final IBlockAccess paramIBlockAccess, final EntityHumanNPC paramEntityInsentient, final BlockPosition paramBlockPosition, final float paramFloat) {
        return this.pa(paramIBlockAccess, paramEntityInsentient, paramBlockPosition.getX() + 0.5f, paramBlockPosition.getY() + 0.5f, paramBlockPosition.getZ() + 0.5f, paramFloat);
    }
    
    public PathEntity a(final IBlockAccess paramIBlockAccess, final EntityHumanNPC paramEntityInsentient, final Entity paramEntity, final float paramFloat) {
        return this.pa(paramIBlockAccess, paramEntityInsentient, paramEntity.locX, paramEntity.getBoundingBox().b, paramEntity.locZ, paramFloat);
    }
    
    private PathEntity pa(final IBlockAccess paramIBlockAccess, final EntityHumanNPC paramEntityInsentient, final double paramDouble1, final double paramDouble2, final double paramDouble3, final float paramFloat) {
        this.a.a();
        this.d.a(paramIBlockAccess, paramEntityInsentient);
        final PathPoint localPathPoint1 = this.d.b();
        final PathPoint localPathPoint2 = this.d.a(paramDouble1, paramDouble2, paramDouble3);
        final PathEntity localPathEntity = this.pa(localPathPoint1, localPathPoint2, paramFloat);
        this.d.a();
        return localPathEntity;
    }
    
    private PathEntity pa(final PathPoint paramPathPoint1, final PathPoint paramPathPoint2) {
        int i = 1;
        for (PathPoint localPathPoint = paramPathPoint2; localPathPoint.h != null; localPathPoint = localPathPoint.h) {
            ++i;
        }
        final PathPoint[] arrayOfPathPoint = new PathPoint[i];
        PathPoint localPathPoint = paramPathPoint2;
        arrayOfPathPoint[--i] = localPathPoint;
        while (localPathPoint.h != null) {
            localPathPoint = localPathPoint.h;
            arrayOfPathPoint[--i] = localPathPoint;
        }
        return new PathEntity(arrayOfPathPoint);
    }
    
    private PathEntity pa(final PathPoint paramPathPoint1, final PathPoint paramPathPoint2, final float paramFloat) {
        paramPathPoint1.e = 0.0f;
        paramPathPoint1.f = paramPathPoint1.c(paramPathPoint2);
        paramPathPoint1.g = paramPathPoint1.f;
        this.a.a();
        this.b.clear();
        this.a.a(paramPathPoint1);
        Object localObject1 = paramPathPoint1;
        int i = 0;
        while (!this.a.e()) {
            if (++i >= 200) {
                break;
            }
            final PathPoint localObject2 = this.a.c();
            if (localObject2.equals((Object)paramPathPoint2)) {
                localObject1 = paramPathPoint2;
                break;
            }
            if (localObject2.c(paramPathPoint2) < ((PathPoint)localObject1).c(paramPathPoint2)) {
                localObject1 = localObject2;
            }
            localObject2.i = true;
            for (int j = this.d.a(this.c, localObject2, paramPathPoint2, paramFloat), k = 0; k < j; ++k) {
                final PathPoint localPathPoint = this.c[k];
                final float f1 = localObject2.c(localPathPoint);
                localPathPoint.j = localObject2.j + f1;
                localPathPoint.k = f1 + localPathPoint.l;
                final float f2 = localObject2.e + localPathPoint.k;
                if (localPathPoint.j < paramFloat && (!localPathPoint.a() || f2 < localPathPoint.e)) {
                    localPathPoint.h = localObject2;
                    localPathPoint.e = f2;
                    localPathPoint.f = localPathPoint.c(paramPathPoint2) + localPathPoint.l;
                    if (localPathPoint.a()) {
                        this.a.a(localPathPoint, localPathPoint.e + localPathPoint.f);
                    }
                    else {
                        localPathPoint.g = localPathPoint.e + localPathPoint.f;
                        this.a.a(localPathPoint);
                    }
                }
            }
        }
        if (localObject1 == paramPathPoint1) {
            return null;
        }
        final Object localObject3 = this.pa(paramPathPoint1, (PathPoint)localObject1);
        return (PathEntity)localObject3;
    }
}
