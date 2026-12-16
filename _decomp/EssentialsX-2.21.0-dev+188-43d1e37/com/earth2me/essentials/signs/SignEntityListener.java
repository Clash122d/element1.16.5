// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import com.earth2me.essentials.utils.MaterialUtil;
import org.bukkit.block.Block;
import org.bukkit.event.entity.EntityExplodeEvent;
import net.ess3.api.IEssentials;
import org.bukkit.event.Listener;

public class SignEntityListener implements Listener
{
    private final transient IEssentials ess;
    
    public SignEntityListener(final IEssentials ess) {
        this.ess = ess;
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onSignEntityExplode(final EntityExplodeEvent event) {
        if (this.ess.getSettings().areSignsDisabled()) {
            event.getHandlers().unregister((Listener)this);
            return;
        }
        for (final Block block : event.blockList()) {
            if ((MaterialUtil.isSign(block.getType()) && EssentialsSign.isValidSign(this.ess, new EssentialsSign.BlockSign(block))) || EssentialsSign.checkIfBlockBreaksSigns(block)) {
                event.setCancelled(true);
                return;
            }
            for (final EssentialsSign sign : this.ess.getSettings().enabledSigns()) {
                if (sign.areHeavyEventRequired() && sign.getBlocks().contains(block.getType())) {
                    event.setCancelled(!sign.onBlockExplode(block, this.ess));
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onSignEntityChangeBlock(final EntityChangeBlockEvent event) {
        if (this.ess.getSettings().areSignsDisabled()) {
            event.getHandlers().unregister((Listener)this);
            return;
        }
        final Block block = event.getBlock();
        if ((MaterialUtil.isSign(block.getType()) && EssentialsSign.isValidSign(this.ess, new EssentialsSign.BlockSign(block))) || EssentialsSign.checkIfBlockBreaksSigns(block)) {
            event.setCancelled(true);
            return;
        }
        for (final EssentialsSign sign : this.ess.getSettings().enabledSigns()) {
            if (sign.areHeavyEventRequired() && sign.getBlocks().contains(block.getType()) && !sign.onBlockBreak(block, this.ess)) {
                event.setCancelled(true);
            }
        }
    }
}
