// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import com.google.gson.GsonBuilder;
import org.bukkit.plugin.Plugin;
import com.google.gson.JsonPrimitive;
import net.ess3.provider.FormattedCommandAliasProvider;
import com.google.gson.JsonArray;
import org.bukkit.command.FormattedCommandAlias;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.command.PluginCommand;
import java.util.Iterator;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import org.bukkit.command.Command;
import java.util.Map;
import net.ess3.api.IEssentials;
import com.google.gson.Gson;

public final class CommandMapUtil
{
    private static final Gson GSON;
    
    private CommandMapUtil() {
        throw new UnsupportedOperationException();
    }
    
    public static String toJsonPretty(final IEssentials ess, final Map<String, Command> knownCommandMap) {
        final JsonObject json = toJson(ess, knownCommandMap);
        return CommandMapUtil.GSON.toJson((JsonElement)json);
    }
    
    public static JsonObject toJson(final IEssentials ess, final Map<String, Command> knownCommandMap) {
        final JsonObject json = new JsonObject();
        for (final Map.Entry<String, Command> entry : knownCommandMap.entrySet()) {
            json.add((String)entry.getKey(), (JsonElement)toJson(ess, entry.getValue()));
        }
        return json;
    }
    
    public static JsonObject toJson(final IEssentials ess, final Command value) {
        if (value == null) {
            return null;
        }
        final JsonObject json = new JsonObject();
        json.addProperty("name", value.getName());
        json.addProperty("description", value.getDescription());
        json.addProperty("type", value.getClass().getSimpleName());
        json.addProperty("raw", value.toString());
        if (value.getClass().getSimpleName().equals("VanillaCommandWrapper")) {
            json.addProperty("source", "vanilla");
        }
        else if (value.getClass().getName().contains("org.spigotmc")) {
            json.addProperty("source", "spigot");
        }
        else if (value instanceof PluginCommand) {
            final Plugin plugin = ((PluginCommand)value).getPlugin();
            json.addProperty("source", plugin.getName() + " " + plugin.getDescription().getVersion());
        }
        else if (value instanceof BukkitCommand) {
            json.addProperty("source", "bukkit");
        }
        else if (value instanceof FormattedCommandAlias) {
            json.addProperty("source", "commands.yml");
            final JsonArray formatStrings = new JsonArray();
            for (final String entry : ess.provider(FormattedCommandAliasProvider.class).getFormatStrings((FormattedCommandAlias)value)) {
                formatStrings.add((JsonElement)new JsonPrimitive(entry));
            }
            json.add("bukkit_aliases", (JsonElement)formatStrings);
        }
        return json;
    }
    
    static {
        GSON = new GsonBuilder().setPrettyPrinting().create();
    }
}
