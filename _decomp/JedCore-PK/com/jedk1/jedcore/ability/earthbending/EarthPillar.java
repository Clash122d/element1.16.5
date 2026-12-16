// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Iterator;
import com.projectkorra.projectkorra.earthbending.Collapse;
import java.util.Set;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.block.BlockFace;
import java.util.List;
import org.bukkit.block.Block;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthPillar extends EarthAbility implements AddonAbility
{
    private static ConcurrentHashMap<Block, EarthPillar> affectedblocks;
    private static ConcurrentHashMap<EarthPillar, List<Block>> affected;
    private Block block;
    private BlockFace face;
    private int height;
    private int range;
    private int step;
    private List<Block> blocks;
    
    public EarthPillar(final Player player) {
        super(player);
        this.blocks = new ArrayList<Block>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        final Block target = BlockSource.getEarthSourceBlock(player, (double)this.range, ClickType.SHIFT_DOWN);
        if (target != null && !EarthPillar.affectedblocks.containsKey(target)) {
            final List<Block> blocks = player.getLastTwoTargetBlocks((Set)null, this.range);
            if (blocks.size() > 1) {
                this.player = player;
                this.face = blocks.get(1).getFace((Block)blocks.get(0));
                this.block = blocks.get(1);
                this.height = this.getEarthbendableBlocksLength(this.block, this.getDirection(this.face).clone().multiply(-1), this.height);
                this.start();
            }
        }
        else if (target != null && EarthPillar.affectedblocks.containsKey(target)) {
            final List<Block> blocks = EarthPillar.affected.get(EarthPillar.affectedblocks.get(target));
            if (blocks != null && !blocks.isEmpty()) {
                for (final Block b : blocks) {
                    Collapse.revertBlock(b);
                }
                playEarthbendingSound(target.getLocation());
                EarthPillar.affected.remove(EarthPillar.affectedblocks.get(target));
            }
        }
    }
    
    public static void progressAll() {
        for (final Block block : EarthPillar.affectedblocks.keySet()) {
            if (!EarthAbility.isEarthbendable(EarthPillar.affectedblocks.get(block).getPlayer(), block)) {
                EarthPillar.affectedblocks.remove(block);
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.height = config.getInt("Abilities.Earth.EarthPillar.Height");
        this.range = config.getInt("Abilities.Earth.EarthPillar.Range");
    }
    
    public void progress() {
        if (this.step < this.height) {
            ++this.step;
            this.movePillar();
            return;
        }
        EarthPillar.affected.put(this, this.blocks);
        this.remove();
    }
    
    private void movePillar() {
        this.moveEarth(this.block, this.getDirection(this.face), this.height);
        this.block = this.block.getRelative(this.face);
        EarthPillar.affectedblocks.put(this.block, this);
        this.blocks.add(this.block);
    }
    
    private Vector getDirection(final BlockFace face) {
        switch (face) {
            case UP: {
                return new Vector(0, 1, 0);
            }
            case DOWN: {
                return new Vector(0, -1, 0);
            }
            case NORTH: {
                return new Vector(0, 0, -1);
            }
            case SOUTH: {
                return new Vector(0, 0, 1);
            }
            case EAST: {
                return new Vector(1, 0, 0);
            }
            case WEST: {
                return new Vector(-1, 0, 0);
            }
            default: {
                return null;
            }
        }
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "EarthPillar";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthPillar.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthPillar.Enabled");
    }
    
    static {
        EarthPillar.affectedblocks = new ConcurrentHashMap<Block, EarthPillar>();
        EarthPillar.affected = new ConcurrentHashMap<EarthPillar, List<Block>>();
    }
}
