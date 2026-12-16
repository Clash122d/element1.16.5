// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.Collection;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.cwcode.commands.Argument;

public class OnlinePlayerWithPermissionArg extends Argument
{
    String permission;
    String argumentName;
    
    public OnlinePlayerWithPermissionArg(final String permission) {
        this.argumentName = null;
        this.permission = permission;
    }
    
    public OnlinePlayerWithPermissionArg(final String permission, final String argumentName) {
        this.argumentName = null;
        this.permission = permission;
        this.argumentName = permission;
    }
    
    @Override
    public boolean valid(final String raw) {
        final Player player = Bukkit.getPlayer(raw);
        return (player != null && player.hasPermission(this.permission)) || (player.isOp() && this.permission.equals("*"));
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        final List<String> list = new ArrayList<String>();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (player.hasPermission(this.permission)) {
                list.add(player.getName());
            }
        }
        return list;
    }
    
    @Override
    public String argumentName() {
        return (this.argumentName == null) ? CommandsAPI.l10n.get("argument.onlinePlayerWithPermission.name", this.permission) : this.argumentName;
    }
    
    @Override
    public Object map() {
        return Bukkit.getPlayer(this.raw);
    }
}
