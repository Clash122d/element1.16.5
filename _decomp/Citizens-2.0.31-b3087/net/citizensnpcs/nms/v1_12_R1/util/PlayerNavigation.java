// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import net.minecraft.server.v1_12_R1.EntityInsentient;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.PathfinderAbstract;
import net.minecraft.server.v1_12_R1.PathPoint;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.ChunkCache;
import net.minecraft.server.v1_12_R1.Block;
import java.util.Iterator;
import net.minecraft.server.v1_12_R1.Material;
import net.minecraft.server.v1_12_R1.MathHelper;
import net.minecraft.server.v1_12_R1.PathType;
import net.minecraft.server.v1_12_R1.IBlockAccess;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.Pathfinder;
import net.minecraft.server.v1_12_R1.GenericAttributes;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.Vec3D;
import net.minecraft.server.v1_12_R1.AttributeInstance;
import net.minecraft.server.v1_12_R1.PathEntity;
import net.minecraft.server.v1_12_R1.World;
import net.citizensnpcs.nms.v1_12_R1.entity.EntityHumanNPC;
import net.minecraft.server.v1_12_R1.NavigationAbstract;

public class PlayerNavigation extends NavigationAbstract
{
    protected EntityHumanNPC a;
    protected World b;
    protected PathEntity c;
    protected double d;
    protected int e;
    protected float f;
    protected boolean g;
    protected PlayerPathfinderNormal h;
    private final AttributeInstance i;
    private boolean ii;
    private int j;
    private Vec3D k;
    private Vec3D l;
    private long m;
    private long n;
    private double o;
    private long p;
    private BlockPosition q;
    private final PlayerPathfinder r;
    
    public PlayerNavigation(final EntityHumanNPC entityinsentient, final World world) {
        super(getDummyInsentient(entityinsentient, world), world);
        this.f = 0.5f;
        this.k = Vec3D.a;
        this.l = Vec3D.a;
        this.a = entityinsentient;
        this.b = world;
        this.i = entityinsentient.getAttributeInstance(GenericAttributes.FOLLOW_RANGE);
        this.setRange(24.0f);
        (this.h = new PlayerPathfinderNormal()).a(true);
        this.r = new PlayerPathfinder(this.h);
    }
    
    protected Pathfinder a() {
        return null;
    }
    
    public boolean a(final BlockPosition paramBlockPosition) {
        return this.b.getType(paramBlockPosition.down()).b();
    }
    
    public void a(final boolean paramBoolean) {
        this.h.b(paramBoolean);
    }
    
    public void a(final double paramDouble) {
        this.d = paramDouble;
    }
    
    public boolean a(final double paramDouble1, final double paramDouble2, final double paramDouble3, final double paramDouble4) {
        return this.a(this.a(paramDouble1, paramDouble2, paramDouble3), paramDouble4);
    }
    
    public PathEntity a(final Entity paramEntity) {
        return this.b(new BlockPosition(paramEntity));
    }
    
    public boolean a(final Entity paramEntity, final double paramDouble) {
        final PathEntity localPathEntity = this.a(paramEntity);
        return localPathEntity != null && this.a(localPathEntity, paramDouble);
    }
    
    private boolean a(final int paramInt1, final int paramInt2, final int paramInt3, final int paramInt4, final int paramInt5, final int paramInt6, final Vec3D paramVec3D, final double paramDouble1, final double paramDouble2) {
        final int j = paramInt1 - paramInt4 / 2;
        final int k = paramInt3 - paramInt6 / 2;
        if (!this.b(j, paramInt2, k, paramInt4, paramInt5, paramInt6, paramVec3D, paramDouble1, paramDouble2)) {
            return false;
        }
        for (int m = j; m < j + paramInt4; ++m) {
            for (int n = k; n < k + paramInt6; ++n) {
                final double d1 = m + 0.5 - paramVec3D.x;
                final double d2 = n + 0.5 - paramVec3D.z;
                if (d1 * paramDouble1 + d2 * paramDouble2 >= 0.0) {
                    PathType localPathType = this.h.a((IBlockAccess)this.b, m, paramInt2 - 1, n, this.a, paramInt4, paramInt5, paramInt6, true, true);
                    if (localPathType == PathType.WATER || localPathType == PathType.LAVA || localPathType == PathType.OPEN) {
                        return false;
                    }
                    localPathType = this.h.a((IBlockAccess)this.b, m, paramInt2, n, this.a, paramInt4, paramInt5, paramInt6, true, true);
                    final float f = this.a.a(localPathType);
                    if (f < 0.0f || f >= 8.0f) {
                        return false;
                    }
                    if (localPathType == PathType.DAMAGE_FIRE || localPathType == PathType.DANGER_FIRE || localPathType == PathType.DAMAGE_OTHER) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean a(final PathEntity paramPathEntity, final double paramDouble) {
        if (paramPathEntity == null) {
            this.c = null;
            return false;
        }
        if (!paramPathEntity.a(this.c)) {
            this.c = paramPathEntity;
        }
        this.q_();
        if (this.c.d() <= 0) {
            return false;
        }
        this.d = paramDouble;
        final Vec3D localVec3D = this.c();
        this.j = this.e;
        this.k = localVec3D;
        return true;
    }
    
    protected void a(final Vec3D paramVec3D) {
        if (this.e - this.j > 100) {
            if (paramVec3D.distanceSquared(this.k) < 2.25) {
                this.p();
            }
            this.j = this.e;
            this.k = paramVec3D;
        }
        if (this.c != null && !this.c.b()) {
            final Vec3D localVec3D = this.c.f();
            if (localVec3D.equals((Object)this.l)) {
                this.m += System.currentTimeMillis() - this.n;
            }
            else {
                this.l = localVec3D;
                final double d1 = paramVec3D.f(this.l);
                this.o = ((this.a.cy() > 0.0f) ? (d1 / this.a.cy() * 1000.0) : 0.0);
            }
            if (this.o > 0.0 && this.m > this.o * 3.0) {
                this.l = Vec3D.a;
                this.m = 0L;
                this.o = 0.0;
                this.p();
            }
            this.n = System.currentTimeMillis();
        }
    }
    
    protected boolean a(final Vec3D paramVec3D1, final Vec3D paramVec3D2, int paramInt1, final int paramInt2, int paramInt3) {
        int j = MathHelper.floor(paramVec3D1.x);
        int k = MathHelper.floor(paramVec3D1.z);
        double d1 = paramVec3D2.x - paramVec3D1.x;
        double d2 = paramVec3D2.z - paramVec3D1.z;
        final double d3 = d1 * d1 + d2 * d2;
        if (d3 < 1.0E-8) {
            return false;
        }
        final double d4 = 1.0 / Math.sqrt(d3);
        d1 *= d4;
        d2 *= d4;
        paramInt1 += 2;
        paramInt3 += 2;
        if (!this.a(j, (int)paramVec3D1.y, k, paramInt1, paramInt2, paramInt3, paramVec3D1, d1, d2)) {
            return false;
        }
        paramInt1 -= 2;
        paramInt3 -= 2;
        final double d5 = 1.0 / Math.abs(d1);
        final double d6 = 1.0 / Math.abs(d2);
        double d7 = j - paramVec3D1.x;
        double d8 = k - paramVec3D1.z;
        if (d1 >= 0.0) {
            ++d7;
        }
        if (d2 >= 0.0) {
            ++d8;
        }
        d7 /= d1;
        d8 /= d2;
        final int m = (d1 < 0.0) ? -1 : 1;
        final int n = (d2 < 0.0) ? -1 : 1;
        final int i1 = MathHelper.floor(paramVec3D2.x);
        final int i2 = MathHelper.floor(paramVec3D2.z);
        int i3 = i1 - j;
        int i4 = i2 - k;
        while (i3 * m > 0 || i4 * n > 0) {
            if (d7 < d8) {
                d7 += d5;
                j += m;
                i3 = i1 - j;
            }
            else {
                d8 += d6;
                k += n;
                i4 = i2 - k;
            }
            if (!this.a(j, (int)paramVec3D1.y, k, paramInt1, paramInt2, paramInt3, paramVec3D1, d1, d2)) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean b() {
        return this.a.onGround || (this.h() && this.q()) || this.a.isPassenger();
    }
    
    public PathEntity b(BlockPosition paramBlockPosition) {
        if (this.b.getType(paramBlockPosition).getMaterial() == Material.AIR) {
            BlockPosition localBlockPosition;
            for (localBlockPosition = paramBlockPosition.down(); localBlockPosition.getY() > 0 && this.b.getType(localBlockPosition).getMaterial() == Material.AIR; localBlockPosition = localBlockPosition.down()) {}
            if (localBlockPosition.getY() > 0) {
                return this.b2(localBlockPosition.up());
            }
            while (localBlockPosition.getY() < this.b.getHeight() && this.b.getType(localBlockPosition).getMaterial() == Material.AIR) {
                localBlockPosition = localBlockPosition.up();
            }
            paramBlockPosition = localBlockPosition;
        }
        if (this.b.getType(paramBlockPosition).getMaterial().isBuildable()) {
            BlockPosition localBlockPosition;
            for (localBlockPosition = paramBlockPosition.up(); localBlockPosition.getY() < this.b.getHeight() && this.b.getType(localBlockPosition).getMaterial().isBuildable(); localBlockPosition = localBlockPosition.up()) {}
            return this.b2(localBlockPosition);
        }
        return this.b2(paramBlockPosition);
    }
    
    public void b(final boolean paramBoolean) {
        this.h.a(paramBoolean);
    }
    
    private boolean b(final int paramInt1, final int paramInt2, final int paramInt3, final int paramInt4, final int paramInt5, final int paramInt6, final Vec3D paramVec3D, final double paramDouble1, final double paramDouble2) {
        for (final BlockPosition localBlockPosition : BlockPosition.a(new BlockPosition(paramInt1, paramInt2, paramInt3), new BlockPosition(paramInt1 + paramInt4 - 1, paramInt2 + paramInt5 - 1, paramInt3 + paramInt6 - 1))) {
            final double d1 = localBlockPosition.getX() + 0.5 - paramVec3D.x;
            final double d2 = localBlockPosition.getZ() + 0.5 - paramVec3D.z;
            if (d1 * paramDouble1 + d2 * paramDouble2 >= 0.0) {
                final Block localBlock = this.b.getType(localBlockPosition).getBlock();
                if (!localBlock.b((IBlockAccess)this.b, localBlockPosition)) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    private PathEntity b2(final BlockPosition paramBlockPosition) {
        if (!this.b()) {
            return null;
        }
        if (this.c != null && !this.c.b() && paramBlockPosition.equals((Object)this.q)) {
            return this.c;
        }
        this.q = paramBlockPosition;
        final float f1 = this.i();
        this.b.methodProfiler.a("pathfind");
        final BlockPosition localBlockPosition = new BlockPosition((Entity)this.a);
        final int i1 = (int)(f1 + 8.0f);
        final ChunkCache localChunkCache = new ChunkCache(this.b, localBlockPosition.a(-i1, -i1, -i1), localBlockPosition.a(i1, i1, i1), 0);
        final PathEntity localPathEntity = this.r.a((IBlockAccess)localChunkCache, this.a, this.q, f1);
        this.b.methodProfiler.b();
        return localPathEntity;
    }
    
    protected Vec3D c() {
        return new Vec3D(this.a.locX, (double)this.s(), this.a.locZ);
    }
    
    public void c(final boolean paramBoolean) {
        this.h.c(paramBoolean);
    }
    
    public void d() {
        ++this.e;
        if (this.g) {
            this.k();
        }
        if (this.o()) {
            return;
        }
        if (this.b()) {
            this.n();
        }
        else if (this.c != null && this.c.e() < this.c.d()) {
            final Vec3D localVec3D = this.c();
            final Vec3D localObject = this.c.a((Entity)this.a, this.c.e());
            if (localVec3D.y > localObject.y && !this.a.onGround && MathHelper.floor(localVec3D.x) == MathHelper.floor(localObject.x) && MathHelper.floor(localVec3D.z) == MathHelper.floor(localObject.z)) {
                this.c.c(this.c.e() + 1);
            }
        }
        this.m();
        if (this.o()) {
            return;
        }
        Vec3D localVec3D = this.c.a((Entity)this.a);
        final Object localObject2 = new BlockPosition(localVec3D).down();
        final AxisAlignedBB localAxisAlignedBB = this.b.getType((BlockPosition)localObject2).e((IBlockAccess)this.b, (BlockPosition)localObject2);
        localVec3D = localVec3D.a(0.0, 1.0 - localAxisAlignedBB.e, 0.0);
        this.a.getControllerMove().a(localVec3D.x, localVec3D.y, localVec3D.z, this.d);
    }
    
    public void d(final boolean paramBoolean) {
        this.ii = paramBoolean;
    }
    
    public boolean g() {
        return this.h.c();
    }
    
    public boolean h() {
        return this.h.e();
    }
    
    public float i() {
        return (float)this.i.getValue();
    }
    
    public boolean j() {
        return this.g;
    }
    
    public void k() {
        if (this.b.getTime() - this.p > 20L) {
            if (this.q != null) {
                this.c = null;
                this.c = this.b(this.q);
                this.p = this.b.getTime();
                this.g = false;
            }
        }
        else {
            this.g = true;
        }
    }
    
    public PathEntity l() {
        return this.c;
    }
    
    protected void m() {
    }
    
    protected void n() {
        final Vec3D localVec3D1 = this.c();
        int i1 = this.c.d();
        for (int i2 = this.c.e(); i2 < this.c.d(); ++i2) {
            if (this.c.a(i2).b != Math.floor(localVec3D1.y)) {
                i1 = i2;
                break;
            }
        }
        this.f = ((this.a.width > 0.75f) ? (this.a.width / 2.0f) : (0.75f - this.a.width / 2.0f));
        final Vec3D localVec3D2 = this.c.f();
        if (MathHelper.e((float)(this.a.locX - (localVec3D2.x + 0.5))) < this.f && MathHelper.e((float)(this.a.locZ - (localVec3D2.z + 0.5))) < this.f && Math.abs(this.a.locY - localVec3D2.y) < 1.0) {
            this.c.c(this.c.e() + 1);
        }
        final int i3 = MathHelper.f(this.a.width);
        final int i4 = MathHelper.f(this.a.length);
        final int i5 = i3;
        for (int i6 = i1 - 1; i6 >= this.c.e(); --i6) {
            if (this.a(localVec3D1, this.c.a((Entity)this.a, i6), i3, i4, i5)) {
                this.c.c(i6);
                break;
            }
        }
        this.a(localVec3D1);
    }
    
    public boolean o() {
        return this.c == null || this.c.b();
    }
    
    public void p() {
        this.c = null;
    }
    
    protected boolean q() {
        return this.a.isInWater() || this.a.au();
    }
    
    protected void q_() {
        super.q_();
        if (this.ii) {
            if (this.b.h(new BlockPosition(MathHelper.floor(this.a.locX), (int)(this.a.getBoundingBox().b + 0.5), MathHelper.floor(this.a.locZ)))) {
                return;
            }
            for (int j = 0; j < this.c.d(); ++j) {
                final PathPoint localPathPoint = this.c.a(j);
                if (this.b.h(new BlockPosition(localPathPoint.a, localPathPoint.b, localPathPoint.c))) {
                    this.c.b(j - 1);
                    return;
                }
            }
        }
    }
    
    public PathfinderAbstract r() {
        return this.h;
    }
    
    private int s() {
        if (!this.a.isInWater() || !this.h()) {
            return (int)(this.a.getBoundingBox().b + 0.5);
        }
        int j = (int)this.a.getBoundingBox().b;
        Block localBlock = this.b.getType(new BlockPosition(MathHelper.floor(this.a.locX), j, MathHelper.floor(this.a.locZ))).getBlock();
        int k = 0;
        while (localBlock == Blocks.FLOWING_WATER || localBlock == Blocks.WATER) {
            ++j;
            localBlock = this.b.getType(new BlockPosition(MathHelper.floor(this.a.locX), j, MathHelper.floor(this.a.locZ))).getBlock();
            if (++k > 16) {
                return (int)this.a.getBoundingBox().b;
            }
        }
        return j;
    }
    
    public void setRange(final float pathfindingRange) {
        this.i.setValue((double)pathfindingRange);
    }
    
    private static EntityInsentient getDummyInsentient(final EntityHumanNPC from, final World world) {
        return new EntityInsentient(world) {};
    }
}
