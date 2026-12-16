// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import net.essentialsx.api.v2.events.WarpModifyEvent;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;

public class Commanddelwarp extends EssentialsCommand
{
    public Commanddelwarp() {
        super("delwarp");
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            throw new NotEnoughArgumentsException();
        }
        if (!this.ess.getWarps().isWarp(args[0])) {
            throw new TranslatableException("warpNotExist", new Object[0]);
        }
        Location location;
        try {
            location = this.ess.getWarps().getWarp(args[0]);
        }
        catch (final Exception ignored) {
            location = null;
        }
        final WarpModifyEvent event = new WarpModifyEvent(sender.getUser(), args[0], location, null, WarpModifyEvent.WarpModifyCause.DELETE);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        this.ess.getWarps().removeWarp(args[0]);
        sender.sendTl("deleteWarp", args[0]);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return new ArrayList<String>(this.ess.getWarps().getList());
        }
        return Collections.emptyList();
    }
}
