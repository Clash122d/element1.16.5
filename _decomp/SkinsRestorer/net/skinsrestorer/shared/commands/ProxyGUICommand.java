// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.commands.library.annotations.RootCommand;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.plugin.SRProxyPlugin;
import net.skinsrestorer.shared.storage.SkinStorageImpl;
import net.skinsrestorer.shared.commands.library.annotations.CommandConditions;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.commands.library.annotations.CommandPermission;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.commands.library.annotations.Description;
import net.skinsrestorer.shared.commands.library.annotations.CommandNames;

@CommandNames({ "skins" })
@Description(Message.HELP_SKINS)
@CommandPermission(PermissionRegistry.SKINS)
@CommandConditions({ "cooldown", "allowed-server" })
public final class ProxyGUICommand
{
    private final SkinStorageImpl skinStorage;
    private final SRProxyPlugin proxyPlugin;
    
    @RootCommand
    private void onDefault(final SRPlayer player) {
        if (player instanceof SRProxyPlayer) {
            final SRProxyPlayer proxyPlayer = (SRProxyPlayer)player;
            player.sendMessage(Message.SKINSMENU_OPEN, new TagResolver[0]);
            proxyPlayer.sendPage(0, this.skinStorage.getGUISkins(0));
            return;
        }
        throw new IllegalStateException("Player is not a proxy player");
    }
    
    @Inject
    public ProxyGUICommand(final SkinStorageImpl skinStorage, final SRProxyPlugin proxyPlugin) {
        this.skinStorage = skinStorage;
        this.proxyPlugin = proxyPlugin;
    }
}
