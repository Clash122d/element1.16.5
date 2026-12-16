// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.extendedwand;

import org.bukkit.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import wgextender.utils.CommandUtils;
import wgextender.Config;
import org.bukkit.command.Command;

public class WEWandCommandWrapper extends Command
{
    protected final Config config;
    protected final Command originalcommand;
    
    protected WEWandCommandWrapper(final Config config, final Command originalcommand) {
        super(originalcommand.getName(), originalcommand.getDescription(), originalcommand.getUsage(), originalcommand.getAliases());
        this.config = config;
        this.originalcommand = originalcommand;
    }
    
    public static void inject(final Config config) throws IllegalAccessException {
        final WEWandCommandWrapper wrapper = new WEWandCommandWrapper(config, CommandUtils.getCommands().get("/wand"));
        CommandUtils.replaceComamnd(wrapper.originalcommand, wrapper);
    }
    
    public static void uninject() throws IllegalAccessException {
        final WEWandCommandWrapper wrapper = CommandUtils.getCommands().get("/wand");
        CommandUtils.replaceComamnd(wrapper, wrapper.originalcommand);
    }
    
    public boolean execute(final CommandSender sender, final String label, final String[] args) {
        if (!this.config.extendedWorldEditWandEnabled) {
            return this.originalcommand.execute(sender, label, args);
        }
        if (sender instanceof final Player player) {
            player.getInventory().addItem(new ItemStack[] { WEWand.getWand() });
            sender.sendMessage(String.valueOf(ChatColor.LIGHT_PURPLE) + "\u0412\u044b\u0434\u0430\u043d\u0430 \u0432\u0435\u0449\u044c \u0434\u043b\u044f \u0432\u044b\u0434\u0435\u043b\u0435\u043d\u0438\u044f \u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u0438");
        }
        return true;
    }
}
