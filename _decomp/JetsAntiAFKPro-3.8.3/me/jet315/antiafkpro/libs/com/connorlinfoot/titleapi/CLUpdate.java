// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.connorlinfoot.titleapi;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.URL;
import java.net.HttpURLConnection;
import org.json.simple.parser.ParseException;
import org.bukkit.ChatColor;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.IOException;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class CLUpdate implements Listener
{
    private UpdateResult result;
    private String version;
    private Plugin plugin;
    private String message;
    private String pluginMessage;
    private String updateMessage;
    private boolean updateAvailable;
    
    public CLUpdate(final JavaPlugin plugin) {
        this.result = UpdateResult.DISABLED;
        this.message = null;
        this.pluginMessage = null;
        this.updateMessage = null;
        this.updateAvailable = false;
        this.plugin = (Plugin)plugin;
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                CLUpdate.this.doCheck();
            }
        });
    }
    
    private void doCheck() {
        String doCurl = null;
        final String string = "http://api.connorlinfoot.com/v1/resource/release/" + this.plugin.getDescription().getName().toLowerCase() + "/";
        try {
            doCurl = this.doCurl(string);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
        final JSONParser jsonParser = new JSONParser();
        try {
            final JSONObject jsonObject = (JSONObject)jsonParser.parse(doCurl);
            if (jsonObject.get((Object)"version") != null) {
                if (Integer.parseInt(((String)jsonObject.get((Object)"version")).replace(".", "")) > Integer.parseInt(this.plugin.getDescription().getVersion().replaceAll("-SNAPSHOT-", ".").replace(".", ""))) {
                    this.result = UpdateResult.UPDATE_AVAILABLE;
                    this.version = (String)jsonObject.get((Object)"version");
                }
                else {
                    this.result = UpdateResult.NO_UPDATE;
                }
                if (jsonObject.containsKey((Object)"message")) {
                    this.message = ChatColor.translateAlternateColorCodes('&', (String)jsonObject.get((Object)"message"));
                    Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', (String)jsonObject.get((Object)"message")));
                }
            }
        }
        catch (final ParseException ex2) {
            ex2.printStackTrace();
        }
        Bukkit.getScheduler().runTask(this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                CLUpdate.this.handleResult();
            }
        });
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public String doCurl(final String spec) {
        final HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(spec).openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        new DataOutputStream(httpURLConnection.getOutputStream()).close();
        final DataInputStream dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
        final StringBuilder sb = new StringBuilder();
        int read;
        while ((read = dataInputStream.read()) != -1) {
            sb.append((char)read);
        }
        dataInputStream.close();
        return sb.toString();
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public void handleResult() {
        if (this.getMessage() != null) {
            this.pluginMessage = this.getMessage();
        }
        switch (this.result) {
            default: {
                this.updateAvailable = false;
                this.updateMessage = "No update was found, you are running the latest version.";
                break;
            }
            case DISABLED: {
                this.updateAvailable = false;
                this.updateMessage = "You currently have update checks disabled";
                break;
            }
            case UPDATE_AVAILABLE: {
                this.updateAvailable = true;
                this.updateMessage = "An update for " + this.plugin.getDescription().getName() + " is available, new version is " + this.getVersion() + ". Your installed version is " + this.plugin.getDescription().getVersion() + ".\nPlease update to the latest version :)";
                break;
            }
        }
        this.plugin.getLogger().info(this.updateMessage);
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent playerJoinEvent) {
        if (this.updateAvailable && playerJoinEvent.getPlayer().isOp()) {
            playerJoinEvent.getPlayer().sendMessage(this.updateMessage);
        }
        if (this.pluginMessage != null && playerJoinEvent.getPlayer().isOp()) {
            playerJoinEvent.getPlayer().sendMessage(this.pluginMessage);
        }
    }
    
    public enum UpdateResult
    {
        NO_UPDATE, 
        DISABLED, 
        UPDATE_AVAILABLE;
    }
}
