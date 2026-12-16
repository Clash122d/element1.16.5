// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.utils.SRHelpers;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.listeners.event.SRServerConnectedEvent;
import net.skinsrestorer.shared.update.UpdateCheckInit;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.plugin.SRPlugin;

public final class AdminInfoListenerAdapter
{
    private final SRPlugin plugin;
    private final SRPlatformAdapter<?, ?> adapter;
    private final UpdateCheckInit updateCheckInit;
    
    public void handleConnect(final SRServerConnectedEvent event) {
        final SRPlayer player = event.getPlayer();
        this.adapter.runAsync(() -> {
            if (this.plugin.isOutdated() && (this.updateCheckInit.getDownloader().isPresent() ^ true) && player.hasPermission(PermissionRegistry.SR)) {
                player.sendMessage(Message.OUTDATED, Placeholder.parsed("platform", this.adapter.getPlatform().getPlatformDescription()));
            }
            final int version = SRHelpers.getJavaVersion();
            if (version < 17 && player.hasPermission(PermissionRegistry.SR)) {
                player.sendMessage(Message.UNSUPPORTED_JAVA, Placeholder.parsed("version", String.valueOf(version)), Placeholder.parsed("platform", this.adapter.getPlatform().getPlatformDescription()));
            }
        });
    }
    
    @Inject
    public AdminInfoListenerAdapter(final SRPlugin plugin, final SRPlatformAdapter<?, ?> adapter, final UpdateCheckInit updateCheckInit) {
        this.plugin = plugin;
        this.adapter = adapter;
        this.updateCheckInit = updateCheckInit;
    }
}
