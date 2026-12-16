// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.actions;

import eu.decentsoftware.holograms.api.commands.CommandValidator;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.Sound;
import org.bukkit.Location;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import eu.decentsoftware.holograms.api.utils.BungeeUtils;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.PAPI;
import org.apache.commons.lang.Validate;
import com.google.common.collect.Maps;
import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import lombok.Generated;
import org.bukkit.entity.Player;
import lombok.NonNull;
import java.util.Collection;
import java.util.Map;
import eu.decentsoftware.holograms.api.DecentHolograms;

public abstract class ActionType
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    private static final Map<String, ActionType> VALUES;
    public static final ActionType NONE;
    public static final ActionType MESSAGE;
    public static final ActionType COMMAND;
    public static final ActionType CONSOLE;
    public static final ActionType CONNECT;
    public static final ActionType TELEPORT;
    public static final ActionType SOUND;
    public static final ActionType PERMISSION;
    public static final ActionType NEXT_PAGE;
    public static final ActionType PREV_PAGE;
    public static final ActionType PAGE;
    private final String name;
    
    public static ActionType getByName(final String name) {
        return ActionType.VALUES.get(name.toUpperCase());
    }
    
    public static Collection<ActionType> getActionTypes() {
        return ActionType.VALUES.values();
    }
    
    protected ActionType(@NonNull String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        name = name.toUpperCase();
        if (ActionType.VALUES.containsKey(name)) {
            throw new IllegalArgumentException("ActionType " + name + " already exists!");
        }
        this.name = name;
        ActionType.VALUES.put(this.name, this);
    }
    
    public abstract boolean execute(final Player p0, final String... p1);
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
        VALUES = Maps.newHashMap();
        NONE = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                return true;
            }
        };
        MESSAGE = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                final String string = String.join(" ", (CharSequence[])args);
                Common.tell((CommandSender)player, PAPI.setPlaceholders(player, string.replace("{player}", player.getName())));
                return true;
            }
        };
        COMMAND = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                final String string = String.join(" ", (CharSequence[])args);
                Bukkit.getScheduler().runTask((Plugin)ActionType.DECENT_HOLOGRAMS.getPlugin(), () -> player.chat(PAPI.setPlaceholders(player, string.replace("{player}", player.getName()))));
                return true;
            }
        };
        CONSOLE = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                final String string = String.join(" ", (CharSequence[])args);
                Bukkit.getScheduler().runTask((Plugin)ActionType.DECENT_HOLOGRAMS.getPlugin(), () -> Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), PAPI.setPlaceholders(player, string.replace("{player}", player.getName()))));
                return true;
            }
        };
        CONNECT = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                if (args != null && args.length >= 1) {
                    BungeeUtils.connect(player, args[0]);
                }
                return true;
            }
        };
        TELEPORT = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                String string = String.join(":", (CharSequence[])args);
                final String[] spl = string.split(":");
                if (spl.length == 3 || spl.length == 5) {
                    string = player.getLocation().getWorld().getName() + ":" + string;
                }
                final Location location = LocationUtils.asLocation(string);
                if (location == null) {
                    return false;
                }
                Bukkit.getScheduler().runTask((Plugin)ActionType.DECENT_HOLOGRAMS.getPlugin(), () -> player.teleport(location));
                return true;
            }
        };
        SOUND = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                if (args == null || args.length < 1) {
                    return true;
                }
                final String[] spl = args[0].split(":", 3);
                Sound sound;
                try {
                    sound = Sound.valueOf(spl[0]);
                }
                catch (final Throwable ignored) {
                    return true;
                }
                if (spl.length < 3) {
                    player.playSound(player.getLocation(), sound, 1.0f, 1.0f);
                }
                else {
                    player.playSound(player.getLocation(), sound, Float.parseFloat(spl[1]), Float.parseFloat(spl[2]));
                }
                return true;
            }
        };
        PERMISSION = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                Validate.notNull((Object)player);
                return args[0] != null && !args[0].trim().isEmpty() && player.hasPermission(args[0]);
            }
        };
        NEXT_PAGE = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                if (args == null || args.length == 0) {
                    return true;
                }
                final Hologram hologram = Hologram.getCachedHologram(args[0]);
                if (hologram == null) {
                    return true;
                }
                final int nextPage = hologram.getPlayerPage(player) + 1;
                if (nextPage < 0 || hologram.size() <= nextPage) {
                    return true;
                }
                hologram.show(player, nextPage);
                return true;
            }
        };
        PREV_PAGE = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                if (args == null || args.length == 0) {
                    return true;
                }
                final Hologram hologram = Hologram.getCachedHologram(args[0]);
                if (hologram == null) {
                    return true;
                }
                final int prevPage = hologram.getPlayerPage(player) - 1;
                if (prevPage < 0 || hologram.size() <= prevPage) {
                    return true;
                }
                hologram.show(player, prevPage);
                return true;
            }
        };
        PAGE = new ActionType() {
            @Override
            public boolean execute(final Player player, final String... args) {
                if (args == null || args.length == 0) {
                    return true;
                }
                final String[] spl = args[0].split(":");
                final Hologram hologram = Hologram.getCachedHologram(spl[0]);
                if (hologram == null) {
                    return true;
                }
                final int page = CommandValidator.getInteger(spl[1]);
                if (page < 1 || page > hologram.size()) {
                    return true;
                }
                hologram.show(player, page - 1);
                return true;
            }
        };
    }
}
