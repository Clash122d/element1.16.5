// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Placeholders;

import java.util.Set;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import net.Zrips.CMILib.Locale.LC;
import com.Zrips.CMI.CMI;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import java.util.UUID;
import me.clip.placeholderapi.PlaceholderAPI;
import net.Zrips.CMILib.Messages.CMIMessages;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Random;
import net.Zrips.CMILib.Chat.ChatFilterRule;
import java.util.regex.Pattern;
import net.Zrips.CMILib.CMILib;

public class Placeholder
{
    private CMILib plugin;
    Pattern placeholderKeepPatern;
    Pattern placeholderOthersKeepPatern;
    Pattern placeholderPatern;
    Pattern placeholderPatern2;
    private static ChatFilterRule numericalRule;
    Random random;
    private HashMap<String, String> randomCache;
    
    public Placeholder(final CMILib plugin) {
        this.placeholderKeepPatern = Pattern.compile("(\\%\\%)([^\\\"^\\%^ ]+)(\\%\\%)(\\B)");
        this.placeholderOthersKeepPatern = Pattern.compile("(?i)(\\%parseother_)((\\{)([^\\\"^\\%^ ^\\{^\\}]+)(\\}))([^(\\}\\%).]+)(\\}\\%)");
        this.placeholderPatern = Pattern.compile("(%)([^\"^%^ ]+)(%)");
        this.placeholderPatern2 = Pattern.compile("(\\{)([^\"^%^ ^{^}]+)(\\})");
        this.random = new Random(System.nanoTime());
        this.randomCache = new HashMap<String, String>();
        this.plugin = plugin;
    }
    
    public List<String> updatePlaceHolders(final Player player, final List<String> messages) {
        final List<String> ms = new ArrayList<String>(messages);
        for (int i = 0, l = messages.size(); i < l; ++i) {
            ms.set(i, this.updatePlaceHolders(player, messages.get(i)));
        }
        return ms;
    }
    
    private void reportIssue() {
        CMIMessages.consoleMessage("&cPlaceholder got blocked due to security concerns (%checkitem%)");
    }
    
    public CMIPlaceholderType getPlaceHolderType(final Player player, final String placeholder) {
        if (placeholder == null) {
            return null;
        }
        if (placeholder.contains("%") && !placeholder.equals(this.translateOwnPlaceHolder(player, placeholder))) {
            return CMIPlaceholderType.CMI;
        }
        if (placeholder.contains("{") && !placeholder.equals(this.translateOwnPlaceHolder(player, placeholder))) {
            return CMIPlaceholderType.CMI;
        }
        if (this.plugin.isPlaceholderAPIEnabled()) {
            try {
                if (placeholder.contains("%")) {
                    if (!placeholder.toLowerCase().contains("%checkitem")) {
                        if (!placeholder.equals(PlaceholderAPI.setPlaceholders(player, placeholder))) {
                            return CMIPlaceholderType.PAPI;
                        }
                    }
                    else {
                        this.reportIssue();
                    }
                }
            }
            catch (final Throwable t) {}
        }
        return null;
    }
    
    public String updatePlaceHolders(final UUID uuid, String message) {
        if (message == null) {
            return null;
        }
        if (message.contains("{")) {
            message = this.translateOwnPlaceHolder(uuid, message);
        }
        if (message.contains("%")) {
            message = this.translateOwnPlaceHolder(uuid, message);
        }
        if (this.plugin.isPlaceholderAPIEnabled()) {
            try {
                if (message.contains("%")) {
                    final Player player = Bukkit.getPlayer(uuid);
                    if (!message.toLowerCase().contains("%checkitem")) {
                        message = PlaceholderAPI.setPlaceholders(player, message);
                    }
                    else {
                        this.reportIssue();
                    }
                }
            }
            catch (final Exception ex) {}
        }
        return message;
    }
    
    public String updatePlaceHolders(final String message) {
        final UUID uuid = null;
        return this.updatePlaceHolders(uuid, message);
    }
    
    public String updatePlaceHolders(final Player player, String message) {
        if (message == null) {
            return null;
        }
        final HashMap<String, String> temp = new HashMap<String, String>();
        if (message.contains("{")) {
            final Matcher match = this.placeholderOthersKeepPatern.matcher(message);
            while (match.find()) {
                try {
                    if (!message.contains("%")) {
                        break;
                    }
                    final String group = match.group();
                    final int id = new Random().nextInt(Integer.MAX_VALUE);
                    final String with = "|" + id + "|";
                    temp.put(with, group);
                    message = message.replaceFirst(Matcher.quoteReplacement(group), Matcher.quoteReplacement(with));
                }
                catch (final Throwable t) {}
            }
            message = this.translateOwnPlaceHolder(player, message);
            if (message.contains("%")) {
                message = this.translateOwnPlaceHolder(player, message);
            }
            for (final Map.Entry<String, String> one : temp.entrySet()) {
                message = message.replace(one.getKey(), one.getValue());
            }
        }
        else if (message.contains("%")) {
            message = this.translateOwnPlaceHolder(player, message);
        }
        if (this.plugin.isPlaceholderAPIEnabled()) {
            try {
                if (message.contains("%")) {
                    if (!message.toLowerCase().contains("%checkitem")) {
                        message = PlaceholderAPI.setPlaceholders(player, message);
                    }
                    else {
                        this.reportIssue();
                    }
                }
            }
            catch (final Throwable t2) {}
        }
        return message;
    }
    
    public boolean containsPlaceHolder(final String msg) {
        Matcher match = this.placeholderPatern.matcher(msg);
        if (match.find()) {
            return true;
        }
        match = this.placeholderPatern2.matcher(msg);
        return match.find();
    }
    
    public String translateOwnPlaceHolder(final Player player, final String message) {
        return this.translateOwnPlaceHolder((player == null) ? null : player.getUniqueId(), message);
    }
    
    private String matchInception(final UUID uuid, String message, final int depth) {
        if (message.contains("{")) {
            final Matcher match = this.placeholderPatern2.matcher(message);
            int i = 0;
            try {
                while (match.find()) {
                    if (++i > 10) {
                        break;
                    }
                    final String cmd = match.group(2);
                    if (!message.contains("{")) {
                        break;
                    }
                    final CMIPlaceHolders place = CMIPlaceHolders.getByNameExact(cmd);
                    if (place == null) {
                        if (!this.plugin.isPlaceholderAPIEnabled()) {
                            continue;
                        }
                        try {
                            final Player player = Bukkit.getPlayer(uuid);
                            final String group = match.group();
                            if (group.startsWith("{#")) {
                                continue;
                            }
                            if (!cmd.toLowerCase().contains("checkitem")) {
                                String with = PlaceholderAPI.setPlaceholders(player, "%" + cmd + "%");
                                if (with == null) {
                                    with = "";
                                }
                                if (with.equalsIgnoreCase("%" + cmd + "%")) {
                                    continue;
                                }
                                message = message.replaceFirst(Pattern.quote(group), Matcher.quoteReplacement(with));
                            }
                            else {
                                this.reportIssue();
                            }
                        }
                        catch (final Exception ex) {}
                    }
                    else {
                        final String group2 = match.group();
                        String with2 = this.getValue(uuid, place, group2);
                        if (with2 == null) {
                            with2 = "";
                        }
                        message = message.replaceFirst(Matcher.quoteReplacement(group2), Matcher.quoteReplacement(with2));
                    }
                }
            }
            catch (final Throwable t) {}
        }
        return message;
    }
    
    public String translateOwnPlaceHolder(final UUID uuid, String message) {
        if (message == null) {
            return null;
        }
        if (CMILib.getInstance().isCmiPresent()) {
            try {
                message = CMI.getInstance().getPlaceholderAPIManager().translateOwnPlaceHolder(uuid, message);
            }
            catch (final Throwable t) {}
        }
        if (message.contains("{")) {
            final HashMap<String, String> temp = new HashMap<String, String>();
            final Matcher match = this.placeholderOthersKeepPatern.matcher(message);
            while (match.find()) {
                try {
                    if (!message.contains("%")) {
                        break;
                    }
                    final String group = match.group();
                    final int id = new Random().nextInt(Integer.MAX_VALUE);
                    final String with = "|" + id + "|";
                    temp.put(with, group);
                    message = message.replaceFirst(Matcher.quoteReplacement(group), Matcher.quoteReplacement(with));
                }
                catch (final Throwable t2) {}
            }
            message = this.matchInception(uuid, message, 0);
            for (final Map.Entry<String, String> one : temp.entrySet()) {
                message = message.replace(one.getKey(), one.getValue());
            }
        }
        if (message.contains("%")) {
            final HashMap<String, String> temp = new HashMap<String, String>();
            final Matcher matchKeep = this.placeholderKeepPatern.matcher(message);
            while (matchKeep.find()) {
                try {
                    if (!message.contains("%")) {
                        break;
                    }
                    final String group = matchKeep.group();
                    final int id = new Random().nextInt(Integer.MAX_VALUE);
                    final String with = "|" + id + "|";
                    temp.put(with, group.substring(1, group.length() - 1));
                    message = message.replaceFirst(Matcher.quoteReplacement(group), Matcher.quoteReplacement(with));
                }
                catch (final Throwable t3) {}
            }
            final Matcher match2 = this.placeholderPatern.matcher(message);
            while (match2.find()) {
                try {
                    final String cmd = match2.group(2);
                    if (!message.contains("%")) {
                        break;
                    }
                    final CMIPlaceHolders place = CMIPlaceHolders.getByNameExact(cmd);
                    if (place == null) {
                        continue;
                    }
                    final String group2 = match2.group();
                    String with2 = this.getValue(uuid, place, group2);
                    if (with2 == null) {
                        with2 = "";
                    }
                    message = message.replaceFirst(Pattern.quote(group2), Matcher.quoteReplacement(with2));
                }
                catch (final Throwable t4) {}
            }
            for (final Map.Entry<String, String> one2 : temp.entrySet()) {
                message = message.replace(one2.getKey(), one2.getValue());
            }
        }
        return message;
    }
    
    public String getValue(final Player player, final CMIPlaceHolders placeHolder) {
        return this.getValue(player, placeHolder, null);
    }
    
    public String getValue(final Player player, final CMIPlaceHolders placeHolder, final String value) {
        return this.getValue((player != null) ? player.getUniqueId() : null, placeHolder, value);
    }
    
    public String getValue(final UUID uuid, final CMIPlaceHolders placeHolder, final String value) {
        return null;
    }
    
    private void informFailed(final String value) {
        CMIMessages.consoleMessage("&cInccorrect placeholder format for " + value);
    }
    
    private String variable(final Boolean state) {
        return state ? CMIMessages.getMsg(LC.info_variables_True, new Object[0]) : CMIMessages.getMsg(LC.info_variables_False, new Object[0]);
    }
    
    static {
        Placeholder.numericalRule = new ChatFilterRule().setPattern("(\\$)(\\d)");
    }
    
    public enum CMIPlaceHolders
    {
        static LinkedHashMap<String, CMIPlaceHolders> byNameStatic;
        static LinkedHashMap<String, LinkedHashSet<CMIPlaceHolders>> byNameComplex;
        private String[] vars;
        private List<Integer> groups;
        private ChatFilterRule rule;
        private boolean hidden;
        private String desc;
        
        private CMIPlaceHolders() {
            this.groups = new ArrayList<Integer>();
            this.rule = null;
            this.hidden = false;
            this.desc = null;
        }
        
        private CMIPlaceHolders(final boolean hideen) {
            this(null, hideen, new String[0]);
        }
        
        private CMIPlaceHolders(final String desc, final String[] vars) {
            this(desc, false, vars);
        }
        
        private CMIPlaceHolders(final String desc, final boolean hidden, final String[] vars) {
            this.groups = new ArrayList<Integer>();
            this.rule = null;
            this.hidden = false;
            this.desc = null;
            this.desc = desc;
            this.vars = vars;
            this.hidden = hidden;
            try {
                final Matcher matcher = Placeholder.numericalRule.getMatcher(this.toString());
                if (matcher != null) {
                    this.rule = new ChatFilterRule();
                    final List<String> ls = new ArrayList<String>();
                    ls.add("(%)" + this.toString().replaceAll("\\$\\d", "([^\"^%]*)") + "(%)");
                    ls.add("(\\{)" + this.toString().replaceAll("\\$\\d", "([^\"^%]*)") + "(\\})");
                    this.rule.setPattern(ls);
                    while (matcher.find()) {
                        try {
                            final int id = Integer.parseInt(matcher.group(2));
                            this.groups.add(id);
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            catch (final Throwable ex) {
                ex.printStackTrace();
            }
        }
        
        public static CMIPlaceHolders getByName(String name) {
            if (name.startsWith("%") || name.startsWith("{")) {
                name = name.replace("%", "").replace("{", "").replace("}", "");
            }
            final String original = name;
            final CMIPlaceHolders got = CMIPlaceHolders.byNameStatic.get(name);
            if (got != null) {
                return got;
            }
            final String[] split = name.split("_");
            if (split.length < 3) {
                return null;
            }
            final String prefix = split[0] + "_" + split[1];
            final Set<CMIPlaceHolders> main = CMIPlaceHolders.byNameComplex.get(prefix);
            if (main == null) {
                return null;
            }
            for (final CMIPlaceHolders mainOne : main) {
                if (!mainOne.getComplexRegexMatchers(original).isEmpty()) {
                    return mainOne;
                }
            }
            return null;
        }
        
        public static CMIPlaceHolders getByNameExact(final String name) {
            return getByName(name);
        }
        
        public String getFull() {
            if (this.isComplex()) {
                String name = this.name();
                int i = 0;
                for (final String one : this.name().split("_")) {
                    if (one.startsWith("$")) {
                        if (this.vars.length >= i - 1) {
                            name = name.replace(one, "[" + this.vars[i] + "]");
                        }
                        ++i;
                    }
                }
                return "%" + name + "%";
            }
            return "%" + this.name() + "%";
        }
        
        public String getMVdW() {
            if (this.isComplex()) {
                String name = this.name();
                int i = 0;
                for (final String one : this.name().split("_")) {
                    if (one.startsWith("$")) {
                        if (this.vars.length >= i - 1) {
                            name = name.replace(one, "*");
                        }
                        ++i;
                    }
                }
                return name;
            }
            return this.name();
        }
        
        public List<String> getComplexRegexMatchers(String text) {
            final List<String> lsInLs = new ArrayList<String>();
            if (!this.isComplex()) {
                return lsInLs;
            }
            if (!text.startsWith("%") && !text.endsWith("%")) {
                text = "%" + text + "%";
            }
            final Matcher matcher = this.getRule().getMatcher(text);
            if (matcher == null) {
                return lsInLs;
            }
            while (matcher.find()) {
                lsInLs.add(matcher.group());
            }
            return lsInLs;
        }
        
        public List<String> getComplexValues(String text) {
            final List<String> lsInLs = new ArrayList<String>();
            if (!this.isComplex() || text == null) {
                return lsInLs;
            }
            if (!text.startsWith("%") && !text.endsWith("%")) {
                text = "%" + text + "%";
            }
            final Matcher matcher = this.getRule().getMatcher(text);
            if (matcher == null) {
                return lsInLs;
            }
            if (matcher.find()) {
                try {
                    for (final Integer oneG : this.groups) {
                        lsInLs.add(matcher.group(oneG + 1));
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            return lsInLs;
        }
        
        public boolean isComplex() {
            return this.rule != null;
        }
        
        public ChatFilterRule getRule() {
            return this.rule;
        }
        
        public void setRule(final ChatFilterRule rule) {
            this.rule = rule;
        }
        
        public boolean isHidden() {
            return this.hidden;
        }
        
        public String getDescription() {
            return this.desc;
        }
        
        static {
            CMIPlaceHolders.byNameStatic = new LinkedHashMap<String, CMIPlaceHolders>();
            CMIPlaceHolders.byNameComplex = new LinkedHashMap<String, LinkedHashSet<CMIPlaceHolders>>();
            for (final CMIPlaceHolders one : values()) {
                final String fullName = one.toString();
                if (!one.isComplex()) {
                    CMIPlaceHolders.byNameStatic.put(fullName.toLowerCase(), one);
                }
                else {
                    final String[] split = fullName.split("_");
                    final String first = split[0] + "_" + split[1];
                    final LinkedHashSet<CMIPlaceHolders> old = CMIPlaceHolders.byNameComplex.getOrDefault(first, new LinkedHashSet<CMIPlaceHolders>());
                    old.add(one);
                    CMIPlaceHolders.byNameComplex.put(first, old);
                }
            }
        }
    }
    
    public enum CMIPlaceholderType
    {
        CMI, 
        PAPI, 
        MVdW;
    }
}
