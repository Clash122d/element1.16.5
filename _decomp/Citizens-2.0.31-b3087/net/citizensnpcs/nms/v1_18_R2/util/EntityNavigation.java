// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.citizensnpcs.nms.v1_18_R2.entity.EntityHumanNPC;
import net.minecraft.world.level.pathfinder.PathfinderNormal;
import net.minecraft.tags.TagsBlock;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.core.IPosition;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.minecraft.world.level.pathfinder.Pathfinder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.world.level.ChunkCache;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import net.minecraft.world.level.pathfinder.PathType;
import net.citizensnpcs.Settings;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.World;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;

public class EntityNavigation extends NavigationAbstract
{
    private boolean avoidSun;
    private final AttributeModifiable followRange;
    protected boolean m;
    private boolean isStuck;
    protected int f;
    protected Vec3D g;
    protected long j;
    protected float l;
    private float maxVisitedNodesMultiplier;
    protected final EntityLiving mob;
    private final MobAI mvmt;
    protected EntityNodeEvaluator nodeEvaluator;
    protected PathEntity c;
    private final EntityPathfinder pathFinder;
    private int reachRange;
    protected double d;
    private BlockPosition targetPos;
    protected int e;
    protected long n;
    protected BaseBlockPosition h;
    protected double k;
    protected long i;
    
    public EntityNavigation(final EntityLiving entityinsentient, final World world) {
        super((EntityInsentient)new EntitySlime(EntityTypes.aD, world), world);
        this.g = Vec3D.a;
        this.l = 0.5f;
        this.maxVisitedNodesMultiplier = 1.0f;
        this.h = BaseBlockPosition.g;
        this.mob = entityinsentient;
        this.mvmt = MobAI.from((Entity)entityinsentient);
        this.followRange = entityinsentient.a(GenericAttributes.b);
        (this.nodeEvaluator = new EntityNodeEvaluator()).a(true);
        this.pathFinder = new EntityPathfinder(this.nodeEvaluator, Settings.Setting.MAXIMUM_VISITED_NODES.asInt());
        this.setRange(24.0f);
    }
    
    public boolean canCutCorner(final PathType pathtype) {
        return pathtype != PathType.n && pathtype != PathType.p && pathtype != PathType.r && pathtype != PathType.d;
    }
    
    public boolean q() {
        return this.nodeEvaluator.f();
    }
    
    protected boolean a(final Vec3D var0, final Vec3D var1) {
        return false;
    }
    
    public boolean canOpenDoors() {
        return this.nodeEvaluator.d();
    }
    
    public boolean canPassDoors() {
        return this.nodeEvaluator.d();
    }
    
    protected boolean a() {
        return this.mob.aw() || this.o() || this.mob.bF();
    }
    
    public PathEntity a(BlockPosition var0, final int var1) {
        if (this.b.a_(var0).g()) {
            BlockPosition var2;
            for (var2 = var0.c(); var2.v() > this.b.u_() && this.b.a_(var2).g(); var2 = var2.c()) {}
            if (var2.v() > this.b.u_()) {
                return this.supercreatePath(var2.b(), var1);
            }
            while (var2.v() < this.b.ag() && this.b.a_(var2).g()) {
                var2 = var2.b();
            }
            var0 = var2;
        }
        if (this.b.a_(var0).c().b()) {
            BlockPosition var2;
            for (var2 = var0.b(); var2.v() < this.b.ag() && this.b.a_(var2).c().b(); var2 = var2.b()) {}
            return this.supercreatePath(var2, var1);
        }
        return this.supercreatePath(var0, var1);
    }
    
    public PathEntity a(final BlockPosition var0, final int var1, final int var2) {
        return this.a((Set<BlockPosition>)ImmutableSet.of((Object)var0), 8, false, var1, (float)var2);
    }
    
    public PathEntity a(final Entity var0, final int var1) {
        return this.a(var0.cW(), var1);
    }
    
    public PathEntity a(final Set<BlockPosition> var0, final int var1) {
        return this.a(var0, 8, false, var1);
    }
    
    protected PathEntity a(final Set<BlockPosition> var0, final int var1, final boolean var2, final int var3) {
        return this.a(var0, var1, var2, var3, (float)this.mob.b(GenericAttributes.b));
    }
    
    protected PathEntity a(final Set<BlockPosition> var0, final int var1, final boolean var2, final int var3, final float var4) {
        if (var0.isEmpty() || this.mob.de() < this.b.u_() || !this.a()) {
            return null;
        }
        if (this.c != null && !this.c.c() && var0.contains(this.targetPos)) {
            return this.c;
        }
        this.b.ab().a("pathfind");
        final BlockPosition var5 = var2 ? this.mob.cW().b() : this.mob.cW();
        final int var6 = (int)(var4 + var1);
        final ChunkCache var7 = new ChunkCache(this.b, var5.b(-var6, -var6, -var6), var5.b(var6, var6, var6));
        final PathEntity var8 = this.pathFinder.findPath(var7, this.mob, var0, var4, var3, this.maxVisitedNodesMultiplier);
        this.b.ab().c();
        if (var8 != null && var8.m() != null) {
            this.targetPos = var8.m();
            this.reachRange = var3;
            this.resetStuckTimeout();
        }
        return var8;
    }
    
    public PathEntity a(final Stream<BlockPosition> var0, final int var1) {
        return this.a((Set<BlockPosition>)var0.collect((Collector<? super BlockPosition, ?, Set<? super BlockPosition>>)Collectors.toSet()), 8, false, var1);
    }
    
    protected Pathfinder a(final int paramInt) {
        return null;
    }
    
    protected void b(final Vec3D var0) {
        if (this.e - this.f > 100) {
            if (var0.g(this.g) < 2.25) {
                this.isStuck = true;
                this.n();
            }
            else {
                this.isStuck = false;
            }
            this.f = this.e;
            this.g = var0;
        }
        if (this.c != null && !this.c.c()) {
            final BlockPosition blockPos = this.c.g();
            if (blockPos.equals((Object)this.h)) {
                this.i += System.currentTimeMillis() - this.j;
            }
            else {
                this.h = (BaseBlockPosition)blockPos;
                final double var = var0.f(Vec3D.c(this.h));
                this.k = ((this.mob.eD() > 0.0f) ? (var / this.mob.eD() * 1000.0) : 0.0);
            }
            if (this.k > 0.0 && this.i > this.k * 3.0) {
                this.timeoutPath();
            }
            this.j = System.currentTimeMillis();
        }
    }
    
    protected void k() {
        final Vec3D var0 = this.b();
        this.l = ((this.mob.cT() > 0.75f) ? (this.mob.cT() / 2.0f) : (0.75f - this.mob.cT() / 2.0f));
        final BlockPosition blockPos = this.c.g();
        final double var2 = Math.abs(this.mob.dc() - (blockPos.u() + 0.5));
        final double var3 = Math.abs(this.mob.de() - blockPos.v());
        final double var4 = Math.abs(this.mob.di() - (blockPos.w() + 0.5));
        final boolean var5 = var2 < this.l && var4 < this.l && var3 < 1.0;
        if (var5 || (this.canCutCorner(this.c.h().l) && this.shouldTargetNextNodeInDirection(var0))) {
            this.c.a();
        }
        this.b(var0);
    }
    
    public float r() {
        return this.l;
    }
    
    public PathfinderAbstract p() {
        return this.nodeEvaluator;
    }
    
    public PathEntity j() {
        return this.c;
    }
    
    public PathEntity getPathEntity() {
        return this.c;
    }
    
    private int getSurfaceY() {
        if (!this.mob.aQ() || !this.q()) {
            return MathHelper.b(this.mob.de() + 0.5);
        }
        int var0 = this.mob.dd();
        IBlockData var2 = this.b.a_(new BlockPosition(this.mob.dc(), (double)var0, this.mob.di()));
        int var3 = 0;
        while (var2.a(Blocks.A)) {
            ++var0;
            var2 = this.b.a_(new BlockPosition(this.mob.dc(), (double)var0, this.mob.di()));
            if (++var3 > 16) {
                return this.mob.dd();
            }
        }
        return var0;
    }
    
    public BlockPosition h() {
        return this.targetPos;
    }
    
    protected Vec3D b() {
        return new Vec3D(this.mob.dc(), (double)this.getSurfaceY(), this.mob.di());
    }
    
    protected boolean hasValidPathType(final PathType var0) {
        return var0 != PathType.j && var0 != PathType.i && var0 != PathType.b;
    }
    
    public boolean l() {
        return this.c == null || this.c.c();
    }
    
    protected boolean o() {
        return this.mob.aT() || this.mob.bc();
    }
    
    public boolean m() {
        return !this.l();
    }
    
    public boolean a(final BlockPosition var0) {
        final BlockPosition var = var0.c();
        return this.b.a_(var).i((IBlockAccess)this.b, var);
    }
    
    public boolean s() {
        return this.isStuck;
    }
    
    public boolean a(final double var0, final double var2, final double var4, final double var6) {
        return this.a(this.a(new BlockPosition(var0, var2, var4), 1), var6);
    }
    
    public boolean a(final Entity var0, final double var1) {
        final PathEntity var2 = this.a(var0, 1);
        return var2 != null && this.a(var2, var1);
    }
    
    public boolean a(final PathEntity var0, final double var1) {
        if (var0 == null) {
            this.c = null;
            return false;
        }
        if (!var0.a(this.c)) {
            this.c = var0;
        }
        if (this.l()) {
            return false;
        }
        this.F_();
        if (this.c.e() <= 0) {
            return false;
        }
        this.d = var1;
        final Vec3D var2 = this.b();
        this.f = this.e;
        this.g = var2;
        return true;
    }
    
    public void i() {
        if (this.b.U() - this.n > 20L) {
            if (this.targetPos != null) {
                this.c = null;
                this.c = this.a(this.targetPos, this.reachRange);
                this.n = this.b.U();
                this.m = false;
            }
        }
        else {
            this.m = true;
        }
    }
    
    public void g() {
        this.maxVisitedNodesMultiplier = 1.0f;
    }
    
    private void resetStuckTimeout() {
        this.h = BaseBlockPosition.g;
        this.i = 0L;
        this.k = 0.0;
        this.isStuck = false;
    }
    
    public void setAvoidSun(final boolean var0) {
        this.avoidSun = var0;
    }
    
    public void d(final boolean var0) {
        this.nodeEvaluator.c(var0);
    }
    
    public void setCanOpenDoors(final boolean var0) {
        this.nodeEvaluator.b(var0);
    }
    
    public void setCanPassDoors(final boolean var0) {
        this.nodeEvaluator.a(var0);
    }
    
    public void a(final float var0) {
        this.maxVisitedNodesMultiplier = var0;
    }
    
    public void setRange(final float pathfindingRange) {
        this.followRange.a((double)pathfindingRange);
    }
    
    public void a(final double var0) {
        this.d = var0;
    }
    
    public boolean b(final BlockPosition var0) {
        if (this.m) {
            return false;
        }
        if (this.c != null && !this.c.c() && this.c.e() != 0) {
            final PathPoint var = this.c.d();
            final Vec3D var2 = new Vec3D((var.a + this.mob.dc()) / 2.0, (var.b + this.mob.de()) / 2.0, (var.c + this.mob.di()) / 2.0);
            return var0.a((IPosition)var2, (double)(this.c.e() - this.c.f()));
        }
        return false;
    }
    
    private boolean shouldTargetNextNodeInDirection(final Vec3D var0) {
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
    
    public void n() {
        this.c = null;
    }
    
    public PathEntity supercreatePath(final BlockPosition var0, final int var1) {
        return this.a((Set<BlockPosition>)ImmutableSet.of((Object)var0), 8, false, var1);
    }
    
    protected void supertrimPath() {
        if (this.c == null) {
            return;
        }
        for (int var0 = 0; var0 < this.c.e(); ++var0) {
            final PathPoint var2 = this.c.a(var0);
            final PathPoint var3 = (var0 + 1 < this.c.e()) ? this.c.a(var0 + 1) : null;
            final IBlockData var4 = this.b.a_(new BlockPosition(var2.a, var2.b, var2.c));
            if (var4.a(TagsBlock.aW)) {
                this.c.a(var0, var2.a(var2.a, var2.b + 1, var2.c));
                if (var3 != null && var2.b >= var3.b) {
                    this.c.a(var0 + 1, var2.a(var3.a, var2.b + 1, var3.c));
                }
            }
        }
    }
    
    public void c() {
        ++this.e;
        if (this.m) {
            this.i();
        }
        if (this.l()) {
            return;
        }
        if (this.a()) {
            this.k();
        }
        else if (this.c != null && !this.c.c()) {
            final Vec3D vec31 = this.b();
            final Vec3D vec32 = this.c.a((Entity)this.mob);
            if (vec31.c > vec32.c && !this.mob.aw() && MathHelper.b(vec31.b) == MathHelper.b(vec32.b) && MathHelper.b(vec31.d) == MathHelper.b(vec32.d)) {
                this.c.a();
            }
        }
        if (this.l()) {
            return;
        }
        final Vec3D var0 = this.c.a((Entity)this.mob);
        final BlockPosition var2 = new BlockPosition(var0);
        this.mvmt.getMoveControl().a(var0.b, this.b.a_(var2.c()).g() ? var0.c : PathfinderNormal.a((IBlockAccess)this.b, var2), var0.d, this.d);
    }
    
    private void timeoutPath() {
        this.resetStuckTimeout();
        this.n();
    }
    
    protected void F_() {
        this.supertrimPath();
        if (this.avoidSun) {
            if (this.b.g(new BlockPosition(this.mob.dc(), this.mob.de() + 0.5, this.mob.di()))) {
                return;
            }
            for (int var0 = 0; var0 < this.c.e(); ++var0) {
                final PathPoint var2 = this.c.a(var0);
                if (this.b.g(new BlockPosition(var2.a, var2.b, var2.c))) {
                    this.c.b(var0);
                    return;
                }
            }
        }
    }
    
    private static EntityInsentient getDummyInsentient(final EntityHumanNPC from, final World world) {
        return new EntityInsentient(EntityTypes.aV, world) {};
    }
}
