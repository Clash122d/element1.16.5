// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPosition;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.pathfinder.PathPoint;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;

public abstract class EntityNodeEvaluatorBase extends PathfinderAbstract
{
    protected final Int2ObjectMap<PathPoint> c;
    protected boolean i;
    protected boolean h;
    protected boolean g;
    protected int f;
    protected int e;
    protected int d;
    protected ChunkCache a;
    protected EntityLiving mob;
    protected MobAI mvmt;
    
    public EntityNodeEvaluatorBase() {
        this.c = (Int2ObjectMap<PathPoint>)new Int2ObjectOpenHashMap();
    }
    
    public boolean f() {
        return this.i;
    }
    
    public boolean e() {
        return this.h;
    }
    
    public boolean d() {
        return this.g;
    }
    
    public void a() {
        this.a = null;
        this.mob = null;
    }
    
    protected PathPoint b(final BlockPosition var0) {
        return this.a(var0.u(), var0.v(), var0.w());
    }
    
    protected PathPoint a(final int var0, final int var1, final int var2) {
        return (PathPoint)this.c.computeIfAbsent(PathPoint.b(var0, var1, var2), var3 -> new PathPoint(var0, var1, var2));
    }
    
    public void prepare(final ChunkCache var0, final EntityLiving var1) {
        this.a = var0;
        this.mob = var1;
        this.mvmt = MobAI.from((Entity)var1);
        this.c.clear();
        this.d = MathHelper.d(var1.cT() + 1.0f);
        this.e = MathHelper.d(var1.cU() + 1.0f);
        this.f = MathHelper.d(var1.cT() + 1.0f);
    }
    
    public void a(final ChunkCache var0, final EntityInsentient var1) {
        this.a = var0;
        this.c.clear();
        this.d = MathHelper.d(var1.cT() + 1.0f);
        this.e = MathHelper.d(var1.cU() + 1.0f);
        this.f = MathHelper.d(var1.cT() + 1.0f);
    }
    
    public void c(final boolean var0) {
        this.i = var0;
    }
    
    public void b(final boolean var0) {
        this.h = var0;
    }
    
    public void a(final boolean var0) {
        this.g = var0;
    }
}
