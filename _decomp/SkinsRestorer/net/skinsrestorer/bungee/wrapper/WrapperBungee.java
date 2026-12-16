// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.wrapper;

import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.bungee.SRBungeeAdapter;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.CommandSender;
import net.skinsrestorer.shared.subjects.SRSubjectWrapper;

public class WrapperBungee implements SRSubjectWrapper<CommandSender, ProxiedPlayer, SRProxyPlayer>
{
    private final SettingsManager settings;
    private final SkinsRestorerLocale locale;
    private final SRBungeeAdapter adapter;
    
    @Override
    public SRCommandSender commandSender(final CommandSender sender) {
        if (sender instanceof ProxiedPlayer) {
            final ProxiedPlayer player = (ProxiedPlayer)sender;
            return this.player(player);
        }
        return ((WrapperCommandSender.WrapperCommandSenderBuilder)((AbstractSRCommandSender.AbstractSRCommandSenderBuilder<C, WrapperCommandSender.WrapperCommandSenderBuilder>)WrapperCommandSender.builder().sender(sender)).locale(this.locale).settings(this.settings)).adapter(this.adapter).build();
    }
    
    @Override
    public SRProxyPlayer player(final ProxiedPlayer player) {
        return ((WrapperPlayer.WrapperPlayerBuilder)((WrapperPlayer.WrapperPlayerBuilder)((WrapperCommandSender.WrapperCommandSenderBuilder<C, WrapperPlayer.WrapperPlayerBuilder<C, WrapperPlayer.WrapperPlayerBuilder>>)WrapperPlayer.builder().player(player)).sender((CommandSender)player).locale(this.locale).settings(this.settings)).adapter(this.adapter)).build();
    }
    
    @Inject
    public WrapperBungee(final SettingsManager settings, final SkinsRestorerLocale locale, final SRBungeeAdapter adapter) {
        this.settings = settings;
        this.locale = locale;
        this.adapter = adapter;
    }
}
