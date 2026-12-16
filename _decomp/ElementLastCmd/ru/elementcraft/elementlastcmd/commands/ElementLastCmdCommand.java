// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.commands;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.argument.joiner.Joiner;
import ru.elementcraft.elementlastcmd.repository.entity.LastCommandEntity;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.plugin.Plugin;
import java.util.Collection;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.Bukkit;
import ru.elementcraft.elementlastcmd.config.CommandGroupConfig;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementlastcmd.managers.LastCommandManager;
import ru.elementcraft.elementlastcmd.repository.LastCommandRepository;
import ru.elementcraft.elementlastcmd.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementlastcmd.ElementLastCmd;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementlastcmd.command" })
@Route(name = "elementlastcmd")
public class ElementLastCmdCommand
{
    private final ElementLastCmd elementLastCmd;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final LastCommandRepository lastCommandRepository;
    private final LastCommandManager lastCommandManager;
    
    @Route(name = "reload")
    public final void reload(final CommandSender sender) {
        this.configurationProvider.reload();
        sender.sendMessage((Component)Component.text("\u041a\u043e\u043d\u0444\u0438\u0433\u0443\u0440\u0430\u0446\u0438\u044f \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u0430!"));
    }
    
    @Route(name = "send")
    public final void send(@Arg final String groupName, @Arg final String playerName, final CommandSender sender) {
        final CommandGroupConfig commandGroupConfig = ((Configuration)this.configurationProvider.get()).getGroups().get(groupName);
        if (commandGroupConfig == null) {
            sender.sendMessage((Component)Component.text("\u041d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430 \u0433\u0440\u0443\u043f\u043f\u0430 " + groupName));
            return;
        }
        final List<String> commands = commandGroupConfig.getCommands();
        final Player player = Bukkit.getPlayerExact(playerName);
        if (player != null) {
            for (final String command : commands) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", playerName));
            }
            sender.sendMessage((Component)Component.text("\u0413\u0440\u0443\u043f\u043f\u0430 " + groupName + " \u0431\u044b\u043b\u0430 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430 \u043f\u0440\u044f\u043c\u043e \u0441\u0435\u0439\u0447\u0430\u0441 \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u0430 " + playerName));
            return;
        }
        ForkJoinPool.commonPool().execute(() -> {
            final LastCommandEntity lastCommandEntity = this.lastCommandRepository.getLastCommandByName(playerName);
            lastCommandEntity.getCommands().addAll(commands);
            this.lastCommandRepository.save(lastCommandEntity);
            sender.sendMessage((Component)Component.text("\u0413\u0440\u0443\u043f\u043f\u0430 " + groupName + " \u0431\u0443\u0434\u0435\u0442 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430 \u043f\u0440\u0438 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0435\u043c \u0432\u0445\u043e\u0434\u0435 \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440 \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u0430 " + playerName));
            Bukkit.getScheduler().runTaskLater((Plugin)this.elementLastCmd, () -> {
                ((Configuration)this.configurationProvider.get()).getExecute().getCommands().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final String cmd = iterator2.next();
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmd);
                }
            }, 20L * ((Configuration)this.configurationProvider.get()).getExecute().getDelay());
        });
    }
    
    @Route(name = "sendraw")
    public final void sendraw(@Arg final String playerName, @Joiner final String command, final CommandSender sender) {
        final Player player = Bukkit.getPlayerExact(playerName);
        if (player != null) {
            Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%player%", playerName));
            sender.sendMessage((Component)Component.text("\u041a\u043e\u043c\u0430\u043d\u0434\u0430 '" + command + "' \u0431\u044b\u043b\u0430 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430 \u043f\u0440\u044f\u043c\u043e \u0441\u0435\u0439\u0447\u0430\u0441 \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u0430 " + playerName));
            return;
        }
        ForkJoinPool.commonPool().execute(() -> {
            final LastCommandEntity lastCommandEntity = this.lastCommandRepository.getLastCommandByName(playerName);
            lastCommandEntity.getCommands().add(command);
            this.lastCommandRepository.save(lastCommandEntity);
            sender.sendMessage((Component)Component.text("\u041a\u043e\u043c\u0430\u043d\u0434\u0430 '" + command + "' \u0431\u0443\u0434\u0435\u0442 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430 \u043f\u0440\u0438 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0435\u043c \u0432\u0445\u043e\u0434\u0435 \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440 \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u0430 " + playerName));
            Bukkit.getScheduler().runTaskLater((Plugin)this.elementLastCmd, () -> {
                ((Configuration)this.configurationProvider.get()).getExecute().getCommands().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String cmd = iterator.next();
                    Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmd);
                }
            }, 20L * ((Configuration)this.configurationProvider.get()).getExecute().getDelay());
        });
    }
    
    @Async
    @Route(name = "sync")
    public final void sync(final CommandSender sender) {
        this.lastCommandRepository.cleanup(System.currentTimeMillis() - ((Configuration)this.configurationProvider.get()).getMaxCommandTime());
        int syncCount = 0;
        for (final LastCommandEntity lastCommandEntity : this.lastCommandRepository.getAllEntities()) {
            final Player player = Bukkit.getPlayerExact(lastCommandEntity.getName());
            if (player == null) {
                continue;
            }
            if (!this.lastCommandManager.executeGroupCommands(lastCommandEntity, player)) {
                continue;
            }
            ++syncCount;
        }
        sender.sendMessage("\u0421\u0438\u043d\u0445\u0440\u043e\u043d\u0438\u0437\u0430\u0446\u0438\u044f \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0432\u0435\u0440\u0448\u0435\u043d\u0430 \u0434\u043b\u044f " + syncCount + " \u0438\u0433\u0440\u043e\u043a\u043e\u0432!");
    }
    
    @Generated
    public ElementLastCmdCommand(final ElementLastCmd elementLastCmd, final ConfigurationProvider<Configuration> configurationProvider, final LastCommandRepository lastCommandRepository, final LastCommandManager lastCommandManager) {
        this.elementLastCmd = elementLastCmd;
        this.configurationProvider = configurationProvider;
        this.lastCommandRepository = lastCommandRepository;
        this.lastCommandManager = lastCommandManager;
    }
}
