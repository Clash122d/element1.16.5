// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.commands.library.annotations.RootCommand;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.plugin.SRServerAdapter;
import net.skinsrestorer.shared.commands.library.annotations.CommandConditions;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.commands.library.annotations.CommandPermission;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.commands.library.annotations.Description;
import net.skinsrestorer.shared.commands.library.annotations.CommandNames;

@CommandNames({ "skins" })
@Description(Message.HELP_SKINS)
@CommandPermission(PermissionRegistry.SKINS)
@CommandConditions({ "cooldown" })
public class ServerGUICommand
{
    private final SRServerAdapter<?, ?> plugin;
    
    @RootCommand
    private void onDefault(final SRPlayer srPlayer) {
        srPlayer.sendMessage(Message.SKINSMENU_OPEN, new TagResolver[0]);
        this.plugin.openServerGUI(srPlayer, 0);
    }
    
    @Inject
    public ServerGUICommand(final SRServerAdapter<?, ?> plugin) {
        this.plugin = plugin;
    }
}
