// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import java.util.Collection;
import java.util.Arrays;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.BendingPlayer;
import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.FallingBlock;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.inventory.ItemStack;
import java.util.Random;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Map;
import com.jedk1.jedcore.util.TempFallingBlock;
import java.util.Set;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.entity.Item;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class MetalFragments extends MetalAbility implements AddonAbility, Listener
{
    public List<Block> sources;
    private int maxSources;
    private int selectRange;
    private int maxFragments;
    private double damage;
    private long cooldown;
    private int sourceHeight;
    private final List<Item> thrownFragments;
    private final List<TempBlock> tBlockTracker;
    private final Set<TempFallingBlock> tFallingBlockTracker;
    private final Map<Block, Integer> counters;
    private static final Set<Material> ALLOWED_BLOCKS;
    
    public MetalFragments(final Player player) {
        super(player);
        this.sources = new ArrayList<Block>();
        this.thrownFragments = new ArrayList<Item>();
        this.tBlockTracker = new ArrayList<TempBlock>();
        this.tFallingBlockTracker = new HashSet<TempFallingBlock>();
        this.counters = new HashMap<Block, Integer>();
        if (hasAbility(player, (Class)MetalFragments.class)) {
            selectAnotherSource(player);
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canMetalbend()) {
            return;
        }
        this.setFields();
        if (this.tBlockTracker.size() >= this.maxSources) {
            return;
        }
        if (this.prepare()) {
            final Block b = this.selectSource();
            if (GeneralMethods.isRegionProtectedFromBuild(player, "MetalFragments", b.getLocation())) {
                return;
            }
            this.translateUpward(b);
            this.start();
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        }
    }
    
    public static void shootFragment(final Player player, final boolean left) {
        final MetalFragments metalFragments = (MetalFragments)getAbility(player, (Class)MetalFragments.class);
        if (metalFragments != null) {
            metalFragments.shootFragment(left);
        }
    }
    
    public static void selectAnotherSource(final Player player) {
        final MetalFragments metalFragments = (MetalFragments)getAbility(player, (Class)MetalFragments.class);
        if (metalFragments != null) {
            metalFragments.selectAnotherSource();
        }
    }
    
    public static void remove(final Player player, final Block block) {
        final MetalFragments mf = (MetalFragments)getAbility(player, (Class)MetalFragments.class);
        if (mf != null && mf.sources.contains(block)) {
            mf.remove();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.maxSources = config.getInt("Abilities.Earth.MetalFragments.MaxSources");
        this.selectRange = config.getInt("Abilities.Earth.MetalFragments.SourceRange");
        this.maxFragments = config.getInt("Abilities.Earth.MetalFragments.MaxFragments");
        this.damage = config.getDouble("Abilities.Earth.MetalFragments.Damage");
        this.cooldown = config.getInt("Abilities.Earth.MetalFragments.Cooldown");
    }
    
    private void shootFragment(final boolean left) {
        if (this.sources.isEmpty()) {
            return;
        }
        final Random randy = new Random();
        final int i = randy.nextInt(this.sources.size());
        final Block source = this.sources.get(i);
        ItemStack is = null;
        switch (source.getType()) {
            case GOLD_BLOCK:
            case GOLD_ORE: {
                is = new ItemStack(Material.GOLD_INGOT, 1);
                break;
            }
            case COAL_BLOCK: {
                is = new ItemStack(Material.COAL, 1);
                break;
            }
            case COAL_ORE: {
                is = new ItemStack(Material.COAL_ORE, 1);
                break;
            }
            default: {
                is = new ItemStack(Material.IRON_INGOT, 1);
                break;
            }
        }
        final Entity entity = GeneralMethods.getTargetedEntity(this.player, 30.0);
        Vector direction;
        if (entity != null) {
            direction = GeneralMethods.getDirection(source.getLocation(), entity.getLocation());
        }
        else {
            direction = GeneralMethods.getDirection(source.getLocation(), VersionUtil.getTargetedLocation(this.player, 30.0, new Material[0]));
        }
        final Item ii = this.player.getWorld().dropItemNaturally(source.getRelative(GeneralMethods.getCardinalDirection(direction)).getLocation().add(0.5, 0.0, 0.5), is);
        ii.setPickupDelay(Integer.MAX_VALUE);
        ii.setVelocity(direction.multiply(2).normalize());
        playMetalbendingSound(ii.getLocation());
        this.thrownFragments.add(ii);
        if (this.counters.containsKey(source)) {
            int count = this.counters.get(source);
            if (++count >= this.maxFragments) {
                this.counters.remove(source);
                final Material type = source.getType();
                final byte data = source.getData();
                final TempBlock tempBlock = TempBlockManager.getTempBlock(source);
                if (tempBlock != null) {
                    tempBlock.revertBlock();
                    this.tBlockTracker.remove(tempBlock);
                }
                source.getWorld().spawnFallingBlock(source.getLocation().add(0.5, 0.0, 0.5), type, data);
                this.sources.remove(source);
                source.getWorld().playSound(source.getLocation(), Sound.ENTITY_ITEM_BREAK, 10.0f, 5.0f);
            }
            else {
                this.counters.put(source, count);
            }
            if (this.sources.isEmpty()) {
                this.remove();
            }
        }
    }
    
    private void selectAnotherSource() {
        if (this.tBlockTracker.size() >= this.maxSources) {
            return;
        }
        if (this.prepare()) {
            final Block b = this.selectSource();
            this.translateUpward(b);
        }
    }
    
    public boolean prepare() {
        return getEarthSourceBlock(this.player, this.selectRange) != null;
    }
    
    public Block selectSource() {
        return getEarthSourceBlock(this.player, this.selectRange);
    }
    
    public void translateUpward(final Block block) {
        if (block == null) {
            return;
        }
        if (this.sources.contains(block)) {
            return;
        }
        if (block.getRelative(BlockFace.UP).getType().isSolid()) {
            return;
        }
        if (isMetalBlock(this.player, block)) {
            this.sourceHeight = block.getLocation().getBlockY();
            final Material material = block.getType();
            final byte data = block.getData();
            final TempFallingBlock tempFallingBlock = new TempFallingBlock(block.getLocation().add(0.5, 0.0, 0.5), block.getType(), block.getData(), new Vector(0.0, 0.8, 0.0), (Ability)this);
            tempFallingBlock.setRemoveCallback(() -> {
                block.setType(material);
                this.handleRemove();
                return;
            });
            this.tFallingBlockTracker.add(tempFallingBlock);
            block.setType(Material.AIR);
            playMetalbendingSound(block.getLocation());
        }
    }
    
    public void progress() {
        if (this.player == null || this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!hasAbility(this.player, (Class)MetalFragments.class)) {
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        final Iterator<TempBlock> tempBlockIterator = this.tBlockTracker.iterator();
        while (tempBlockIterator.hasNext()) {
            final TempBlock tb = tempBlockIterator.next();
            if (this.player.getLocation().distance(tb.getLocation()) >= 10.0) {
                this.player.getWorld().spawnFallingBlock(tb.getLocation().clone().add(0.5, 0.0, 0.5), tb.getBlock().getType(), tb.getBlock().getData());
                tb.revertBlock();
                tempBlockIterator.remove();
                this.sources.clear();
                for (final TempBlock b : this.tBlockTracker) {
                    this.sources.add(b.getBlock());
                }
            }
        }
        final Iterator<TempFallingBlock> tempFallingBlockIterator = this.tFallingBlockTracker.iterator();
        while (tempFallingBlockIterator.hasNext()) {
            final TempFallingBlock tfb = tempFallingBlockIterator.next();
            final FallingBlock fb = tfb.getFallingBlock();
            if (fb.getLocation().getY() >= this.sourceHeight + 2) {
                tfb.setRemoveCallback(null);
                final TempBlock tb2 = TempBlockManager.createTempBlock(fb.getLocation().getBlock(), fb.getMaterial());
                this.tBlockTracker.add(tb2);
                this.sources.add(tb2.getBlock());
                this.counters.put(tb2.getBlock(), 0);
                tfb.remove();
                tempFallingBlockIterator.remove();
            }
            if (fb.isOnGround()) {
                fb.getLocation().getBlock().setType(fb.getMaterial());
            }
        }
        for (final Item f : this.thrownFragments) {
            if (f.isOnGround()) {
                f.remove();
            }
            if (f.isDead()) {
                continue;
            }
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(f.getLocation(), 3.0)) {
                if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                    DamageHandler.damageEntity(e, this.damage, (Ability)this);
                    f.remove();
                }
            }
        }
    }
    
    public void removeDeadItems() {
        for (final Item item : this.thrownFragments) {
            if (!item.isDead()) {
                item.remove();
            }
        }
    }
    
    public void dropSources() {
        for (final TempBlock tb : this.tBlockTracker) {
            tb.getBlock().getWorld().spawnFallingBlock(tb.getLocation().clone().add(0.5, 0.0, 0.5), tb.getBlock().getType(), tb.getBlock().getData());
            tb.revertBlock();
        }
        this.tBlockTracker.clear();
    }
    
    public void removeFragments() {
        for (final Item i : this.thrownFragments) {
            i.remove();
        }
        this.thrownFragments.clear();
    }
    
    public void remove() {
        for (final TempFallingBlock tempFallingBlock : this.tFallingBlockTracker) {
            tempFallingBlock.remove();
        }
        this.handleRemove();
    }
    
    private void handleRemove() {
        this.dropSources();
        this.removeFragments();
        this.removeDeadItems();
        if (this.player.isOnline()) {
            this.bPlayer.addCooldown((Ability)this);
        }
        HandlerList.unregisterAll((Listener)this);
        super.remove();
    }
    
    @EventHandler
    public void onInventoryPickupItemEvent(final InventoryPickupItemEvent e) {
        if (e.isCancelled()) {
            return;
        }
        if (this.thrownFragments.contains(e.getItem())) {
            e.setCancelled(true);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MetalFragments";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.MetalFragments.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.MetalFragments.Enabled");
    }
    
    private static boolean isMetalBlock(final Player player, final Block block) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return bPlayer != null && MetalFragments.ALLOWED_BLOCKS.contains(block.getType()) && !EarthAbility.getPreventEarthbendingBlocks().contains(block) && !GeneralMethods.isRegionProtectedFromBuild(player, (String)null, block.getLocation());
    }
    
    private static Block getEarthSourceBlock(final Player player, final double range) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final Block testBlock = player.getTargetBlock(getTransparentMaterialSet(), (int)range);
        if (bPlayer == null) {
            return null;
        }
        if (MetalFragments.ALLOWED_BLOCKS.contains(testBlock.getType())) {
            return testBlock;
        }
        if (!isTransparent(player, testBlock)) {
            return null;
        }
        final Location location = player.getEyeLocation();
        final Vector vector = location.getDirection().clone().normalize();
        for (double i = 0.0; i <= range; ++i) {
            final Block block = location.clone().add(vector.clone().multiply(i)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild(player, (String)null, location)) {
                if (isEarthbendable(player, block)) {
                    return block;
                }
            }
        }
        return null;
    }
    
    static {
        ALLOWED_BLOCKS = new HashSet<Material>(Arrays.asList(Material.IRON_ORE, Material.GOLD_ORE, Material.IRON_BLOCK, Material.GOLD_BLOCK));
    }
}
