// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.bukkit.ChatColor;
import java.io.BufferedWriter;
import java.util.Iterator;
import java.nio.file.Path;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.Collection;
import java.io.BufferedReader;
import java.util.HashMap;
import org.apache.commons.lang.StringUtils;
import java.io.Reader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import java.io.File;
import java.util.Map;
import org.bukkit.configuration.Configuration;
import java.util.ArrayList;

public final class Settings
{
    private final CombatTagPlus plugin;
    
    Settings(final CombatTagPlus plugin) {
        this.plugin = plugin;
        this.load();
    }
    
    public void load() {
        final Configuration defaults = this.plugin.getConfig().getDefaults();
        defaults.set("disabled-worlds", (Object)new ArrayList());
        defaults.set("command-blacklist", (Object)new ArrayList());
        defaults.set("command-whitelist", (Object)new ArrayList());
    }
    
    public void update() {
        final List<Map<String, Object>> config = new ArrayList<Map<String, Object>>();
        final Path path = Paths.get(this.plugin.getDataFolder().getAbsolutePath() + File.separator + "config.yml", new String[0]);
        final YamlConfiguration defaultConfig = YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(this.plugin.getResource("config.yml")));
        for (String key : defaultConfig.getKeys(true)) {
            final String oneLineKey = StringUtils.repeat("  ", key.split(".").length) + key + ": ";
            final Map<String, Object> section = new HashMap<String, Object>();
            section.put("key", oneLineKey);
            if (key.equals("config-version")) {
                section.put("value", defaultConfig.get(key));
            }
            else if (this.plugin.getConfig().get(key) != null) {
                section.put("value", this.plugin.getConfig().get(key));
            }
            else {
                section.put("value", defaultConfig.get(key));
            }
            config.add(section);
        }
        try (final BufferedReader br = new BufferedReader(new InputStreamReader(this.plugin.getResource("config.yml")))) {
            String previous = null;
            final List<String> comments = new ArrayList<String>();
            String current;
            while ((current = br.readLine()) != null) {
                if (previous != null && previous.matches("(| +)#.*")) {
                    comments.add(previous);
                }
                else {
                    comments.clear();
                }
                for (final Map<String, Object> section2 : config) {
                    if (section2.get("key") == null) {
                        continue;
                    }
                    if (comments.isEmpty()) {
                        continue;
                    }
                    final String key2 = section2.get("key").toString();
                    if (!current.startsWith(key2.substring(0, key2.length() - 1))) {
                        continue;
                    }
                    section2.put("comments", new ArrayList(comments));
                }
                previous = current;
            }
        }
        catch (final IOException e) {
            this.plugin.getLogger().severe("**CONFIG ERROR**");
            this.plugin.getLogger().severe("Failed to read from default config within plugin jar.");
            e.printStackTrace();
        }
        try {
            final BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new OpenOption[0]);
            try {
                for (int i = 0; i < config.size(); ++i) {
                    final Map<String, Object> section3 = config.get(i);
                    if (section3.get("key") != null) {
                        if (section3.get("value") != null) {
                            final Object comments2 = section3.get("comments");
                            if (comments2 != null && comments2 instanceof List) {
                                for (final Object o : (List)comments2) {
                                    writer.write(o.toString());
                                    writer.newLine();
                                }
                            }
                            final String key3 = section3.get("key").toString();
                            writer.write(key3);
                            final Object value = section3.get("value");
                            if (value instanceof String) {
                                writer.write("'" + String.valueOf(value));
                            }
                            else if (value instanceof final List list) {
                                final int indent = key3.length() - key3.replace(" ", "").length() - 1;
                                for (Object s : list) {
                                    writer.newLine();
                                    writer.write(StringUtils.repeat(" ", indent) + "  - '" + s.toString());
                                }
                            }
                            else {
                                writer.write(value.toString());
                            }
                            if (config.size() > i + 1) {
                                writer.newLine();
                                writer.newLine();
                            }
                        }
                    }
                }
                if (writer != null) {
                    writer.close();
                }
            }
            catch (final Throwable t2) {
                if (writer != null) {
                    try {
                        writer.close();
                    }
                    catch (final Throwable exception2) {
                        t2.addSuppressed(exception2);
                    }
                }
                throw t2;
            }
        }
        catch (final IOException e) {
            this.plugin.getLogger().severe("**CONFIG ERROR**");
            this.plugin.getLogger().severe("Failed to write an updated config to the disk.");
            e.printStackTrace();
        }
        this.plugin.reloadConfig();
        this.load();
    }
    
    public int getConfigVersion() {
        return this.plugin.getConfig().getInt("config-version", 0);
    }
    
    public int getLatestConfigVersion() {
        return this.plugin.getConfig().getDefaults().getInt("config-version", 0);
    }
    
    public boolean isOutdated() {
        return this.getConfigVersion() < this.getLatestConfigVersion();
    }
    
    public int getTagDuration() {
        return this.plugin.getConfig().getInt("tag-duration", 15);
    }
    
    public String getTeleportTargetPlayerInCombat() {
        final String message = this.plugin.getConfig().getString("teleport-target-player-in-combat", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getRequestAcceptMessage() {
        final String message = this.plugin.getConfig().getString("request-accept-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getNearNonPvpMessage() {
        final String message = this.plugin.getConfig().getString("near-non-pvp", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getTagMessage() {
        final String message = this.plugin.getConfig().getString("tag-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getTagUnknownMessage() {
        final String message = this.plugin.getConfig().getString("tag-unknown-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getUntagMessage() {
        final String message = this.plugin.getConfig().getString("untag-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean resetTagOnPearl() {
        return this.plugin.getConfig().getBoolean("reset-tag-on-pearl");
    }
    
    public boolean playEffect() {
        return this.plugin.getConfig().getBoolean("play-effect");
    }
    
    public boolean alwaysSpawn() {
        return this.plugin.getConfig().getBoolean("always-spawn");
    }
    
    public boolean mobTagging() {
        return this.plugin.getConfig().getBoolean("mob-tagging");
    }
    
    public int getLogoutWaitTime() {
        return this.plugin.getConfig().getInt("logout-wait-time", 10);
    }
    
    public String getLogoutCancelledMessage() {
        final String message = this.plugin.getConfig().getString("logout-cancelled-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getLogoutSuccessMessage() {
        final String message = this.plugin.getConfig().getString("logout-success-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getLogoutPendingMessage() {
        final String message = this.plugin.getConfig().getString("logout-pending-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean instantlyKill() {
        return this.plugin.getConfig().getBoolean("instantly-kill");
    }
    
    public boolean untagOnKick() {
        return this.plugin.getConfig().getBoolean("untag-on-kick");
    }
    
    public List<String> getUntagOnKickBlacklist() {
        return this.plugin.getConfig().getStringList("untag-on-kick-blacklist");
    }
    
    public boolean onlyTagAttacker() {
        return this.plugin.getConfig().getBoolean("only-tag-attacker");
    }
    
    public boolean disableSelfTagging() {
        return this.plugin.getConfig().getBoolean("disable-self-tagging");
    }
    
    public boolean disableBlockEdit() {
        return this.plugin.getConfig().getBoolean("disable-block-edit");
    }
    
    public String getDisableBlockEditMessage() {
        final String message = this.plugin.getConfig().getString("disable-block-edit-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean disableStorageAccess() {
        return this.plugin.getConfig().getBoolean("disable-storage-access");
    }
    
    public String getDisableStorageAccessMessage() {
        final String message = this.plugin.getConfig().getString("disable-storage-access-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean disableCreativeTags() {
        return this.plugin.getConfig().getBoolean("disable-creative-tags");
    }
    
    public boolean disableEnderpearls() {
        return this.plugin.getConfig().getBoolean("disable-enderpearls");
    }
    
    public String getDisableEnderpearlsMessage() {
        final String message = this.plugin.getConfig().getString("disable-enderpearls-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean disableFlying() {
        return this.plugin.getConfig().getBoolean("disable-flying");
    }
    
    public String getDisableFlyingMessage() {
        final String message = this.plugin.getConfig().getString("disable-flying-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean disableTeleportation() {
        return this.plugin.getConfig().getBoolean("disable-teleportation");
    }
    
    public String getDisableTeleportationMessage() {
        final String message = this.plugin.getConfig().getString("disable-teleportation-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean disableCrafting() {
        return this.plugin.getConfig().getBoolean("disable-crafting");
    }
    
    public String getDisableCraftingMessage() {
        final String message = this.plugin.getConfig().getString("disable-crafting-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public int getNpcDespawnTime() {
        return this.plugin.getConfig().getInt("npc-despawn-time", 60);
    }
    
    public int getNpcDespawnMillis() {
        return this.getNpcDespawnTime() * 1000;
    }
    
    public boolean resetDespawnTimeOnHit() {
        return this.plugin.getConfig().getBoolean("reset-despawn-time-on-hit");
    }
    
    public boolean generateRandomName() {
        return this.plugin.getConfig().getBoolean("generate-random-name");
    }
    
    public String getRandomNamePrefix() {
        return this.plugin.getConfig().getString("random-name-prefix");
    }
    
    public String getKillMessage() {
        final String message = this.plugin.getConfig().getString("kill-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getKillMessageItem() {
        final String message = this.plugin.getConfig().getString("kill-message-item", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean useBarApi() {
        return this.plugin.getConfig().getBoolean("barapi");
    }
    
    public String getBarApiEndedMessage() {
        final String message = this.plugin.getConfig().getString("barapi-ended-message", "&aYou are no longer in combat!");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public String getBarApiCountdownMessage() {
        final String message = this.plugin.getConfig().getString("barapi-countdown-message", "&eCombatTag: &f{remaining}");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean denySafezone() {
        return this.plugin.getConfig().getBoolean("deny-safezone");
    }
    
    public boolean denySafezoneEnderpearl() {
        return this.plugin.getConfig().getBoolean("deny-safezone-enderpearl");
    }
    
    public boolean useForceFields() {
        return this.plugin.getConfig().getBoolean("force-fields");
    }
    
    public int getForceFieldRadius() {
        return this.plugin.getConfig().getInt("force-field-radius");
    }
    
    public String getForceFieldMaterial() {
        return this.plugin.getConfig().getString("force-field-material");
    }
    
    public byte getForceFieldMaterialDamage() {
        return (byte)this.plugin.getConfig().getInt("force-field-material-damage");
    }
    
    public boolean useFactions() {
        return this.plugin.getConfig().getBoolean("factions");
    }
    
    public boolean useTowny() {
        return this.plugin.getConfig().getBoolean("towny");
    }
    
    public boolean useWorldGuard() {
        return this.plugin.getConfig().getBoolean("worldguard");
    }
    
    public List<String> getDisabledWorlds() {
        return this.plugin.getConfig().getStringList("disabled-worlds");
    }
    
    public String getDisabledCommandMessage() {
        final String message = this.plugin.getConfig().getString("disabled-command-message", "");
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public boolean isCommandBlacklisted(String message) {
        if (message.charAt(0) == '/') {
            message = message.substring(1);
        }
        message = message.toLowerCase();
        final Iterator iterator = this.plugin.getConfig().getStringList("command-whitelist").iterator();
        String command = null;
        while (iterator.hasNext()) {
            command = (String)iterator.next();
            if (command.equals("*") || message.equals(command) || message.startsWith(command)) {
                return false;
            }
        }
        final Iterator iterator2 = this.plugin.getConfig().getStringList("command-blacklist").iterator();
        while (iterator2.hasNext()) {
            command = (String)iterator2.next();
            if (command.equals("*") || message.equals(command) || message.startsWith(command)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean untagOnPluginTeleport() {
        return this.plugin.getConfig().getBoolean("untag-on-plugin-teleport");
    }
    
    public String getCommandUntagMessage() {
        return ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("command-untag-message"));
    }
    
    public String getCommandTagMessage() {
        return ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("command-tag-message"));
    }
    
    public String formatDuration(long seconds) {
        final List<String> parts = new ArrayList<String>();
        final TimeUnit[] array = { TimeUnit.DAYS, TimeUnit.HOURS, TimeUnit.MINUTES, TimeUnit.SECONDS };
        for (int length = array.length, i = 0; i < length; ++i) {
            final TimeUnit timeUnit = array[i];
            final long duration = seconds / TimeUnit.SECONDS.convert(1L, timeUnit);
            if (duration > 0L) {
                seconds -= TimeUnit.SECONDS.convert(duration, timeUnit);
                final String englishWord = timeUnit.name().toLowerCase(Locale.ENGLISH);
                final String durationWord = this.plugin.getConfig().getString("duration-words." + englishWord, englishWord);
                parts.add(duration + " " + durationWord);
            }
        }
        String formatted = StringUtils.join((Collection)parts, ", ");
        if (formatted.contains(", ")) {
            final int index = formatted.lastIndexOf(", ");
            final StringBuilder builder = new StringBuilder(formatted);
            formatted = builder.replace(index, index + 2, " and ").toString();
        }
        return formatted;
    }
}
