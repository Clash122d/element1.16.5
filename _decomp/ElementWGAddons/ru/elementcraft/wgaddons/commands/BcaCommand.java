// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import java.util.Iterator;
import java.util.Collection;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.Joiner;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "bca")
@Permission({ "bca.broadcast" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010	\u001a\u00020
                                                   2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006""" }, d2 = { "Lru/elementcraft/wgaddons/commands/BcaCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "bca", "", "sender", "Lorg/bukkit/command/CommandSender;", "text", "", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        BcaCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BcaCommand.kt
                        ru/elementcraft/wgaddons/commands/BcaCommand
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,33:1
                        1863#2,2:34
                        *S KotlinDebug
                        *F
                        + 1 BcaCommand.kt
                        ru/elementcraft/wgaddons/commands/BcaCommand
                        *L
                        23#1:34,2
                        *E
                        """ })
public final class BcaCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public BcaCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.configurationProvider = configurationProvider;
    }
    
    @Execute
    public final void bca(@NotNull final CommandSender sender, @Joiner @NotNull final String text) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)text, "text");
        final Collection onlinePlayers = Bukkit.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player player = (Player)element$iv;
            final int n = 0;
            player.sendMessage(ExtensionsKt.parseMiniMessage$default(((Configuration)this.configurationProvider.get()).getBcaFormat(), new TagResolver[] { (TagResolver)Placeholder.unparsed("sender", sender.getName()), (TagResolver)Placeholder.unparsed("text", text) }, (MiniMessage)null, 2, (Object)null));
        }
    }
}
