// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.List;
import org.bukkit.command.CommandSender;
import com.onarandombox.MultiverseCore.enums.AddProperties;
import com.onarandombox.MultiverseCore.enums.Action;
import java.util.Map;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import java.util.HashMap;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class ModifyCommand extends MultiverseCommand
{
    public ModifyCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Modify a World");
        this.setCommandUsage("/mv modify" + ChatColor.GREEN + " {set|add|remove|clear} ...");
        this.setArgRange(2, 3);
        this.addKey("mvm");
        this.addKey("mvmodify");
        this.addKey("mv modify");
        final Map<String, Boolean> children = new HashMap<String, Boolean>();
        children.put("multiverse.core.modify.add", true);
        children.put("multiverse.core.modify.modify", true);
        children.put("multiverse.core.modify.clear", true);
        children.put("multiverse.core.modify.remove", true);
        final Permission modify = new Permission("multiverse.core.modify", "Modify various aspects of worlds. It requires add/set/clear/remove. See the examples below", PermissionDefault.OP, (Map)children);
        this.addCommandExample(ChatColor.AQUA + "/mv modify set ?");
        this.addCommandExample(ChatColor.GREEN + "/mv modify add ?");
        this.addCommandExample(ChatColor.BLUE + "/mv modify clear ?");
        this.addCommandExample(ChatColor.RED + "/mv modify remove ?");
        this.setPermission(modify);
    }
    
    protected static boolean validateAction(final Action action, final String property) {
        if (action != Action.Set) {
            try {
                AddProperties.valueOf(property);
                return true;
            }
            catch (final IllegalArgumentException e) {
                return false;
            }
        }
        return false;
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
    }
}
