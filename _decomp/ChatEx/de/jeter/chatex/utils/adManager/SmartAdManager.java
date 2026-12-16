// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils.adManager;

import java.util.HashMap;
import de.jeter.chatex.utils.ChatLogger;
import de.jeter.chatex.utils.Locales;
import org.bukkit.entity.Player;
import de.jeter.chatex.utils.DomainDictionary;
import de.jeter.chatex.utils.Config;
import java.util.regex.Matcher;
import de.jeter.chatex.utils.Utils;
import java.util.regex.Pattern;
import java.util.UUID;
import java.util.Map;

public class SmartAdManager implements AdManager
{
    private static final Map<UUID, Double> uuidErrorMap;
    private static final Pattern ipPattern;
    private static final Pattern webPattern;
    private static final String urlCompactorPatternString;
    
    private static boolean checkForIPPattern(String message) {
        message = message.replaceAll(" ", "");
        final Matcher regexMatcher = SmartAdManager.ipPattern.matcher(message);
        while (regexMatcher.find()) {
            if (regexMatcher.group().length() != 0) {
                final String text = regexMatcher.group().trim().replaceAll("http://", "").replaceAll("https://", "").split("/")[0];
                if (SmartAdManager.ipPattern.matcher(text).find() && !Utils.checkForBypassString(regexMatcher.group().trim())) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    private static double checkForWebPattern(String message) {
        final double messageLength = message.length();
        double error = 0.0;
        if (message.contains(",") || message.contains(".")) {
            message = (Config.ADS_REPLACE_COMMAS.getBoolean() ? message.replaceAll(",", ".") : message);
            message = message.replaceAll(SmartAdManager.urlCompactorPatternString, "");
            final Matcher regexMatcher = SmartAdManager.webPattern.matcher(message);
            while (regexMatcher.find()) {
                if (regexMatcher.group().length() != 0) {
                    final String text = regexMatcher.group().trim();
                    if (Utils.checkForBypassString(text)) {
                        continue;
                    }
                    error += text.length();
                    if (DomainDictionary.containsTopLevelEnding(text)) {
                        error *= Config.ADS_SMART_MULTIPLIER.getDouble();
                    }
                    else {
                        error *= Config.ADS_SMART_UN_MULTIPLIER.getDouble();
                    }
                }
            }
            error = ((error > 0.0) ? (error / messageLength) : 0.0);
        }
        return error;
    }
    
    @Override
    public boolean checkForAds(final String msg, final Player p) {
        if (p.hasPermission("chatex.bypassads")) {
            return false;
        }
        if (!Config.ADS_ENABLED.getBoolean()) {
            return false;
        }
        if (!SmartAdManager.uuidErrorMap.containsKey(p.getUniqueId()) || SmartAdManager.uuidErrorMap.get(p.getUniqueId()) < 0.0) {
            SmartAdManager.uuidErrorMap.put(p.getUniqueId(), 0.0);
        }
        final double error = checkForWebPattern(msg);
        SmartAdManager.uuidErrorMap.put(p.getUniqueId(), SmartAdManager.uuidErrorMap.get(p.getUniqueId()) + error);
        final boolean canceled = SmartAdManager.uuidErrorMap.get(p.getUniqueId()) > Config.ADS_THRESHOLD.getDouble() || checkForIPPattern(msg);
        if (canceled) {
            SmartAdManager.uuidErrorMap.put(p.getUniqueId(), Config.ADS_THRESHOLD.getDouble());
            final String message = Locales.MESSAGES_AD_NOTIFY.getString(p).replaceAll("%player", Matcher.quoteReplacement(p.getName())).replaceAll("%message", Matcher.quoteReplacement(msg));
            Utils.notifyOps(message);
            ChatLogger.writeToAdFile(p, msg);
        }
        else {
            SmartAdManager.uuidErrorMap.put(p.getUniqueId(), SmartAdManager.uuidErrorMap.get(p.getUniqueId()) - Config.ADS_REDUCE_THRESHOLD.getDouble());
        }
        return canceled;
    }
    
    static {
        uuidErrorMap = new HashMap<UUID, Double>();
        ipPattern = Pattern.compile("((?<![0-9])(?:(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[.,-:; ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[., ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2})[ ]?[., ][ ]?(?:25[0-5]|2[0-4][0-9]|[0-1]?[0-9]{1,2}))(?![0-9]))");
        webPattern = Pattern.compile("((([a-zA-Z0-9_-]{2,256}\\.)*)?[a-zA-Z0-9_-]{2,256}\\.[a-zA-Z_-]{2,256})(\\/[-a-zA-Z0-9@:%_\\\\+~#?&\\/=]*)?");
        urlCompactorPatternString = "[\\(\\)\\]\\[]|([\\s:\\/](?=.{0," + Config.ADS_MAX_LENGTH.getInt() + "}[\\.]))|((?<=[\\.].{0,4})\\s*)";
    }
}
