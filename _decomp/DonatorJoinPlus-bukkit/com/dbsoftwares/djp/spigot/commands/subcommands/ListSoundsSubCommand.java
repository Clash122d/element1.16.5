// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.commands.subcommands;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.common.io.CharStreams;
import java.io.InputStreamReader;
import com.dbsoftwares.djp.utils.Utils;
import java.nio.charset.Charset;
import org.bukkit.Sound;
import com.dbsoftwares.djp.spigot.utils.ReflectionUtils;
import java.net.URL;
import java.net.HttpURLConnection;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.dbsoftwares.commandapi.command.SubCommand;

public class ListSoundsSubCommand extends SubCommand
{
    public ListSoundsSubCommand() {
        super("listsounds");
    }
    
    @Override
    public String getUsage() {
        return "/djp listsounds";
    }
    
    @Override
    public String getPermission() {
        return "donatorjoinplus.listsounds";
    }
    
    @Override
    public void onExecute(final Player player, final String[] args) {
        this.onExecute((CommandSender)player, args);
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)DonatorJoinPlus.i(), () -> {
            final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
            try {
                final HttpURLConnection con = (HttpURLConnection)new URL("https://paste.dbsoftwares.eu/documents/").openConnection();
                con.addRequestProperty("User-Agent", "DonatorJoin+ v" + DonatorJoinPlus.i().getDescription().getVersion());
                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/json");
                con.setRequestProperty("charset", "utf-8");
                con.setDoOutput(true);
                final StringBuilder builder = new StringBuilder();
                builder.append("Sounds for Spigot ").append(ReflectionUtils.getVersionName()).append(": \n");
                Sound.values();
                final Sound[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final Sound sound = array[i];
                    builder.append("- ").append(sound.toString()).append("\n");
                }
                final OutputStream out = con.getOutputStream();
                out.write(builder.toString().getBytes(Charset.forName("UTF-8")));
                out.close();
                if (con.getResponseCode() == 429) {
                    sender.sendMessage(Utils.prefixedMessage("&eYou have exceeded the allowed amount of dumps per minute."));
                }
                else {
                    final String response = CharStreams.toString((Readable)new InputStreamReader(con.getInputStream()));
                    con.getInputStream().close();
                    final JsonObject jsonResponse = (JsonObject)gson.fromJson(response, (Class)JsonObject.class);
                    if (!jsonResponse.has("key")) {
                        throw new IllegalStateException("Could not create dump correctly, did something go wrong?");
                    }
                    else {
                        sender.sendMessage(Utils.prefixedMessage("&eSuccessfully created a dump at: &bhttps://paste.dbsoftwares.eu/" + jsonResponse.get("key").getAsString() + ".dump"));
                    }
                }
            }
            catch (final IOException e) {
                sender.sendMessage(Utils.prefixedMessage("Could not create dump. Please check the console for errors."));
                DonatorJoinPlus.i().getLogger().warning("Could not create dump request");
                DonatorJoinPlus.i().getLogger().log(Level.SEVERE, "An error occured: ", e);
            }
        });
    }
    
    @Override
    public List<String> getCompletions(final CommandSender sender, final String[] args) {
        return (List<String>)ImmutableList.of();
    }
    
    @Override
    public List<String> getCompletions(final Player player, final String[] args) {
        return (List<String>)ImmutableList.of();
    }
}
