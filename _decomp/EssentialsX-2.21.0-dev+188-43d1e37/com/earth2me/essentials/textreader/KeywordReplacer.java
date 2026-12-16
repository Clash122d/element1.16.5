// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import com.earth2me.essentials.utils.EnumUtil;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import org.bukkit.Location;
import java.lang.management.ManagementFactory;
import com.earth2me.essentials.utils.DescParseTickFormat;
import java.util.Date;
import java.text.DateFormat;
import org.bukkit.entity.Player;
import java.util.HashMap;
import com.earth2me.essentials.IUser;
import com.earth2me.essentials.PlayerList;
import org.bukkit.World;
import java.text.NumberFormat;
import com.earth2me.essentials.utils.DateUtil;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.utils.FormatUtil;
import java.util.Map;
import java.util.Locale;
import java.util.regex.Matcher;
import com.earth2me.essentials.User;
import java.util.logging.Level;
import com.earth2me.essentials.ExecuteTimer;
import java.util.ArrayList;
import com.earth2me.essentials.CommandSource;
import java.util.EnumMap;
import net.ess3.api.IEssentials;
import java.util.List;
import java.util.regex.Pattern;
import org.bukkit.Statistic;

public class KeywordReplacer implements IText
{
    private static final Statistic PLAY_ONE_TICK;
    private static final Pattern KEYWORD;
    private static final Pattern KEYWORDSPLIT;
    private final transient IText input;
    private final transient List<String> replaced;
    private final transient IEssentials ess;
    private final transient boolean includePrivate;
    private final transient boolean replaceSpacesWithUnderscores;
    private final EnumMap<KeywordType, Object> keywordCache;
    
    public KeywordReplacer(final IText input, final CommandSource sender, final IEssentials ess) {
        this.keywordCache = new EnumMap<KeywordType, Object>(KeywordType.class);
        this.input = input;
        this.replaced = new ArrayList<String>(this.input.getLines().size());
        this.ess = ess;
        this.includePrivate = true;
        this.replaceSpacesWithUnderscores = false;
        this.replaceKeywords(sender);
    }
    
    public KeywordReplacer(final IText input, final CommandSource sender, final IEssentials ess, final boolean showPrivate) {
        this.keywordCache = new EnumMap<KeywordType, Object>(KeywordType.class);
        this.input = input;
        this.replaced = new ArrayList<String>(this.input.getLines().size());
        this.ess = ess;
        this.includePrivate = showPrivate;
        this.replaceSpacesWithUnderscores = false;
        this.replaceKeywords(sender);
    }
    
    public KeywordReplacer(final IText input, final CommandSource sender, final IEssentials ess, final boolean showPrivate, final boolean replaceSpacesWithUnderscores) {
        this.keywordCache = new EnumMap<KeywordType, Object>(KeywordType.class);
        this.input = input;
        this.replaced = new ArrayList<String>(this.input.getLines().size());
        this.ess = ess;
        this.includePrivate = showPrivate;
        this.replaceSpacesWithUnderscores = replaceSpacesWithUnderscores;
        this.replaceKeywords(sender);
    }
    
    private void replaceKeywords(final CommandSource sender) {
        final ExecuteTimer execTimer = new ExecuteTimer();
        execTimer.start();
        User user = null;
        if (sender.isPlayer()) {
            user = this.ess.getUser(sender.getPlayer());
        }
        execTimer.mark("User Grab");
        for (int i = 0; i < this.input.getLines().size(); ++i) {
            String line = this.input.getLines().get(i);
            if (line.startsWith("@")) {
                this.replaced.add(line);
            }
            else {
                final Matcher matcher = KeywordReplacer.KEYWORD.matcher(line);
                while (matcher.find()) {
                    final String fullMatch = matcher.group(0);
                    final String keywordMatch = matcher.group(1);
                    final String[] matchTokens = KeywordReplacer.KEYWORDSPLIT.split(keywordMatch);
                    line = this.replaceLine(line, fullMatch, matchTokens, user);
                }
                this.replaced.add(line);
            }
        }
        execTimer.mark("Text Replace");
        final String timeroutput = execTimer.end();
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "Keyword Replacer " + timeroutput);
        }
    }
    
    private String replaceLine(String line, final String fullMatch, final String[] matchTokens, final User user) {
        final String keyword = matchTokens[0];
        try {
            String replacer = null;
            final KeywordType validKeyword = KeywordType.valueOf(keyword);
            if (validKeyword.getType().equals(KeywordCachable.CACHEABLE) && this.keywordCache.containsKey(validKeyword)) {
                replacer = this.keywordCache.get(validKeyword).toString();
            }
            else if (validKeyword.getType().equals(KeywordCachable.SUBVALUE)) {
                String subKeyword = "";
                if (matchTokens.length > 1) {
                    subKeyword = matchTokens[1].toLowerCase(Locale.ENGLISH);
                }
                if (this.keywordCache.containsKey(validKeyword)) {
                    final Map<String, String> values = this.keywordCache.get(validKeyword);
                    if (values.containsKey(subKeyword)) {
                        replacer = values.get(subKeyword);
                    }
                }
            }
            if (validKeyword.isPrivate() && !this.includePrivate) {
                replacer = "";
            }
            if (replacer == null) {
                replacer = "";
                switch (validKeyword) {
                    case PLAYER:
                    case DISPLAYNAME: {
                        if (user != null) {
                            replacer = user.getDisplayName();
                            break;
                        }
                        break;
                    }
                    case USERNAME: {
                        if (user != null) {
                            replacer = user.getName();
                            break;
                        }
                        break;
                    }
                    case NICKNAME: {
                        if (user != null) {
                            final String nickname = user.getFormattedNickname();
                            replacer = ((nickname == null) ? user.getName() : nickname);
                            break;
                        }
                        break;
                    }
                    case PREFIX: {
                        if (user != null) {
                            final String prefix = FormatUtil.replaceFormat(this.ess.getPermissionsHandler().getPrefix(user.getBase()));
                            replacer = ((prefix == null) ? "" : prefix);
                            break;
                        }
                        break;
                    }
                    case SUFFIX: {
                        if (user != null) {
                            final String suffix = FormatUtil.replaceFormat(this.ess.getPermissionsHandler().getSuffix(user.getBase()));
                            replacer = ((suffix == null) ? "" : suffix);
                            break;
                        }
                        break;
                    }
                    case GROUP: {
                        if (user != null) {
                            replacer = user.getGroup();
                            break;
                        }
                        break;
                    }
                    case BALANCE: {
                        if (user != null) {
                            replacer = AdventureUtil.miniToLegacy(NumberUtil.displayCurrency(user.getMoney(), this.ess));
                            break;
                        }
                        break;
                    }
                    case MAILS: {
                        if (user != null) {
                            replacer = Integer.toString(user.getMailAmount());
                            break;
                        }
                        break;
                    }
                    case PLAYTIME: {
                        if (user != null) {
                            final long playtimeMs = System.currentTimeMillis() - user.getBase().getStatistic(KeywordReplacer.PLAY_ONE_TICK) * 50L;
                            replacer = DateUtil.formatDateDiff(playtimeMs);
                            break;
                        }
                        break;
                    }
                    case WORLD:
                    case WORLDNAME: {
                        if (user != null) {
                            final Location location = user.getLocation();
                            replacer = ((location == null || location.getWorld() == null) ? "" : location.getWorld().getName());
                            break;
                        }
                        break;
                    }
                    case ONLINE: {
                        int playerHidden = 0;
                        for (final User u : this.ess.getOnlineUsers()) {
                            if (u.isHidden()) {
                                ++playerHidden;
                            }
                        }
                        replacer = Integer.toString(this.ess.getOnlinePlayers().size() - playerHidden);
                        break;
                    }
                    case UNIQUE: {
                        replacer = NumberFormat.getInstance().format(this.ess.getUsers().getUserCount());
                        break;
                    }
                    case WORLDS: {
                        final StringBuilder worldsBuilder = new StringBuilder();
                        for (final World w : this.ess.getServer().getWorlds()) {
                            if (worldsBuilder.length() > 0) {
                                worldsBuilder.append(", ");
                            }
                            worldsBuilder.append(w.getName());
                        }
                        replacer = worldsBuilder.toString();
                        break;
                    }
                    case PLAYERLIST: {
                        Map<String, String> outputList;
                        if (this.keywordCache.containsKey(validKeyword)) {
                            outputList = this.keywordCache.get(validKeyword);
                        }
                        else {
                            final boolean showHidden = user == null || user.isAuthorized("essentials.list.hidden") || user.canInteractVanished();
                            final Map<String, List<User>> playerList = PlayerList.getPlayerLists(this.ess, user, showHidden);
                            outputList = new HashMap<String, String>();
                            for (final String groupName : playerList.keySet()) {
                                final List<User> groupUsers = playerList.get(groupName);
                                if (groupUsers != null && !groupUsers.isEmpty()) {
                                    outputList.put(groupName, PlayerList.listUsers(this.ess, groupUsers, " "));
                                }
                            }
                            final StringBuilder playerlistBuilder = new StringBuilder();
                            for (final Player p : this.ess.getOnlinePlayers()) {
                                if (this.ess.getUser(p).isHidden()) {
                                    continue;
                                }
                                if (playerlistBuilder.length() > 0) {
                                    playerlistBuilder.append(", ");
                                }
                                playerlistBuilder.append(p.getDisplayName());
                            }
                            outputList.put("", playerlistBuilder.toString());
                            this.keywordCache.put(validKeyword, outputList);
                        }
                        if (matchTokens.length == 1) {
                            replacer = outputList.get("");
                        }
                        else if (outputList.containsKey(matchTokens[1].toLowerCase(Locale.ENGLISH))) {
                            replacer = outputList.get(matchTokens[1].toLowerCase(Locale.ENGLISH));
                        }
                        else if (matchTokens.length > 2) {
                            replacer = matchTokens[2];
                        }
                        this.keywordCache.put(validKeyword, outputList);
                        break;
                    }
                    case TIME: {
                        replacer = DateFormat.getTimeInstance(2, this.ess.getI18n().getCurrentLocale()).format(new Date());
                        break;
                    }
                    case DATE: {
                        replacer = DateFormat.getDateInstance(2, this.ess.getI18n().getCurrentLocale()).format(new Date());
                        break;
                    }
                    case WORLDTIME12: {
                        if (user != null) {
                            replacer = DescParseTickFormat.format12((user.getWorld() == null) ? 0L : user.getWorld().getTime());
                            break;
                        }
                        break;
                    }
                    case WORLDTIME24: {
                        if (user != null) {
                            replacer = DescParseTickFormat.format24((user.getWorld() == null) ? 0L : user.getWorld().getTime());
                            break;
                        }
                        break;
                    }
                    case WORLDDATE: {
                        if (user != null) {
                            replacer = DateFormat.getDateInstance(2, this.ess.getI18n().getCurrentLocale()).format(DescParseTickFormat.ticksToDate((user.getWorld() == null) ? 0L : user.getWorld().getFullTime()));
                            break;
                        }
                        break;
                    }
                    case COORDS: {
                        if (user != null) {
                            final Location location2 = user.getLocation();
                            replacer = user.playerTl("coordsKeyword", location2.getBlockX(), location2.getBlockY(), location2.getBlockZ());
                            break;
                        }
                        break;
                    }
                    case TPS: {
                        replacer = NumberUtil.formatDouble(this.ess.getTimer().getAverageTPS());
                        break;
                    }
                    case UPTIME: {
                        replacer = DateUtil.formatDateDiff(ManagementFactory.getRuntimeMXBean().getStartTime());
                        break;
                    }
                    case IP: {
                        if (user != null) {
                            replacer = ((user.getBase().getAddress() == null || user.getBase().getAddress().getAddress() == null) ? "" : user.getBase().getAddress().getAddress().toString());
                            break;
                        }
                        break;
                    }
                    case ADDRESS: {
                        if (user != null) {
                            replacer = ((user.getBase().getAddress() == null) ? "" : user.getBase().getAddress().toString());
                            break;
                        }
                        break;
                    }
                    case PLUGINS: {
                        final StringBuilder pluginlistBuilder = new StringBuilder();
                        for (final Plugin p2 : this.ess.getServer().getPluginManager().getPlugins()) {
                            if (pluginlistBuilder.length() > 0) {
                                pluginlistBuilder.append(", ");
                            }
                            pluginlistBuilder.append(p2.getDescription().getName());
                        }
                        replacer = pluginlistBuilder.toString();
                        break;
                    }
                    case VERSION: {
                        replacer = this.ess.getServer().getVersion();
                        break;
                    }
                    default: {
                        replacer = "N/A";
                        break;
                    }
                }
                if (this.replaceSpacesWithUnderscores && !line.startsWith("/")) {
                    replacer = replacer.replace("_", "\\_").replaceAll("\\s", "_");
                }
                if (validKeyword.getType().equals(KeywordCachable.CACHEABLE)) {
                    this.keywordCache.put(validKeyword, replacer);
                }
            }
            line = line.replace(fullMatch, replacer);
        }
        catch (final IllegalArgumentException ex) {}
        return line;
    }
    
    @Override
    public List<String> getLines() {
        return this.replaced;
    }
    
    @Override
    public List<String> getChapters() {
        return this.input.getChapters();
    }
    
    @Override
    public Map<String, Integer> getBookmarks() {
        return this.input.getBookmarks();
    }
    
    static {
        PLAY_ONE_TICK = EnumUtil.getStatistic("PLAY_ONE_MINUTE", "PLAY_ONE_TICK");
        KEYWORD = Pattern.compile("\\{([^\\{\\}]+)\\}");
        KEYWORDSPLIT = Pattern.compile("\\:");
    }
}
