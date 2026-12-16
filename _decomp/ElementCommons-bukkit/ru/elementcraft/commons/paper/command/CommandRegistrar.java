// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.command;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.Schematic;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.World;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitOfflinePlayerArgument;
import org.bukkit.OfflinePlayer;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitOnlyPlayerContextual;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.command.argument.LocalOfflinePlayerArgument;
import ru.elementcraft.commons.paper.command.argument.WorldArgument;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000f\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "worldArgument", "Lru/elementcraft/commons/paper/command/argument/WorldArgument;", "localOfflinePlayerArgument", "Lru/elementcraft/commons/paper/command/argument/LocalOfflinePlayerArgument;", "<init>", "(Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/paper/command/argument/WorldArgument;Lru/elementcraft/commons/paper/command/argument/LocalOfflinePlayerArgument;)V", "config", "getConfig", "()Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "builder", "Lru/elementcraft/commons/__libraries__/litecommands/LiteCommandsBuilder;", "Lorg/bukkit/command/CommandSender;", "translateUsage", "Lnet/kyori/adventure/text/ComponentLike;", "invocation", "Lru/elementcraft/commons/__libraries__/litecommands/command/LiteInvocation;", "schematic", "Lru/elementcraft/commons/__libraries__/litecommands/schematic/Schematic;", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        CommandRegistar.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CommandRegistar.kt
                        ru/elementcraft/commons/paper/command/CommandRegistrar
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,75:1
                        1#2:76
                        *E
                        """ })
public final class CommandRegistrar
{
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<PaperCommonsConfiguration> configurationProvider;
    @NotNull
    private final WorldArgument worldArgument;
    @NotNull
    private final LocalOfflinePlayerArgument localOfflinePlayerArgument;
    
    @Inject
    public CommandRegistrar(@NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<PaperCommonsConfiguration> configurationProvider, @NotNull final WorldArgument worldArgument, @NotNull final LocalOfflinePlayerArgument localOfflinePlayerArgument) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(worldArgument, "worldArgument");
        Intrinsics.checkNotNullParameter(localOfflinePlayerArgument, "localOfflinePlayerArgument");
        this.server = server;
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
        this.worldArgument = worldArgument;
        this.localOfflinePlayerArgument = localOfflinePlayerArgument;
    }
    
    private final PaperCommonsConfiguration getConfig() {
        return this.configurationProvider.get();
    }
    
    @NotNull
    public final LiteCommandsBuilder<CommandSender> builder() {
        final LiteCommandsBuilder<CommandSender> invalidUsageHandler = LiteBukkitFactory.builder(this.server, this.plugin.getName()).contextualBind(Player.class, new BukkitOnlyPlayerContextual<Object>(this.getConfig().getCommandHandler().getMessages().getPlayersOnly())).argument(LocalOfflinePlayer.class, this.localOfflinePlayerArgument).argument(Player.class, (OneArgument<Player>)new BukkitPlayerArgument<Object>(this.server, this.getConfig().getCommandHandler().getMessages().getPlayerNotFound())).argument(OfflinePlayer.class, (OneArgument<OfflinePlayer>)new BukkitOfflinePlayerArgument<Object>(this.server, this.getConfig().getCommandHandler().getMessages().getOfflinePlayerNotFound())).argument(World.class, this.worldArgument).resultHandler(ComponentLike.class, CommandRegistrar::builder$lambda$0).permissionHandler(CommandRegistrar::builder$lambda$1).invalidUsageHandler(CommandRegistrar::builder$lambda$4);
        Intrinsics.checkNotNullExpressionValue(invalidUsageHandler, "invalidUsageHandler(...)");
        return invalidUsageHandler;
    }
    
    private final ComponentLike translateUsage(final LiteInvocation invocation, final Schematic schematic) {
        final List<String> schematics = schematic.getSchematics();
        Intrinsics.checkNotNullExpressionValue(schematics, "getSchematics(...)");
        final ComponentWrapper schematicTranslation = (ComponentWrapper)SequencesKt___SequencesKt.firstOrNull((Sequence<?>)SequencesKt___SequencesKt.mapNotNull((Sequence<?>)CollectionsKt___CollectionsKt.asSequence((Iterable<?>)schematics), (Function1<? super Object, ?>)CommandRegistrar::translateUsage$lambda$5));
        if (schematicTranslation != null) {
            return schematicTranslation;
        }
        return this.getConfig().getCommandHandler().getMessages().getUsages().get(invocation.name());
    }
    
    private static final void builder$lambda$0(final CommandSender sender, final LiteInvocation <unused var>, final ComponentLike component) {
        sender.sendMessage(component);
    }
    
    private static final void builder$lambda$1(final CommandRegistrar this$0, final CommandSender sender, final LiteInvocation <unused var>, final RequiredPermissions <unused var>) {
        sender.sendMessage((ComponentLike)this$0.getConfig().getCommandHandler().getMessages().getNoPermission());
    }
    
    private static final void builder$lambda$4(final CommandRegistrar this$0, final CommandSender sender, final LiteInvocation invocation, final Schematic schematic) {
        Intrinsics.checkNotNull(invocation);
        Intrinsics.checkNotNull(schematic);
        final ComponentLike translateUsage = this$0.translateUsage(invocation, schematic);
        if (translateUsage != null) {
            final ComponentLike it = translateUsage;
            final int n = 0;
            sender.sendMessage(it);
        }
        else {
            final CommandRegistrar $this$builder_u24lambda_u244_u24lambda_u243 = this$0;
            final int n2 = 0;
            if (sender.hasPermission("elementcommons.debug.commands_usage")) {
                sender.sendMessage("usage key '" + invocation.name());
                sender.sendMessage("usage schematics '" + schematic.getSchematics());
            }
            sender.sendMessage(schematic.first());
        }
    }
    
    private static final ComponentWrapper translateUsage$lambda$5(final CommandRegistrar this$0, final String it) {
        return this$0.getConfig().getCommandHandler().getMessages().getSchematicTranslations().get(it);
    }
}
