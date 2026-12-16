// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Trident;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.FishHook;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Egg;
import org.bukkit.entity.ThrownExpBottle;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.WitherSkull;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import me.libraryaddict.disguise.disguisetypes.Disguise;
import me.libraryaddict.disguise.DisguiseAPI;
import java.util.Iterator;
import me.libraryaddict.disguise.disguisetypes.watchers.LivingWatcher;
import org.bukkit.entity.Entity;
import org.bukkit.boss.BossBar;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarFlag;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Creature;
import org.bukkit.entity.LivingEntity;
import me.libraryaddict.disguise.disguisetypes.watchers.PhantomWatcher;
import me.libraryaddict.disguise.disguisetypes.watchers.SlimeWatcher;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.Attributable;
import org.bukkit.entity.EnderDragon$Phase;
import org.bukkit.entity.EnderDragon;
import me.libraryaddict.disguise.disguisetypes.watchers.ZombieWatcher;
import me.libraryaddict.disguise.disguisetypes.watchers.AgeableWatcher;
import me.libraryaddict.disguise.disguisetypes.MobDisguise;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.potion.PotionEffect;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Color;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import me.libraryaddict.disguise.disguisetypes.DisguiseType;
import org.bukkit.entity.EntityType;

public class bL extends bS
{
    public static final String nf = "mob";
    public final EntityType ng;
    final DisguiseType nh;
    final boolean ni;
    public final boolean nj;
    BarStyle gY;
    BarColor gZ;
    final boolean nk;
    boolean nl;
    float nm;
    float nn;
    float no;
    public Color np;
    public final ItemStack nq;
    public final eL nr;
    public final eL ns;
    public boolean nt;
    public boolean ha;
    public boolean nu;
    public int size;
    public double hb;
    public double hc;
    public double hd;
    EntityType hn;
    private final List<PotionEffect> nv;
    private final List<de> nw;
    
    public bL(final eL el, final String s, final String s2, final boolean ni, final boolean nj, final boolean nk, String s3, final eL nr, final eL ns) {
        super(el);
        this.gY = BarStyle.SEGMENTED_6;
        this.gZ = BarColor.PURPLE;
        this.ng = EntityType.valueOf(s);
        this.nh = DisguiseType.valueOf(s2);
        this.ni = ni;
        this.nj = nj;
        this.nk = nk;
        this.nr = nr;
        this.ns = ns;
        eL.c(this.nq = new ItemStack(el.getType()), el.bS());
        if (s3 == null) {
            s3 = "ff7e7e";
        }
        if (el.getType() == Material.POTION) {
            this.np = rL.ec(s3);
        }
        else {
            ru.dV(el.getNamespacedID() + " is not a POTION, you cannot set hit_color.\nPlease consider setting 'material' property to POTION");
        }
        this.nv = new ArrayList<PotionEffect>();
        this.nw = new ArrayList<de>();
    }
    
    public void u(final boolean nt) {
        this.nt = nt;
    }
    
    public boolean by() {
        return this.ha;
    }
    
    public void l(final boolean ha) {
        this.ha = ha;
    }
    
    public void a(final PotionEffect potionEffect) {
        this.nv.add(potionEffect);
    }
    
    public boolean es() {
        return this.nu;
    }
    
    public void v(final boolean nu) {
        this.nu = nu;
    }
    
    public float et() {
        return this.nm;
    }
    
    public void b(final float nm) {
        this.nm = nm;
    }
    
    public float eu() {
        return this.nn;
    }
    
    public void c(final float nn) {
        this.nn = nn;
    }
    
    public boolean ev() {
        return this.nl;
    }
    
    public void w(final boolean nl) {
        this.nl = nl;
    }
    
    public int ew() {
        return this.size;
    }
    
    public void k(final int size) {
        this.size = size;
    }
    
    public double bz() {
        return this.hb;
    }
    
    public void b(final double hb) {
        this.hb = hb;
    }
    
    public void V(final String s) {
        if (s == null || !rf.dL(s)) {
            return;
        }
        this.gY = BarStyle.valueOf(s);
    }
    
    public void W(final String s) {
        if (s == null || !rf.dM(s)) {
            return;
        }
        this.gZ = BarColor.valueOf(s);
    }
    
    public void c(final double hc) {
        this.hc = hc;
    }
    
    public void d(final double hd) {
        this.hd = hd;
    }
    
    public EntityType bA() {
        return this.hn;
    }
    
    public void a(final EntityType hn) {
        this.hn = hn;
    }
    
    public static ItemStack h(final ItemStack itemStack) {
        final ItemStack clone = itemStack.clone();
        rm.ao(clone);
        return clone;
    }
    
    public dc a(final MobDisguise mobDisguise) {
        final Entity entity = mobDisguise.getEntity();
        mobDisguise.addCustomData("ItemsAdderMob", (Object)this.nY.getNamespacedID());
        final LivingWatcher watcher = mobDisguise.getWatcher();
        watcher.setHelmet(h(this.nY));
        if (this.ni) {
            watcher.setInvisible(true);
        }
        mobDisguise.setUpsideDown(this.nl);
        if (watcher instanceof AgeableWatcher) {
            ((AgeableWatcher)watcher).setBaby(this.nk);
        }
        else if (watcher instanceof ZombieWatcher) {
            ((ZombieWatcher)watcher).setBaby(this.nk);
        }
        if (this.et() != -999.0f) {
            watcher.setPitchLock(Float.valueOf(this.et()));
        }
        if (this.eu() != -999.0f) {
            watcher.setYawLock(Float.valueOf(this.eu()));
        }
        if (this.ex() != 0.0f) {
            watcher.setYModifier(this.ex());
        }
        mobDisguise.setModifyBoundingBox(false);
        if (entity instanceof EnderDragon) {
            ((EnderDragon)entity).setPhase(EnderDragon$Phase.CIRCLING);
        }
        if (entity instanceof Attributable) {
            final Attributable attributable = (Attributable)entity;
            if (this.hc != -1.0 && attributable.getAttribute(Attribute.GENERIC_FLYING_SPEED) != null) {
                attributable.getAttribute(Attribute.GENERIC_FLYING_SPEED).setBaseValue(this.hc);
            }
            if (this.hd != -1.0 && attributable.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED) != null) {
                attributable.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).setBaseValue(this.hd);
            }
        }
        if (this.size != -999) {
            if (entity.getType() == EntityType.SLIME) {
                ((SlimeWatcher)mobDisguise.getWatcher()).setSize(this.size);
            }
            else if (entity.getType() == EntityType.PHANTOM) {
                ((PhantomWatcher)mobDisguise.getWatcher()).setSize(this.size);
            }
        }
        if (this.nt && entity instanceof LivingEntity) {
            ((LivingEntity)entity).getEquipment().clear();
        }
        if (entity instanceof Creature) {
            final Creature creature = (Creature)entity;
            final Iterator<PotionEffect> iterator = this.nv.iterator();
            while (iterator.hasNext()) {
                creature.addPotionEffect((PotionEffect)iterator.next());
            }
        }
        if (entity.getType() == EntityType.WITHER) {
            entity.setCustomName(this.nY.getDisplayName());
        }
        if (this.nu) {
            watcher.setSwimming(true);
        }
        if (this.hb != -999.0 && entity instanceof LivingEntity) {
            ((LivingEntity)entity).setMaxHealth(this.hb);
            ((LivingEntity)entity).setHealth(this.hb);
        }
        final dc dc = new dc(this, mobDisguise);
        if (this.nj && this.ng != EntityType.WITHER && this.ng != EntityType.ENDER_DRAGON) {
            final NamespacedKey namespacedKey = new NamespacedKey(this.nY.ux, this.nY.uy + "_" + entity.getUniqueId().toString().replace("-", "_"));
            dc.a((BossBar)Bukkit.createBossBar(namespacedKey, this.nY.getDisplayName(), this.gZ, this.gY, new BarFlag[0]), namespacedKey);
        }
        return dc;
    }
    
    public dc u(final Entity entity) {
        final MobDisguise mobDisguise = new MobDisguise(this.nh);
        mobDisguise.setReplaceSounds(false);
        mobDisguise.setKeepDisguiseOnPlayerDeath(true);
        DisguiseAPI.disguiseToAll(entity, (Disguise)mobDisguise);
        return this.a(mobDisguise);
    }
    
    public void a(final ProjectileLaunchEvent projectileLaunchEvent, final WitherSkull witherSkull) {
        if (this.hn == EntityType.WITHER_SKULL) {
            return;
        }
        projectileLaunchEvent.setCancelled(true);
        final float[] array = { 0.0f, 0.0f };
        switch (bM.nx[this.hn.ordinal()]) {
            case 1: {
                ((Arrow)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)Arrow.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 2: {
                ((ThrownExpBottle)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)ThrownExpBottle.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 3: {
                ((Egg)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)Egg.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 4: {
                ((EnderPearl)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)EnderPearl.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 5: {
                ((Fireball)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)Fireball.class)).setDirection(witherSkull.getDirection());
                break;
            }
            case 6: {
                ((FishHook)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)FishHook.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 7: {
                ((ThrownPotion)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)ThrownPotion.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 8: {
                ((Snowball)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)Snowball.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
            case 9: {
                ((Trident)projectileLaunchEvent.getEntity().getShooter().launchProjectile((Class)Trident.class, projectileLaunchEvent.getEntity().getVelocity())).setRotation(array[0], array[1]);
                break;
            }
        }
    }
    
    public void d(final float no) {
        this.no = no;
    }
    
    public float ex() {
        return this.no;
    }
    
    @Deprecated
    public List<de> bB() {
        return this.nw;
    }
    
    @Deprecated
    public void a(final de de) {
        this.nw.add(de);
    }
}
