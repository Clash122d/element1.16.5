// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.commands;

import kotlin.jvm.functions.Function2;
import net.luckperms.api.model.user.User;
import java.util.UUID;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Iterator;
import net.luckperms.api.model.user.UserManager;
import ru.elementcraft.commons.paper.ExtensionsKt;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.storage.BendingPlayerEntity;
import java.util.logging.Level;
import kotlin.Unit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import java.util.function.BiConsumer;
import com.projectkorra.projectkorra.storage.DBConnection;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import net.luckperms.api.LuckPerms;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "wgaddons")
@Permission({ "wgaddons.command" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000b
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/wgaddons/commands/WgAddonsCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "luckPerms", "Lnet/luckperms/api/LuckPerms;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Lnet/luckperms/api/LuckPerms;)V", "reload", "", "sender", "Lorg/bukkit/command/CommandSender;", "massCleanupElementsWithoutGroups", "onlyScan", "", "element-wg-addons" })
public final class WgAddonsCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final LuckPerms luckPerms;
    
    @Inject
    public WgAddonsCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin, @NotNull final LuckPerms luckPerms) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)luckPerms, "luckPerms");
        this.configurationProvider = configurationProvider;
        this.plugin = plugin;
        this.luckPerms = luckPerms;
    }
    
    @Execute(route = "reload")
    public final void reload(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.configurationProvider.reload();
        sender.sendMessage("Configuration successfully reloaded!");
    }
    
    @Execute(route = "mass_cleanup_elements_without_groups")
    @Async
    @Permission({ "wgaddons.command.mass_cleanup_elements_without_groups" })
    public final void massCleanupElementsWithoutGroups(@NotNull final CommandSender sender, @Arg final boolean onlyScan) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        DBConnection.sql.getAllBendingPlayerEntity().whenComplete((BiConsumer)WgAddonsCommand::massCleanupElementsWithoutGroups$lambda$1);
    }
    
    private static final Unit massCleanupElementsWithoutGroups$lambda$0(final WgAddonsCommand this$0, final CommandSender $sender, final boolean $onlyScan, final List bendingPlayerEntities, final Throwable throwable) {
        if (throwable != null) {
            this$0.plugin.getLogger().log(Level.SEVERE, "Failed to get players", throwable);
            return Unit.INSTANCE;
        }
        if (bendingPlayerEntities == null) {
            return Unit.INSTANCE;
        }
        $sender.sendMessage("Total " + bendingPlayerEntities.size() + " players...");
        final UserManager userManager2 = this$0.luckPerms.getUserManager();
        Intrinsics.checkNotNullExpressionValue((Object)userManager2, "getUserManager(...)");
        final UserManager userManager = userManager2;
        int foundCount = 0;
        for (BendingPlayerEntity bendingPlayerEntity : bendingPlayerEntities) {
            if (bendingPlayerEntity == null) {
                continue;
            }
            final BendingPlayer bendingPlayer = GeneralMethods.loadBendingPlayer(bendingPlayerEntity, false);
            final List elements = bendingPlayer.getElements();
            if (elements.size() < 3) {
                continue;
            }
            final UserManager userManager3 = userManager;
            final UUID uuid = bendingPlayer.getUUID();
            Intrinsics.checkNotNullExpressionValue((Object)uuid, "getUUID(...)");
            final User user = ExtensionsKt.getOrLoadUser(userManager3, uuid);
            if (!Intrinsics.areEqual((Object)user.getPrimaryGroup(), (Object)"default")) {
                continue;
            }
            String playerName = user.getUsername();
            if (playerName == null) {
                playerName = bendingPlayerEntity.uuid().toString();
            }
            if (!$onlyScan) {
                $sender.sendMessage("Found " + playerName + " player with incorrect elements! Elements " + elements.size() + ". Removing...");
                bendingPlayer.clearAllElement();
                GeneralMethods.saveElements(bendingPlayer);
            }
            else {
                $sender.sendMessage("Found " + playerName + " player! Elements " + elements.size());
            }
            ++foundCount;
        }
        if ($onlyScan) {
            $sender.sendMessage("Scan completed! Found " + foundCount + " players!");
        }
        else {
            $sender.sendMessage("Removing completed! Fixed " + foundCount + " players!");
        }
        return Unit.INSTANCE;
    }
    
    private static final void massCleanupElementsWithoutGroups$lambda$1(final Function2 $tmp0, final Object p0, final Object p1) {
        $tmp0.invoke(p0, p1);
    }
}
