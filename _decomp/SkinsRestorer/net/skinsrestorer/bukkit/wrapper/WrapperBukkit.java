// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.wrapper;

import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.bukkit.SRBukkitAdapter;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.subjects.SRServerPlayer;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import net.skinsrestorer.shared.subjects.SRSubjectWrapper;

public class WrapperBukkit implements SRSubjectWrapper<CommandSender, Player, SRServerPlayer>
{
    private final SettingsManager settings;
    private final SkinsRestorerLocale locale;
    private final SRBukkitAdapter adapter;
    
    @Override
    public SRCommandSender commandSender(final CommandSender sender) {
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            return this.player(player);
        }
        return ((WrapperCommandSender.WrapperCommandSenderBuilder)((AbstractSRCommandSender.AbstractSRCommandSenderBuilder<C, WrapperCommandSender.WrapperCommandSenderBuilder>)WrapperCommandSender.builder().sender(sender)).locale(this.locale).settings(this.settings)).adapter(this.adapter).build();
    }
    
    @Override
    public SRServerPlayer player(final Player player) {
        return ((WrapperPlayer.WrapperPlayerBuilder)((WrapperPlayer.WrapperPlayerBuilder)((WrapperCommandSender.WrapperCommandSenderBuilder<C, WrapperPlayer.WrapperPlayerBuilder<C, WrapperPlayer.WrapperPlayerBuilder>>)WrapperPlayer.builder().player(player)).sender((CommandSender)player).locale(this.locale).settings(this.settings)).adapter(this.adapter)).build();
    }
    
    @Inject
    public WrapperBukkit(final SettingsManager settings, final SkinsRestorerLocale locale, final SRBukkitAdapter adapter) {
        this.settings = settings;
        this.locale = locale;
        this.adapter = adapter;
    }
}
