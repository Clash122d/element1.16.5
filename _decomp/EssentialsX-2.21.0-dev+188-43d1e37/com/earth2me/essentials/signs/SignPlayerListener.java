// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import com.earth2me.essentials.utils.MaterialUtil;
import java.util.logging.Level;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import net.ess3.api.IEssentials;
import org.bukkit.event.Listener;

public class SignPlayerListener implements Listener
{
    private final transient IEssentials ess;
    
    public SignPlayerListener(final IEssentials ess) {
        this.ess = ess;
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void onSignPlayerInteract(final PlayerInteractEvent event) {
        if (this.ess.getSettings().areSignsDisabled()) {
            event.getHandlers().unregister((Listener)this);
            return;
        }
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.RIGHT_CLICK_AIR) {
            return;
        }
        Block block;
        if (event.isCancelled() && event.getAction() == Action.RIGHT_CLICK_AIR) {
            Block targetBlock = null;
            try {
                targetBlock = this.ess.getUser(event.getPlayer()).getTargetBlock(5);
            }
            catch (final IllegalStateException ex) {
                if (this.ess.getSettings().isDebug()) {
                    this.ess.getLogger().log(Level.WARNING, ex.getMessage(), ex);
                }
            }
            block = targetBlock;
        }
        else {
            block = event.getClickedBlock();
        }
        if (block == null) {
            return;
        }
        final Material mat = block.getType();
        if (MaterialUtil.isSign(mat)) {
            final String csign = ((Sign)block.getState()).getLine(0);
            for (final EssentialsSign sign : this.ess.getSettings().enabledSigns()) {
                if (csign.equalsIgnoreCase(sign.getSuccessName(this.ess))) {
                    sign.onSignInteract(block, event.getPlayer(), this.ess);
                    event.setCancelled(true);
                }
            }
        }
        else {
            for (final EssentialsSign sign2 : this.ess.getSettings().enabledSigns()) {
                if (sign2.areHeavyEventRequired() && sign2.getBlocks().contains(block.getType()) && !sign2.onBlockInteract(block, event.getPlayer(), this.ess)) {
                    event.setCancelled(true);
                }
            }
        }
    }
}
