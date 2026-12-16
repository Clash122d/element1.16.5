// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Collection;
import org.bukkit.World;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.block.BlockFace;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.ListIterator;
import com.projectkorra.projectkorra.airbending.AirBlast;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.firebending.lightning.Lightning;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Material;
import com.projectkorra.projectkorra.earthbending.EarthSmash;
import com.projectkorra.projectkorra.firebending.FireBlast;
import com.projectkorra.projectkorra.firebending.FireBlastCharged;
import com.projectkorra.projectkorra.waterbending.ice.IceBlast;
import com.projectkorra.projectkorra.waterbending.Torrent;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Random;
import org.bukkit.block.Block;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceWall extends IceAbility implements AddonAbility
{
    public static List<IceWall> instances;
    public static boolean stackable;
    public static boolean lifetimeEnabled;
    public static long lifetimeTime;
    public int torrentDamage;
    public int torrentFreezeDamage;
    public int iceblastDamage;
    public int fireblastDamage;
    public int fireblastChargedDamage;
    public int lightningDamage;
    public int combustionDamage;
    public int earthSmashDamage;
    public int airBlastDamage;
    public boolean isWallDoneFor;
    public List<Block> affectedBlocks;
    Random rand;
    private int maxHeight;
    private int minHeight;
    private int width;
    private int range;
    private int maxHealth;
    private int minHealth;
    private double damage;
    private long cooldown;
    private boolean rising;
    private long lastDamageTime;
    private long lifetime;
    private int wallHealth;
    private int tankedDamage;
    private List<Block> lastBlocks;
    private List<TempBlock> tempBlocks;
    
    public IceWall(final Player player) {
        super(player);
        this.isWallDoneFor = false;
        this.affectedBlocks = new ArrayList<Block>();
        this.rising = false;
        this.lastDamageTime = 0L;
        this.lifetime = 0L;
        this.lastBlocks = new ArrayList<Block>();
        this.tempBlocks = new ArrayList<TempBlock>();
        this.rand = new Random();
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this) || !this.bPlayer.canIcebend()) {
            return;
        }
        this.setFields();
        final Block b = this.getSourceBlock(player, (int)(this.range * getNightFactor(player.getWorld())));
        if (b == null) {
            return;
        }
        for (final IceWall iw : IceWall.instances) {
            if (iw.affectedBlocks.contains(b)) {
                iw.collapse(player, false);
                return;
            }
        }
        if (this.isWaterbendable(b)) {
            if (!this.bPlayer.canBend((CoreAbility)this)) {
                return;
            }
            this.wallHealth = (int)((this.rand.nextInt(this.maxHealth - this.minHealth + 1) + this.minHealth) * getNightFactor(player.getWorld()));
            this.loadAffectedBlocks(player, b);
            this.lifetime = System.currentTimeMillis() + IceWall.lifetimeTime;
        }
        this.start();
    }
    
    public static void removeDeadInstances() {
        for (int i = 0; i < IceWall.instances.size(); ++i) {
            final IceWall iw = IceWall.instances.get(i);
            if (iw.isWallDoneFor) {
                IceWall.instances.remove(i);
            }
        }
    }
    
    public static void collisionDamage(final Entity entity, final double travelledDistance, final Vector difference, final Player instigator) {
        for (final IceWall iw : IceWall.instances) {
            for (final Block b : iw.affectedBlocks) {
                if (entity.getLocation().getWorld() == b.getLocation().getWorld() && entity.getLocation().distance(b.getLocation()) < 2.0) {
                    final double damage = ((travelledDistance - 5.0 < 0.0) ? 0.0 : (travelledDistance - 5.0)) / difference.length();
                    iw.damageWall(instigator, (int)damage);
                }
            }
        }
    }
    
    public static boolean checkExplosions(final Location location, final Entity entity) {
        for (final IceWall iw : IceWall.instances) {
            for (final Block b : iw.affectedBlocks) {
                if (location.getWorld() == b.getLocation().getWorld() && location.distance(b.getLocation()) < 2.0) {
                    for (final Entity e : GeneralMethods.getEntitiesAroundPoint(location, 3.0)) {
                        if (e instanceof final LivingEntity livingEntity) {
                            livingEntity.damage(7.0, entity);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isIceWallBlock(final Block block) {
        for (final IceWall iw : IceWall.instances) {
            if (iw.affectedBlocks.contains(block)) {
                return true;
            }
        }
        return false;
    }
    
    public static void removeAll() {
        for (int i = 0; i < IceWall.instances.size(); ++i) {
            final IceWall iw = IceWall.instances.get(i);
            iw.remove();
        }
    }
    
    public static void progressAll() {
        final ListIterator<IceWall> iwli = IceWall.instances.listIterator();
        while (iwli.hasNext()) {
            final IceWall iw = iwli.next();
            for (final Torrent t : getAbilities((Class)Torrent.class)) {
                if (t.getLocation() == null) {
                    continue;
                }
                for (int i = 0; i < t.getLaunchedBlocks().size(); ++i) {
                    final TempBlock tb = t.getLaunchedBlocks().get(i);
                    for (final Block ice : iw.affectedBlocks) {
                        if (ice.getLocation().getWorld() == tb.getLocation().getWorld() && ice.getLocation().distance(tb.getLocation()) <= 2.0) {
                            if (t.isFreeze()) {
                                iw.damageWall(t.getPlayer(), (int)(iw.torrentFreezeDamage * getNightFactor(ice.getWorld())));
                            }
                            else {
                                iw.damageWall(t.getPlayer(), (int)(iw.torrentDamage * getNightFactor(ice.getWorld())));
                            }
                            if (iw.isWallDoneFor) {
                                continue;
                            }
                            t.setFreeze(false);
                        }
                    }
                }
            }
            for (final IceBlast ib : getAbilities((Class)IceBlast.class)) {
                if (ib.getLocation() == null) {
                    continue;
                }
                for (final Block ice2 : iw.affectedBlocks) {
                    if (ib.source == null) {
                        break;
                    }
                    if (ice2.getLocation().getWorld() != ib.source.getLocation().getWorld()) {
                        continue;
                    }
                    if (ice2.getLocation().distance(ib.source.getLocation()) > 2.0) {
                        continue;
                    }
                    iw.damageWall(ib.getPlayer(), (int)(iw.iceblastDamage * getNightFactor(ice2.getWorld())));
                    if (iw.isWallDoneFor) {
                        continue;
                    }
                    ib.remove();
                }
            }
            for (final FireBlastCharged fb : getAbilities((Class)FireBlastCharged.class)) {
                if (fb.getLocation() == null) {
                    continue;
                }
                for (final Block ice2 : iw.affectedBlocks) {
                    if (ice2.getLocation().getWorld() == fb.getLocation().getWorld() && fb.getLocation().distance(ice2.getLocation()) <= 1.5) {
                        iw.damageWall(fb.getPlayer(), iw.fireblastChargedDamage);
                        if (iw.isWallDoneFor) {
                            continue;
                        }
                        fb.remove();
                    }
                }
            }
            for (final FireBlast fb2 : getAbilities((Class)FireBlast.class)) {
                if (fb2.getLocation() == null) {
                    continue;
                }
                for (final Block ice2 : iw.affectedBlocks) {
                    if (ice2.getLocation().getWorld() == fb2.getLocation().getWorld() && fb2.getLocation().distance(ice2.getLocation()) <= 1.5) {
                        iw.damageWall(fb2.getPlayer(), iw.fireblastDamage);
                        if (iw.isWallDoneFor) {
                            continue;
                        }
                        fb2.remove();
                    }
                }
            }
            for (final EarthSmash es : getAbilities((Class)EarthSmash.class)) {
                if (es.getLocation() == null) {
                    continue;
                }
                for (final Block ice2 : iw.affectedBlocks) {
                    if (es.getState() == EarthSmash.State.SHOT) {
                        for (int j = 0; j < es.getBlocks().size(); ++j) {
                            final Block b = es.getBlocks().get(j);
                            if (ice2.getLocation().getWorld() == b.getLocation().getWorld() && b.getLocation().distance(ice2.getLocation()) <= 2.0) {
                                iw.damageWall(es.getPlayer(), iw.earthSmashDamage);
                                if (!iw.isWallDoneFor) {
                                    for (final Block block : es.getBlocksIncludingInner()) {
                                        if (block != null && block.getType() != Material.AIR) {
                                            ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(block.getType(), (byte)0), 0.0f, 0.0f, 0.0f, 0.0f, 5, block.getLocation(), 20.0);
                                        }
                                    }
                                    es.remove();
                                }
                            }
                        }
                    }
                }
            }
            for (final Lightning l : getAbilities((Class)Lightning.class)) {
                for (final Lightning.Arc arc : l.getArcs()) {
                    for (final Block ice : iw.affectedBlocks) {
                        for (final Location loc : arc.getPoints()) {
                            if (ice.getLocation().getWorld() == loc.getWorld() && loc.distance(ice.getLocation()) <= 1.5) {
                                iw.damageWall(l.getPlayer(), (int)FireAbility.getDayFactor((double)iw.lightningDamage, ice.getWorld()));
                                if (iw.isWallDoneFor) {
                                    continue;
                                }
                                l.remove();
                            }
                        }
                    }
                }
            }
            for (final AirBlast ab : getAbilities((Class)AirBlast.class)) {
                if (ab.getLocation() == null) {
                    continue;
                }
                for (final Block ice2 : iw.affectedBlocks) {
                    if (ice2.getLocation().getWorld() == ab.getLocation().getWorld() && ab.getLocation().distance(ice2.getLocation()) <= 1.5) {
                        iw.damageWall(ab.getPlayer(), iw.airBlastDamage);
                        if (iw.isWallDoneFor) {
                            continue;
                        }
                        ab.remove();
                    }
                }
            }
            for (final CoreAbility ca : getAbilities((Class)getAbility("Combustion").getClass())) {
                if (ca.getLocation() == null) {
                    continue;
                }
                for (final Block ice2 : iw.affectedBlocks) {
                    if (ice2.getLocation().getWorld() == ca.getLocation().getWorld() && ca.getLocation().distance(ice2.getLocation()) <= 1.5) {
                        iw.damageWall(ca.getPlayer(), iw.combustionDamage);
                        if (iw.isWallDoneFor) {
                            continue;
                        }
                        ca.remove();
                    }
                }
            }
        }
        removeDeadInstances();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.setMaxHeight(config.getInt("Abilities.Water.IceWall.MaxHeight"));
        this.setMinHeight(config.getInt("Abilities.Water.IceWall.MinHeight"));
        this.setWidth(config.getInt("Abilities.Water.IceWall.Width"));
        this.range = config.getInt("Abilities.Water.IceWall.Range");
        this.maxHealth = config.getInt("Abilities.Water.IceWall.MaxWallHealth");
        this.minHealth = config.getInt("Abilities.Water.IceWall.MinWallHealth");
        this.damage = config.getDouble("Abilities.Water.IceWall.Damage");
        this.cooldown = config.getLong("Abilities.Water.IceWall.Cooldown");
        IceWall.stackable = config.getBoolean("Abilities.Water.IceWall.Stackable");
        IceWall.lifetimeEnabled = config.getBoolean("Abilities.Water.IceWall.LifeTime.Enabled");
        IceWall.lifetimeTime = config.getLong("Abilities.Water.IceWall.LifeTime.Duration");
        this.torrentDamage = config.getInt("Abilities.Water.IceWall.WallDamage.Torrent");
        this.torrentFreezeDamage = config.getInt("Abilities.Water.IceWall.WallDamage.TorrentFreeze");
        this.iceblastDamage = config.getInt("Abilities.Water.IceWall.WallDamage.IceBlast");
        this.fireblastDamage = config.getInt("Abilities.Water.IceWall.WallDamage.Fireblast");
        this.fireblastChargedDamage = config.getInt("Abilities.Water.IceWall.WallDamage.FireblastCharged");
        this.lightningDamage = config.getInt("Abilities.Water.IceWall.WallDamage.Lightning");
        this.combustionDamage = config.getInt("Abilities.Water.IceWall.WallDamage.Combustion");
        this.earthSmashDamage = config.getInt("Abilities.Water.IceWall.WallDamage.EarthSmash");
        this.airBlastDamage = config.getInt("Abilities.Water.IceWall.WallDamage.AirBlast");
    }
    
    public Block getSourceBlock(final Player player, final int range) {
        final Vector direction = player.getEyeLocation().getDirection().normalize();
        for (int i = 0; i <= range; ++i) {
            final Block b = player.getEyeLocation().add(direction.clone().multiply((double)i)).getBlock();
            if (b.getType() == Material.WATER || b.getType() == Material.WATER || b.getType() == Material.ICE || b.getType() == Material.PACKED_ICE || b.getType() == Material.SNOW_BLOCK) {
                return b;
            }
        }
        return null;
    }
    
    public boolean isBendable(final Block b) {
        return b.getType() == Material.WATER || b.getType() == Material.WATER || b.getType() == Material.ICE || b.getType() == Material.PACKED_ICE || b.getType() == Material.SNOW_BLOCK;
    }
    
    public void loadAffectedBlocks(final Player player, final Block block) {
        final Vector direction = player.getEyeLocation().getDirection().normalize();
        final double ox = -direction.getZ();
        final double oy = 0.0;
        final double oz = direction.getX();
        Vector orth = new Vector(ox, 0.0, oz);
        orth = orth.normalize();
        final Location origin = block.getLocation();
        final World world = origin.getWorld();
        final int width = (int)(this.getWidth() * getNightFactor(world));
        final int minHeight = (int)(this.getMinHeight() * getNightFactor(world));
        final int maxHeight = (int)(this.getMaxHeight() * getNightFactor(world));
        int height = minHeight;
        boolean increasingHeight = true;
        for (int i = -(width / 2); i < width / 2; ++i) {
            Block b = world.getBlockAt(origin.clone().add(orth.clone().multiply((double)i)));
            if (b.getType() == Material.AIR) {
                while (b.getType() == Material.AIR) {
                    if (b.getY() < 0) {
                        return;
                    }
                    b = b.getRelative(BlockFace.DOWN);
                }
            }
            if (b.getRelative(BlockFace.UP).getType() != Material.AIR) {
                while (b.getRelative(BlockFace.UP).getType() != Material.AIR) {
                    if (b.getY() > b.getWorld().getMaxHeight()) {
                        return;
                    }
                    b = b.getRelative(BlockFace.UP);
                }
            }
            if ((IceWall.stackable || !isIceWallBlock(b)) && this.isBendable(b)) {
                this.affectedBlocks.add(b);
                for (int h = 1; h <= height; ++h) {
                    final Block up = b.getRelative(BlockFace.UP, h);
                    if (up.getType() == Material.AIR) {
                        this.affectedBlocks.add(up);
                    }
                }
                if (height < maxHeight && increasingHeight) {
                    ++height;
                }
                if (i == 0) {
                    increasingHeight = false;
                }
                if (!increasingHeight && height > minHeight) {
                    --height;
                }
                this.lastBlocks.add(b);
            }
        }
        this.bPlayer.addCooldown((Ability)this);
        this.rising = true;
        IceWall.instances.add(this);
    }
    
    public void progress() {
        if (this.rising) {
            if (this.lastBlocks.isEmpty()) {
                this.rising = false;
                return;
            }
            final List<Block> theseBlocks = new ArrayList<Block>(this.lastBlocks);
            this.lastBlocks.clear();
            for (final Block b : theseBlocks) {
                final TempBlock tb = TempBlockManager.createTempBlock(b, Material.ICE);
                this.tempBlocks.add(tb);
                playIcebendingSound(b.getLocation());
                final Block up = b.getRelative(BlockFace.UP);
                if (this.affectedBlocks.contains(up)) {
                    this.lastBlocks.add(up);
                }
            }
        }
        if (System.currentTimeMillis() > this.lifetime && IceWall.lifetimeEnabled) {
            this.collapse(this.player, false);
        }
    }
    
    public void damageWall(final Player player, final int damage) {
        final long noDamageTicks = 1000L;
        if (System.currentTimeMillis() < this.lastDamageTime + 1000L) {
            return;
        }
        this.lastDamageTime = System.currentTimeMillis();
        this.tankedDamage += damage;
        if (this.tankedDamage >= this.wallHealth) {
            this.collapse(player, true);
        }
    }
    
    public void collapse(final Player player, final boolean forceful) {
        if (this.rising) {
            return;
        }
        this.remove(player, forceful);
    }
    
    public void remove(final Player player, final boolean forceful) {
        for (final TempBlock tb : this.tempBlocks) {
            if (tb != null) {
                tb.revertBlock();
                ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(Material.PACKED_ICE, (byte)0), 0.0f, 0.0f, 0.0f, 0.0f, 5, tb.getLocation(), 20.0);
                tb.getLocation().getWorld().playSound(tb.getLocation(), Sound.BLOCK_GLASS_BREAK, 5.0f, 5.0f);
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(tb.getLocation(), 2.5)) {
                    if (e.getEntityId() != player.getEntityId() && e instanceof LivingEntity) {
                        DamageHandler.damageEntity(e, this.damage * getNightFactor(player.getWorld()), (Ability)this);
                        if (!forceful) {
                            continue;
                        }
                        ((LivingEntity)e).setNoDamageTicks(0);
                    }
                }
            }
        }
        this.tempBlocks.clear();
        this.isWallDoneFor = true;
        this.remove();
    }
    
    public void remove() {
        for (final TempBlock tb : this.tempBlocks) {
            if (tb != null) {
                tb.revertBlock();
            }
        }
        this.tempBlocks.clear();
        IceWall.instances.remove(this);
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "IceWall";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.IceWall.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.IceWall.Enabled");
    }
    
    public int getMaxHeight() {
        return this.maxHeight;
    }
    
    public void setMaxHeight(final int maxHeight) {
        this.maxHeight = maxHeight;
    }
    
    public int getMinHeight() {
        return this.minHeight;
    }
    
    public void setMinHeight(final int minHeight) {
        this.minHeight = minHeight;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public void setWidth(final int width) {
        this.width = width;
    }
    
    static {
        IceWall.instances = new ArrayList<IceWall>();
    }
}
