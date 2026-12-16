// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api;

import java.lang.reflect.Field;
import eu.decentsoftware.holograms.api.utils.Log;
import com.google.common.collect.Maps;
import lombok.Generated;
import org.bukkit.Location;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.List;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import lombok.NonNull;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.utils.config.ConfigValue;
import java.util.Map;
import eu.decentsoftware.holograms.api.utils.config.Phrase;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;

public final class Lang
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    private static final FileConfig CONFIG;
    public static final Phrase PREFIX;
    public static final Phrase NO_PERM;
    public static final Phrase ONLY_PLAYER;
    public static final Phrase RELOADED;
    public static final Phrase USE_HELP;
    public static final Phrase COMMAND_USAGE;
    public static final Phrase UNKNOWN_SUB_COMMAND;
    public static final Phrase HOLOGRAM_DOES_NOT_EXIST;
    public static final Phrase HOLOGRAM_ALREADY_EXISTS;
    public static final Phrase HOLOGRAM_INVALID_NAME;
    public static final Phrase HOLOGRAM_CREATED;
    public static final Phrase HOLOGRAM_CLONED;
    public static final Phrase HOLOGRAM_DELETED;
    public static final Phrase HOLOGRAM_UPDATED;
    public static final Phrase HOLOGRAM_RENAMED;
    public static final Phrase HOLOGRAM_TELEPORTED;
    public static final Phrase HOLOGRAM_MOVED;
    public static final Phrase HOLOGRAM_ALIGNED;
    public static final Phrase HOLOGRAM_ALIGN_SELF;
    public static final Phrase HOLOGRAM_ALIGN_AXIS;
    public static final Phrase HOLOGRAM_DOWN_ORIGIN_SET;
    public static final Phrase HOLOGRAM_DOWN_ORIGIN_DOES_NOT_EXIST;
    public static final Phrase HOLOGRAM_ALWAYS_FACE_PLAYER_SET;
    public static final Phrase HOLOGRAM_ALWAYS_FACE_PLAYER_DOES_NOT_EXIST;
    public static final Phrase HOLOGRAM_FACING_SET;
    public static final Phrase HOLOGRAM_FLAG_ADDED;
    public static final Phrase HOLOGRAM_FLAG_REMOVED;
    public static final Phrase HOLOGRAM_PERMISSION_SET;
    public static final Phrase HOLOGRAM_PERMISSION_REMOVED;
    public static final Phrase HOLOGRAM_DISPLAY_RANGE_SET;
    public static final Phrase HOLOGRAM_UPDATE_RANGE_SET;
    public static final Phrase HOLOGRAM_UPDATE_INTERVAL_SET;
    public static final Phrase HOLOGRAM_DISABLED;
    public static final Phrase HOLOGRAM_ALREADY_DISABLED;
    public static final Phrase HOLOGRAM_ENABLED;
    public static final Phrase HOLOGRAM_ALREADY_ENABLED;
    public static final Phrase HOLOGRAM_SAVE_FAILED;
    public static final Phrase PAGE_ADDED;
    public static final Phrase PAGE_ADD_FAILED;
    public static final Phrase PAGE_INSERTED;
    public static final Phrase PAGE_INSERT_FAILED;
    public static final Phrase PAGE_DELETED;
    public static final Phrase PAGE_SWAPPED;
    public static final Phrase PAGE_SWAP_SELF;
    public static final Phrase PAGE_SWAP_FAILED;
    public static final Phrase PAGE_DOES_NOT_EXIST;
    public static final Phrase CLICK_TYPE_DOES_NOT_EXIST;
    public static final Phrase ACTION_DOES_NOT_EXIST;
    public static final Phrase ACTION_ADDED;
    public static final Phrase ACTION_REMOVED;
    public static final Phrase ACTION_CLEARED;
    public static final Phrase ACTION_NO_ACTIONS;
    public static final Phrase LINE_ADDED;
    public static final Phrase LINE_ADD_FAILED;
    public static final Phrase LINE_SET;
    public static final Phrase LINE_EDIT;
    public static final Phrase LINE_EDIT_HOVER;
    public static final Phrase LINE_INSERTED;
    public static final Phrase LINE_INSERT_FAILED;
    public static final Phrase LINE_REMOVED;
    public static final Phrase LINE_SWAPPED;
    public static final Phrase LINE_SWAP_SELF;
    public static final Phrase LINE_SWAP_FAILED;
    public static final Phrase LINE_ALIGNED;
    public static final Phrase LINE_ALIGN_SELF;
    public static final Phrase LINE_ALIGN_AXIS;
    public static final Phrase LINE_HEIGHT_SET;
    public static final Phrase LINE_OFFSETX_SET;
    public static final Phrase LINE_OFFSETZ_SET;
    public static final Phrase LINE_FLAG_ADDED;
    public static final Phrase LINE_FLAG_REMOVED;
    public static final Phrase LINE_DOES_NOT_EXIST;
    public static final Phrase LINE_PERMISSION_SET;
    public static final Phrase LINE_PERMISSION_REMOVED;
    public static final Phrase LINE_FACING_SET;
    public static final Phrase FEATURE_DOES_NOT_EXIST;
    public static final Phrase FEATURE_ENABLED;
    public static final Phrase FEATURE_ALREADY_ENABLED;
    public static final Phrase FEATURE_DISABLED;
    public static final Phrase FEATURE_ALREADY_DISABLED;
    public static final Phrase FEATURE_RELOADED;
    private static final Map<String, ConfigValue<?>> VALUES;
    
    public static void reload() {
        Lang.CONFIG.reload();
        Lang.VALUES.values().forEach(ConfigValue::updateValue);
        Common.PREFIX = Lang.PREFIX.getValue();
    }
    
    public static void sendVersionMessage(@NonNull final CommandSender sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        Common.tell(sender, "\n&fThis server is running &3DecentHolograms v%s&f by &bd0by&f: \n&f- &7%s\n&f- &7%s", DecentHologramsAPI.get().getPlugin().getDescription().getVersion(), "https://www.spigotmc.org/resources/96927/", "https://modrinth.com/plugin/decentholograms");
    }
    
    public static void sendUpdateMessage(@NonNull final CommandSender sender) {
        if (sender == null) {
            throw new NullPointerException("sender is marked non-null but is null");
        }
        Common.tell(sender, "\n&fA newer version of &3DecentHolograms &fis available. Download it from: \n&f- &7%s\n&f- &7%s", "https://www.spigotmc.org/resources/96927/", "https://modrinth.com/plugin/decentholograms");
    }
    
    @NonNull
    public static List<String> getHologramInfo(@NonNull final Hologram hologram) {
        if (hologram == null) {
            throw new NullPointerException("hologram is marked non-null but is null");
        }
        final List<String> info = new ArrayList<String>();
        final Location l = hologram.getLocation();
        info.add(String.format(" &8\u2022 &7Location: &b%s, %.2f, %.2f, %.2f", l.getWorld().getName(), l.getX(), l.getY(), l.getZ()));
        info.add(String.format(" &8\u2022 &7Enabled: &b%s", hologram.isEnabled()));
        if (hologram.getPermission() != null && !hologram.getPermission().isEmpty()) {
            info.add(String.format(" &8\u2022 &7Permission: &b%s", hologram.getPermission()));
        }
        info.add(String.format(" &8\u2022 &7Pages: &b%d", hologram.size()));
        info.add(String.format(" &8\u2022 &7Facing: &b%.1f deg", hologram.getFacing()));
        info.add(String.format(" &8\u2022 &7Down Origin: &b%b", hologram.isDownOrigin()));
        info.add(String.format(" &8\u2022 &7Update Interval: &b%d ticks", hologram.getUpdateInterval()));
        info.add(String.format(" &8\u2022 &7Update Range: &b%d", hologram.getUpdateRange()));
        info.add(String.format(" &8\u2022 &7Display Range: &b%d", hologram.getDisplayRange()));
        if (!hologram.getFlags().isEmpty()) {
            info.add(String.format(" &8\u2022 &7Flags: &b%s", hologram.getFlags().stream().map((Function<? super Object, ?>)Enum::name).collect((Collector<? super Object, ?, String>)Collectors.joining(", "))));
        }
        return info;
    }
    
    @Generated
    private Lang() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
        CONFIG = new FileConfig(Lang.DECENT_HOLOGRAMS.getPlugin(), "lang.yml");
        PREFIX = new Phrase(Lang.CONFIG, "prefix", Common.PREFIX);
        NO_PERM = new Phrase(Lang.CONFIG, "no_perm", "{prefix}&cYou are not allowed to use this.");
        ONLY_PLAYER = new Phrase(Lang.CONFIG, "only_player", "{prefix}&cThis action can only be executed by player.");
        RELOADED = new Phrase(Lang.CONFIG, "reloaded", "{prefix}&aSuccessfully reloaded in %1$d ms!");
        USE_HELP = new Phrase(Lang.CONFIG, "command.use_help", "{prefix}Use &b/holograms help&7 to view possible commands.");
        COMMAND_USAGE = new Phrase(Lang.CONFIG, "command.usage", "{prefix}Usage: &b%1$s");
        UNKNOWN_SUB_COMMAND = new Phrase(Lang.CONFIG, "command.unknown_sub_command", "{prefix}Unknown sub command.");
        HOLOGRAM_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "hologram.does_not_exist", "{prefix}&cHologram with that name doesn't exist.");
        HOLOGRAM_ALREADY_EXISTS = new Phrase(Lang.CONFIG, "hologram.already_exists", "{prefix}&cHologram with that name already exists.");
        HOLOGRAM_INVALID_NAME = new Phrase(Lang.CONFIG, "hologram.invalid_name", "{prefix}&cInvalid name '%1$s', only use alphanumerical characters, underscore and dash.");
        HOLOGRAM_CREATED = new Phrase(Lang.CONFIG, "hologram.created", "{prefix}Hologram has been created!");
        HOLOGRAM_CLONED = new Phrase(Lang.CONFIG, "hologram.cloned", "{prefix}Hologram has been cloned!");
        HOLOGRAM_DELETED = new Phrase(Lang.CONFIG, "hologram.deleted", "{prefix}Hologram has been deleted!");
        HOLOGRAM_UPDATED = new Phrase(Lang.CONFIG, "hologram.updated", "{prefix}Hologram has been updated!");
        HOLOGRAM_RENAMED = new Phrase(Lang.CONFIG, "hologram.renamed", "{prefix}Hologram has been renamed! &7(&b%1$s&7 -> &b%2$s&7)");
        HOLOGRAM_TELEPORTED = new Phrase(Lang.CONFIG, "hologram.teleported", "{prefix}Teleported!");
        HOLOGRAM_MOVED = new Phrase(Lang.CONFIG, "hologram.moved", "{prefix}Hologram has been moved!");
        HOLOGRAM_ALIGNED = new Phrase(Lang.CONFIG, "hologram.aligned", "{prefix}Hologram has been aligned!");
        HOLOGRAM_ALIGN_SELF = new Phrase(Lang.CONFIG, "hologram.align_self", "{prefix}Cannot align a Hologram to itself!");
        HOLOGRAM_ALIGN_AXIS = new Phrase(Lang.CONFIG, "hologram.align_axis", "{prefix}That axis does not exist!");
        HOLOGRAM_DOWN_ORIGIN_SET = new Phrase(Lang.CONFIG, "hologram.down_origin_set", "{prefix}Origin has been set to &b'%1$s'&7!");
        HOLOGRAM_DOWN_ORIGIN_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "hologram.down_origin_does_not_exist", "{prefix}Down origin value must be either true or false!");
        HOLOGRAM_ALWAYS_FACE_PLAYER_SET = new Phrase(Lang.CONFIG, "hologram.always_face_player_set", "{prefix}Always Face Player has been set to &b'%1$s'&7!");
        HOLOGRAM_ALWAYS_FACE_PLAYER_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "hologram.always_face_player_does_not_exist", "{prefix}Always Face Player value must be either true or false!");
        HOLOGRAM_FACING_SET = new Phrase(Lang.CONFIG, "hologram.facing_set", "{prefix}Facing has been set!");
        HOLOGRAM_FLAG_ADDED = new Phrase(Lang.CONFIG, "hologram.flag_add", "{prefix}Flag &b\"%1$s\"&7 has been added!");
        HOLOGRAM_FLAG_REMOVED = new Phrase(Lang.CONFIG, "hologram.flag_remove", "{prefix}Flag &b\"%1$s\"&7 has been removed!");
        HOLOGRAM_PERMISSION_SET = new Phrase(Lang.CONFIG, "hologram.permission_set", "{prefix}Permission has been set!");
        HOLOGRAM_PERMISSION_REMOVED = new Phrase(Lang.CONFIG, "hologram.permission_removed", "{prefix}Permission has been removed!");
        HOLOGRAM_DISPLAY_RANGE_SET = new Phrase(Lang.CONFIG, "hologram.display_range_set", "{prefix}Display range has been set!");
        HOLOGRAM_UPDATE_RANGE_SET = new Phrase(Lang.CONFIG, "hologram.update_range_set", "{prefix}Update range has been set!");
        HOLOGRAM_UPDATE_INTERVAL_SET = new Phrase(Lang.CONFIG, "hologram.update_interval_set", "{prefix}Update interval has been set!");
        HOLOGRAM_DISABLED = new Phrase(Lang.CONFIG, "hologram.disabled", "{prefix}Hologram has been disabled!");
        HOLOGRAM_ALREADY_DISABLED = new Phrase(Lang.CONFIG, "hologram.already_disabled", "{prefix}Hologram is already disabled!");
        HOLOGRAM_ENABLED = new Phrase(Lang.CONFIG, "hologram.enabled", "{prefix}Hologram has been enabled!");
        HOLOGRAM_ALREADY_ENABLED = new Phrase(Lang.CONFIG, "hologram.already_enabled", "{prefix}Hologram is already enabled!");
        HOLOGRAM_SAVE_FAILED = new Phrase(Lang.CONFIG, "hologram.save_failed", "{prefix}&cHologram could not be saved. Check the console for errors!");
        PAGE_ADDED = new Phrase(Lang.CONFIG, "page.added", "{prefix}Page has been added!");
        PAGE_ADD_FAILED = new Phrase(Lang.CONFIG, "page.add_failed", "{prefix}Page has been added!");
        PAGE_INSERTED = new Phrase(Lang.CONFIG, "page.inserted", "{prefix}Page has been inserted!");
        PAGE_INSERT_FAILED = new Phrase(Lang.CONFIG, "page.insert_failed", "{prefix}Page has been inserted!");
        PAGE_DELETED = new Phrase(Lang.CONFIG, "page.deleted", "{prefix}Page has been deleted!");
        PAGE_SWAPPED = new Phrase(Lang.CONFIG, "page.swapped", "{prefix}Pages swapped!");
        PAGE_SWAP_SELF = new Phrase(Lang.CONFIG, "page.swap_self", "{prefix}&cCannot swap a page with itself!");
        PAGE_SWAP_FAILED = new Phrase(Lang.CONFIG, "page.swap_failed", "{prefix}&cFailed to swap pages.");
        PAGE_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "page.does_not_exist", "{prefix}&cThat page doesn't exist.");
        CLICK_TYPE_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "action.click_type_does_not_exist", "{prefix}&cThat click type doesn't exist.");
        ACTION_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "action.does_not_exist", "{prefix}&cThat action doesn't exist.");
        ACTION_ADDED = new Phrase(Lang.CONFIG, "action.added", "{prefix}Action has been added.");
        ACTION_REMOVED = new Phrase(Lang.CONFIG, "action.removed", "{prefix}Action has been removed.");
        ACTION_CLEARED = new Phrase(Lang.CONFIG, "action.cleared", "{prefix}Actions have been cleared.");
        ACTION_NO_ACTIONS = new Phrase(Lang.CONFIG, "action.no_actions", "{prefix}There are no actions set on that click type.");
        LINE_ADDED = new Phrase(Lang.CONFIG, "line.added", "{prefix}Line has been added!");
        LINE_ADD_FAILED = new Phrase(Lang.CONFIG, "line.add_failed", "{prefix}&cFailed to add line.");
        LINE_SET = new Phrase(Lang.CONFIG, "line.set", "{prefix}Line has been set!");
        LINE_EDIT = new Phrase(Lang.CONFIG, "line.edit", "{prefix}&a&l&nClick to edit the line!");
        LINE_EDIT_HOVER = new Phrase(Lang.CONFIG, "line.edit_hover", "&r%1$s");
        LINE_INSERTED = new Phrase(Lang.CONFIG, "line.inserted", "{prefix}Line has been inserted!");
        LINE_INSERT_FAILED = new Phrase(Lang.CONFIG, "line.insert_failed", "{prefix}&cFailed to insert line.");
        LINE_REMOVED = new Phrase(Lang.CONFIG, "line.removed", "{prefix}Line has been removed!");
        LINE_SWAPPED = new Phrase(Lang.CONFIG, "line.swapped", "{prefix}Lines has been swapped!");
        LINE_SWAP_SELF = new Phrase(Lang.CONFIG, "line.swap_self", "{prefix}&cCannot swap a line with itself!");
        LINE_SWAP_FAILED = new Phrase(Lang.CONFIG, "line.swap_failed", "{prefix}&cFailed to swap lines.");
        LINE_ALIGNED = new Phrase(Lang.CONFIG, "line.aligned", "{prefix}Line has been aligned!");
        LINE_ALIGN_SELF = new Phrase(Lang.CONFIG, "line.align_self", "{prefix}Cannot align a Line to itself!");
        LINE_ALIGN_AXIS = new Phrase(Lang.CONFIG, "line.align_axis", "{prefix}That axis does not exist!");
        LINE_HEIGHT_SET = new Phrase(Lang.CONFIG, "line.height_set", "{prefix}Line height has been set!");
        LINE_OFFSETX_SET = new Phrase(Lang.CONFIG, "line.offsetx_set", "{prefix}Line OffsetX has been set!");
        LINE_OFFSETZ_SET = new Phrase(Lang.CONFIG, "line.offsetz_set", "{prefix}Line OffsetZ has been set!");
        LINE_FLAG_ADDED = new Phrase(Lang.CONFIG, "line.flag_added", "{prefix}Flag &b\"%1$s\"&7 has been added!");
        LINE_FLAG_REMOVED = new Phrase(Lang.CONFIG, "line.flag_removed", "{prefix}Flag &b\"%1$s\"&7 has been removed!");
        LINE_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "line.does_not_exist", "{prefix}&cThat line doesn't exist.");
        LINE_PERMISSION_SET = new Phrase(Lang.CONFIG, "line.permission_set", "{prefix}Permission has been set!");
        LINE_PERMISSION_REMOVED = new Phrase(Lang.CONFIG, "line.permission_removed", "{prefix}Permission has been removed!");
        LINE_FACING_SET = new Phrase(Lang.CONFIG, "line.facing_set", "{prefix}Facing has been set!");
        FEATURE_DOES_NOT_EXIST = new Phrase(Lang.CONFIG, "feature.does_not_exist", "{prefix}&cFeature \"%1$s\" does not exist.");
        FEATURE_ENABLED = new Phrase(Lang.CONFIG, "feature.enabled", "{prefix}Feature &b\"%1$s\"&7 has been enabled!");
        FEATURE_ALREADY_ENABLED = new Phrase(Lang.CONFIG, "feature.already_enabled", "{prefix}&cFeature \"%1$s\" is already enabled!");
        FEATURE_DISABLED = new Phrase(Lang.CONFIG, "feature.disabled", "{prefix}Feature &b\"%1$s\"&7 has been disabled!");
        FEATURE_ALREADY_DISABLED = new Phrase(Lang.CONFIG, "feature.already_disabled", "{prefix}&cFeature \"%1$s\" is already disabled!");
        FEATURE_RELOADED = new Phrase(Lang.CONFIG, "feature.reloaded", "{prefix}Feature &b\"%1$s\"&7 has been reloaded!");
        VALUES = Maps.newHashMap();
        try {
            final Field[] fields2;
            final Field[] fields = fields2 = Lang.class.getFields();
            for (final Field field : fields2) {
                if (field.getType().isAssignableFrom(Phrase.class)) {
                    Lang.VALUES.put(field.getName(), (Phrase)field.get(null));
                }
            }
        }
        catch (final IllegalAccessException e) {
            Log.warn("Failed to load Lang values.", e);
        }
        reload();
    }
}
