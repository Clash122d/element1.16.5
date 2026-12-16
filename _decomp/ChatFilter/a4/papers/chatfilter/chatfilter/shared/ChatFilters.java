// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared;

import java.util.regex.Matcher;
import java.util.Map;
import java.util.Collections;
import java.util.regex.Pattern;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import a4.papers.chatfilter.chatfilter.ChatFilter;

public class ChatFilters
{
    ChatFilter chatFilter;
    
    public ChatFilters(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    private String removeBypass(String s) {
        final List<String> bypassItems = new ArrayList<String>(this.chatFilter.byPassWords);
        bypassItems.addAll(this.chatFilter.byPassDNS);
        for (final String removewording : bypassItems) {
            if (s.contains(removewording)) {
                s = s.replaceAll(removewording, " ");
            }
        }
        return s;
    }
    
    public Result validResult(final String string, final Player player) {
        boolean matched = false;
        boolean matchedSwear = false;
        boolean matchedIP = false;
        boolean matchedURL = false;
        String regex = "";
        final Map<String, FilterWrapper> regexMap = new HashMap<String, FilterWrapper>();
        final String lowercaseString = this.removeBypass(string.toLowerCase());
        Types type = Types.NOTYPE;
        final List<String> groupWords = new ArrayList<String>();
        final List<String> regexUsed = new ArrayList<String>();
        if (!player.hasPermission("chatfilter.bypass.swear")) {
            for (final Pattern p : this.chatFilter.wordRegexPattern) {
                final Matcher m = p.matcher(lowercaseString);
                while (m.find()) {
                    if (!player.hasPermission("chatfilter.bypass.swear." + m.group(0))) {
                        matched = true;
                    }
                    matchedSwear = true;
                    regex = p.pattern();
                    regexUsed.add(p.pattern());
                    if (!groupWords.contains(m.group(0))) {
                        groupWords.add(m.group(0));
                    }
                }
            }
        }
        if (!player.hasPermission("chatfilter.bypass.ip")) {
            for (final Pattern p : this.chatFilter.advertRegexPattern) {
                final Matcher m = p.matcher(lowercaseString);
                while (m.find()) {
                    if (!player.hasPermission("chatfilter.bypass.ip." + m.group(0))) {
                        matched = true;
                    }
                    matchedIP = true;
                    regex = p.pattern();
                    if (!groupWords.contains(m.group(0))) {
                        groupWords.add(m.group(0));
                    }
                }
            }
        }
        if (!player.hasPermission("chatfilter.bypass.url") && !this.chatFilter.settingsAllowURL) {
            final Pattern p2 = Pattern.compile(this.chatFilter.URL_REGEX);
            final Matcher i = p2.matcher(lowercaseString);
            if (i.find()) {
                matched = true;
                matchedURL = true;
                regex = this.chatFilter.URL_REGEX;
            }
            regexMap.put(this.chatFilter.URL_REGEX, new FilterWrapper("URL", Collections.singletonList("none"), this.chatFilter.URL_REGEX, true, false, "", false, true, false));
        }
        if (matchedURL) {
            matched = true;
            type = Types.URL;
        }
        if (this.isFont(string)) {
            matched = true;
            type = Types.FONT;
            regex = "unicode";
            regexMap.put("unicode", new FilterWrapper("unicode", Collections.singletonList("none"), "unicode", true, false, "", true, true, true));
        }
        if (matchedSwear) {
            type = Types.SWEAR;
        }
        if (matchedIP) {
            type = Types.IP_DNS;
        }
        if (matchedSwear && matchedIP) {
            type = Types.IP_SWEAR;
        }
        final String[] array = new String[groupWords.size()];
        groupWords.toArray(array);
        regexMap.putAll(this.chatFilter.regexWords);
        regexMap.putAll(this.chatFilter.regexAdvert);
        return new Result(matched, array, type, regexMap.get(regex), regexUsed);
    }
    
    public boolean isFont(String string) {
        boolean matchedFont = false;
        for (final String s : this.chatFilter.unicodeWhitelist) {
            if (string.contains(s)) {
                string = string.replace(s, "");
            }
        }
        if (this.chatFilter.settingsBlockFancyChat) {
            for (final String s : this.chatFilter.unicodeBlacklist.keySet()) {
                final int UrangeLow = Integer.parseInt(this.chatFilter.unicodeBlacklist.get(s).getStart(), 16);
                final int UrangeHigh = Integer.parseInt(this.chatFilter.unicodeBlacklist.get(s).getEnd(), 16);
                for (int iLetter = 0; iLetter < string.length(); ++iLetter) {
                    final int cp = string.codePointAt(iLetter);
                    if (cp >= UrangeLow && cp <= UrangeHigh) {
                        matchedFont = true;
                    }
                }
            }
        }
        return matchedFont;
    }
}
