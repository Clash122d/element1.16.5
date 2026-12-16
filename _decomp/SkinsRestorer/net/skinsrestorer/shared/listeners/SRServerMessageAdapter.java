// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Map;
import java.util.Optional;
import java.io.IOException;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.utils.MessageProtocolUtil;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import net.skinsrestorer.shared.listeners.event.SRServerMessageEvent;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.api.SharedSkinApplier;
import net.skinsrestorer.shared.plugin.SRServerAdapter;

public final class SRServerMessageAdapter
{
    private final SRServerAdapter<?, ?> plugin;
    private final SharedSkinApplier<Object> skinApplier;
    private final SRLogger logger;
    
    public void handlePluginMessage(final SRServerMessageEvent event) {
        if (!event.getChannel().equals("sr:messagechannel")) {
            return;
        }
        final DataInputStream in = new DataInputStream(new ByteArrayInputStream(event.getData()));
        try {
            final String subChannel = in.readUTF();
            if (subChannel.equalsIgnoreCase("returnSkinsV3")) {
                final Optional<SRPlayer> player = this.plugin.getPlayer(in.readUTF());
                if (player.isPresent() ^ true) {
                    return;
                }
                final int page = in.readInt();
                final short len = in.readShort();
                final byte[] msgBytes = new byte[len];
                in.readFully(msgBytes);
                final Map<String, String> skinList = MessageProtocolUtil.convertToMap(msgBytes);
                this.plugin.openProxyGUI(player.get(), page, skinList);
            }
            else if (subChannel.equalsIgnoreCase("SkinUpdateV2")) {
                this.skinApplier.applySkin(event.getPlayer().getAs(Object.class), SkinProperty.of(in.readUTF(), in.readUTF()));
            }
        }
        catch (final IOException e) {
            this.logger.severe("Error while handling plugin message", e);
        }
    }
    
    @Inject
    public SRServerMessageAdapter(final SRServerAdapter<?, ?> plugin, final SharedSkinApplier<Object> skinApplier, final SRLogger logger) {
        this.plugin = plugin;
        this.skinApplier = skinApplier;
        this.logger = logger;
    }
}
