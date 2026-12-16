// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.by1337.blib.command.CommandException;
import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bauction.menu.HomeMenu;
import org.by1337.bmenu.menu.Menu;
import java.util.Objects;
import org.by1337.bauction.util.auction.Category;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import java.util.List;
import org.by1337.blib.command.argument.ArgumentSetList;
import java.util.function.Function;
import org.by1337.blib.util.NameKey;
import org.by1337.bauction.Main;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentPlayer;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.by1337.bmenu.menu.MenuLoader;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class OpenCmd extends Command<CommandSender>
{
    private final MenuLoader menuLoader;
    private final String menu;
    
    public OpenCmd(final String command, final MenuLoader menuLoader, final String menu) {
        super(command);
        this.menuLoader = menuLoader;
        this.menu = menu;
        this.requires((Requires)new RequiresPermission("bauc.admin.open"));
        this.argument((Argument)new ArgumentPlayer("player"));
        this.argument((Argument)new ArgumentSetList("category", (List)Main.getCfg().getCategoryMap().keySet().stream().map((Function<? super Object, ?>)NameKey::getName).toList()));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)args.getOrThrow((Object)"player");
        final String categoryS = (String)args.getOrThrow((Object)"category");
        final Category category = Main.getCfg().getCategoryMap().get(new NameKey(categoryS, true));
        if (category == null) {
            Main.getMessage().sendMsg(sender, "unknown category %s", new Object[] { categoryS });
            return;
        }
        final MenuSetting menu = this.menuLoader.getMenu(this.menu);
        Objects.requireNonNull(menu, "Menu " + this.menu + " not found!");
        final Menu m = menu.create(player, null);
        if (m instanceof final HomeMenu homeMenu) {
            final int index = homeMenu.getCategories().indexOf((Object)category);
            if (index == -1) {
                Main.getMessage().sendMsg(sender, "unknown category %s", new Object[] { categoryS });
            }
            homeMenu.getCategories().current = index;
        }
        m.open();
    }
}
