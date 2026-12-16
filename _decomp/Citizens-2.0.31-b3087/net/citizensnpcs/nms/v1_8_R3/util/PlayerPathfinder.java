// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.IBlockAccess;
import net.minecraft.server.v1_8_R3.PathEntity;
import net.minecraft.server.v1_8_R3.Entity;
import java.lang.reflect.Field;
import net.minecraft.server.v1_8_R3.PathPoint;
import net.minecraft.server.v1_8_R3.Path;

public class PlayerPathfinder
{
    private final Path a;
    private final PathPoint[] b;
    private final PlayerPathfinderNormal c;
    private static Field E;
    private static Field F;
    private static Field G;
    private static Field H;
    
    public PlayerPathfinder(final PlayerPathfinderNormal paramPathfinderAbstract) {
        this.a = new Path();
        this.b = new PathPoint[32];
        this.c = paramPathfinderAbstract;
    }
    
    private PathEntity a(final Entity paramEntity, final PathPoint paramPathPoint1, final PathPoint paramPathPoint2, final float paramFloat) {
        float newF = 0.0f;
        try {
            PlayerPathfinder.E.set(paramPathPoint1, 0.0f);
            newF = paramPathPoint1.b(paramPathPoint2);
            PlayerPathfinder.F.set(paramPathPoint1, newF);
            PlayerPathfinder.G.set(paramPathPoint1, newF);
        }
        catch (final IllegalArgumentException e1) {
            e1.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        this.a.a();
        this.a.a(paramPathPoint1);
        Object localObject = paramPathPoint1;
        while (!this.a.e()) {
            final PathPoint localPathPoint1 = this.a.c();
            if (localPathPoint1.equals((Object)paramPathPoint2)) {
                return this.a(paramPathPoint1, paramPathPoint2);
            }
            if (localPathPoint1.b(paramPathPoint2) < ((PathPoint)localObject).b(paramPathPoint2)) {
                localObject = localPathPoint1;
            }
            localPathPoint1.i = true;
            for (int i = this.c.a(this.b, paramEntity, localPathPoint1, paramPathPoint2, paramFloat), j = 0; j < i; ++j) {
                final PathPoint localPathPoint2 = this.b[j];
                try {
                    final float e3 = PlayerPathfinder.E.getFloat(localObject);
                    final float f = e3 + localPathPoint1.b(localPathPoint2);
                    if (f < paramFloat * 2.0f && (!localPathPoint2.a() || f < e3)) {
                        PlayerPathfinder.H.set(localPathPoint2, localPathPoint1);
                        PlayerPathfinder.E.set(localPathPoint2, f);
                        newF = localPathPoint2.b(paramPathPoint2);
                        PlayerPathfinder.F.set(localPathPoint2, newF);
                        if (localPathPoint2.a()) {
                            this.a.a(localPathPoint2, f + newF);
                        }
                        else {
                            PlayerPathfinder.G.set(localPathPoint2, f + newF);
                            this.a.a(localPathPoint2);
                        }
                    }
                }
                catch (final IllegalArgumentException e4) {
                    e4.printStackTrace();
                }
                catch (final IllegalAccessException e5) {
                    e5.printStackTrace();
                }
            }
        }
        if (localObject == paramPathPoint1) {
            return null;
        }
        return this.a(paramPathPoint1, (PathPoint)localObject);
    }
    
    public PathEntity a(final IBlockAccess paramIBlockAccess, final Entity paramEntity, final BlockPosition paramBlockPosition, final float paramFloat) {
        return this.a(paramIBlockAccess, paramEntity, paramBlockPosition.getX() + 0.5f, paramBlockPosition.getY() + 0.5f, paramBlockPosition.getZ() + 0.5f, paramFloat);
    }
    
    private PathEntity a(final IBlockAccess paramIBlockAccess, final Entity paramEntity, final double paramDouble1, final double paramDouble2, final double paramDouble3, final float paramFloat) {
        this.a.a();
        this.c.a(paramIBlockAccess, paramEntity);
        final PathPoint localPathPoint1 = this.c.a(paramEntity);
        final PathPoint localPathPoint2 = this.c.a(paramEntity, paramDouble1, paramDouble2, paramDouble3);
        final PathEntity localPathEntity = this.a(paramEntity, localPathPoint1, localPathPoint2, paramFloat);
        this.c.a();
        return localPathEntity;
    }
    
    public PathEntity a(final IBlockAccess paramIBlockAccess, final Entity paramEntity1, final Entity paramEntity2, final float paramFloat) {
        return this.a(paramIBlockAccess, paramEntity1, paramEntity2.locX, paramEntity2.getBoundingBox().b, paramEntity2.locZ, paramFloat);
    }
    
    private PathEntity a(final PathPoint paramPathPoint1, final PathPoint paramPathPoint2) {
        int i = 1;
        PathPoint localPathPoint = paramPathPoint2;
        try {
            while (PlayerPathfinder.H.get(localPathPoint) != null) {
                ++i;
                localPathPoint = (PathPoint)PlayerPathfinder.H.get(localPathPoint);
            }
        }
        catch (final IllegalArgumentException e1) {
            e1.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        final PathPoint[] arrayOfPathPoint = new PathPoint[i];
        localPathPoint = paramPathPoint2;
        arrayOfPathPoint[--i] = localPathPoint;
        try {
            while (PlayerPathfinder.H.get(localPathPoint) != null) {
                localPathPoint = (PathPoint)PlayerPathfinder.H.get(localPathPoint);
                arrayOfPathPoint[--i] = localPathPoint;
            }
        }
        catch (final IllegalArgumentException e3) {
            e3.printStackTrace();
        }
        catch (final IllegalAccessException e4) {
            e4.printStackTrace();
        }
        return new PathEntity(arrayOfPathPoint);
    }
    
    static {
        PlayerPathfinder.E = NMS.getField(PathPoint.class, "e");
        PlayerPathfinder.F = NMS.getField(PathPoint.class, "f");
        PlayerPathfinder.G = NMS.getField(PathPoint.class, "g");
        PlayerPathfinder.H = NMS.getField(PathPoint.class, "h");
    }
}
