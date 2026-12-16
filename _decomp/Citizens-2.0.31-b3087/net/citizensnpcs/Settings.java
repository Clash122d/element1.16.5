// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Arrays;
import net.citizensnpcs.util.Util;
import java.util.concurrent.TimeUnit;
import net.citizensnpcs.api.util.SpigotUtil;
import com.google.common.collect.Lists;
import java.util.List;
import java.time.Duration;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.util.YamlStorage;
import java.io.File;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.util.Storage;

public class Settings
{
    private final Storage config;
    private final DataKey root;
    private static boolean SUPPORTS_SET_COMMENTS;
    
    public Settings(final File folder) {
        this.config = new YamlStorage(new File(folder, "config.yml"), "Citizens Configuration");
        this.root = this.config.getKey("");
        this.config.load();
        for (final Setting setting : Setting.values()) {
            if (!this.root.keyExists(setting.path)) {
                setting.setAtKey(this.root);
            }
            else {
                setting.loadFromKey(this.root);
            }
        }
        this.updateMessagingSettings();
        this.save();
    }
    
    public void reload() {
        this.config.load();
        for (final Setting setting : Setting.values()) {
            if (this.root.keyExists(setting.path)) {
                setting.loadFromKey(this.root);
            }
        }
        this.updateMessagingSettings();
        this.save();
    }
    
    public void save() {
        this.config.save();
    }
    
    private void updateMessagingSettings() {
        File file = null;
        if (!Setting.DEBUG_FILE.asString().isEmpty()) {
            file = new File(CitizensAPI.getPlugin().getDataFolder(), Setting.DEBUG_FILE.asString());
        }
        Messaging.configure(file, Setting.DEBUG_MODE.asBoolean(), Setting.MESSAGE_COLOUR.asString(), Setting.HIGHLIGHT_COLOUR.asString(), Setting.ERROR_COLOUR.asString());
    }
    
    static {
        Settings.SUPPORTS_SET_COMMENTS = true;
    }
    
    public enum Setting
    {
        ALWAYS_USE_NAME_HOLOGRAM("Always use holograms for names instead of only for hex colors / placeholders", "npc.always-use-name-holograms", (Object)false), 
        ASTAR_ITERATIONS_PER_TICK("Number of blocks to search per tick (Citizens pathfinder)", "npc.pathfinding.new-finder.iterations-per-tick", "npc.pathfinding.new-finder.iterations-per-tick", (Object)250), 
        AUTH_SERVER_URL("Search for gameprofiles using this URL", "general.authlib.profile-url", (Object)"https://sessionserver.mojang.com/session/minecraft/profile/"), 
        BOSSBAR_RANGE("The default bossbar range, in blocks", "npc.default.bossbar-view-range", (Object)64), 
        CHAT_BYSTANDERS_HEAR_TARGETED_CHAT("Whether nearby players also hear text, even if targeted at a specific player", "npc.chat.options.bystanders-hear-targeted-chat", (Object)false), 
        CHAT_FORMAT("The default text format (placeholder enabled)", "npc.chat.format.no-targets", (Object)"[<npc>]: <text>"), 
        CHAT_FORMAT_TO_BYSTANDERS("The default text format for nearby players (placeholder enabled)", "npc.chat.format.with-target-to-bystanders", (Object)"[<npc>] -> [<target>]: <text>"), 
        CHAT_FORMAT_TO_TARGET("The default text format for targeted text (placeholder enabled)", "npc.chat.format.to-target", (Object)"<npc>: <text>"), 
        CHAT_FORMAT_WITH_TARGETS_TO_BYSTANDERS("The default text format for nearby players (placeholder enabled)", "npc.chat.format.with-targets-to-bystanders", (Object)"[<npc>] -> [<targets>]: <text>"), 
        CHAT_MAX_NUMBER_OF_TARGETS("Number of target names to show to bystanders", "npc.chat.options.max-number-of-targets-to-show", (Object)2), 
        CHAT_MULTIPLE_TARGETS_FORMAT("npc.chat.options.multiple-targets-format", (Object)"<target>|, <target>| & <target>| & others"), 
        CHAT_RANGE("Nearby player range in blocks", "npc.chat.options.range", (Object)5), 
        CHECK_MINECRAFT_VERSION("Whether to check the minecraft version for compatibility (do not change)", "advanced.check-minecraft-version", (Object)true), 
        CONTROLLABLE_GROUND_DIRECTION_MODIFIER("The percentage to increase speed when controlling NPCs on the ground", "npc.controllable.ground-direction-modifier", (Object)1.0), 
        DEBUG_CHUNK_LOADS("Debug chunk load stack traces, not as useful in recent Minecraft versions", "general.debug-chunk-loads", (Object)false), 
        DEBUG_FILE("Send Citizens debug output to a specific file", "general.debug-file", (Object)""), 
        DEBUG_MODE("Enable Citizens debugging", "general.debug-mode", (Object)false), 
        DEBUG_PATHFINDING("Debug pathfinding by showing fake target blocks", "general.debug-pathfinding", (Object)false), 
        DEFAULT_BLOCK_BREAKER_RADIUS("The default distance radius for block breaking, in blocks<br>The NPC will pathfind to be this far away from the target block if greater than 0", "npc.defaults.block-breaker-radius", "npc.default.block-breaker-radius", (Object)(-1)), 
        DEFAULT_CACHE_WAYPOINT_PATHS("Whether to cache /npc path by default<br>Can eliminate pathfinding for repetitive static paths", "npc.default.waypoints.cache-paths", (Object)false), 
        DEFAULT_DESTINATION_TELEPORT_MARGIN("The default distance in blocks where the NPC will just teleport to the destination<br>Useful when trying to get exactly to the destination", "npc.pathfinding.defaults.destination-teleport-margin", "npc.pathfinding.default-destination-teleport-margin", (Object)(-1)), 
        DEFAULT_DISTANCE_MARGIN("The default MOVEMENT distance in blocks where the NPC will move to before considering a path finished<br>Note: this is different from the PATHFINDING distance which is specified by path-distance-margin", "npc.pathfinding.default-distance-margin", (Object)1), 
        DEFAULT_LOOK_CLOSE("Enable look close by default", "npc.default.look-close.enabled", (Object)false), 
        DEFAULT_LOOK_CLOSE_RANGE("Default look close range in blocks", "npc.default.look-close.range", (Object)5), 
        DEFAULT_NPC_HOLOGRAM_LINE_HEIGHT("Default distance between hologram lines", "npc.hologram.default-line-height", (Object)0.4), 
        DEFAULT_NPC_LIMIT("Default maximum number of NPCs owned by a single player (give the citizens ignore-limits permission to skip this check)", "npc.limits.default-limit", (Object)10), 
        DEFAULT_PATH_DISTANCE_MARGIN("Default PATHFINDING distance in blocks where the NPC will consider pathfinding complete<br>Note: this is different from the MOVEMENT distance, which is specified by the distance-margin<br>Set to 0 if you want to try pathfind exactly to the target destination", "npc.pathfinding.default-path-distance-margin", (Object)1), 
        DEFAULT_PATHFINDER_UPDATE_PATH_RATE("How often to repathfind when targeting a dynamic target such as an entity", "npc.pathfinding.update-path-rate", (Object)"1s"), 
        DEFAULT_PATHFINDING_RANGE("The default pathfinding range in blocks<br>Shouldn't be set too high to avoid lag - try pathfinding in sections instead", "npc.default.pathfinding.range", "npc.pathfinding.default-range-blocks", (Object)75.0f), 
        DEFAULT_RANDOM_LOOK_CLOSE("Default random look close enabled", "npc.default.look-close.random-look-enabled", (Object)false), 
        DEFAULT_RANDOM_LOOK_DELAY("Default random look delay", "npc.default.look-close.random-look-delay", (Object)"3s"), 
        DEFAULT_RANDOM_TALKER("Default talk to nearby players", "npc.default.random-talker", "npc.default.talk-close.random-talker", (Object)false), 
        DEFAULT_REALISTIC_LOOKING("Default to checking for line of sight when looking at players", "npc.default.realistic-looking", "npc.default.look-close.realistic-looking", (Object)false), 
        DEFAULT_SPAWN_NODAMAGE_DURATION("Default duration of no-damage-ticks on entity spawn, Minecraft default is 20 ticks", "npc.default.spawn-nodamage-ticks", "npc.default.spawn-nodamage-duration", (Object)"1s"), 
        DEFAULT_STATIONARY_DURATION("Default duration in the same location before the NPC considers itself stuck and failed pathfinding", "npc.default.stationary-ticks", "npc.default.stationary-duration", (Object)(-1)), 
        DEFAULT_STRAIGHT_LINE_TARGETING_DISTANCE("The distance in blocks where the NPC will switch to walking straight towards the target instead of pathfinding<br>Currently only for dynamic targets like entities", "npc.pathfinding.straight-line-targeting-distance", (Object)5), 
        DEFAULT_STUCK_ACTION("The default action to perform when NPCs are unable to find a path or are stuck in the same block for too long. Supported options are: 'teleport to destination' or 'none'", "npc.pathfinding.default-stuck-action", (Object)"teleport to destination"), 
        DEFAULT_TALK_CLOSE("npc.default.talk-close.enabled", (Object)false), 
        DEFAULT_TALK_CLOSE_RANGE("Default talk close range in blocks", "npc.default.talk-close.range", (Object)5), 
        DEFAULT_TEXT("npc.default.talk-close.text.0", (Object)"Hi, I'm <npc>!") {
            public void loadFromKey(final DataKey root) {
                final List<String> list = new ArrayList<String>();
                for (final DataKey key : root.getRelative("npc.default.talk-close.text").getSubKeys()) {
                    list.add(key.getString(""));
                }
                this.value = list;
            }
        }, 
        DEFAULT_TEXT_DELAY_MAX("Default maximum delay when talking to players", "npc.text.default-random-text-delay-max", (Object)"10s"), 
        DEFAULT_TEXT_DELAY_MIN("Default minimum delay when talking to players", "npc.text.default-random-text-delay-min", (Object)"5s"), 
        DEFAULT_TEXT_SPEECH_BUBBLE_DURATION("Default duration that speech bubbles show up for", "npc.text.speech-bubble-ticks", "npc.text.speech-bubble-duration", (Object)"50t"), 
        DISABLE_LOOKCLOSE_WHILE_NAVIGATING("Whether to disable look close while pathfinding", "npc.default.look-close.disable-while-navigating", (Object)true), 
        DISABLE_MC_NAVIGATION_FALLBACK("Minecraft will pick a 'close-enough' location when pathfinding to a block if it can't find a direct path<br>Disabled by default", "npc.pathfinding.disable-mc-fallback-navigation", (Object)true), 
        DISABLE_TABLIST("Whether to remove NPCs from the tablist", "npc.tablist.disable", (Object)true), 
        ENTITY_SPAWN_WAIT_DURATION("Entities are no longer spawned until the chunks are loaded from disk<br>Wait for chunk loading for one second by default, increase if your disk is slow", "general.entity-spawn-wait-ticks", "general.wait-for-entity-spawn", (Object)"1s"), 
        ERROR_COLOUR("general.color-scheme.message-error", (Object)"<red>"), 
        FOLLOW_ACROSS_WORLDS("Whether /npc follow will teleport across worlds to follow its target", "npc.follow.teleport-across-worlds", (Object)false), 
        HIGHLIGHT_COLOUR("general.color-scheme.message-highlight", (Object)"yellow"), 
        HOLOGRAM_UPDATE_RATE("How often to update hologram names (including placeholders)", "npc.hologram.update-rate-ticks", "npc.hologram.update-rate", (Object)"1s"), 
        INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY("How long to wait before sending skins to joined players", "npc.skins.player-join-update-delay-ticks", "npc.skins.player-join-update-delay", (Object)"3s"), 
        KEEP_CHUNKS_LOADED("Whether to keep NPC chunks loaded", "npc.chunks.always-keep-loaded", (Object)false), 
        LOCALE("Controls translation files - defaults to your system language, set to en if English required", "general.translation.locale", (Object)""), 
        MAX_CONTROLLABLE_GROUND_SPEED("The maximum speed that controllable NPCs can reach, in Minecraft velocity units", "npc.controllable.max-ground-speed", (Object)0.5), 
        MAX_NPC_LIMIT_CHECKS("How many permissions to check when creating NPCs<br>Only change if you have a permission limit greater than this", "npc.limits.max-permission-checks", (Object)100), 
        MAX_NPC_SKIN_RETRIES("How many times to try load NPC skins (due to Minecraft rate-limiting skin requests, should rarely be less than 5", "npc.skins.max-retries", (Object)(-1)), 
        MAX_PACKET_ENTRIES("npc.limits.max-packet-entries", (Object)15), 
        MAX_TEXT_RANGE("The maximum range in blocks for chatting", "npc.chat.options.max-text-range", (Object)500), 
        MAXIMUM_ASTAR_ITERATIONS("The maximum number of blocks to check when pathfinding", "npc.pathfinding.maximum-new-pathfinder-iterations", "npc.pathfinding.new-finder.maximum-iterations", (Object)768), 
        MAXIMUM_VISITED_NODES("The maximum number of blocks to check when MINECRAFT pathfinding", "npc.pathfinding.maximum-visited-nodes", "npc.pathfinding.maximum-visited-blocks", (Object)768), 
        MESSAGE_COLOUR("general.color-scheme.message", (Object)"<green>"), 
        NEW_PATHFINDER_CHECK_BOUNDING_BOXES("Whether to check bounding boxes when pathfinding such as between fences, inside doors, or other half-blocks", "npc.pathfinding.new-finder.check-bounding-boxes", (Object)false), 
        NEW_PATHFINDER_OPENS_DOORS("Whether to open doors while pathfinding (should close them as well)", "npc.pathfinding.new-finder.open-doors", (Object)false), 
        NPC_ATTACK_DISTANCE("The range in blocks before attacking the target", "npc.pathfinding.attack-range", (Object)1.75), 
        NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN("The global cooldown before a command can be used again, must be in seconds", "npc.commands.global-delay-seconds", "npc.commands.global-cooldown", (Object)"1s"), 
        NPC_COMMAND_MAXIMUM_TIMES_USED_MESSAGE("npc.commands.error-messages.maximum-times-used", (Object)"You have reached the maximum number of uses ({0})."), 
        NPC_COMMAND_MISSING_ITEM_MESSAGE("npc.commands.error-messages.missing-item", (Object)"Missing {1} {0}"), 
        NPC_COMMAND_NO_PERMISSION_MESSAGE("npc.commands.error-messages.no-permission", (Object)"You don't have permission to do that."), 
        NPC_COMMAND_NOT_ENOUGH_EXPERIENCE_MESSAGE("npc.commands.error-messages.not-enough-experience", (Object)"You need at least {0} experience."), 
        NPC_COMMAND_NOT_ENOUGH_MONEY_MESSAGE("npc.commands.error-messages.not-enough-money", (Object)"You need at least ${0}."), 
        NPC_COMMAND_ON_COOLDOWN_MESSAGE("npc.commands.error-messages.on-cooldown", (Object)"Please wait for {minutes} minutes and {seconds_over} seconds."), 
        NPC_COMMAND_ON_GLOBAL_COOLDOWN_MESSAGE("npc.commands.error-messages.on-global-cooldown", (Object)"Please wait for {minutes} minutes and {seconds_over} seconds."), 
        NPC_COST("The default cost to create an NPC", "economy.npc.cost", (Object)100.0), 
        NPC_SKIN_RETRY_DELAY("How long before retrying skin requests (typically due to Mojang rate limiting)", "npc.skins.retry-delay", (Object)"5s"), 
        NPC_SKIN_ROTATION_UPDATE_DEGREES("npc.skins.rotation-update-degrees", (Object)90.0f), 
        NPC_SKIN_USE_LATEST("npc.skins.use-latest-by-default", (Object)false), 
        NPC_SKIN_VIEW_DISTANCE("npc.skins.view-distance", (Object)100.0), 
        NPC_WATER_SPEED_MODIFIER("Movement speed percentage increase while in water", "npc.movement.water-speed-modifier", (Object)1.15f), 
        PACKET_HOLOGRAMS("Use packet NPCs for name holograms (experimental)", "npc.use-packet-holograms", (Object)false), 
        PACKET_UPDATE_DELAY("npc.packets.update-delay", (Object)30), 
        PATHFINDER_FALL_DISTANCE("The default allowed maximum fall distance when pathfinding, set to -1 to use the Minecraft value", "npc.pathfinding.allowed-fall-distance", (Object)(-1)), 
        PLACEHOLDER_SKIN_UPDATE_FREQUENCY("How often to update placeholders", "npc.skins.placeholder-update-frequency-ticks", "npc.skins.placeholder-update-frequency", (Object)"5m"), 
        PLAYER_TELEPORT_DELAY("npc.delay-player-teleport-ticks", "npc.delay-player-teleport", (Object)(-1)), 
        REMOVE_PLAYERS_FROM_PLAYER_LIST("Whether to remove NPCs from the Java list of players", "npc.player.remove-from-list", (Object)true), 
        RESOURCE_PACK_PATH("The resource pack path to save resource packs to", "general.resource-pack-path", (Object)"plugins/Citizens/resourcepack"), 
        SAVE_TASK_DELAY("How often to save NPCs to disk", "storage.save-task.delay", (Object)"1hr"), 
        SELECTION_ITEM("The default item in hand to select an NPC", "npc.selection.item", (Object)"stick"), 
        SELECTION_MESSAGE("npc.selection.message", (Object)"Selected [[<npc>]] (ID [[<id>]])."), 
        SERVER_OWNS_NPCS("Whether the server owns NPCs rather than individual players", "npc.server-ownership", (Object)false), 
        STORAGE_FILE("storage.file", (Object)"saves.yml"), 
        STORAGE_TYPE("Although technically Citizens can use NBT storage, it is not well tested and YAML is recommended", "storage.type", (Object)"yaml"), 
        TABLIST_REMOVE_PACKET_DELAY("How long to wait before sending the tablist remove packet", "npc.tablist.remove-packet-delay", (Object)"1t"), 
        TALK_CLOSE_TO_NPCS("Whether to talk to NPCs (and therefore bystanders) as well as players", "npc.chat.options.talk-to-npcs", (Object)true), 
        TALK_ITEM("The item filter to talk with", "npc.text.talk-item", (Object)"*"), 
        USE_BOAT_CONTROLS("Whether to change vehicle direction with movement instead of strafe controls", "npc.controllable.use-boat-controls", (Object)true), 
        USE_NEW_PATHFINDER("Whether to use the Citizens pathfinder instead of the Minecraft pathfinder<br>Much more flexible, but may have different performance characteristics", "npc.pathfinding.use-new-finder", (Object)false), 
        USE_SCOREBOARD_TEAMS("npc.scoreboard-teams.enable", (Object)true), 
        WARN_ON_RELOAD("general.reload-warning-enabled", (Object)true);
        
        protected String comments;
        private Duration duration;
        protected String migrate;
        protected String path;
        protected Object value;
        
        private Setting(final String path, final Object value) {
            this.path = path;
            this.value = value;
        }
        
        private Setting(final String migrate, final String path, final Object value) {
            if (migrate.contains(".")) {
                this.migrate = migrate;
            }
            else {
                this.comments = migrate;
            }
            this.path = path;
            this.value = value;
        }
        
        private Setting(final String comments, final String migrate, final String path, final Object value) {
            this.migrate = migrate;
            this.comments = comments;
            this.path = path;
            this.value = value;
        }
        
        public boolean asBoolean() {
            return (boolean)this.value;
        }
        
        public double asDouble() {
            return ((Number)this.value).doubleValue();
        }
        
        public float asFloat() {
            return ((Number)this.value).floatValue();
        }
        
        public int asInt() {
            if (this.value instanceof String) {
                return Integer.parseInt(this.value.toString());
            }
            return ((Number)this.value).intValue();
        }
        
        public List<String> asList() {
            if (!(this.value instanceof List)) {
                this.value = Lists.newArrayList(new Object[] { this.value });
            }
            return (List)this.value;
        }
        
        public int asSeconds() {
            if (this.duration == null) {
                this.duration = SpigotUtil.parseDuration(this.asString());
            }
            return Util.convert(TimeUnit.SECONDS, this.duration);
        }
        
        public String asString() {
            return this.value.toString();
        }
        
        public int asTicks() {
            if (this.duration == null) {
                this.duration = SpigotUtil.parseDuration(this.asString());
            }
            return Util.toTicks(this.duration);
        }
        
        protected void loadFromKey(final DataKey root) {
            if (Settings.SUPPORTS_SET_COMMENTS && root.keyExists(this.path)) {
                try {
                    ((YamlStorage.YamlKey)root).getSection("").setComments(this.path, (List)((this.comments == null) ? null : Arrays.asList(this.comments.split("<br>"))));
                }
                catch (final Throwable t) {
                    Settings.SUPPORTS_SET_COMMENTS = false;
                }
            }
            if (this.migrate != null && root.keyExists(this.migrate) && !root.keyExists(this.path)) {
                this.value = root.getRaw(this.migrate);
                root.removeKey(this.migrate);
            }
            else {
                this.value = root.getRaw(this.path);
            }
        }
        
        protected void setAtKey(final DataKey root) {
            root.setRaw(this.path, this.value);
        }
    }
}
