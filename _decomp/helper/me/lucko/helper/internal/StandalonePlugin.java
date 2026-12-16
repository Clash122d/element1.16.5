// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.internal;

import me.lucko.helper.command.CommandInterruptException;
import me.lucko.helper.command.context.CommandContext;
import me.lucko.helper.utils.Players;
import java.util.function.Function;
import java.util.Comparator;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.Commands;
import me.lucko.helper.plugin.ExtendedJavaPlugin;

@HelperImplementationPlugin
public final class StandalonePlugin extends ExtendedJavaPlugin
{
    public StandalonePlugin() {
        this.getLogger().info("Initialized helper v" + this.getDescription().getVersion());
    }
    
    @Override
    protected void enable() {
        if (this.getConfig().getBoolean("info-command", true)) {
            Commands.create().handler(c -> LoaderUtils.getHelperImplementationPlugins().stream().sorted(Comparator.comparing((Function<? super Object, ? extends Comparable>)Plugin::getName)).forEach(pl -> Players.msg(c.sender(), "&7[&6helper&7] &7Running &6" + pl.getName() + " v" + pl.getDescription().getVersion() + "&7."))).register("helper");
        }
    }
}
