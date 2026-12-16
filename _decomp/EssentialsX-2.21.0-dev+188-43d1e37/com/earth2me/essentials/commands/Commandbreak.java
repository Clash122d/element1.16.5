// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.block.Block;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockBreakEvent;
import net.ess3.api.TranslatableException;
import org.bukkit.Material;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandbreak extends EssentialsCommand
{
    public Commandbreak() {
        super("break");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final Block block = user.getTargetBlock(20);
        if (block.getType() == Material.AIR) {
            throw new NoChargeException();
        }
        if (block.getType() == Material.BEDROCK && !user.isAuthorized("essentials.break.bedrock")) {
            throw new TranslatableException("noBreakBedrock", new Object[0]);
        }
        final BlockBreakEvent event = new BlockBreakEvent(block, user.getBase());
        server.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            throw new NoChargeException();
        }
        block.setType(Material.AIR);
    }
}
