// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.World;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.Particle;
import org.bukkit.util.Vector;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.util.RayTraceResult;
import dev.lone.LoneLibs.Mat;
import org.bukkit.FluidCollisionMode;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.Material;
import java.util.ArrayList;

public class sA
{
    private ArrayList<Material> Vq;
    private ArrayList<Location> Vr;
    private Player fb;
    private Location hr;
    private double Vs;
    private sC Vt;
    private Entity Vu;
    private Block Vv;
    private Location Vw;
    private boolean Vx;
    private boolean Vy;
    private Entity Vz;
    private Location VA;
    private boolean VB;
    private FluidCollisionMode VC;
    private double VD;
    
    public sA(final Location hr, final double vs) {
        this.VC = FluidCollisionMode.NEVER;
        this.VD = 0.0;
        this.Vq = new ArrayList<Material>();
        this.Vr = new ArrayList<Location>();
        this.Vy = false;
        this.al(Mat.AIR.getMaterial());
        this.al(Mat.CAVE_AIR.getMaterial());
        this.al(Mat.VOID_AIR.getMaterial());
        this.VB = true;
        this.hr = hr;
        this.Vs = vs;
    }
    
    public sA(final Player player, final double n) {
        this(player, n, 0.0);
    }
    
    public sA(final Player player, final double n, final double vd) {
        this(player.getEyeLocation(), n);
        this.fb = player;
        this.Vz = (Entity)player;
        this.VD = vd;
    }
    
    public static sA a(final Player player, final double n, final double n2) {
        return new sA(player, n, n2);
    }
    
    public void a(final FluidCollisionMode vc) {
        this.VC = vc;
    }
    
    private RayTraceResult pV() {
        return this.hr.getWorld().rayTraceBlocks(this.hr, this.hr.getDirection(), this.Vs, this.VC, true);
    }
    
    private RayTraceResult pW() {
        if (this.fb == null) {
            return this.hr.getWorld().rayTraceEntities(this.hr, this.hr.getDirection(), this.Vs);
        }
        return this.hr.getWorld().rayTraceEntities(this.fb.getEyeLocation(), this.fb.getEyeLocation().getDirection(), this.Vs, this.VD, entity -> this.fb != null && entity.getEntityId() != this.fb.getEntityId());
    }
    
    private RayTraceResult pX() {
        if (this.fb == null) {
            return this.hr.getWorld().rayTrace(this.hr, this.hr.getDirection(), this.Vs, this.VC, true, this.VD, entity -> this.fb != null && entity.getEntityId() != this.fb.getEntityId());
        }
        return this.hr.getWorld().rayTrace(this.fb.getEyeLocation(), this.fb.getEyeLocation().getDirection(), this.Vs, this.VC, true, this.VD, entity2 -> this.fb != null && entity2.getEntityId() != this.fb.getEntityId());
    }
    
    public boolean a(final sC sc) {
        this.Vr.clear();
        if (!this.Vx && MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_13_R1.getVersionId() && this.VB) {
            RayTraceResult rayTraceResult = null;
            switch (sB.VE[sc.ordinal()]) {
                case 1: {
                    rayTraceResult = this.pX();
                    break;
                }
                case 2: {
                    rayTraceResult = this.pV();
                    break;
                }
                case 3: {
                    rayTraceResult = this.pW();
                    break;
                }
            }
            if (rayTraceResult != null) {
                this.Vv = null;
                this.Vu = rayTraceResult.getHitEntity();
                this.Vv = rayTraceResult.getHitBlock();
                this.Vw = new Location(this.hr.getWorld(), rayTraceResult.getHitPosition().getX(), rayTraceResult.getHitPosition().getY(), rayTraceResult.getHitPosition().getZ());
                return true;
            }
        }
        else {
            int n = 0;
            this.e(new Vector(0.0, 0.0, n + 50.0));
            if (sc == sC.BLOCK) {
                this.Vt = sC.BLOCK;
                while (this.Vq.contains(this.VA.getBlock().getType()) && n <= this.Vs * 100.0) {
                    this.Vr.add(this.VA);
                    ++n;
                    this.e(new Vector(0.0, 0.0, n + 50.0));
                    if (this.Vy) {
                        this.hr.getWorld().spawnParticle(Particle.CLOUD, this.VA.getX(), this.VA.getY(), this.VA.getZ(), 0, 0.0, 0.0, 0.0);
                    }
                }
                if (!this.Vq.contains(this.VA.getBlock().getType())) {
                    this.Vv = this.VA.getBlock();
                    this.Vw = this.VA;
                    return true;
                }
            }
            else if (sc == sC.ENTITY) {
                this.Vt = sC.ENTITY;
                Collection collection = this.hr.getWorld().getNearbyEntities(this.VA, 0.01, 0.01, 0.01);
                while ((collection.size() <= 0 || collection.contains(this.Vz)) && n <= this.Vs * 100.0) {
                    this.Vr.add(this.VA);
                    ++n;
                    this.e(new Vector(0.0, 0.0, n + 50.0));
                    collection = this.hr.getWorld().getNearbyEntities(this.VA, 0.01, 0.01, 0.01);
                    if (this.Vy) {
                        this.hr.getWorld().spawnParticle(Particle.CLOUD, this.VA.getX(), this.VA.getY(), this.VA.getZ(), 0, 0.0, 0.0, 0.0);
                    }
                }
                if (collection.size() > 0) {
                    final Iterator iterator = collection.iterator();
                    while (iterator.hasNext()) {
                        this.Vu = (Entity)iterator.next();
                        this.Vw = this.VA;
                    }
                    return true;
                }
            }
            else if (sc == sC.ENTITY_AND_BLOCK) {
                Collection collection2 = this.hr.getWorld().getNearbyEntities(this.VA, 0.01, 0.01, 0.01);
                while (this.Vq.contains(this.VA.getBlock().getType()) && (collection2.size() <= 0 || collection2.contains(this.Vz)) && n <= this.Vs * 100.0) {
                    this.Vr.add(this.VA);
                    ++n;
                    this.e(new Vector(0.0, 0.0, n + 50.0));
                    collection2 = this.hr.getWorld().getNearbyEntities(this.VA, 0.01, 0.01, 0.01);
                    if (this.Vy) {
                        this.hr.getWorld().spawnParticle(Particle.CLOUD, this.VA.getX(), this.VA.getY(), this.VA.getZ(), 0, 0.0, 0.0, 0.0);
                    }
                }
                if (!this.Vq.contains(this.VA.getBlock().getType())) {
                    this.Vt = sC.BLOCK;
                    this.Vv = this.VA.getBlock();
                    this.Vw = this.VA;
                    return true;
                }
                if (collection2.size() > 0) {
                    this.Vt = sC.ENTITY;
                    final Iterator iterator2 = collection2.iterator();
                    while (iterator2.hasNext()) {
                        this.Vu = (Entity)iterator2.next();
                        this.Vw = this.VA;
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    private void e(Vector a) {
        a = sD.a(a, this.hr.getYaw(), this.hr.getPitch());
        this.VA = new Location(this.hr.getWorld(), this.hr.getX(), this.hr.getY(), this.hr.getZ()).clone().add(a.getX() / 100.0, a.getY() / 100.0, a.getZ() / 100.0);
    }
    
    public ArrayList<Material> pY() {
        return this.Vq;
    }
    
    public void c(final ArrayList<Material> vq) {
        this.Vq = vq;
    }
    
    public void al(final Material material) {
        if (!this.Vq.contains(material)) {
            this.VB = false;
            this.Vq.add(material);
        }
    }
    
    public ArrayList<Location> pZ() {
        return this.Vr;
    }
    
    public World aE() {
        return this.hr.getWorld();
    }
    
    public double getX() {
        return this.hr.getX();
    }
    
    public double getY() {
        return this.hr.getY();
    }
    
    public double getZ() {
        return this.hr.getZ();
    }
    
    public double qa() {
        return this.hr.getYaw();
    }
    
    public double qb() {
        return this.hr.getPitch();
    }
    
    public double qc() {
        return this.Vs;
    }
    
    public void i(final double vs) {
        this.Vs = vs;
    }
    
    public sC qd() {
        return this.Vt;
    }
    
    public void b(final sC vt) {
        this.Vt = vt;
    }
    
    public Entity qe() {
        return this.Vu;
    }
    
    public void W(final Entity vu) {
        this.Vu = vu;
    }
    
    public boolean qf() {
        return this.Vu != null;
    }
    
    public Block qg() {
        return this.Vv;
    }
    
    public boolean qh() {
        return this.Vv != null;
    }
    
    public void bC(final Block vv) {
        this.Vv = vv;
    }
    
    public Location qi() {
        return this.Vw;
    }
    
    public void O(final Location vw) {
        this.Vw = vw;
    }
    
    public boolean qj() {
        return this.Vw != null;
    }
    
    public boolean qk() {
        return this.Vy;
    }
    
    @Deprecated
    public void al(final boolean vy) {
        this.Vy = vy;
    }
    
    public void am(final boolean vx) {
        this.Vx = vx;
    }
    
    public Entity ql() {
        return this.Vz;
    }
    
    public void X(final Entity vz) {
        this.Vz = vz;
    }
}
