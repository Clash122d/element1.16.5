// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.MathHelper;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.server.v1_16_R3.PathPoint;
import org.bukkit.craftbukkit.libs.it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.ChunkCache;
import net.minecraft.server.v1_16_R3.PathfinderAbstract;

public abstract class EntityPathfinderAbstract extends PathfinderAbstract
{
    protected ChunkCache a;
    protected EntityLiving b;
    protected final Int2ObjectMap<PathPoint> c;
    protected int d;
    protected int e;
    protected int f;
    protected boolean g;
    protected boolean h;
    protected boolean i;
    protected MobAI mvmt;
    
    public EntityPathfinderAbstract() {
        this.c = (Int2ObjectMap<PathPoint>)new Int2ObjectOpenHashMap();
    }
    
    public void a() {
        this.a = null;
        this.b = null;
        this.mvmt = null;
    }
    
    protected PathPoint a(final BlockPosition var0) {
        return this.a(var0.getX(), var0.getY(), var0.getZ());
    }
    
    public void a(final boolean var0) {
        this.g = var0;
    }
    
    public void a(final ChunkCache var0, final EntityLiving var1) {
        this.mvmt = MobAI.from((Entity)var1);
        this.a = var0;
        this.b = var1;
        this.c.clear();
        this.d = MathHelper.d(var1.getWidth() + 1.0f);
        this.e = MathHelper.d(var1.getHeight() + 1.0f);
        this.f = MathHelper.d(var1.getWidth() + 1.0f);
    }
    
    protected PathPoint a(final int var0, final int var1, final int var2) {
        return (PathPoint)this.c.computeIfAbsent(PathPoint.b(var0, var1, var2), var3 -> new PathPoint(var0, var1, var2));
    }
    
    public void b(final boolean var0) {
        this.h = var0;
    }
    
    public boolean c() {
        return this.g;
    }
    
    public void c(final boolean var0) {
        this.i = var0;
    }
    
    public boolean d() {
        return this.h;
    }
    
    public boolean e() {
        return this.i;
    }
}
