// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import net.minecraft.server.v1_12_R1.MathHelper;
import net.minecraft.server.v1_12_R1.PathPoint;
import net.minecraft.server.v1_12_R1.IntHashMap;
import net.citizensnpcs.nms.v1_12_R1.entity.EntityHumanNPC;
import net.minecraft.server.v1_12_R1.IBlockAccess;
import net.minecraft.server.v1_12_R1.PathfinderAbstract;

public abstract class PlayerPathfinderAbstract extends PathfinderAbstract
{
    protected IBlockAccess a;
    protected EntityHumanNPC b;
    protected final IntHashMap<PathPoint> c;
    protected int d;
    protected int e;
    protected int f;
    protected boolean g;
    protected boolean h;
    protected boolean i;
    
    public PlayerPathfinderAbstract() {
        this.c = (IntHashMap<PathPoint>)new IntHashMap();
    }
    
    public void a(final boolean paramBoolean) {
        this.g = paramBoolean;
    }
    
    public void a(final IBlockAccess paramIBlockAccess, final EntityHumanNPC paramEntityInsentient) {
        this.a = paramIBlockAccess;
        this.b = paramEntityInsentient;
        this.c.c();
        this.d = MathHelper.d(paramEntityInsentient.width + 1.0f);
        this.e = MathHelper.d(paramEntityInsentient.length + 1.0f);
        this.f = MathHelper.d(paramEntityInsentient.width + 1.0f);
    }
    
    protected PathPoint a(final int paramInt1, final int paramInt2, final int paramInt3) {
        final int j = PathPoint.b(paramInt1, paramInt2, paramInt3);
        PathPoint localPathPoint = (PathPoint)this.c.get(j);
        if (localPathPoint == null) {
            localPathPoint = new PathPoint(paramInt1, paramInt2, paramInt3);
            this.c.a(j, (Object)localPathPoint);
        }
        return localPathPoint;
    }
    
    public void b(final boolean paramBoolean) {
        this.h = paramBoolean;
    }
    
    public boolean c() {
        return this.g;
    }
    
    public void c(final boolean paramBoolean) {
        this.i = paramBoolean;
    }
    
    public boolean d() {
        return this.h;
    }
    
    public boolean e() {
        return this.i;
    }
}
