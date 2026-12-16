// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.command;

import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.function.Function;
import net.skinsrestorer.shared.utils.ComponentHelper;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import org.bukkit.command.CommandSender;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import org.bukkit.help.HelpTopic;

public class SRHelpTopic extends HelpTopic
{
    private final SRBukkitCommand srbukkitCommand;
    private final WrapperBukkit wrapper;
    private final SkinsRestorerLocale locale;
    
    public boolean canSee(@NotNull final CommandSender player) {
        return this.srbukkitCommand.testPermissionSilent(player);
    }
    
    @NotNull
    public String getName() {
        return "/" + (Object)this.srbukkitCommand.getMeta().rootName();
    }
    
    @NotNull
    public String getShortText() {
        return ComponentHelper.convertJsonToLegacy(this.locale.getMessageRequired(this.locale.getDefaultForeign(), this.srbukkitCommand.getMeta().rootHelp().commandDescription(), new TagResolver[0]));
    }
    
    @NotNull
    public String getFullText(@NotNull final CommandSender forWho) {
        final SRCommandSender sender = this.wrapper.commandSender(forWho);
        return String.join("\n", (CharSequence[])this.srbukkitCommand.getExecutor().getManager().getHelpMessage(this.srbukkitCommand.getMeta().rootName(), sender).stream().map((Function<? super Object, ?>)ComponentHelper::convertJsonToLegacy).toArray(String[]::new));
    }
    
    public SRHelpTopic(final SRBukkitCommand srbukkitCommand, final WrapperBukkit wrapper, final SkinsRestorerLocale locale) {
        this.srbukkitCommand = srbukkitCommand;
        this.wrapper = wrapper;
        this.locale = locale;
    }
}
