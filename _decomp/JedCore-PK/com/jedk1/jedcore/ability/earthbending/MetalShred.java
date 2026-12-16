// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.util.VersionUtil;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class MetalShred extends MetalAbility implements AddonAbility
{
    private int selectRange;
    private int extendTick;
    private double damage;
    private boolean horizontal;
    private boolean started;
    private boolean stop;
    private boolean stopCoil;
    private boolean extending;
    private int length;
    private int fullLength;
    private long lastExtendTime;
    private Block source;
    private Block lastBlock;
    private List<TempBlock> tblocks;
    
    public MetalShred(final Player player) {
        super(player);
        this.horizontal = false;
        this.started = false;
        this.stop = false;
        this.stopCoil = false;
        this.extending = false;
        this.length = 0;
        this.fullLength = 0;
        this.tblocks = new ArrayList<TempBlock>();
        if (hasAbility(player, (Class)MetalShred.class)) {
            ((MetalShred)getAbility(player, (Class)MetalShred.class)).remove();
        }
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        if (this.selectSource()) {
            if (this.horizontal) {
                this.raiseBlock(this.source, GeneralMethods.getDirection(player.getLocation(), this.source.getLocation()));
            }
            else {
                this.shiftBlock(this.source, GeneralMethods.getDirection(player.getLocation(), this.source.getLocation()));
            }
            this.start();
        }
    }
    
    public static void startShred(final Player player) {
        if (hasAbility(player, (Class)MetalShred.class)) {
            ((MetalShred)getAbility(player, (Class)MetalShred.class)).startShred();
        }
    }
    
    public static void extend(final Player player) {
        if (hasAbility(player, (Class)MetalShred.class)) {
            ((MetalShred)getAbility(player, (Class)MetalShred.class)).extend();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.selectRange = config.getInt("Abilities.Earth.MetalShred.SourceRange");
        this.extendTick = config.getInt("Abilities.Earth.MetalShred.ExtendTick");
        this.damage = config.getDouble("Abilities.Earth.MetalShred.Damage");
    }
    
    public boolean selectSource() {
        final Block b = BlockSource.getEarthSourceBlock(this.player, (double)this.selectRange, ClickType.SHIFT_DOWN);
        if (b == null || !isMetal(b)) {
            return false;
        }
        this.source = b;
        if (this.source.getRelative(BlockFace.UP).getType() == Material.AIR) {
            this.horizontal = true;
        }
        return true;
    }
    
    public void raiseBlock(final Block b, final Vector d) {
        final Block up = b.getRelative(BlockFace.UP);
        final Block away = b.getRelative(GeneralMethods.getCardinalDirection(d));
        final Block awayup = away.getRelative(BlockFace.UP);
        final Block deeperb = b.getRelative(BlockFace.DOWN);
        final Block deepera = away.getRelative(BlockFace.DOWN);
        for (final TempBlock tb : this.tblocks) {
            if (tb.getBlock().getType() != Material.AIR) {
                tb.setType(Material.AIR);
            }
        }
        if (!up.getType().isSolid()) {
            final TempBlock tbu = TempBlockManager.createTempBlock(up, b.getType());
            this.tblocks.add(tbu);
        }
        if (!awayup.getType().isSolid()) {
            final TempBlock tbau = TempBlockManager.createTempBlock(awayup, away.getType());
            this.tblocks.add(tbau);
        }
        if (isMetal(b)) {
            final TempBlock tbd = TempBlockManager.createTempBlock(b, Material.AIR);
            this.tblocks.add(tbd);
        }
        if (isMetal(away)) {
            final TempBlock tba = TempBlockManager.createTempBlock(away, Material.AIR);
            this.tblocks.add(tba);
        }
        if (isMetal(deeperb)) {
            final TempBlock tbdb = TempBlockManager.createTempBlock(deeperb, Material.AIR);
            this.tblocks.add(tbdb);
        }
        if (isMetal(deepera)) {
            final TempBlock tbda = TempBlockManager.createTempBlock(deepera, Material.AIR);
            this.tblocks.add(tbda);
        }
        playMetalbendingSound(b.getLocation());
    }
    
    public void shiftBlock(final Block b, final Vector d) {
        final Block under = b.getRelative(BlockFace.DOWN);
        final Block side = b.getRelative(GeneralMethods.getCardinalDirection(d).getOppositeFace());
        final Block underside = under.getRelative(GeneralMethods.getCardinalDirection(d).getOppositeFace());
        for (final TempBlock tb : this.tblocks) {
            if (tb.getBlock().getType() != Material.AIR) {
                tb.setType(Material.AIR);
            }
        }
        if (!side.getType().isSolid()) {
            final TempBlock tbs = TempBlockManager.createTempBlock(side, b.getType());
            this.tblocks.add(tbs);
        }
        if (!underside.getType().isSolid()) {
            final TempBlock tbus = TempBlockManager.createTempBlock(underside, under.getType());
            this.tblocks.add(tbus);
        }
        if (isMetal(b)) {
            final TempBlock tb2 = TempBlockManager.createTempBlock(b, Material.AIR);
            this.tblocks.add(tb2);
        }
        if (isMetal(under)) {
            final TempBlock tb3 = TempBlockManager.createTempBlock(under, Material.AIR);
            this.tblocks.add(tb3);
        }
        playMetalbendingSound(b.getLocation());
    }
    
    private void peelCoil(final Block b) {
        final Block under = b.getRelative(BlockFace.DOWN);
        if (this.length <= 0) {
            return;
        }
        if (!b.getType().isSolid()) {
            final TempBlock tbb = TempBlockManager.createTempBlock(b, Material.IRON_BLOCK);
            this.tblocks.add(tbb);
        }
        else {
            this.stopCoil = true;
        }
        if (!under.getType().isSolid()) {
            final TempBlock tbu = TempBlockManager.createTempBlock(under, Material.IRON_BLOCK);
            this.tblocks.add(tbu);
        }
        else {
            this.stopCoil = true;
        }
        playMetalbendingSound(b.getLocation());
        --this.length;
    }
    
    private void startShred() {
        if (!this.horizontal) {
            this.started = true;
            return;
        }
        this.started = true;
    }
    
    private void extend() {
        if (this.extending) {
            this.extending = false;
            return;
        }
        if (!this.stop) {
            return;
        }
        this.lastExtendTime = System.currentTimeMillis();
        this.fullLength = this.length;
        if (this.lastBlock != null) {
            this.lastBlock = this.lastBlock.getRelative(GeneralMethods.getCardinalDirection(GeneralMethods.getDirection(this.player.getLocation(), this.lastBlock.getLocation())).getOppositeFace());
            this.extending = true;
        }
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isSprinting() && this.started) {
            this.stop = true;
        }
        if (!this.horizontal && this.stop && !this.stopCoil && this.extending && System.currentTimeMillis() > this.lastExtendTime + this.extendTick) {
            this.lastExtendTime = System.currentTimeMillis();
            if (this.length > 0) {
                final Block b = this.lastBlock.getRelative(GeneralMethods.getCardinalDirection(GeneralMethods.getDirection(this.lastBlock.getLocation(), VersionUtil.getTargetedLocation(this.player, this.fullLength, new Material[0]))));
                this.peelCoil(b);
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(b.getLocation(), 2.0)) {
                    DamageHandler.damageEntity(e, this.damage, (Ability)this);
                    e.setVelocity(e.getVelocity().add(this.player.getLocation().getDirection().add(new Vector(0.0, 0.1, 0.0))));
                }
                this.lastBlock = b;
            }
            return;
        }
        if (this.stop || !this.started) {
            return;
        }
        Block b;
        if (this.lastBlock != null) {
            b = this.lastBlock.getRelative(GeneralMethods.getCardinalDirection(this.player.getLocation().getDirection()));
        }
        else {
            b = this.source.getRelative(GeneralMethods.getCardinalDirection(this.player.getLocation().getDirection()));
        }
        if (isMetal(b)) {
            if (b.getLocation().getX() == this.player.getLocation().getBlockX() || b.getLocation().getZ() == this.player.getLocation().getBlockZ()) {
                if (this.horizontal) {
                    this.raiseBlock(b, GeneralMethods.getDirection(this.player.getLocation(), b.getLocation()));
                }
                else {
                    this.shiftBlock(b, GeneralMethods.getDirection(this.player.getLocation(), b.getLocation()));
                }
                ++this.length;
                this.lastBlock = b;
            }
            return;
        }
        if (b.getType() != Material.AIR) {
            this.remove();
        }
    }
    
    private void revertAll() {
        for (final TempBlock tb : this.tblocks) {
            tb.revertBlock();
        }
    }
    
    public void remove() {
        this.revertAll();
        super.remove();
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MetalShred";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.MetalShred.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.MetalShred.Enabled");
    }
}
