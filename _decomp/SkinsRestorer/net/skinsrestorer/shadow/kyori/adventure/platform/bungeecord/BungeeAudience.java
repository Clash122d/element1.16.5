// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.platform.bungeecord;

import java.util.function.Supplier;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetAudienceProvider;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.Facet;
import java.util.Collection;
import net.md_5.bungee.api.CommandSender;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetAudience;

final class BungeeAudience extends FacetAudience<CommandSender>
{
    private static final Collection<Facet.Chat<? extends CommandSender, ?>> CHAT;
    private static final Collection<Facet.ActionBar<ProxiedPlayer, ?>> ACTION_BAR;
    private static final Collection<Facet.Title<ProxiedPlayer, ?, ?, ?>> TITLE;
    private static final Collection<Facet.BossBar.Builder<ProxiedPlayer, ? extends Facet.BossBar<ProxiedPlayer>>> BOSS_BAR;
    private static final Collection<Facet.TabList<ProxiedPlayer, ?>> TAB_LIST;
    private static final Collection<Facet.Pointers<? extends CommandSender>> POINTERS;
    
    BungeeAudience(@NotNull final BungeeAudiencesImpl provider, @NotNull final Collection<? extends CommandSender> viewers) {
        super(provider, viewers, BungeeAudience.CHAT, BungeeAudience.ACTION_BAR, BungeeAudience.TITLE, null, null, null, BungeeAudience.BOSS_BAR, BungeeAudience.TAB_LIST, BungeeAudience.POINTERS);
    }
    
    static {
        CHAT = Facet.of(BungeeFacet.ChatPlayerSenderId::new, BungeeFacet.ChatPlayer::new, BungeeFacet.ChatConsole::new);
        ACTION_BAR = Facet.of(BungeeFacet.ActionBar::new);
        TITLE = Facet.of(BungeeFacet.Title::new);
        BOSS_BAR = Facet.of(BungeeFacet.BossBar.Builder::new);
        TAB_LIST = Facet.of(BungeeFacet.TabList::new);
        POINTERS = Facet.of(BungeeFacet.CommandSenderPointers::new, BungeeFacet.PlayerPointers::new);
    }
}
