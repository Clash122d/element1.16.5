// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import org.bukkit.plugin.Plugin;
import java.io.InputStream;
import java.util.List;
import java.io.Reader;
import java.io.InputStreamReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.net.URL;
import org.bukkit.scheduler.BukkitRunnable;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.ProjectKorra;

public class UpdateChecker
{
    public static boolean hasUpdate;
    public static String downloadURL;
    
    public static boolean hasUpdate() {
        return UpdateChecker.hasUpdate;
    }
    
    public static void fetch() {
        UpdateChecker.downloadURL = "https://github.com/plushmonkey/JedCore";
    }
    
    public static void fetch(final Callback<Result> callback) {
        final String pkVersion = ProjectKorra.plugin.getDescription().getVersion();
        final String jcVersion = JedCore.plugin.getDescription().getVersion();
        new BukkitRunnable() {
            public void run() {
                try {
                    final URL userUrl = new URL("http://pastebin.com/raw/2Qfut1Tj");
                    final InputStream is = userUrl.openStream();
                    final JSONParser parser = new JSONParser();
                    final JSONObject json = (JSONObject)parser.parse((Reader)new InputStreamReader(is, "UTF-8"));
                    Result result = Result.UNKNOWN;
                    if (json.containsKey((Object)pkVersion)) {
                        final List<String> compat = (List<String>)json.get((Object)pkVersion);
                        if (compat.contains(jcVersion)) {
                            result = Result.SUITABLE;
                        }
                        else {
                            final String latestVersion = compat.get(compat.size() - 1).replaceAll("[^\\d.]", "").replaceAll("\\.", "");
                            final String numericJC = jcVersion.replaceAll("[^\\d.]", "").replaceAll("\\.", "");
                            if (Integer.valueOf(numericJC) > Integer.valueOf(latestVersion)) {
                                result = Result.NEWER;
                            }
                            else {
                                result = Result.NOT_SUITABLE;
                            }
                        }
                        final List<String> versions = (List<String>)json.get((Object)"ID");
                        if (versions.indexOf(pkVersion) < versions.size() - 1) {
                            result = ((result == Result.SUITABLE || result == Result.NEWER) ? Result.SUITABE_UPDATE : Result.NOT_SUITABLE_UPDATE);
                        }
                        if (result.equals(Result.SUITABLE) && compat.contains(jcVersion) && compat.indexOf(jcVersion) < compat.size() - 1) {
                            result = Result.SUITABE_UPDATE;
                        }
                    }
                    UpdateChecker.downloadURL = ((List)json.get((Object)"URL")).get(0);
                    callback.call(result);
                }
                catch (final Exception e) {
                    JedCore.log.warning("Unable to check JedCore compatibility and updates!");
                    e.printStackTrace();
                }
            }
        }.runTaskAsynchronously((Plugin)JedCore.plugin);
    }
    
    static {
        UpdateChecker.hasUpdate = false;
        UpdateChecker.downloadURL = null;
    }
    
    public enum Result
    {
        SUITABLE, 
        NOT_SUITABLE, 
        SUITABE_UPDATE, 
        NOT_SUITABLE_UPDATE, 
        UNKNOWN, 
        NEWER;
    }
    
    public interface Callback<T>
    {
        void call(final T p0);
    }
}
