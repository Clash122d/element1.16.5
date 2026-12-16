// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.command.CommandManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.identity.Identity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.Command;
import me.neznamy.tab.shared.packets.PacketBuilder;
import me.neznamy.tab.shared.Platform;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.injector.VelocityPacketRegistry;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.google.inject.Inject;
import me.neznamy.tab.shared.features.PluginMessageHandler;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(id = "tab", name = "TAB", version = "2.8.11-pre3", description = "An all-in-one solution that works", authors = { "NEZNAMY" })
public class Main
{
    public ProxyServer server;
    public static PluginMessageHandler plm;
    
    @Inject
    public Main(final ProxyServer server) {
        this.server = server;
    }
    
    @Subscribe
    public void onProxyInitialization(final ProxyInitializeEvent event) {
        if (!this.isVersionSupported()) {
            System.out.println("§c[TAB] The plugin requires Velocity 1.1.0 and up to work. Get it at https://velocitypowered.com/downloads");
            return;
        }
        if (!new VelocityPacketRegistry().registerPackets()) {
            System.out.println("§c[TAB] Your velocity version is way too new for this plugin version. Update the plugin or downgrade Velocity.");
            return;
        }
        ProtocolVersion.SERVER_VERSION = ProtocolVersion.values()[1];
        TAB.setInstance(new TAB(new VelocityPlatform(this.server), new VelocityPacketBuilder()));
        this.server.getEventManager().register((Object)this, (Object)new VelocityEventListener());
        final CommandManager cmd = this.server.getCommandManager();
        cmd.register(cmd.metaBuilder("btab").build(), (Command)new Command() {
            public void execute(final CommandSource sender, final String[] args) {
                if (TAB.getInstance().isDisabled()) {
                    for (final String message : TAB.getInstance().disabledCommand.execute(args, sender.hasPermission("tab.reload"), sender.hasPermission("tab.admin"))) {
                        sender.sendMessage(Identity.nil(), (Component)Component.text(TAB.getInstance().getPlaceholderManager().color(message)));
                    }
                }
                else {
                    TAB.getInstance().command.execute((sender instanceof Player) ? TAB.getInstance().getPlayer(((Player)sender).getUniqueId()) : null, args);
                }
            }
            
            public List<String> suggest(final CommandSource sender, final String[] args) {
                if (TAB.getInstance().isDisabled()) {
                    return new ArrayList<String>();
                }
                return TAB.getInstance().command.complete((sender instanceof Player) ? TAB.getInstance().getPlayer(((Player)sender).getUniqueId()) : null, args);
            }
        });
        Main.plm = new VelocityPluginMessageHandler(this);
        TAB.getInstance().load();
    }
    
    private boolean isVersionSupported() {
        try {
            Class.forName("org.yaml.snakeyaml.Yaml");
            Class.forName("net.kyori.adventure.identity.Identity");
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    @Subscribe
    public void onProxyInitialization(final ProxyShutdownEvent event) {
        TAB.getInstance().unload();
    }
}
