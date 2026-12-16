// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.wrapper;

import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.command.CommandSource;
import net.skinsrestorer.shared.subjects.SRSubjectWrapper;

public class WrapperVelocity implements SRSubjectWrapper<CommandSource, Player, SRProxyPlayer>
{
    private final SettingsManager settings;
    private final SkinsRestorerLocale locale;
    
    @Override
    public SRCommandSender commandSender(final CommandSource sender) {
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            return this.player(player);
        }
        return ((WrapperCommandSender.WrapperCommandSenderBuilder)((AbstractSRCommandSender.AbstractSRCommandSenderBuilder<AbstractSRCommandSender, WrapperCommandSender.WrapperCommandSenderBuilder<AbstractSRCommandSender, WrapperCommandSender.WrapperCommandSenderBuilder<SRCommandSender, B>>>)WrapperCommandSender.builder().sender(sender)).locale(this.locale).settings(this.settings)).build();
    }
    
    @Override
    public SRProxyPlayer player(final Player player) {
        return ((WrapperPlayer.WrapperPlayerBuilder)((WrapperCommandSender.WrapperCommandSenderBuilder<C, WrapperPlayer.WrapperPlayerBuilder<C, WrapperPlayer.WrapperPlayerBuilder>>)WrapperPlayer.builder().player(player)).sender((CommandSource)player).locale(this.locale).settings(this.settings)).build();
    }
    
    @Inject
    public WrapperVelocity(final SettingsManager settings, final SkinsRestorerLocale locale) {
        this.settings = settings;
        this.locale = locale;
    }
}
