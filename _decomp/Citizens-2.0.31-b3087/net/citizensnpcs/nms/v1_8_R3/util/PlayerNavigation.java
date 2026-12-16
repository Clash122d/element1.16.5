// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.minecraft.server.v1_8_R3.Blocks;
import java.util.List;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.PathPoint;
import java.util.Iterator;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.Material;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.IBlockAccess;
import net.minecraft.server.v1_8_R3.ChunkCache;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.Pathfinder;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import net.minecraft.server.v1_8_R3.Vec3D;
import net.minecraft.server.v1_8_R3.PathEntity;
import net.minecraft.server.v1_8_R3.World;
import net.citizensnpcs.nms.v1_8_R3.entity.EntityHumanNPC;
import net.minecraft.server.v1_8_R3.AttributeInstance;
import net.minecraft.server.v1_8_R3.NavigationAbstract;

public class PlayerNavigation extends NavigationAbstract
{
    private final AttributeInstance a;
    protected EntityHumanNPC b;
    protected World c;
    protected PathEntity d;
    protected double e;
    private int f;
    private boolean fb;
    private int g;
    private Vec3D h;
    private float i;
    private final PlayerPathfinder j;
    private final PlayerPathfinderNormal s;
    
    public PlayerNavigation(final EntityHumanNPC entityinsentient, final World world) {
        super(getDummyInsentient(entityinsentient, world), world);
        this.h = new Vec3D(0.0, 0.0, 0.0);
        this.i = 1.0f;
        this.b = entityinsentient;
        this.c = world;
        (this.a = entityinsentient.getAttributeInstance(GenericAttributes.FOLLOW_RANGE)).setValue(24.0);
        (this.s = new PlayerPathfinderNormal()).a(true);
        this.j = new PlayerPathfinder(this.s);
    }
    
    protected Pathfinder a() {
        return null;
    }
    
    public PathEntity a(final BlockPosition paramBlockPosition) {
        if (!this.b()) {
            return null;
        }
        final float f1 = this.i();
        this.c.methodProfiler.a("pathfind");
        final BlockPosition localBlockPosition = new BlockPosition((Entity)this.b);
        final int k = (int)(f1 + 8.0f);
        final ChunkCache localChunkCache = new ChunkCache(this.c, localBlockPosition.a(-k, -k, -k), localBlockPosition.a(k, k, k), 0);
        final PathEntity localPathEntity = this.j.a((IBlockAccess)localChunkCache, (Entity)this.b, paramBlockPosition, f1);
        this.c.methodProfiler.b();
        return localPathEntity;
    }
    
    public void a(final boolean paramBoolean) {
        this.s.c(paramBoolean);
    }
    
    public void a(final double paramDouble) {
        this.e = paramDouble;
    }
    
    public boolean a(final double paramDouble1, final double paramDouble2, final double paramDouble3, final double paramDouble4) {
        final PathEntity localPathEntity = this.a((double)MathHelper.floor(paramDouble1), (double)(int)paramDouble2, (double)MathHelper.floor(paramDouble3));
        return this.a(localPathEntity, paramDouble4);
    }
    
    public PathEntity a(final Entity paramEntity) {
        if (!this.b()) {
            return null;
        }
        final float f1 = this.i();
        this.c.methodProfiler.a("pathfind");
        final BlockPosition localBlockPosition = new BlockPosition((Entity)this.b).up();
        final int k = (int)(f1 + 16.0f);
        final ChunkCache localChunkCache = new ChunkCache(this.c, localBlockPosition.a(-k, -k, -k), localBlockPosition.a(k, k, k), 0);
        final PathEntity localPathEntity = this.j.a((IBlockAccess)localChunkCache, (Entity)this.b, paramEntity, f1);
        this.c.methodProfiler.b();
        return localPathEntity;
    }
    
    public boolean a(final Entity paramEntity, final double paramDouble) {
        final PathEntity localPathEntity = this.a(paramEntity);
        return localPathEntity != null && this.a(localPathEntity, paramDouble);
    }
    
    public void a(final float paramFloat) {
        this.i = paramFloat;
    }
    
    private boolean a(final int paramInt1, final int paramInt2, final int paramInt3, final int paramInt4, final int paramInt5, final int paramInt6, final Vec3D paramVec3D, final double paramDouble1, final double paramDouble2) {
        final int i = paramInt1 - paramInt4 / 2;
        final int j = paramInt3 - paramInt6 / 2;
        if (!this.b(i, paramInt2, j, paramInt4, paramInt5, paramInt6, paramVec3D, paramDouble1, paramDouble2)) {
            return false;
        }
        for (int k = i; k < i + paramInt4; ++k) {
            for (int m = j; m < j + paramInt6; ++m) {
                final double d1 = k + 0.5 - paramVec3D.a;
                final double d2 = m + 0.5 - paramVec3D.c;
                if (d1 * paramDouble1 + d2 * paramDouble2 >= 0.0) {
                    final Block localBlock = this.c.getType(new BlockPosition(k, paramInt2 - 1, m)).getBlock();
                    final Material localMaterial = localBlock.getMaterial();
                    if (localMaterial == Material.AIR || (localMaterial == Material.WATER && !this.b.V()) || localMaterial == Material.LAVA) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean a(final PathEntity paramPathEntity, final double paramDouble) {
        if (paramPathEntity == null) {
            this.d = null;
            return false;
        }
        if (!paramPathEntity.a(this.d)) {
            this.d = paramPathEntity;
        }
        this.d();
        if (this.d.d() == 0) {
            return false;
        }
        this.e = paramDouble;
        final Vec3D localVec3D = this.c();
        this.g = this.f;
        this.h = localVec3D;
        return true;
    }
    
    protected void a(final Vec3D paramVec3D) {
        if (this.f - this.g > 100) {
            if (paramVec3D.distanceSquared(this.h) < 2.25) {
                this.n();
            }
            this.g = this.f;
            this.h = paramVec3D;
        }
    }
    
    protected boolean a(final Vec3D paramVec3D1, final Vec3D paramVec3D2, int paramInt1, final int paramInt2, int paramInt3) {
        int i = MathHelper.floor(paramVec3D1.a);
        int j = MathHelper.floor(paramVec3D1.c);
        double d1 = paramVec3D2.a - paramVec3D1.a;
        double d2 = paramVec3D2.c - paramVec3D1.c;
        final double d3 = d1 * d1 + d2 * d2;
        if (d3 < 1.0E-8) {
            return false;
        }
        final double d4 = 1.0 / Math.sqrt(d3);
        d1 *= d4;
        d2 *= d4;
        paramInt1 += 2;
        paramInt3 += 2;
        if (!this.a(i, (int)paramVec3D1.b, j, paramInt1, paramInt2, paramInt3, paramVec3D1, d1, d2)) {
            return false;
        }
        paramInt1 -= 2;
        paramInt3 -= 2;
        final double d5 = 1.0 / Math.abs(d1);
        final double d6 = 1.0 / Math.abs(d2);
        double d7 = i * 1 - paramVec3D1.a;
        double d8 = j * 1 - paramVec3D1.c;
        if (d1 >= 0.0) {
            ++d7;
        }
        if (d2 >= 0.0) {
            ++d8;
        }
        d7 /= d1;
        d8 /= d2;
        final int k = (d1 < 0.0) ? -1 : 1;
        final int m = (d2 < 0.0) ? -1 : 1;
        final int n = MathHelper.floor(paramVec3D2.a);
        final int i2 = MathHelper.floor(paramVec3D2.c);
        int i3 = n - i;
        int i4 = i2 - j;
        while (i3 * k > 0 || i4 * m > 0) {
            if (d7 < d8) {
                d7 += d5;
                i += k;
                i3 = n - i;
            }
            else {
                d8 += d6;
                j += m;
                i4 = i2 - j;
            }
            if (!this.a(i, (int)paramVec3D1.b, j, paramInt1, paramInt2, paramInt3, paramVec3D1, d1, d2)) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean b() {
        return this.b.onGround || (this.h() && this.o()) || this.b.au();
    }
    
    public void b(final boolean paramBoolean) {
        this.s.b(paramBoolean);
    }
    
    private boolean b(final int paramInt1, final int paramInt2, final int paramInt3, final int paramInt4, final int paramInt5, final int paramInt6, final Vec3D paramVec3D, final double paramDouble1, final double paramDouble2) {
        for (final BlockPosition localBlockPosition : BlockPosition.a(new BlockPosition(paramInt1, paramInt2, paramInt3), new BlockPosition(paramInt1 + paramInt4 - 1, paramInt2 + paramInt5 - 1, paramInt3 + paramInt6 - 1))) {
            final double d1 = localBlockPosition.getX() + 0.5 - paramVec3D.a;
            final double d2 = localBlockPosition.getZ() + 0.5 - paramVec3D.c;
            if (d1 * paramDouble1 + d2 * paramDouble2 >= 0.0) {
                final Block localBlock = this.c.getType(localBlockPosition).getBlock();
                if (!localBlock.b((IBlockAccess)this.c, localBlockPosition)) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    protected Vec3D c() {
        return new Vec3D(this.b.locX, (double)this.p(), this.b.locZ);
    }
    
    public void c(final boolean paramBoolean) {
        this.s.a(paramBoolean);
    }
    
    protected void d() {
        super.d();
        if (this.fb) {
            if (this.c.i(new BlockPosition(MathHelper.floor(this.b.locX), (int)(this.b.getBoundingBox().b + 0.5), MathHelper.floor(this.b.locZ)))) {
                return;
            }
            for (int i = 0; i < this.d.d(); ++i) {
                final PathPoint localPathPoint = this.d.a(i);
                if (this.c.i(new BlockPosition(localPathPoint.a, localPathPoint.b, localPathPoint.c))) {
                    this.d.b(i - 1);
                    return;
                }
            }
        }
    }
    
    public void d(final boolean paramBoolean) {
        this.s.d(paramBoolean);
    }
    
    public boolean e() {
        return this.s.e();
    }
    
    public void e(final boolean paramBoolean) {
        this.fb = paramBoolean;
    }
    
    public boolean g() {
        return this.s.b();
    }
    
    public boolean h() {
        return this.s.d();
    }
    
    public float i() {
        return (float)this.a.getValue();
    }
    
    public PathEntity j() {
        return this.d;
    }
    
    public void k() {
        ++this.f;
        if (this.m()) {
            return;
        }
        if (this.b()) {
            this.l();
        }
        else if (this.d != null && this.d.e() < this.d.d()) {
            final Vec3D localVec3D = this.c();
            final Vec3D localObject = this.d.a((Entity)this.b, this.d.e());
            if (localVec3D.b > localObject.b && !this.b.onGround && MathHelper.floor(localVec3D.a) == MathHelper.floor(localObject.a) && MathHelper.floor(localVec3D.c) == MathHelper.floor(localObject.c)) {
                this.d.c(this.d.e() + 1);
            }
        }
        if (this.m()) {
            return;
        }
        final Vec3D localVec3D = this.d.a((Entity)this.b);
        if (localVec3D == null) {
            return;
        }
        Object localObject2 = new AxisAlignedBB(localVec3D.a, localVec3D.b, localVec3D.c, localVec3D.a, localVec3D.b, localVec3D.c).grow(0.5, 0.5, 0.5);
        final List<AxisAlignedBB> localList = this.c.getCubes((Entity)this.b, ((AxisAlignedBB)localObject2).a(0.0, -1.0, 0.0));
        double d1 = -1.0;
        localObject2 = ((AxisAlignedBB)localObject2).c(0.0, 1.0, 0.0);
        for (final AxisAlignedBB localAxisAlignedBB : localList) {
            d1 = localAxisAlignedBB.b((AxisAlignedBB)localObject2, d1);
        }
        this.b.getControllerMove().a(localVec3D.a, localVec3D.b + d1, localVec3D.c, this.e);
    }
    
    protected void l() {
        final Vec3D localVec3D1 = this.c();
        int k = this.d.d();
        for (int m = this.d.e(); m < this.d.d(); ++m) {
            if (this.d.a(m).b != (int)localVec3D1.b) {
                k = m;
                break;
            }
        }
        final float f1 = this.b.width * this.b.width * this.i;
        for (int n = this.d.e(); n < k; ++n) {
            final Vec3D localVec3D2 = this.d.a((Entity)this.b, n);
            if (localVec3D1.distanceSquared(localVec3D2) < f1) {
                this.d.c(n + 1);
            }
        }
        int n = MathHelper.f(this.b.width);
        final int i1 = (int)this.b.length + 1;
        final int i2 = n;
        for (int i3 = k - 1; i3 >= this.d.e(); --i3) {
            if (this.a(localVec3D1, this.d.a((Entity)this.b, i3), n, i1, i2)) {
                this.d.c(i3);
                break;
            }
        }
        this.a(localVec3D1);
    }
    
    public boolean m() {
        return this.d == null || this.d.b();
    }
    
    public void n() {
        this.d = null;
    }
    
    protected boolean o() {
        return this.b.V() || this.b.ab();
    }
    
    private int p() {
        if (!this.b.V() || !this.h()) {
            return (int)(this.b.getBoundingBox().b + 0.5);
        }
        int i = (int)this.b.getBoundingBox().b;
        Block localBlock = this.c.getType(new BlockPosition(MathHelper.floor(this.b.locX), i, MathHelper.floor(this.b.locZ))).getBlock();
        int j = 0;
        while (localBlock == Blocks.FLOWING_WATER || localBlock == Blocks.WATER) {
            ++i;
            localBlock = this.c.getType(new BlockPosition(MathHelper.floor(this.b.locX), i, MathHelper.floor(this.b.locZ))).getBlock();
            if (++j > 16) {
                return (int)this.b.getBoundingBox().b;
            }
        }
        return i;
    }
    
    public void setRange(final float pathfindingRange) {
        this.a.setValue((double)pathfindingRange);
    }
    
    private static EntityInsentient getDummyInsentient(final EntityHumanNPC from, final World world) {
        return new EntityInsentient(world) {};
    }
}
