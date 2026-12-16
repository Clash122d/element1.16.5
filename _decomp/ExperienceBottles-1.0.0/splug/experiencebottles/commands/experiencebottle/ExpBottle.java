// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.commands.experiencebottle;

import splug.slib.commands.AbstractArgument;
import splug.slib.commands.data.CommandData;
import splug.slib.menu.AbstractMenu;
import splug.experiencebottles.menu.ExpChangeMenu;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import splug.slib.menu.MenuHandler;
import splug.experiencebottles.commands.experiencebottle.data.ExpBottleCommandData;
import splug.experiencebottles.ExperienceBottles;
import splug.slib.commands.AbstractCommand;

public class ExpBottle extends AbstractCommand<ExperienceBottles, ExpBottleCommandData>
{
    private final MenuHandler menuHandler;
    
    public ExpBottle(final ExperienceBottles plugin) {
        super(plugin, "experiencebottle");
        this.menuHandler = new MenuHandler(plugin, 32);
    }
    
    @Override
    protected ExpBottleCommandData getNewData() {
        return new ExpBottleCommandData();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final ExpBottleCommandData data) {
        if (!(sender instanceof Player)) {
            return;
        }
        final Player player = (Player)sender;
        final ExpChangeMenu menu = (ExpChangeMenu)this.menuHandler.getMenu(player.getName());
        if (menu != null) {
            menu.update();
            menu.openMenu(player);
            return;
        }
        final ExpChangeMenu changeMenu = new ExpChangeMenu(((AbstractArgument<ExperienceBottles, T>)this).getPlugin(), ((AbstractArgument<ExperienceBottles, T>)this).getPlugin().getCfg().getMenuSettings(), player);
        this.menuHandler.addMenu(player.getName(), changeMenu);
        changeMenu.openMenu(player);
    }
}
