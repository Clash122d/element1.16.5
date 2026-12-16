// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared.regexHandler;

import java.util.regex.Pattern;
import java.util.Collection;
import a4.papers.chatfilter.chatfilter.shared.UnicodeWrapper;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import a4.papers.chatfilter.chatfilter.ChatFilter;

public class LoadFilters
{
    ChatFilter chatFilter;
    
    public LoadFilters(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void loadWordFilter() {
        for (final String key : this.chatFilter.getWordConfig().getConfigurationSection("ChatFilter").getKeys(false)) {
            final ConfigurationSection word = this.chatFilter.getWordConfig().getConfigurationSection("ChatFilter." + key);
            final Boolean informConsole = word.getBoolean("Warn.Console");
            final Boolean msgToStaff = word.getBoolean("Warn.Staff");
            final Boolean msgToPlayer = word.getBoolean("Warn.Player");
            final Boolean cancelChat = word.getBoolean("CancelChat.Cancel");
            final Boolean cancelChatReplace = word.getBoolean("CancelChat.Replace");
            final String replaceWith = word.getString("CancelChat.ReplaceWith");
            final List<String> command = word.getStringList("Action");
            final Boolean enabled = word.getBoolean("Enabled");
            if (word.getStringList("Regex").isEmpty()) {
                final String regex = word.getString("Regex");
                if (!enabled) {
                    continue;
                }
                this.chatFilter.regexWords.put(regex, new FilterWrapper(key, command, regex, cancelChat, cancelChatReplace, replaceWith, msgToStaff, informConsole, msgToPlayer));
            }
            else {
                final List<String> regexList = word.getStringList("Regex");
                for (final String regex2 : regexList) {
                    if (enabled) {
                        this.chatFilter.regexWords.put(regex2, new FilterWrapper(key, command, regex2, cancelChat, cancelChatReplace, replaceWith, msgToStaff, informConsole, msgToPlayer));
                    }
                }
            }
        }
    }
    
    public void loadAdvertFilter() {
        for (final String key : this.chatFilter.getAdvertConfig().getConfigurationSection("ChatFilter").getKeys(false)) {
            final ConfigurationSection word = this.chatFilter.getAdvertConfig().getConfigurationSection("ChatFilter." + key);
            final Boolean informConsole = word.getBoolean("Warn.Console");
            final Boolean msgToStaff = word.getBoolean("Warn.Staff");
            final Boolean msgToPlayer = word.getBoolean("Warn.Player");
            final Boolean cancelChat = word.getBoolean("CancelChat.Cancel");
            final Boolean cancelChatReplace = word.getBoolean("CancelChat.Replace");
            final String replaceWith = word.getString("CancelChat.ReplaceWith");
            final List<String> command = word.getStringList("Action");
            final Boolean enabled = word.getBoolean("Enabled");
            if (word.getStringList("Regex").isEmpty()) {
                final String regex = word.getString("Regex");
                if (!enabled) {
                    continue;
                }
                this.chatFilter.regexAdvert.put(regex, new FilterWrapper(key, command, regex, cancelChat, cancelChatReplace, replaceWith, msgToStaff, informConsole, msgToPlayer));
            }
            else {
                final List<String> regexList = word.getStringList("Regex");
                for (final String regex2 : regexList) {
                    if (enabled) {
                        this.chatFilter.regexAdvert.put(regex2, new FilterWrapper(key, command, regex2, cancelChat, cancelChatReplace, replaceWith, msgToStaff, informConsole, msgToPlayer));
                    }
                }
            }
        }
    }
    
    public void loadUnicodeFilter() {
        this.loadUnicodeWhitelist();
        for (final String key : this.chatFilter.getUnicodeConfig().getConfigurationSection("Unicode.blacklist").getKeys(false)) {
            final ConfigurationSection word = this.chatFilter.getUnicodeConfig().getConfigurationSection("Unicode.blacklist." + key);
            assert word != null;
            final String start = word.getString("range-start");
            final String end = word.getString("range-end");
            this.chatFilter.unicodeBlacklist.put(key, new UnicodeWrapper(start, end));
        }
    }
    
    public void loadUnicodeWhitelist() {
        if (this.chatFilter.getUnicodeConfig().getStringList("Unicode.whitelist").isEmpty()) {
            final String s = this.chatFilter.getUnicodeConfig().getString("Unicode.whitelist");
            this.chatFilter.unicodeWhitelist.add(s);
        }
        else {
            final List<String> List = this.chatFilter.getUnicodeConfig().getStringList("Unicode.whitelist");
            this.chatFilter.unicodeWhitelist.addAll(List);
        }
    }
    
    public void createWordFilter(final String word, final String sender) {
        final String regex = this.chatFilter.regexpGenerator().generateRegexp(word);
        if (this.chatFilter.perWordOptionsEnable) {
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".Enabled", (Object)this.chatFilter.defaultWordEnabled);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".Regex", (Object)regex);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".Warn.Staff", (Object)this.chatFilter.defaultWordWarnStaff);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".Warn.Player", (Object)this.chatFilter.defaultWordWarnPlayer);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".Warn.Console", (Object)this.chatFilter.defaultWordWarnConsole);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".CancelChat.Cancel", (Object)this.chatFilter.defaultWordCancelChatCancel);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".CancelChat.Replace", (Object)this.chatFilter.defaultWordCancelReplace);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".CancelChat.ReplaceWith", (Object)this.chatFilter.defaultWordCancelReplaceWith);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".Action", (Object)this.chatFilter.defaultWordAction);
            this.chatFilter.getWordConfig().set("ChatFilter." + word + ".AddedBy", (Object)sender);
        }
        else if (!this.chatFilter.perWordOptionsEnable) {
            final ConfigurationSection key = this.chatFilter.getWordConfig().getConfigurationSection("ChatFilter." + this.chatFilter.perWordOptionsString);
            if (key == null) {
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString, (Object)"");
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Enabled", (Object)this.chatFilter.defaultWordEnabled);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Regex", (Object)regex);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Warn.Staff", (Object)this.chatFilter.defaultWordWarnStaff);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Warn.Player", (Object)this.chatFilter.defaultWordWarnPlayer);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Warn.Console", (Object)this.chatFilter.defaultWordWarnConsole);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".CancelChat.Cancel", (Object)this.chatFilter.defaultWordCancelChatCancel);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".CancelChat.Replace", (Object)this.chatFilter.defaultWordCancelReplace);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".CancelChat.ReplaceWith", (Object)this.chatFilter.defaultWordCancelReplaceWith);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Action", (Object)this.chatFilter.defaultWordAction);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".AddedBy", (Object)sender);
            }
            else {
                final List<String> regexList = key.getStringList("Regex");
                regexList.add(regex);
                this.chatFilter.getWordConfig().set("ChatFilter." + this.chatFilter.perWordOptionsString + ".Regex", (Object)regexList);
            }
        }
        this.chatFilter.save();
        this.reloadFilters();
        final Pattern p = Pattern.compile(regex);
        this.chatFilter.wordRegexPattern.add(p);
    }
    
    public void createAdvertFilter(final String s, final String sender) {
        final String notDot = s.replace(".", "");
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".Enabled", (Object)this.chatFilter.defaultIPEnabled);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".Regex", (Object)s);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".Warn.Staff", (Object)this.chatFilter.defaultIPWarnStaff);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".Warn.Player", (Object)this.chatFilter.defaultIPWarnPlayer);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".Warn.Console", (Object)this.chatFilter.defaultIPWarnConsole);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".CancelChat.Cancel", (Object)this.chatFilter.defaultIPCancelChatCancel);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".CancelChat.Replace", (Object)this.chatFilter.defaultIPCancelReplace);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".CancelChat.ReplaceWith", (Object)this.chatFilter.defaultIPCancelReplaceWith);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".Action", (Object)this.chatFilter.defaultIPAction);
        this.chatFilter.getAdvertConfig().set("ChatFilter." + notDot + ".AddedBy", (Object)sender);
        this.chatFilter.save();
        this.reloadFilters();
        final Pattern p = Pattern.compile(s);
        this.chatFilter.advertRegexPattern.add(p);
    }
    
    public void reloadFilters() {
        this.chatFilter.regexAdvert.clear();
        this.chatFilter.regexWords.clear();
        this.chatFilter.advertRegexPattern.clear();
        this.chatFilter.wordRegexPattern.clear();
        this.loadAdvertFilter();
        this.loadWordFilter();
        this.regexCompile();
    }
    
    public void regexCompile() {
        for (final String StringMatchedDNS : this.chatFilter.regexAdvert.keySet()) {
            final Pattern p = Pattern.compile(StringMatchedDNS);
            this.chatFilter.advertRegexPattern.add(p);
        }
        for (final String StringMatchedWords : this.chatFilter.regexWords.keySet()) {
            final Pattern p = Pattern.compile(StringMatchedWords);
            this.chatFilter.wordRegexPattern.add(p);
        }
    }
}
