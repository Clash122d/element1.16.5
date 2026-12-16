// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;
import org.bukkit.OfflinePlayer;
import java.util.List;
import org.by1337.blib.command.CommandSyntaxError;
import java.util.regex.Pattern;
import org.by1337.blib.command.CommandException;
import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bauction.menu.PlayerItemsView;
import org.by1337.bmenu.menu.Menu;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.Main;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.by1337.bmenu.menu.MenuLoader;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class ViewCommand extends Command<CommandSender>
{
    private final MenuLoader menuLoader;
    private final String openMenu;
    
    public ViewCommand(final String command, final MenuLoader menuLoader, final String openMenu) {
        super(command);
        this.menuLoader = menuLoader;
        this.openMenu = openMenu;
        this.requires((Requires)new RequiresPermission("bauc.view"));
        this.requires(sender -> sender instanceof Player);
        this.argument((Argument)new ArgumentOfflinePlayerUUID("player"));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player senderP = (Player)sender;
        final Object uuid0 = args.get((Object)"player");
        if (uuid0 == null) {
            Main.getMessage().sendMsg(sender, Lang.getMessage("player-not-selected"));
            return;
        }
        UUID uuid3;
        if (uuid0 instanceof final UUID uuid4) {
            final UUID uuid2 = uuid3 = uuid4;
        }
        else if (ArgumentOfflinePlayerUUID.isUUID(String.valueOf(uuid0))) {
            uuid3 = UUID.fromString(String.valueOf(uuid0));
        }
        else {
            final Player pl = Bukkit.getPlayerExact(String.valueOf(uuid0));
            if (pl != null) {
                uuid3 = pl.getUniqueId();
            }
            else {
                uuid3 = UUID.nameUUIDFromBytes(("OfflinePlayer:" + String.valueOf(uuid0)).getBytes(Charsets.UTF_8));
            }
        }
        final User user = Main.getStorage().getUser(uuid3);
        if (user == null) {
            Main.getMessage().sendMsg(sender, Lang.getMessage("player-not-found"));
            return;
        }
        final MenuSetting menu = this.menuLoader.getMenu(this.openMenu);
        Objects.requireNonNull(menu, "Menu " + this.openMenu + " not found!");
        final Menu m = menu.create(senderP, null);
        if (m instanceof final PlayerItemsView playerItemsView) {
            playerItemsView.setUuid(uuid3);
            playerItemsView.setName(user.getNickName());
        }
        m.open();
    }
    
    private static class ArgumentOfflinePlayerUUID extends Argument<CommandSender>
    {
        private static final Pattern UUID_REGEX;
        
        public ArgumentOfflinePlayerUUID(final String name) {
            super(name);
        }
        
        public Object process(final CommandSender sender, final String str) throws CommandSyntaxError {
            if (str == null || str.isEmpty()) {
                return null;
            }
            if (isUUID(str)) {
                return UUID.fromString(str);
            }
            return str;
        }
        
        public List<String> tabCompleter(final CommandSender sender, final String str) throws CommandSyntaxError {
            final Player player = (sender instanceof Player) ? sender : null;
            final ArrayList<String> list = new ArrayList<String>(Arrays.stream(Bukkit.getOnlinePlayers().stream().filter(pl -> player == null || player.canSee(pl)).map(OfflinePlayer::getName).toArray(String[]::new)).toList());
            if (str.isEmpty()) {
                return list;
            }
            return list.stream().filter(s -> s.startsWith(str)).toList();
        }
        
        public static boolean isUUID(final String str) {
            return ArgumentOfflinePlayerUUID.UUID_REGEX.matcher(str).matches();
        }
        
        static {
            UUID_REGEX = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");
        }
    }
}
