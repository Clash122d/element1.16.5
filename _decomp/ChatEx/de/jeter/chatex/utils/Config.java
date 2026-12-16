// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.io.IOException;
import de.jeter.chatex.ChatEx;
import org.bukkit.configuration.ConfigurationSection;
import java.util.List;
import java.io.File;
import org.bukkit.configuration.file.YamlConfiguration;

public enum Config
{
    CHECK_UPDATE("check-for-updates", (Object)true, "Should the plugin check for updates by itself?"), 
    B_STATS("enable-bstats", (Object)true, "Do you want to use bstats?"), 
    BUNGEECORD("bungeecord", (Object)false, "If you use bungeecord, players can chat cross-server wide with the range mode (! in front of the message)."), 
    CROSS_SERVER_TIMEOUT("cross_server_timeout", (Object)3, "If this timeout (In seconds) is exceeded the cross-server-message will not be send."), 
    FORMAT("message-format", (Object)"%prefix%displayname%suffix: %message", "The standard message-format."), 
    GLOBALFORMAT("global-message-format", (Object)"&9[%world] %prefix%displayname%suffix: &e%message", "The message-format if ranged-mode is enabled."), 
    MULTIPREFIXES("multi-prefixes", (Object)false, "Should the multi-prefixes be enabled?"), 
    MULTISUFFIXES("multi-suffixes", (Object)false, "Should the multi-suffixes be enabled?"), 
    RANGEMODE("ranged-mode", (Object)false, "Should the ranged-mode be enabled?"), 
    ADS_IN_COMMAND("Ads.Command", (Object)"&c\u0420\u0435\u043a\u043b\u0430\u043c\u0430 \u0441 \u043a\u043e\u043c\u0430\u043d\u0434\u0435?", "Ads command"), 
    ALLOWED_CHARS_STATE("chars.enable", (Object)true, "Allowed chars filter"), 
    ALLOWED_CHARS("chars.allowed", (Object)"[\u0430-\u044f\u0410-\u042fa-zA-Z0-90-9.,~`!$%^:&?*\\] \\[<>;\"'#\u2116@§\\(\\)\\/\\\\]", "Allowed chars"), 
    CHAR_COMMANDS("chars.commands", (Object)Lists.newArrayList((Object[])new String[] { "ban", "kick" }), "Error message"), 
    WRONG_CHAR_ERROR_COMMAND("chars.error-command", (Object)"&c\u0423\u0431\u0435\u0440\u0438\u0442\u0435 \u043f\u043b\u043e\u0445\u0438\u0435 \u0441\u0438\u043c\u0432\u043e\u043b\u044b \u0438\u0437 \u043a\u043e\u043c\u0430\u043d\u0434\u044b!", "Error message"), 
    WRONG_CHAR_ERROR("chars.error", (Object)"&c\u0423\u0431\u0435\u0440\u0438\u0442\u0435 \u043f\u043b\u043e\u0445\u0438\u0435 \u0441\u0438\u043c\u0432\u043e\u043b\u044b \u0438\u0437 \u0441\u0432\u043e\u0435\u0433\u043e \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u044f!", "Error message"), 
    RANGEPREFIX("ranged-prefix", (Object)"!", "The Prefix to use for Range Mode"), 
    SHOW_NO_RECEIVER_MSG("show-no-players-near", (Object)true, "Should we check if any player would receiver your chat message?"), 
    RANGE("chat-range", (Object)100, "The range to talk to other players. Set to -1 to enable world-wide-chat"), 
    LOGCHAT("logChat", (Object)false, "Should the chat be logged?"), 
    DEBUG("debug", (Object)false, "Should the debug log be enabled?"), 
    LOCALE("Locale", (Object)"en-EN", "Which language do you want? (You can choose betwenn de-DE, fr-FR, pt-BR, zh-CN and en-EN by default.)"), 
    ADS_ENABLED("Ads.Enabled", (Object)true, "Should we check for ads?"), 
    ADS_BYPASS("Ads.Bypass", (Object)Arrays.asList("127.0.0.1", "my-domain.com"), "A list with allowed ips or domains."), 
    ADS_LOG("Ads.Log", (Object)true, "Should the ads be logged in a file?"), 
    ADS_SMART_MANAGER("Ads.SmartManager", (Object)true, "Should the \"Smart Manager\" be used? (For more information read: https://github.com/TheJeterLP/ChatEx/wiki/Ad-Manager)"), 
    ADS_SMART_DOMAIN_ENDINGS("Ads.SmartConfig.DomainEndings", (Object)Arrays.asList("com", "net", "org", "de", "icu", "uk", "ru", "me", "info", "top", "xyz", "tk", "cn", "ga", "cf", "nl", "eu"), "The endings the SmartManager applies the multiplier to."), 
    ADS_REPLACE_COMMAS("Ads.ReplaceCommas", (Object)false, "Should commas be replaced with \".\" for the add test?"), 
    ADS_SMART_MULTIPLIER("Ads.SmartConfig.Multiplier", (Object)4, "If a domain pattern contains an ending from Ads.SmartConfig.DomainEndings the score get multiplied by this number."), 
    ADS_SMART_UN_MULTIPLIER("Ads.SmartConfig.UnMultiplier", (Object)1, "If a domain pattern contains NOT an ending from Ads.SmartConfig.DomainEndings the score get multiplied by this number."), 
    ADS_THRESHOLD("Ads.Threshold.Block", (Object)0.3, "The threshold required to cancel a message."), 
    ADS_REDUCE_THRESHOLD("Ads.Threshold.ReduceThreshold", (Object)0.1, "How much threshold is removed per message"), 
    ADS_MAX_LENGTH("Ads.Threshold.MaxLinkLength", (Object)10, "What the max detected link length is (For more information read: https://github.com/TheJeterLP/ChatEx/wiki/Ad-Manager)"), 
    ANTISPAM_SECONDS("AntiSpam.Seconds", (Object)5, "The delay between player messages to prevent spam"), 
    ANTISPAM_ENABLED("AntiSpam.Enable", (Object)true, "Should antispam be enabled?"), 
    BLOCKED_WORDS("BlockedWords", (Object)Arrays.asList("shit", "@everyone"), "A list of words that should be blocked."), 
    CHANGE_TABLIST_NAME("Tablist.Change", (Object)true, "Do you want to have the prefixes and suffixes in the tablist?"), 
    TABLIST_FORMAT("Tablist.format", (Object)"%prefix%player%suffix", "The format of the tablist name"), 
    CHANGE_JOIN_AND_QUIT("Messages.JoinAndQuit.Enabled", (Object)false, "Do you want to change the join and the quit messages?"), 
    RGB_COLORS("colors", (Object)null, "Requires 1.16+, Colors you want to use."), 
    RGB_COLORS_EXAMPLE("colors.$g", (Object)"#00ff00", "Default color code. &g in chat will be used with the #00ff00."), 
    AFK_PLACEHOLDER("AfkPlaceholder.Enabled", (Object)false, "Enable the %afk placeholder. You can use it to display AFK players on tablist. (Requires Essentials or Purpur)."), 
    AFK_FORMAT("AfkPlaceholder.format", (Object)"&r[&7AFK&r] ", "The format of the afk placeholder.");
    
    private final Object value;
    private final String path;
    private final String description;
    private static YamlConfiguration cfg;
    private static final File f;
    
    private Config(final String path, final Object val, final String description) {
        this.path = path;
        this.value = val;
        this.description = description;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public Object getDefaultValue() {
        return this.value;
    }
    
    public boolean getBoolean() {
        return Config.cfg.getBoolean(this.path);
    }
    
    public double getDouble() {
        return Config.cfg.getDouble(this.path);
    }
    
    public int getInt() {
        return Config.cfg.getInt(this.path);
    }
    
    public String getString() {
        return Utils.replaceColors(Config.cfg.getString(this.path));
    }
    
    public List<String> getStringList() {
        return Config.cfg.getStringList(this.path);
    }
    
    public ConfigurationSection getConfigurationSection() {
        return Config.cfg.getConfigurationSection(this.path);
    }
    
    public static void load() {
        ChatEx.getInstance().getDataFolder().mkdirs();
        reload(false);
        final StringBuilder header = new StringBuilder();
        for (final Config c : values()) {
            header.append(c.getPath()).append(": ").append(c.getDescription()).append(System.lineSeparator());
            if (!Config.cfg.contains(c.getPath())) {
                c.set(c.getDefaultValue(), false);
            }
        }
        Config.cfg.options().header(header.toString());
        try {
            Config.cfg.save(Config.f);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void set(final Object value, final boolean save) {
        Config.cfg.set(this.path, value);
        if (save) {
            try {
                Config.cfg.save(Config.f);
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
            reload(false);
        }
    }
    
    public static void reload(final boolean complete) {
        if (!complete) {
            Config.cfg = YamlConfiguration.loadConfiguration(Config.f);
            return;
        }
        load();
    }
    
    static {
        f = new File(ChatEx.getInstance().getDataFolder(), "config.yml");
    }
}
