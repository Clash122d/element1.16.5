// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.List;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaTendril extends LavaAbility
{
    private final double sourcerange;
    private final long cooldown;
    private final List<Block> sources;
    private final List<TempBlock> tbs;
    private Location loc;
    private int shots;
    
    public LavaTendril(final Player player) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        this.sourcerange = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaTendril.sourcerange");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaTendril.cooldown");
        this.sources = new ArrayList<Block>();
        this.tbs = new ArrayList<TempBlock>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.getSource();
        this.loc = this.player.getLocation();
        this.shots = 0;
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "LavaTendril";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.loc)) {
            this.remove();
            return;
        }
        if (this.shots >= 3) {
            this.remove();
        }
    }
    
    public void getSource() {
        final Block block = BlockSource.getLavaSourceBlock(this.player, this.sourcerange, ClickType.SHIFT_DOWN);
        if (block == null) {
            return;
        }
        if (this.sources.size() == 3 - this.shots) {
            this.sources.remove(0);
        }
        this.sources.add(block);
        if (this.tbs.size() == 3 - this.shots) {
            this.tbs.get(0).revertBlock();
            this.tbs.remove(0);
        }
        this.tbs.add(TempBlockManager.createTempBlock(block, Material.MAGMA_BLOCK));
    }
    
    public void shootTendril() {
        if (this.sources.isEmpty()) {
            return;
        }
        final Location loc = this.sources.get(0).getLocation();
        this.tbs.get(0).revertBlock();
        this.sources.remove(0);
        new LavaTendrilShot(this.player, loc);
        ++this.shots;
    }
    
    public void remove() {
        for (final TempBlock tb : this.tbs) {
            tb.revertBlock();
        }
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Zephyrus \nShoot small bursts of lava at your enemies.";
    }
    
    public String getInstructions() {
        return "Tap shift at lava to select a source, click to fire. You can have multiple projectiles.";
    }
}
