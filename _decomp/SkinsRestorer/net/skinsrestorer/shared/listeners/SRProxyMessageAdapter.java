// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Optional;
import java.io.IOException;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import net.skinsrestorer.shared.listeners.event.SRProxyMessageEvent;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.commands.library.CommandManager;
import net.skinsrestorer.shared.plugin.SRProxyAdapter;
import net.skinsrestorer.shared.storage.SkinStorageImpl;

public final class SRProxyMessageAdapter
{
    private final SkinStorageImpl skinStorage;
    private final SRProxyAdapter<?, ?> plugin;
    private final CommandManager<SRCommandSender> commandManager;
    private final SRLogger logger;
    
    public void handlePluginMessage(final SRProxyMessageEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (!event.getChannel().equals("sr:messagechannel")) {
            return;
        }
        if (!event.isServerConnection()) {
            event.setCancelled(true);
            return;
        }
        final DataInputStream in = new DataInputStream(new ByteArrayInputStream(event.getData()));
        try {
            final String subChannel = in.readUTF();
            final Optional<SRProxyPlayer> optional = this.plugin.getPlayer(in.readUTF());
            if (optional.isPresent() ^ true) {
                return;
            }
            final SRProxyPlayer player = optional.get();
            final String s = subChannel;
            switch (s) {
                case "getSkins": {
                    final int page = Math.min(in.readInt(), 999);
                    player.sendPage(page, this.skinStorage.getGUISkins(page * 36));
                    break;
                }
                case "clearSkin": {
                    this.commandManager.executeCommand(player, "skin clear");
                    break;
                }
                case "setSkin": {
                    final String skin = in.readUTF();
                    this.commandManager.executeCommand(player, String.format("skin set %s", skin));
                    break;
                }
            }
        }
        catch (final IOException e) {
            this.logger.severe("Error while handling plugin message", e);
        }
    }
    
    @Inject
    public SRProxyMessageAdapter(final SkinStorageImpl skinStorage, final SRProxyAdapter<?, ?> plugin, final CommandManager<SRCommandSender> commandManager, final SRLogger logger) {
        this.skinStorage = skinStorage;
        this.plugin = plugin;
        this.commandManager = commandManager;
        this.logger = logger;
    }
}
