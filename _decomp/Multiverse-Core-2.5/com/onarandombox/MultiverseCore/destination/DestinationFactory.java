// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.destination;

import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.utils.PermissionTools;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Iterator;
import java.util.List;
import com.onarandombox.MultiverseCore.commands.TeleportCommand;
import java.util.HashMap;
import com.pneumaticraft.commandhandler.multiverse.Command;
import com.onarandombox.MultiverseCore.api.MVDestination;
import java.util.Map;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class DestinationFactory
{
    private MultiverseCore plugin;
    private Map<String, Class<? extends MVDestination>> destList;
    private Command teleportCommand;
    
    public DestinationFactory(final MultiverseCore plugin) {
        this.plugin = plugin;
        this.destList = new HashMap<String, Class<? extends MVDestination>>();
        final List<Command> cmds = this.plugin.getCommandHandler().getAllCommands();
        for (final Command c : cmds) {
            if (c instanceof TeleportCommand) {
                this.teleportCommand = c;
            }
        }
    }
    
    public MVDestination getDestination(final String destination) {
        String idenChar = "";
        if (destination.split(":").length > 1) {
            idenChar = destination.split(":")[0];
        }
        if (this.destList.containsKey(idenChar)) {
            final Class<? extends MVDestination> myClass = this.destList.get(idenChar);
            try {
                final MVDestination mydest = (MVDestination)myClass.newInstance();
                if (!mydest.isThisType(this.plugin, destination)) {
                    return new InvalidDestination();
                }
                mydest.setDestination(this.plugin, destination);
                return mydest;
            }
            catch (final InstantiationException ex) {}
            catch (final IllegalAccessException ex2) {}
        }
        return new InvalidDestination();
    }
    
    public boolean registerDestinationType(final Class<? extends MVDestination> c, String identifier) {
        if (this.destList.containsKey(identifier)) {
            return false;
        }
        this.destList.put(identifier, c);
        if (identifier.equals("")) {
            identifier = "w";
        }
        Permission self = this.plugin.getServer().getPluginManager().getPermission("multiverse.teleport.self." + identifier);
        Permission other = this.plugin.getServer().getPluginManager().getPermission("multiverse.teleport.other." + identifier);
        final PermissionTools pt = new PermissionTools(this.plugin);
        if (self == null) {
            self = new Permission("multiverse.teleport.self." + identifier, "Permission to teleport yourself for the " + identifier + " destination.", PermissionDefault.OP);
            this.plugin.getServer().getPluginManager().addPermission(self);
            pt.addToParentPerms("multiverse.teleport.self." + identifier);
        }
        if (other == null) {
            other = new Permission("multiverse.teleport.other." + identifier, "Permission to teleport others for the " + identifier + " destination.", PermissionDefault.OP);
            this.plugin.getServer().getPluginManager().addPermission(other);
            pt.addToParentPerms("multiverse.teleport.other." + identifier);
        }
        this.teleportCommand.addAdditonalPermission(self);
        this.teleportCommand.addAdditonalPermission(other);
        return true;
    }
}
