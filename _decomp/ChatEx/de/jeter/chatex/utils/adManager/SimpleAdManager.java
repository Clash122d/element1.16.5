// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils.adManager;

import de.jeter.chatex.utils.ChatLogger;
import de.jeter.chatex.utils.Locales;
import org.bukkit.entity.Player;
import de.jeter.chatex.utils.Config;
import java.util.regex.Matcher;
import de.jeter.chatex.utils.Utils;
import java.util.regex.Pattern;

public class SimpleAdManager implements AdManager
{
    private static final Pattern ipPattern;
    private static final Pattern webpattern;
    
    private static boolean checkForIPPattern(String message) {
        message = message.replaceAll(" ", "");
        final Matcher regexMatcher = SimpleAdManager.ipPattern.matcher(message);
        while (regexMatcher.find()) {
            if (regexMatcher.group().length() != 0) {
                String text = regexMatcher.group().trim().replaceAll("http://", "").replaceAll("https://", "").split("/")[0];
                if (text.split("\\.").length > 4) {
                    final String[] domains = text.split("\\.");
                    final String one = domains[domains.length - 1];
                    final String two = domains[domains.length - 2];
                    final String three = domains[domains.length - 3];
                    final String four = domains[domains.length - 4];
                    text = one + "." + two + "." + three + "." + four;
                }
                if (SimpleAdManager.ipPattern.matcher(text).find() && !Utils.checkForBypassString(regexMatcher.group().trim())) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    private static boolean checkForWebPattern(String message) {
        message = (Config.ADS_REPLACE_COMMAS.getBoolean() ? message.replaceAll(",", ".") : message);
        message = message.replaceAll(" ", "");
        final Matcher regexMatcher = SimpleAdManager.webpattern.matcher(message);
        while (regexMatcher.find()) {
            if (regexMatcher.group().length() != 0) {
                String text = regexMatcher.group().trim().replaceAll("http://", "").replaceAll("https://", "").split("/")[0];
                if (text.split("\\.").length > 2) {
                    final String[] domains = text.split("\\.");
                    final String toplevel = domains[domains.length - 1];
                    final String second = domains[domains.length - 2];
                    text = second + "." + toplevel;
                }
                if (SimpleAdManager.webpattern.matcher(text).find() && !Utils.checkForBypassString(message)) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public boolean checkForAds(final String msg, final Player p) {
        if (p.hasPermission("chatex.bypassads")) {
            return false;
        }
        if (!Config.ADS_ENABLED.getBoolean()) {
            return false;
        }
        final boolean found = checkForIPPattern(msg) || checkForWebPattern(msg);
        if (found) {
            final String message = Locales.MESSAGES_AD_NOTIFY.getString(p).replaceAll("%player", Matcher.quoteReplacement(p.getName())).replaceAll("%message", Matcher.quoteReplacement(msg));
            Utils.notifyOps(message);
            ChatLogger.writeToAdFile(p, msg);
        }
        return found;
    }
    
    static {
        ipPattern = Pattern.compile("((?<![0-9])(?:(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[.,-:; ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[., ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[., ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2}))(?![0-9]))");
        webpattern = Pattern.compile("((?:[\\w-]+)(?:\\.[\\w-]+)+)(?:[\\w.,@?^=%&amp;:\\/~+#-]*[\\w@?^=%&\\/~+#-])?");
    }
}
