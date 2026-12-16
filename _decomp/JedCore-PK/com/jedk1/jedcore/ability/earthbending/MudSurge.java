// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.collision.CollisionUtil;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.entity.FallingBlock;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Iterator;
import com.jedk1.jedcore.policies.removal.SwappedSlotsRemovalPolicy;
import com.jedk1.jedcore.policies.removal.OutOfRangeRemovalPolicy;
import com.jedk1.jedcore.policies.removal.IsDeadRemovalPolicy;
import com.jedk1.jedcore.policies.removal.IsOfflineRemovalPolicy;
import com.jedk1.jedcore.policies.removal.CannotBendRemovalPolicy;
import com.jedk1.jedcore.policies.removal.RemovalPolicy;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.Material;
import java.util.Set;
import java.util.Random;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import java.util.ListIterator;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import com.jedk1.jedcore.policies.removal.CompositeRemovalPolicy;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class MudSurge extends EarthAbility implements AddonAbility
{
    public boolean started;
    private int prepareRange;
    private int blindChance;
    private int blindTicks;
    private boolean multipleHits;
    private double damage;
    private int waves;
    private int waterSearchRadius;
    private boolean wetSource;
    private long cooldown;
    private double collisionRadius;
    private CompositeRemovalPolicy removalPolicy;
    private Block source;
    private TempBlock sourceTB;
    private int wavesOnTheRun;
    private final long lastSurgeTime;
    private boolean mudFormed;
    private boolean doNotSurge;
    private final List<Block> mudArea;
    private ListIterator<Block> mudAreaItr;
    private final List<TempBlock> mudBlocks;
    private final List<Player> blind;
    private final List<Entity> affectedEntities;
    private final List<TempFallingBlock> fallingBlocks;
    private final Random rand;
    private static final int SURGE_INTERVAL = 300;
    private static final int MUD_POOL_RADIUS = 2;
    private static final Set<Material> MUD_TYPES;
    
    public MudSurge(final Player player) {
        super(player);
        this.wavesOnTheRun = 0;
        this.lastSurgeTime = 0L;
        this.mudFormed = false;
        this.doNotSurge = false;
        this.started = false;
        this.mudArea = new ArrayList<Block>();
        this.mudBlocks = new ArrayList<TempBlock>();
        this.blind = new ArrayList<Player>();
        this.affectedEntities = new ArrayList<Entity>();
        this.fallingBlocks = new ArrayList<TempFallingBlock>();
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        final MudSurge ms = (MudSurge)getAbility(player, (Class)MudSurge.class);
        if (ms != null) {
            if (ms.hasStarted()) {
                return;
            }
            ms.remove();
        }
        this.removalPolicy = new CompositeRemovalPolicy((CoreAbility)this, new RemovalPolicy[] { new CannotBendRemovalPolicy(this.bPlayer, (CoreAbility)this, true, true), new IsOfflineRemovalPolicy(this.player), new IsDeadRemovalPolicy(this.player), new OutOfRangeRemovalPolicy(this.player, 25.0, () -> this.source.getLocation()), new SwappedSlotsRemovalPolicy<Object>(this.bPlayer, MudSurge.class) });
        this.setFields();
        if (this.getSource()) {
            this.loadMudPool();
            this.start();
        }
    }
    
    public static boolean isSurgeBlock(final Block block) {
        if (block.getType() != Material.BROWN_TERRACOTTA) {
            return false;
        }
        for (final MudSurge surge : CoreAbility.getAbilities((Class)MudSurge.class)) {
            if (surge.mudArea.contains(block)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean onFallDamage(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null || !bPlayer.hasElement(Element.EARTH)) {
            return false;
        }
        final ConfigurationSection config = JedCoreConfig.getConfig(player);
        final boolean fallDamage = config.getBoolean("Abilities.Earth.MudSurge.AllowFallDamage");
        if (fallDamage) {
            return false;
        }
        final Block block = player.getLocation().clone().subtract(0.0, 0.1, 0.0).getBlock();
        return isSurgeBlock(block);
    }
    
    public static void mudSurge(final Player player) {
        final MudSurge ms = (MudSurge)getAbility(player, (Class)MudSurge.class);
        if (ms == null) {
            return;
        }
        ms.startSurge();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.removalPolicy.load(config);
        this.prepareRange = config.getInt("Abilities.Earth.MudSurge.SourceRange");
        this.blindChance = config.getInt("Abilities.Earth.MudSurge.BlindChance");
        this.damage = config.getDouble("Abilities.Earth.MudSurge.Damage");
        this.waves = config.getInt("Abilities.Earth.MudSurge.Waves");
        this.waterSearchRadius = config.getInt("Abilities.Earth.MudSurge.WaterSearchRadius");
        this.wetSource = config.getBoolean("Abilities.Earth.MudSurge.WetSourceOnly");
        this.cooldown = config.getLong("Abilities.Earth.MudSurge.Cooldown");
        this.blindTicks = config.getInt("Abilities.Earth.MudSurge.BlindTicks");
        this.multipleHits = config.getBoolean("Abilities.Earth.MudSurge.MultipleHits");
        this.collisionRadius = config.getDouble("Abilities.Earth.MudSurge.CollisionRadius");
    }
    
    public void progress() {
        if (this.removalPolicy.shouldRemove()) {
            this.remove();
            return;
        }
        if (!this.mudFormed || !this.started || System.currentTimeMillis() <= this.lastSurgeTime + 300L) {
            if (!this.mudFormed) {
                this.createMudPool();
            }
            return;
        }
        this.surge();
        this.affect();
        if (this.fallingBlocks.isEmpty()) {
            this.remove();
        }
    }
    
    private boolean getSource() {
        final Block block = this.getMudSourceBlock(this.prepareRange);
        if (block != null && this.isMud(block)) {
            boolean water = true;
            if (this.wetSource) {
                water = false;
                final List<Block> nearby = GeneralMethods.getBlocksAroundPoint(block.getLocation(), (double)this.waterSearchRadius);
                for (final Block b : nearby) {
                    if (b.getType() == Material.WATER || b.getType() == Material.WATER) {
                        water = true;
                        break;
                    }
                }
            }
            if (water) {
                this.source = block;
                this.sourceTB = TempBlockManager.createTempBlock(this.source, Material.BROWN_TERRACOTTA);
                return true;
            }
        }
        return false;
    }
    
    private void startSurge() {
        this.started = true;
        this.bPlayer.addCooldown((Ability)this);
        this.removalPolicy.removePolicyType(IsDeadRemovalPolicy.class);
        this.removalPolicy.removePolicyType(OutOfRangeRemovalPolicy.class);
        this.removalPolicy.removePolicyType(SwappedSlotsRemovalPolicy.class);
    }
    
    private boolean hasStarted() {
        return this.started;
    }
    
    private Block getMudSourceBlock(final int range) {
        final Block testBlock = VersionUtil.getTargetedLocationTransparent(this.player, range).getBlock();
        if (this.isMud(testBlock)) {
            return testBlock;
        }
        final Location loc = this.player.getEyeLocation();
        final Vector dir = this.player.getEyeLocation().getDirection().clone().normalize();
        for (int i = 0; i <= range; ++i) {
            final Block block = loc.clone().add(dir.clone().multiply((i == 0) ? 1 : i)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "MudSurge", block.getLocation()) && this.isMud(block)) {
                return block;
            }
        }
        return null;
    }
    
    private boolean isMud(final Block block) {
        return MudSurge.MUD_TYPES.contains(block.getType());
    }
    
    private void createMud(final Block block) {
        this.mudBlocks.add(TempBlockManager.createTempBlock(block, Material.BROWN_TERRACOTTA));
    }
    
    private void loadMudPool() {
        final List<Location> area = GeneralMethods.getCircle(this.source.getLocation(), 2, 3, false, true, 0);
        for (final Location l : area) {
            final Block b = l.getBlock();
            if (this.isMud(b) && this.isTransparent(b.getRelative(BlockFace.UP))) {
                boolean water = true;
                if (this.wetSource) {
                    water = false;
                    final List<Block> nearby = GeneralMethods.getBlocksAroundPoint(l, (double)this.waterSearchRadius);
                    for (final Block block : nearby) {
                        if (block.getType() == Material.WATER) {
                            water = true;
                            break;
                        }
                    }
                }
                if (!water) {
                    continue;
                }
                this.mudArea.add(b);
                playEarthbendingSound(b.getLocation());
            }
        }
        this.mudAreaItr = this.mudArea.listIterator();
    }
    
    private void createMudPool() {
        if (!this.mudAreaItr.hasNext()) {
            this.mudFormed = true;
            return;
        }
        final Block b = this.mudAreaItr.next();
        if (b != null) {
            this.createMud(b);
        }
    }
    
    private void revertMudPool() {
        for (final TempBlock tb : this.mudBlocks) {
            tb.revertBlock();
        }
        this.mudBlocks.clear();
    }
    
    private void surge() {
        if (this.wavesOnTheRun >= this.waves) {
            this.doNotSurge = true;
            return;
        }
        if (this.doNotSurge) {
            return;
        }
        for (final TempBlock tb : this.mudBlocks) {
            final Vector direction = GeneralMethods.getDirection(tb.getLocation().add(0.0, 1.0, 0.0), VersionUtil.getTargetedLocation(this.player, 30.0, new Material[0])).multiply(0.07);
            double x = this.rand.nextDouble() / 5.0;
            double z = this.rand.nextDouble() / 5.0;
            x = (this.rand.nextBoolean() ? (-x) : x);
            z = (this.rand.nextBoolean() ? (-z) : z);
            this.fallingBlocks.add(new TempFallingBlock(tb.getLocation().add(0.0, 1.0, 0.0), Material.BROWN_TERRACOTTA, (byte)12, direction.clone().add(new Vector(x, 0.2, z)), (Ability)this, true));
            playEarthbendingSound(tb.getLocation());
        }
        ++this.wavesOnTheRun;
    }
    
    private void affect() {
        final Iterator<TempFallingBlock> iterator = this.fallingBlocks.iterator();
        while (iterator.hasNext()) {
            final TempFallingBlock tfb = iterator.next();
            final FallingBlock fb = tfb.getFallingBlock();
            if (fb.isDead()) {
                tfb.remove();
                iterator.remove();
            }
            else {
                boolean hit = false;
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(fb.getLocation(), 1.5)) {
                    if (!(e instanceof LivingEntity)) {
                        continue;
                    }
                    if (this.multipleHits || !this.affectedEntities.contains(e)) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        if (!this.multipleHits) {
                            this.affectedEntities.add(e);
                        }
                    }
                    if (e instanceof final Player pl) {
                        if (e == this.player) {
                            continue;
                        }
                        if (this.rand.nextInt(100) < this.blindChance && !this.blind.contains(e)) {
                            pl.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, this.blindTicks, 2));
                        }
                        this.blind.add(pl);
                    }
                    e.setVelocity(fb.getVelocity().multiply(0.8));
                    if (hit) {
                        continue;
                    }
                    hit = true;
                    tfb.remove();
                    iterator.remove();
                }
            }
        }
    }
    
    public void remove() {
        this.sourceTB.revertBlock();
        this.revertMudPool();
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public List<Location> getLocations() {
        return this.fallingBlocks.stream().map((Function<? super Object, ?>)TempFallingBlock::getLocation).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    public void handleCollision(final Collision collision) {
        CollisionUtil.handleFallingBlockCollisions(collision, this.fallingBlocks);
    }
    
    public double getCollisionRadius() {
        return this.collisionRadius;
    }
    
    public String getName() {
        return "MudSurge";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.MudSurge.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.MudSurge.Enabled");
    }
    
    static {
        MUD_TYPES = new HashSet<Material>(Arrays.asList(Material.SAND, Material.RED_SAND, Material.CLAY, Material.GRASS_BLOCK, Material.DIRT, Material.MYCELIUM, Material.SOUL_SAND, Material.RED_SANDSTONE, Material.SANDSTONE));
    }
}
