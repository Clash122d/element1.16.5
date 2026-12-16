// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.commands;

import java.util.UUID;
import ru.elementcraft.dailytasks.model.task.Task;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.dailytasks.service.DailyTasksService;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.dailytasks.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Route(name = "elementdailytasks")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0011H\u0007J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J.\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0019\u001a\u00020\u00172\b\b\u0001\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u001c\u001a\u00020\u001dH\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/dailytasks/commands/ElementDailyTasksCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/dailytasks/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "paperCommonsConfiguration", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "dailyTasksService", "Lru/elementcraft/dailytasks/service/DailyTasksService;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/dailytasks/service/DailyTasksService;)V", "config", "getConfig", "()Lru/elementcraft/dailytasks/configuration/Configuration;", "reload", "", "sender", "Lorg/bukkit/command/CommandSender;", "reset", "nbt", "player", "Lorg/bukkit/entity/Player;", "set progress", "target", "taskIndex", "", "progress", "", "element-daily-tasks" })
public final class ElementDailyTasksCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<PaperCommonsConfiguration> paperCommonsConfiguration;
    @NotNull
    private final DailyTasksService dailyTasksService;
    
    @Inject
    public ElementDailyTasksCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<PaperCommonsConfiguration> paperCommonsConfiguration, @NotNull final DailyTasksService dailyTasksService) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)paperCommonsConfiguration, "paperCommonsConfiguration");
        Intrinsics.checkNotNullParameter((Object)dailyTasksService, "dailyTasksService");
        this.configurationProvider = configurationProvider;
        this.plugin = plugin;
        this.paperCommonsConfiguration = paperCommonsConfiguration;
        this.dailyTasksService = dailyTasksService;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute(route = "reload")
    @Permission({ "ElementDailyTasks.reload" })
    public final void reload(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        AdventureExtensionsKt.sendMessage(sender, ((PaperCommonsConfiguration)this.paperCommonsConfiguration.get()).getCommandHandler().getMessages().getReload().getInProgress(), new TagResolver[] { (TagResolver)Placeholder.unparsed("plugin", this.plugin.getName()) });
        this.configurationProvider.reload();
        AdventureExtensionsKt.sendMessage(sender, ((PaperCommonsConfiguration)this.paperCommonsConfiguration.get()).getCommandHandler().getMessages().getReload().getSuccess(), new TagResolver[] { (TagResolver)Placeholder.unparsed("plugin", this.plugin.getName()) });
    }
    
    @Execute(route = "reset")
    @Permission({ "ElementDailyTasks.reset" })
    public final void reset() {
        this.dailyTasksService.resetTasks();
    }
    
    @Execute(route = "nbt")
    @Permission({ "ElementDailyTasks.nbt" })
    public final void nbt(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage(NBT.itemStackToNBT(player.getInventory().getItemInMainHand()).toString());
    }
    
    @Execute(route = "set progress")
    @Permission({ "ElementDailyTasks.nbt" })
    public final void set progress(@NotNull final CommandSender sender, @Arg @NotNull final Player target, @Arg final int taskIndex, @Arg final long progress) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        final Task task = this.dailyTasksService.getTasks().get(taskIndex);
        final UUID uniqueId = target.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        task.setProgress(uniqueId, progress);
        sender.sendMessage("Done");
    }
}
