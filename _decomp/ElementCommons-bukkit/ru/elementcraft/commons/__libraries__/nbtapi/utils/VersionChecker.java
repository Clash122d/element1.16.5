// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import ru.elementcraft.commons.__libraries__.nbtapi.NBTItem;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.io.InputStream;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonArray;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class VersionChecker
{
    private static final String USER_AGENT = "nbt-api Version check";
    private static final String REQUEST_URL = "https://api.spiget.org/v2/resources/7939/versions?size=100";
    public static boolean hideOk;
    
    protected static void checkForUpdates() throws Exception {
        final URL url = new URL("https://api.spiget.org/v2/resources/7939/versions?size=100");
        final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.addRequestProperty("User-Agent", "nbt-api Version check");
        final InputStream inputStream = connection.getInputStream();
        final InputStreamReader reader = new InputStreamReader(inputStream);
        final JsonElement element = new JsonParser().parse(reader);
        if (element.isJsonArray()) {
            final JsonArray updates = (JsonArray)element;
            final JsonObject latest = (JsonObject)updates.get(updates.size() - 1);
            final int versionDifference = getVersionDifference(latest.get("name").getAsString());
            if (versionDifference == -1) {
                MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI] The NBT-API in '" + getPlugin() + "' seems to be outdated!");
                MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI] Current Version: '2.14.1' Newest Version: " + latest.get("name").getAsString() + "'");
                MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI] Please update the NBTAPI or the plugin that contains the api(nag the mod author when the newest release has an old version, not the NBTAPI dev)!");
            }
            else if (versionDifference == 0) {
                if (!VersionChecker.hideOk) {
                    MinecraftVersion.getLogger().log(Level.INFO, "[NBTAPI] The NBT-API seems to be up-to-date!");
                }
            }
            else if (versionDifference == 1) {
                MinecraftVersion.getLogger().log(Level.INFO, "[NBTAPI] The NBT-API in '" + getPlugin() + "' seems to be a future Version, not yet released on Spigot/CurseForge! This is not an error!");
                MinecraftVersion.getLogger().log(Level.INFO, "[NBTAPI] Current Version: '2.14.1' Newest Version: " + latest.get("name").getAsString() + "'");
            }
        }
        else {
            MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI] Error when looking for Updates! Got non Json Array: '" + element.toString() + "'");
        }
    }
    
    private static int getVersionDifference(final String version) {
        final String current = "2.14.1";
        if (current.equals(version)) {
            return 0;
        }
        final String pattern = "\\.";
        if (current.split(pattern).length != 3 || version.split(pattern).length != 3) {
            return -1;
        }
        final int curMaj = Integer.parseInt(current.split(pattern)[0]);
        final int curMin = Integer.parseInt(current.split(pattern)[1]);
        final String curPatch = current.split(pattern)[2];
        final int relMaj = Integer.parseInt(version.split(pattern)[0]);
        final int relMin = Integer.parseInt(version.split(pattern)[1]);
        final String relPatch = version.split(pattern)[2];
        if (curMaj < relMaj) {
            return -1;
        }
        if (curMaj > relMaj) {
            return 1;
        }
        if (curMin < relMin) {
            return -1;
        }
        if (curMin > relMin) {
            return 1;
        }
        final int curPatchN = Integer.parseInt(curPatch.split("-")[0]);
        final int relPatchN = Integer.parseInt(relPatch.split("-")[0]);
        if (curPatchN < relPatchN) {
            return -1;
        }
        if (curPatchN > relPatchN) {
            return 1;
        }
        if (!relPatch.contains("-") && curPatch.contains("-")) {
            return -1;
        }
        if (relPatch.contains("-") && curPatch.contains("-")) {
            return 0;
        }
        return 1;
    }
    
    protected static String getPlugin() {
        final ClassLoader classLoader = VersionChecker.class.getClassLoader();
        final InputStream inputStream = classLoader.getResourceAsStream("plugin.yml");
        if (inputStream != null) {
            try (final InputStreamReader reader = new InputStreamReader(inputStream)) {
                final YamlConfiguration pluginYml = YamlConfiguration.loadConfiguration((Reader)reader);
                return pluginYml.getString("name");
            }
            catch (final IOException ex) {}
        }
        return NBTItem.class.getPackage().getName();
    }
    
    static {
        VersionChecker.hideOk = false;
    }
}
