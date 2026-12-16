// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import java.util.ArrayList;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.TabExecutor;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Listener;
import me.neznamy.tab.shared.packets.PacketBuilder;
import me.neznamy.tab.shared.Platform;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;
import net.md_5.bungee.api.ProxyServer;
import me.neznamy.tab.shared.features.PluginMessageHandler;
import net.md_5.bungee.api.plugin.Plugin;

public class Main extends Plugin
{
    public static PluginMessageHandler plm;
    
    public void onEnable() {
        if (!this.isVersionSupported()) {
            ProxyServer.getInstance().getConsole().sendMessage("§c[TAB] The plugin requires BungeeCord build #1330 and up to work. Get it at https://ci.md-5.net/job/BungeeCord/");
            return;
        }
        ProtocolVersion.SERVER_VERSION = ProtocolVersion.values()[1];
        TAB.setInstance(new TAB(new BungeePlatform(this), new BungeePacketBuilder()));
        this.getProxy().getPluginManager().registerListener((Plugin)this, (Listener)new BungeeEventListener());
        if (this.getProxy().getPluginManager().getPlugin("PremiumVanish") != null) {
            this.getProxy().getPluginManager().registerListener((Plugin)this, (Listener)new PremiumVanishListener());
        }
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new BTABCommand());
        Main.plm = new BungeePluginMessageHandler(this);
        TAB.getInstance().load();
        new BungeeMetrics(this);
    }
    
    private boolean isVersionSupported() {
        try {
            Class.forName("net.md_5.bungee.protocol.packet.ScoreboardObjective$HealthDisplay");
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    public void onDisable() {
        TAB.getInstance().unload();
    }
    
    public class BTABCommand extends Command implements TabExecutor
    {
        public BTABCommand() {
            super("btab", (String)null, new String[0]);
        }
        
        public void execute(final CommandSender sender, final String[] args) {
            if (TAB.getInstance().isDisabled()) {
                for (final String message : TAB.getInstance().disabledCommand.execute(args, sender.hasPermission("tab.reload"), sender.hasPermission("tab.admin"))) {
                    sender.sendMessage(TAB.getInstance().getPlaceholderManager().color(message));
                }
            }
            else {
                TAB.getInstance().command.execute((sender instanceof ProxiedPlayer) ? TAB.getInstance().getPlayer(((ProxiedPlayer)sender).getUniqueId()) : null, args);
            }
        }
        
        public Iterable<String> onTabComplete(final CommandSender sender, final String[] args) {
            if (TAB.getInstance().isDisabled()) {
                return new ArrayList<String>();
            }
            return TAB.getInstance().command.complete((sender instanceof ProxiedPlayer) ? TAB.getInstance().getPlayer(((ProxiedPlayer)sender).getUniqueId()) : null, args);
        }
    }
}
