// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.updater;

import java.net.MalformedURLException;
import java.net.URLConnection;
import org.json.simple.JSONValue;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.io.IOException;
import java.util.logging.Level;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public final class UpdateChecker
{
    public static void run(final Plugin plugin, final int projectId, final ResponseHandler responseHandler) {
        if (plugin == null) {
            throw new NullPointerException("Plugin cannot be null");
        }
        if (responseHandler == null) {
            throw new NullPointerException("ResponseHandler cannot be null");
        }
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                final JSONArray filesArray = (JSONArray)readJson("https://api.curseforge.com/servermods/files?projectIds=" + projectId);
                if (filesArray.size() != 0) {
                    final String updateName = (String)((JSONObject)filesArray.get(filesArray.size() - 1)).get((Object)"name");
                    final PluginVersion remoteVersion = new PluginVersion(updateName);
                    final PluginVersion localVersion = new PluginVersion(plugin.getDescription().getVersion());
                    if (remoteVersion.isNewerThan(localVersion)) {
                        Bukkit.getScheduler().runTask(plugin, () -> responseHandler.onUpdateFound(remoteVersion.getFormattedVersion()));
                    }
                }
            }
            catch (final IOException e) {
                plugin.getLogger().log(Level.WARNING, "Could not contact BukkitDev to check for updates.");
            }
            catch (final InvalidVersionException e2) {
                plugin.getLogger().log(Level.WARNING, "Could not check for updates because of a version format error: " + e2.getMessage() + ".");
                plugin.getLogger().log(Level.WARNING, "Please notify the author of this error.");
            }
            catch (final Exception e3) {
                plugin.getLogger().log(Level.WARNING, "Unable to check for updates: unhandled exception.", e3);
            }
        });
    }
    
    private static Object readJson(final String url) throws MalformedURLException, IOException {
        final URLConnection conn = new URL(url).openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(8000);
        conn.addRequestProperty("User-Agent", "Plugin Updater (by filoghost)");
        conn.setDoOutput(true);
        return JSONValue.parse((Reader)new BufferedReader(new InputStreamReader(conn.getInputStream())));
    }
}
