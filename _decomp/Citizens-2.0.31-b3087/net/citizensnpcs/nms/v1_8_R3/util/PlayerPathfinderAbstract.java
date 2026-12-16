// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.PathPoint;
import net.minecraft.server.v1_8_R3.IntHashMap;
import net.minecraft.server.v1_8_R3.IBlockAccess;
import net.minecraft.server.v1_8_R3.PathfinderAbstract;

public abstract class PlayerPathfinderAbstract extends PathfinderAbstract
{
    protected IBlockAccess a;
    protected IntHashMap<PathPoint> b;
    protected int c;
    protected int d;
    protected int e;
    
    public PlayerPathfinderAbstract() {
        this.b = (IntHashMap<PathPoint>)new IntHashMap();
    }
    
    public void a() {
    }
    
    public abstract PathPoint a(final Entity p0);
    
    public abstract PathPoint a(final Entity p0, final double p1, final double p2, final double p3);
    
    public void a(final IBlockAccess paramIBlockAccess, final Entity paramEntity) {
        this.a = paramIBlockAccess;
        this.b.c();
        this.c = MathHelper.d(paramEntity.width + 1.0f);
        this.d = MathHelper.d(paramEntity.length + 1.0f);
        this.e = MathHelper.d(paramEntity.width + 1.0f);
    }
    
    protected PathPoint a(final int paramInt1, final int paramInt2, final int paramInt3) {
        final int i = PathPoint.a(paramInt1, paramInt2, paramInt3);
        PathPoint localPathPoint = (PathPoint)this.b.get(i);
        if (localPathPoint == null) {
            localPathPoint = new PathPoint(paramInt1, paramInt2, paramInt3);
            this.b.a(i, (Object)localPathPoint);
        }
        return localPathPoint;
    }
    
    public abstract int a(final PathPoint[] p0, final Entity p1, final PathPoint p2, final PathPoint p3, final float p4);
}
