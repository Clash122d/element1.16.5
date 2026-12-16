// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import org.by1337.blib.command.CommandException;
import org.by1337.bmenu.menu.MenuSetting;
import java.util.List;
import java.util.Collections;
import org.by1337.bauction.menu.HomeMenu;
import org.by1337.bmenu.menu.Menu;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;
import org.by1337.bauction.util.auction.Category;
import java.util.Collection;
import org.by1337.bauction.Main;
import java.util.ArrayList;
import org.by1337.bauction.lang.Lang;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentStrings;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.by1337.bmenu.menu.MenuLoader;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class SearchCmd extends Command<CommandSender>
{
    private final MenuLoader menuLoader;
    private final String homeMenuId;
    
    public SearchCmd(final String command, final MenuLoader menuLoader, final String homeMenuId) {
        super(command);
        this.menuLoader = menuLoader;
        this.homeMenuId = homeMenuId;
        this.requires((Requires)new RequiresPermission("bauc.search"));
        this.requires(sender -> sender instanceof Player);
        this.argument((Argument)new ArgumentStrings("tags"));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final String[] rawTags = ((String)args.getOrThrow((Object)"tags", Lang.getMessage("tags_required"))).split(" ");
        final List<String> tags = new ArrayList<String>();
        boolean soft = true;
        for (final String rawTag : rawTags) {
            if (rawTag.equals(Lang.getMessage("search-type"))) {
                soft = false;
            }
            else {
                tags.addAll(Main.getTrieManager().getTrie().getAllWithPrefix(rawTag));
            }
        }
        final Category custom = (Category)Main.getCfg().getSorting().getAs("special.search", (Class)Category.class);
        custom.setSoft(soft);
        custom.setTags(new HashSet<String>(tags));
        final MenuSetting menu = this.menuLoader.getMenu(this.homeMenuId);
        Objects.requireNonNull(menu, "Menu " + this.homeMenuId + " not found!");
        final Menu m = menu.create(player, null);
        if (m instanceof final HomeMenu homeMenu0) {
            homeMenu0.setCustom(custom);
            homeMenu0.getCategories().add((Object)custom);
            Collections.sort((List<Comparable>)homeMenu0.getCategories());
        }
        m.open();
    }
}
