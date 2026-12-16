// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.commands;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.elementtasks.repository.entity.TasksEntity;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.elementtasks.menu.TasksMenuPage;
import ru.elementcraft.elementtasks.menu.TasksInventorySession;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementtasks.repository.TasksRepository;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "elementtasks.command" })
@Route(name = "tasks")
public class TasksCommand
{
    private final TasksRepository tasksRepository;
    
    @Execute
    public final void open(final CommandSender sender) {
        if (!(sender instanceof Player)) {
            return;
        }
        final Player player = (Player)sender;
        final TasksEntity tasksEntity = this.tasksRepository.getCachedTaskEntity(player.getUniqueId());
        if (tasksEntity == null) {
            return;
        }
        final TasksInventorySession tasksInventorySession = new TasksInventorySession(tasksEntity);
        Menu.open((PluginPage)TasksMenuPage.MAIN, player, (InventorySession)tasksInventorySession);
    }
    
    @Generated
    public TasksCommand(final TasksRepository tasksRepository) {
        this.tasksRepository = tasksRepository;
    }
}
