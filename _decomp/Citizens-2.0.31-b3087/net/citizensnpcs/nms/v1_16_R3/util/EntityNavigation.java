// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.Block;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.Blocks;
import com.google.common.collect.ImmutableSet;
import net.minecraft.server.v1_16_R3.PathfinderAbstract;
import net.minecraft.server.v1_16_R3.PathfinderNormal;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.PathMode;
import net.minecraft.server.v1_16_R3.PathPoint;
import net.minecraft.server.v1_16_R3.IPosition;
import net.minecraft.server.v1_16_R3.MathHelper;
import net.minecraft.server.v1_16_R3.SystemUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.server.v1_16_R3.ChunkCache;
import java.util.Set;
import net.minecraft.server.v1_16_R3.PathType;
import net.minecraft.server.v1_16_R3.Pathfinder;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import net.citizensnpcs.Settings;
import net.minecraft.server.v1_16_R3.GenericAttributes;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.BaseBlockPosition;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.AttributeModifiable;
import net.minecraft.server.v1_16_R3.PathEntity;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.NavigationAbstract;

public class EntityNavigation extends NavigationAbstract
{
    protected final EntityLiving a;
    protected PathEntity c;
    protected double d;
    protected int e;
    protected int f;
    private final AttributeModifiable followRange;
    protected Vec3D g;
    protected BaseBlockPosition h;
    protected long i;
    protected long j;
    protected double k;
    protected float l;
    protected boolean m;
    private final MobAI mvmt;
    protected long n;
    protected EntityPathfinderNormal o;
    private BlockPosition p;
    private boolean pp;
    private int q;
    private float r;
    private final EntityPathfinder s;
    private boolean t;
    
    public EntityNavigation(final EntityLiving entityinsentient, final World world) {
        super(getDummyInsentient(entityinsentient, world), world);
        this.g = Vec3D.ORIGIN;
        this.h = BaseBlockPosition.ZERO;
        this.l = 0.5f;
        this.r = 1.0f;
        this.g = Vec3D.ORIGIN;
        this.l = 0.5f;
        this.r = 1.0f;
        this.mvmt = MobAI.from((Entity)entityinsentient);
        this.a = entityinsentient;
        this.followRange = entityinsentient.getAttributeInstance(GenericAttributes.FOLLOW_RANGE);
        (this.o = new EntityPathfinderNormal()).a(true);
        this.s = new EntityPathfinder(this.o, Settings.Setting.MAXIMUM_VISITED_NODES.asInt());
        this.setRange(24.0f);
    }
    
    protected boolean a() {
        return this.a.isOnGround() || this.p() || this.a.isPassenger();
    }
    
    public boolean a(final BlockPosition var0) {
        final BlockPosition var = var0.down();
        return this.b.getType(var).i((IBlockAccess)this.b, var);
    }
    
    public PathEntity a(BlockPosition var0, final int var1) {
        if (this.b.getType(var0).isAir()) {
            BlockPosition var2;
            for (var2 = var0.down(); var2.getY() > 0 && this.b.getType(var2).isAir(); var2 = var2.down()) {}
            if (var2.getY() > 0) {
                return this.supera(var2.up(), var1);
            }
            while (var2.getY() < this.b.getBuildHeight() && this.b.getType(var2).isAir()) {
                var2 = var2.up();
            }
            var0 = var2;
        }
        if (this.b.getType(var0).getMaterial().isBuildable()) {
            BlockPosition var2;
            for (var2 = var0.up(); var2.getY() < this.b.getBuildHeight() && this.b.getType(var2).getMaterial().isBuildable(); var2 = var2.up()) {}
            return this.supera(var2, var1);
        }
        return this.supera(var0, var1);
    }
    
    public void a(final boolean var0) {
        this.o.b(var0);
    }
    
    public void a(final double var0) {
        this.d = var0;
    }
    
    public boolean a(final double var0, final double var2, final double var4, final double var6) {
        return this.a(this.a(var0, var2, var4, 1), var6);
    }
    
    public boolean a(final Entity var0, final double var1) {
        final PathEntity var2 = this.a(var0, 1);
        return var2 != null && this.a(var2, var1);
    }
    
    public PathEntity a(final Entity var0, final int var1) {
        return this.a(var0.getChunkCoordinates(), var1);
    }
    
    public void a(final float var0) {
        this.r = var0;
    }
    
    protected Pathfinder a(final int arg0) {
        return null;
    }
    
    private boolean a(final int var0, final int var1, final int var2, final int var3, final int var4, final int var5, final Vec3D var6, final double var7, final double var9) {
        final int var10 = var0 - var3 / 2;
        final int var11 = var2 - var5 / 2;
        if (!this.b(var10, var1, var11, var3, var4, var5, var6, var7, var9)) {
            return false;
        }
        for (int var12 = var10; var12 < var10 + var3; ++var12) {
            for (int var13 = var11; var13 < var11 + var5; ++var13) {
                final double var14 = var12 + 0.5 - var6.x;
                final double var15 = var13 + 0.5 - var6.z;
                if (var14 * var7 + var15 * var9 >= 0.0) {
                    PathType var16 = this.o.a((IBlockAccess)this.b, var12, var1 - 1, var13, this.a, var3, var4, var5, true, true);
                    if (!this.a(var16)) {
                        return false;
                    }
                    var16 = this.o.a((IBlockAccess)this.b, var12, var1, var13, this.a, var3, var4, var5, true, true);
                    final float var17 = this.mvmt.getPathfindingMalus(var16);
                    if (var17 < 0.0f || var17 >= 8.0f) {
                        return false;
                    }
                    if (var16 == PathType.DAMAGE_FIRE || var16 == PathType.DANGER_FIRE || var16 == PathType.DAMAGE_OTHER) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean a(final PathEntity var0, final double var1) {
        if (var0 == null) {
            this.c = null;
            return false;
        }
        if (!var0.a(this.c)) {
            this.c = var0;
        }
        if (this.m()) {
            return false;
        }
        this.D_();
        if (this.c.e() <= 0) {
            return false;
        }
        this.d = var1;
        final Vec3D var2 = this.b();
        this.f = this.e;
        this.g = var2;
        return true;
    }
    
    protected boolean a(final PathType var0) {
        return var0 != PathType.WATER && var0 != PathType.LAVA && var0 != PathType.OPEN;
    }
    
    public PathEntity a(final Set<BlockPosition> var0, final int var1) {
        return this.a(var0, 8, false, var1);
    }
    
    protected PathEntity a(final Set<BlockPosition> var0, final int var1, final boolean var2, final int var3) {
        if (var0.isEmpty() || this.a.locY() < 0.0 || !this.a()) {
            return null;
        }
        if (this.c != null && !this.c.c() && var0.contains(this.p)) {
            return this.c;
        }
        this.b.getMethodProfiler().enter("pathfind");
        final float var4 = (float)this.a.b(GenericAttributes.FOLLOW_RANGE);
        final BlockPosition var5 = var2 ? this.a.getChunkCoordinates().up() : this.a.getChunkCoordinates();
        final int var6 = (int)(var4 + var1);
        final ChunkCache var7 = new ChunkCache(this.b, var5.b(-var6, -var6, -var6), var5.b(var6, var6, var6));
        final PathEntity var8 = this.s.a(var7, this.a, var0, var4, var3, this.r);
        this.b.getMethodProfiler().exit();
        if (var8 != null && var8.m() != null) {
            this.p = var8.m();
            this.q = var3;
            this.e();
        }
        return var8;
    }
    
    public PathEntity a(final Stream<BlockPosition> var0, final int var1) {
        return this.a((Set<BlockPosition>)var0.collect((Collector<? super BlockPosition, ?, Set<? super BlockPosition>>)Collectors.toSet()), 8, false, var1);
    }
    
    protected void a(final Vec3D var0) {
        if (this.e - this.f > 100) {
            if (var0.distanceSquared(this.g) < 2.25) {
                this.t = true;
                this.o();
            }
            else {
                this.t = false;
            }
            this.f = this.e;
            this.g = var0;
        }
        if (this.c != null && !this.c.c()) {
            final BaseBlockPosition var = (BaseBlockPosition)this.c.g();
            if (var.equals((Object)this.h)) {
                this.i += SystemUtils.getMonotonicMillis() - this.j;
            }
            else {
                this.h = var;
                final double var2 = var0.f(Vec3D.c(this.h));
                this.k = ((this.a.dN() > 0.0f) ? (var2 / this.a.dN() * 1000.0) : 0.0);
            }
            if (this.k > 0.0 && this.i > this.k * 3.0) {
                this.e();
                this.o();
            }
            this.j = SystemUtils.getMonotonicMillis();
        }
    }
    
    protected boolean a(final Vec3D var0, final Vec3D var1, int var2, final int var3, int var4) {
        int var5 = MathHelper.floor(var0.x);
        int var6 = MathHelper.floor(var0.z);
        double var7 = var1.x - var0.x;
        double var8 = var1.z - var0.z;
        final double var9 = var7 * var7 + var8 * var8;
        if (var9 < 1.0E-8) {
            return false;
        }
        final double var10 = 1.0 / Math.sqrt(var9);
        var7 *= var10;
        var8 *= var10;
        var2 += 2;
        var4 += 2;
        if (!this.a(var5, MathHelper.floor(var0.y), var6, var2, var3, var4, var0, var7, var8)) {
            return false;
        }
        var2 -= 2;
        var4 -= 2;
        final double var11 = 1.0 / Math.abs(var7);
        final double var12 = 1.0 / Math.abs(var8);
        double var13 = var5 - var0.x;
        double var14 = var6 - var0.z;
        if (var7 >= 0.0) {
            ++var13;
        }
        if (var8 >= 0.0) {
            ++var14;
        }
        var13 /= var7;
        var14 /= var8;
        final int var15 = (var7 < 0.0) ? -1 : 1;
        final int var16 = (var8 < 0.0) ? -1 : 1;
        final int var17 = MathHelper.floor(var1.x);
        final int var18 = MathHelper.floor(var1.z);
        int var19 = var17 - var5;
        int var20 = var18 - var6;
        while (var19 * var15 > 0 || var20 * var16 > 0) {
            if (var13 < var14) {
                var13 += var11;
                var5 += var15;
                var19 = var17 - var5;
            }
            else {
                var14 += var12;
                var6 += var16;
                var20 = var18 - var6;
            }
            if (!this.a(var5, MathHelper.floor(var0.y), var6, var2, var3, var4, var0, var7, var8)) {
                return false;
            }
        }
        return true;
    }
    
    protected Vec3D b() {
        return new Vec3D(this.a.locX(), (double)this.u(), this.a.locZ());
    }
    
    public void b(final BlockPosition var0) {
        if (this.c == null || this.c.c() || this.c.e() == 0) {
            return;
        }
        final PathPoint var = this.c.d();
        final Vec3D var2 = new Vec3D((var.a + this.a.locX()) / 2.0, (var.b + this.a.locY()) / 2.0, (var.c + this.a.locZ()) / 2.0);
        if (var0.a((IPosition)var2, (double)(this.c.e() - this.c.f()))) {
            this.j();
        }
    }
    
    private boolean b(final int var0, final int var1, final int var2, final int var3, final int var4, final int var5, final Vec3D var6, final double var7, final double var9) {
        for (final BlockPosition var10 : BlockPosition.a(new BlockPosition(var0, var1, var2), new BlockPosition(var0 + var3 - 1, var1 + var4 - 1, var2 + var5 - 1))) {
            final double var11 = var10.getX() + 0.5 - var6.x;
            final double var12 = var10.getZ() + 0.5 - var6.z;
            if (var11 * var7 + var12 * var9 < 0.0) {
                continue;
            }
            if (!this.b.getType(var10).a((IBlockAccess)this.b, var10, PathMode.LAND)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean b(final PathType pathtype) {
        return pathtype != PathType.DANGER_FIRE && pathtype != PathType.DANGER_CACTUS && pathtype != PathType.DANGER_OTHER;
    }
    
    private boolean b(final Vec3D var0) {
        if (this.c.f() + 1 >= this.c.e()) {
            return false;
        }
        final Vec3D var = Vec3D.c((BaseBlockPosition)this.c.g());
        if (!var0.a((IPosition)var, 2.0)) {
            return false;
        }
        final Vec3D var2 = Vec3D.c((BaseBlockPosition)this.c.d(this.c.f() + 1));
        final Vec3D var3 = var2.d(var);
        final Vec3D var4 = var0.d(var);
        return var3.b(var4) > 0.0;
    }
    
    public void c() {
        ++this.e;
        if (this.m) {
            this.j();
        }
        if (this.m()) {
            return;
        }
        if (this.a()) {
            this.l();
        }
        else if (this.c != null && !this.c.c()) {
            final Vec3D vec3D1 = this.b();
            final Vec3D vec3D2 = this.c.a((Entity)this.a);
            if (vec3D1.y > vec3D2.y && !this.a.isOnGround() && MathHelper.floor(vec3D1.x) == MathHelper.floor(vec3D2.x) && MathHelper.floor(vec3D1.z) == MathHelper.floor(vec3D2.z)) {
                this.c.a();
            }
        }
        if (this.m()) {
            return;
        }
        final Vec3D var0 = this.c.a((Entity)this.a);
        final BlockPosition var2 = new BlockPosition(var0);
        this.mvmt.getMoveControl().a(var0.x, this.b.getType(var2.down()).isAir() ? var0.y : PathfinderNormal.a((IBlockAccess)this.b, var2), var0.z, this.d);
    }
    
    public void c(final boolean var0) {
        this.pp = var0;
    }
    
    public void d(final boolean var0) {
        this.o.c(var0);
    }
    
    protected void D_() {
        this.superD_();
        if (this.pp) {
            if (this.b.e(new BlockPosition(this.a.locX(), this.a.locY() + 0.5, this.a.locZ()))) {
                return;
            }
            for (int var0 = 0; var0 < this.c.e(); ++var0) {
                final PathPoint var2 = this.c.a(var0);
                if (this.b.e(new BlockPosition(var2.a, var2.b, var2.c))) {
                    this.c.b(var0);
                    return;
                }
            }
        }
    }
    
    private void e() {
        this.h = BaseBlockPosition.ZERO;
        this.i = 0L;
        this.k = 0.0;
        this.t = false;
    }
    
    public boolean f() {
        return this.o.c();
    }
    
    public void g() {
        this.r = 1.0f;
    }
    
    public BlockPosition h() {
        return this.p;
    }
    
    public boolean i() {
        return this.m;
    }
    
    public void j() {
        if (this.b.getTime() - this.n > 20L) {
            if (this.p != null) {
                this.c = null;
                this.c = this.a(this.p, this.q);
                this.n = this.b.getTime();
                this.m = false;
            }
        }
        else {
            this.m = true;
        }
    }
    
    public PathEntity k() {
        return this.c;
    }
    
    protected void l() {
        final Vec3D var0 = this.b();
        this.l = ((this.a.getWidth() > 0.75f) ? (this.a.getWidth() / 2.0f) : (0.75f - this.a.getWidth() / 2.0f));
        final BaseBlockPosition var2 = (BaseBlockPosition)this.c.g();
        final double var3 = Math.abs(this.a.locX() - (var2.getX() + 0.5));
        final double var4 = Math.abs(this.a.locY() - var2.getY());
        final double var5 = Math.abs(this.a.locZ() - (var2.getZ() + 0.5));
        final boolean var6 = var3 < this.l && var5 < this.l && var4 < 1.0;
        final boolean b2 = Math.abs(this.a.locX() - (var2.getX() + 0.5)) < this.l && Math.abs(this.a.locZ() - (var2.getZ() + 0.5)) < this.l && Math.abs(this.a.locY() - var2.getY()) < 1.0;
        if (var6 || b2 || (this.b(this.c.h().l) && this.b(var0))) {
            this.c.a();
        }
        this.a(var0);
    }
    
    public boolean m() {
        return this.c == null || this.c.c();
    }
    
    public boolean n() {
        return !this.m();
    }
    
    public void o() {
        this.c = null;
    }
    
    protected boolean p() {
        return this.a.aH() || this.a.aQ();
    }
    
    public PathfinderAbstract q() {
        return this.o;
    }
    
    public boolean r() {
        return this.o.e();
    }
    
    public void setRange(final float pathfindingRange) {
        this.followRange.setValue((double)pathfindingRange);
    }
    
    public PathEntity supera(final BlockPosition var0, final int var1) {
        return this.a((Set<BlockPosition>)ImmutableSet.of((Object)var0), 16, true, var1);
    }
    
    protected void superD_() {
        if (this.c == null) {
            return;
        }
        for (int var0 = 0; var0 < this.c.e(); ++var0) {
            final PathPoint var2 = this.c.a(var0);
            final PathPoint var3 = (var0 + 1 < this.c.e()) ? this.c.a(var0 + 1) : null;
            final IBlockData var4 = this.b.getType(new BlockPosition(var2.a, var2.b, var2.c));
            if (var4.a(Blocks.CAULDRON)) {
                this.c.a(var0, var2.a(var2.a, var2.b + 1, var2.c));
                if (var3 != null && var2.b >= var3.b) {
                    this.c.a(var0 + 1, var2.a(var3.a, var2.b + 1, var3.c));
                }
            }
        }
    }
    
    public boolean t() {
        return this.t;
    }
    
    private int u() {
        if (!this.a.isInWater() || !this.r()) {
            return MathHelper.floor(this.a.locY() + 0.5);
        }
        int var0 = MathHelper.floor(this.a.locY());
        Block var2 = this.b.getType(new BlockPosition(this.a.locX(), (double)var0, this.a.locZ())).getBlock();
        int var3 = 0;
        while (var2 == Blocks.WATER) {
            ++var0;
            var2 = this.b.getType(new BlockPosition(this.a.locX(), (double)var0, this.a.locZ())).getBlock();
            if (++var3 > 16) {
                return MathHelper.floor(this.a.locY());
            }
        }
        return var0;
    }
    
    private static EntityInsentient getDummyInsentient(final EntityLiving from, final World world) {
        return new EntityInsentient(EntityTypes.VILLAGER, world) {};
    }
}
