// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.commands;

import lombok.Generated;
import ru.elementcraft.elementtitles.api.Title;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.elementcraft.elementtitles.inventory.InventoryManager;
import ru.elementcraft.elementtitles.api.TitleSelector;
import ru.elementcraft.elementtitles.database.StorageExecutions;
import org.bukkit.command.CommandExecutor;

public class TitlesCommand implements CommandExecutor
{
    private final StorageExecutions storageExecutions;
    private final TitleSelector titleSelector;
    private final InventoryManager inventoryManager;
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String s, final String[] args) {
        if (args.length == 2 && args[0].equals("open") && !(sender instanceof Player)) {
            final Player player = Bukkit.getPlayerExact(args[1]);
            this.inventoryManager.openCommon(player);
            return true;
        }
        if (args.length != 3 || !args[0].equals("give")) {
            if (sender instanceof final Player player) {
                this.inventoryManager.openCommon(player);
            }
            return true;
        }
        final String nick = args[1];
        final String titleNumber = args[2];
        final Title title = this.titleSelector.getTitleByNumber(titleNumber);
        if (title == null) {
            sender.sendMessage("\u0422\u0430\u0439\u0442\u043b " + titleNumber + " \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
            return true;
        }
        if (this.storageExecutions.getTPlayer(nick).getTitles().contains(titleNumber)) {
            sender.sendMessage("\u0423 \u0446\u0435\u043b\u0438 \u0443\u0436\u0435 \u0435\u0441\u0442\u044c \u044d\u0442\u043e\u0442 \u0442\u0438\u0442\u0443\u043b");
            return true;
        }
        this.storageExecutions.set(nick, title.getNumber());
        sender.sendMessage("\u0422\u0438\u0442\u0443\u043b \u0432\u044b\u0434\u0430\u043d");
        return true;
    }
    
    @Generated
    public TitlesCommand(final StorageExecutions storageExecutions, final TitleSelector titleSelector, final InventoryManager inventoryManager) {
        this.storageExecutions = storageExecutions;
        this.titleSelector = titleSelector;
        this.inventoryManager = inventoryManager;
    }
}
