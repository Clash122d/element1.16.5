// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.commands;

import dev.norska.uar.perms.UARPerm;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import dev.norska.uar.UltimateAutoRestart;
import org.bukkit.command.TabCompleter;

public class UARTabComplete implements TabCompleter
{
    private final UltimateAutoRestart main;
    private final List<String> a1;
    private final List<String> a1premium;
    private final List<String> a2;
    private final List<String> a2a;
    
    public UARTabComplete(final UltimateAutoRestart main) {
        this.a1 = new ArrayList<String>(Arrays.asList("help", "now", "time", "version", "reload", "stop", "debug", "delay"));
        this.a1premium = new ArrayList<String>(Arrays.asList("help", "now", "time", "version", "reload", "stop", "license", "debug", "delay", "debuginfo"));
        this.a2 = new ArrayList<String>(Collections.singletonList("interval"));
        this.a2a = new ArrayList<String>(Collections.singletonList("webhooks"));
        this.main = main;
    }
    
    public List<String> onTabComplete(@NotNull final CommandSender cms, final Command cmd, @NotNull final String label, final String[] args) {
        if (cmd.getName().equalsIgnoreCase("ultimateautorestart") || this.main.getNUtils().getAliases().contains(cmd.getName().toLowerCase())) {
            if (!cms.hasPermission((String)this.main.getPermHandler().getPermMap().get(UARPerm.ADMIN))) {
                return null;
            }
            if (args.length == 1) {
                if (UltimateAutoRestart.premium) {
                    return this.a1premium;
                }
                return this.a1;
            }
            else {
                if (args.length == 2 && (args[0].equalsIgnoreCase("now") || args[0].equalsIgnoreCase("delay"))) {
                    return this.a2;
                }
                if (args.length == 2 && args[0].equalsIgnoreCase("debug")) {
                    return this.a2a;
                }
            }
        }
        return null;
    }
}
