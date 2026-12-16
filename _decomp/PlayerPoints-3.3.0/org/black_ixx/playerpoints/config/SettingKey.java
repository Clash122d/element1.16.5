// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.config;

import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSettingSerializers;
import java.util.ArrayList;
import java.util.Collections;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSettingSerializer;
import org.black_ixx.playerpoints.libs.rosegarden.config.CommentedConfigurationSection;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSetting;
import java.util.List;

public class SettingKey
{
    private static final List<RoseSetting<?>> KEYS;
    public static final RoseSetting<Boolean> VAULT;
    public static final RoseSetting<String> VAULT_PRIORITY;
    public static final RoseSetting<Boolean> TREASURY;
    public static final RoseSetting<String> TREASURY_PRIORITY;
    public static final RoseSetting<Integer> LEADERBOARD_PER_PAGE;
    public static final RoseSetting<Integer> CACHE_DURATION;
    public static final RoseSetting<Boolean> BUNGEECORD_SEND_UPDATES;
    public static final RoseSetting<Boolean> LEADERBOARD_DISABLE;
    public static final RoseSetting<Integer> LEADERBOARD_PLACEHOLDER_ENTRIES;
    public static final RoseSetting<Integer> LEADERBOARD_PLACEHOLDER_REFRESH_INTERVAL;
    public static final RoseSetting<Integer> STARTING_BALANCE;
    public static final RoseSetting<CommentedConfigurationSection> VOTE;
    public static final RoseSetting<Boolean> VOTE_ENABLED;
    public static final RoseSetting<Integer> VOTE_AMOUNT;
    public static final RoseSetting<Boolean> VOTE_ONLINE;
    public static final RoseSetting<String> BASE_COMMAND_REDIRECT;
    public static final RoseSetting<CommentedConfigurationSection> LEGACY_DATABASE;
    public static final RoseSetting<Boolean> LEGACY_DATABASE_MODE;
    public static final RoseSetting<String> LEGACY_DATABASE_NAME;
    
    private static <T> RoseSetting<T> create(final String key, final RoseSettingSerializer<T> serializer, final T defaultValue, final String... comments) {
        final RoseSetting<T> setting = RoseSetting.backed(PlayerPoints.getInstance(), key, serializer, defaultValue, comments);
        SettingKey.KEYS.add(setting);
        return setting;
    }
    
    private static RoseSetting<CommentedConfigurationSection> create(final String key, final String... comments) {
        final RoseSetting<CommentedConfigurationSection> setting = RoseSetting.backedSection(PlayerPoints.getInstance(), key, comments);
        SettingKey.KEYS.add(setting);
        return setting;
    }
    
    public static List<RoseSetting<?>> getKeys() {
        return Collections.unmodifiableList((List<? extends RoseSetting<?>>)SettingKey.KEYS);
    }
    
    private SettingKey() {
    }
    
    static {
        KEYS = new ArrayList<RoseSetting<?>>();
        VAULT = create("vault", RoseSettingSerializers.BOOLEAN, false, "Should we register with Vault as a currency manager?");
        VAULT_PRIORITY = create("vault-priority", RoseSettingSerializers.STRING, "Low", "The priority level to use for the Vault hook", "Higher priorities will allow PlayerPoints to load before other economy plugins", "Valid values: [Lowest, Low, Normal, High, Highest]");
        TREASURY = create("treasury", RoseSettingSerializers.BOOLEAN, false, "Should we register with Treasury as a currency manager?");
        TREASURY_PRIORITY = create("treasury-priority", RoseSettingSerializers.STRING, "LOW", "The priority level to use for the Treasury hook", "Higher priorities will allow PlayerPoints to load before other economy plugins", "Valid values: [LOW, NORMAL, HIGH]");
        LEADERBOARD_PER_PAGE = create("leaderboard-per-page", RoseSettingSerializers.INTEGER, 10, "The number of players to be displayed per page on the leaderboard?");
        CACHE_DURATION = create("cache-duration", RoseSettingSerializers.INTEGER, 30, "The number of seconds to hold a player's points in cache before being released");
        BUNGEECORD_SEND_UPDATES = create("bungeecord-send-updates", RoseSettingSerializers.BOOLEAN, true, "Should we send updates to other servers when a player's points value changes?", "This should work for any type of proxy");
        LEADERBOARD_DISABLE = create("leaderboard-disable", RoseSettingSerializers.BOOLEAN, false, "Should the leaderboard be disabled?", "Setting this to true will cause leaderboard placeholders to no longer function");
        LEADERBOARD_PLACEHOLDER_ENTRIES = create("leaderboard-placeholder-entries", RoseSettingSerializers.INTEGER, 10, "The number of entries to keep updated in the leaderboard placeholder", "Only a certain number of leaderboard entries can be available at a time", "Accessing an entry that does not exist will display a placeholder message instead");
        LEADERBOARD_PLACEHOLDER_REFRESH_INTERVAL = create("leaderboard-placeholder-refresh-interval", RoseSettingSerializers.INTEGER, 15, "The number of seconds between leaderboard placeholder updates");
        STARTING_BALANCE = create("starting-balance", RoseSettingSerializers.INTEGER, 0, "The amount of points new players will start with");
        VOTE = create("vote", "Votifier hook settings");
        VOTE_ENABLED = create("vote.enabled", RoseSettingSerializers.BOOLEAN, false, "If the votifier hook should be enabled");
        VOTE_AMOUNT = create("vote.amount", RoseSettingSerializers.INTEGER, 100, "How many points should be awarded per vote");
        VOTE_ONLINE = create("vote.online", RoseSettingSerializers.BOOLEAN, false, "Should points only be awarded when the player who voted is online?");
        BASE_COMMAND_REDIRECT = create("base-command-redirect", RoseSettingSerializers.STRING, "me", "Which command should we redirect to when using '/points' with no subcommand specified?", "You can use any points command here that does not take any arguments", "If left as blank, the default behavior of showing '/points me' with bypassed permissions will be used");
        LEGACY_DATABASE = create("legacy-database-mode", "Are you upgrading from a much older version of PlayerPoints?", "If you have done anything special with the database settings previously, you may need this", "WARNING: This setting may be removed in the future. Try to get your database updated to use the new format!");
        LEGACY_DATABASE_MODE = create("legacy-database-mode.enabled", RoseSettingSerializers.BOOLEAN, false, "Should we use legacy database mode?");
        LEGACY_DATABASE_NAME = create("legacy-database-mode.table-name", RoseSettingSerializers.STRING, "playerpoints", "The name of the legacy database table");
    }
}
