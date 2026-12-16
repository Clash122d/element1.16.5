// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import com.onarandombox.MultiverseCore.utils.webpaste.PasteService;
import com.onarandombox.MultiverseCore.utils.webpaste.PasteFailedException;
import com.onarandombox.MultiverseCore.utils.webpaste.PasteServiceFactory;
import org.bukkit.plugin.Plugin;
import com.onarandombox.MultiverseCore.utils.webpaste.PasteServiceType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.Event;
import com.onarandombox.MultiverseCore.event.MVVersionEvent;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;
import java.io.FileNotFoundException;
import com.dumptruckman.minecraft.util.Logging;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.utils.webpaste.BitlyURLShortener;
import com.onarandombox.MultiverseCore.utils.webpaste.URLShortener;

public class VersionCommand extends MultiverseCommand
{
    private static final URLShortener SHORTENER;
    
    static {
        SHORTENER = new BitlyURLShortener();
    }
    
    public VersionCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Multiverse Version");
        this.setCommandUsage("/mv version " + ChatColor.GOLD + "-[pbg]");
        this.setArgRange(0, 1);
        this.addKey("mv version");
        this.addKey("mvv");
        this.addKey("mvversion");
        this.setPermission("multiverse.core.version", "Dumps version info to the console, optionally to pastie.org with -p or pastebin.com with a -b.", PermissionDefault.TRUE);
    }
    
    private String getLegacyString() {
        final StringBuilder legacyFile = new StringBuilder();
        legacyFile.append("[Multiverse-Core] Multiverse-Core Version: ").append(this.plugin.getDescription().getVersion()).append('\n');
        legacyFile.append("[Multiverse-Core] Bukkit Version: ").append(this.plugin.getServer().getVersion()).append('\n');
        legacyFile.append("[Multiverse-Core] Loaded Worlds: ").append(this.plugin.getMVWorldManager().getMVWorlds()).append('\n');
        legacyFile.append("[Multiverse-Core] Multiverse Plugins Loaded: ").append(this.plugin.getPluginCount()).append('\n');
        legacyFile.append("[Multiverse-Core] Economy being used: ").append(this.plugin.getEconomist().getEconomyName()).append('\n');
        legacyFile.append("[Multiverse-Core] Permissions Plugin: ").append(this.plugin.getMVPerms().getType()).append('\n');
        legacyFile.append("[Multiverse-Core] Dumping Config Values: (version ").append(this.plugin.getMVConfig().getVersion()).append(")").append('\n');
        legacyFile.append("[Multiverse-Core]  messagecooldown: ").append(this.plugin.getMessaging().getCooldown()).append('\n');
        legacyFile.append("[Multiverse-Core]  teleportcooldown: ").append(this.plugin.getMVConfig().getTeleportCooldown()).append('\n');
        legacyFile.append("[Multiverse-Core]  worldnameprefix: ").append(this.plugin.getMVConfig().getPrefixChat()).append('\n');
        legacyFile.append("[Multiverse-Core]  worldnameprefixFormat: ").append(this.plugin.getMVConfig().getPrefixChatFormat()).append('\n');
        legacyFile.append("[Multiverse-Core]  enforceaccess: ").append(this.plugin.getMVConfig().getEnforceAccess()).append('\n');
        legacyFile.append("[Multiverse-Core]  displaypermerrors: ").append(this.plugin.getMVConfig().getDisplayPermErrors()).append('\n');
        legacyFile.append("[Multiverse-Core]  teleportintercept: ").append(this.plugin.getMVConfig().getTeleportIntercept()).append('\n');
        legacyFile.append("[Multiverse-Core]  firstspawnoverride: ").append(this.plugin.getMVConfig().getFirstSpawnOverride()).append('\n');
        legacyFile.append("[Multiverse-Core]  firstspawnworld: ").append(this.plugin.getMVConfig().getFirstSpawnWorld()).append('\n');
        legacyFile.append("[Multiverse-Core]  debug: ").append(this.plugin.getMVConfig().getGlobalDebug()).append('\n');
        legacyFile.append("[Multiverse-Core] Special Code: FRN002").append('\n');
        return legacyFile.toString();
    }
    
    private String getMarkdownString() {
        final StringBuilder markdownString = new StringBuilder();
        markdownString.append("# Multiverse-Core\n");
        markdownString.append("## Overview\n");
        markdownString.append("| Name | Value |\n");
        markdownString.append("| --- | --- |\n");
        markdownString.append("| Multiverse-Core Version | `").append(this.plugin.getDescription().getVersion()).append("` |\n");
        markdownString.append("| Bukkit Version | `").append(this.plugin.getServer().getVersion()).append("` |\n");
        markdownString.append("| Multiverse Plugins Loaded | `").append(this.plugin.getPluginCount()).append("` |\n");
        markdownString.append("| Economy being used | `").append(this.plugin.getEconomist().getEconomyName()).append("` |\n");
        markdownString.append("| Permissions Plugin | `").append(this.plugin.getMVPerms().getType()).append("` |\n");
        markdownString.append("## Parsed Config\n");
        markdownString.append("These are what Multiverse thought the in-memory values of the config were.\n\n");
        markdownString.append("| Config Key  | Value |\n");
        markdownString.append("| --- | --- |\n");
        markdownString.append("| version | `").append(this.plugin.getMVConfig().getVersion()).append("` |\n");
        markdownString.append("| messagecooldown | `").append(this.plugin.getMessaging().getCooldown()).append("` |\n");
        markdownString.append("| teleportcooldown | `").append(this.plugin.getMVConfig().getTeleportCooldown()).append("` |\n");
        markdownString.append("| worldnameprefix | `").append(this.plugin.getMVConfig().getPrefixChat()).append("` |\n");
        markdownString.append("| worldnameprefixFormat | `").append(this.plugin.getMVConfig().getPrefixChatFormat()).append("` |\n");
        markdownString.append("| enforceaccess | `").append(this.plugin.getMVConfig().getEnforceAccess()).append("` |\n");
        markdownString.append("| displaypermerrors | `").append(this.plugin.getMVConfig().getDisplayPermErrors()).append("` |\n");
        markdownString.append("| teleportintercept | `").append(this.plugin.getMVConfig().getTeleportIntercept()).append("` |\n");
        markdownString.append("| firstspawnoverride | `").append(this.plugin.getMVConfig().getFirstSpawnOverride()).append("` |\n");
        markdownString.append("| firstspawnworld | `").append(this.plugin.getMVConfig().getFirstSpawnWorld()).append("` |\n");
        markdownString.append("| debug | `").append(this.plugin.getMVConfig().getGlobalDebug()).append("` |\n");
        return markdownString.toString();
    }
    
    private String readFile(final String filename) {
        String result;
        try {
            final FileReader reader = new FileReader(filename);
            final BufferedReader bufferedReader = new BufferedReader(reader);
            result = "";
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                result = String.valueOf(result) + line + '\n';
            }
        }
        catch (final FileNotFoundException e) {
            Logging.severe("Unable to find %s. Here's the traceback: %s", filename, e.getMessage());
            e.printStackTrace();
            result = String.format("ERROR: Could not load: %s", filename);
        }
        catch (final IOException e2) {
            Logging.severe("Something bad happend when reading %s. Here's the traceback: %s", filename, e2.getMessage());
            e2.printStackTrace();
            result = String.format("ERROR: Could not load: %s", filename);
        }
        return result;
    }
    
    private Map<String, String> getVersionFiles() {
        final Map<String, String> files = new HashMap<String, String>();
        files.put("version.md", this.getMarkdownString());
        final File configFile = new File(this.plugin.getDataFolder(), "config.yml");
        files.put(configFile.getName(), this.readFile(configFile.getAbsolutePath()));
        final File worldConfig = new File(this.plugin.getDataFolder(), "worlds.yml");
        files.put(worldConfig.getName(), this.readFile(worldConfig.getAbsolutePath()));
        return files;
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        if (sender instanceof Player) {
            sender.sendMessage("Version info dumped to console. Please check your server logs.");
        }
        final MVVersionEvent versionEvent = new MVVersionEvent(this.getLegacyString(), this.getVersionFiles());
        final Map<String, String> files = this.getVersionFiles();
        this.plugin.getServer().getPluginManager().callEvent((Event)versionEvent);
        final String data = versionEvent.getVersionInfo();
        final String[] lines = data.split("\n");
        String[] array;
        for (int length = (array = lines).length, i = 0; i < length; ++i) {
            final String line = array[i];
            Logging.info(line, new Object[0]);
        }
        final BukkitRunnable logPoster = new BukkitRunnable() {
            public void run() {
                if (args.size() == 1) {
                    String pasteUrl;
                    if (args.get(0).equalsIgnoreCase("-p")) {
                        pasteUrl = postToService(PasteServiceType.PASTIE, true, data, files);
                    }
                    else if (args.get(0).equalsIgnoreCase("-b")) {
                        pasteUrl = postToService(PasteServiceType.PASTEBIN, true, data, files);
                    }
                    else {
                        if (!args.get(0).equalsIgnoreCase("-g")) {
                            return;
                        }
                        pasteUrl = postToService(PasteServiceType.GITHUB, true, data, files);
                    }
                    sender.sendMessage("Version info dumped here: " + ChatColor.GREEN + pasteUrl);
                    Logging.info("Version info dumped here: %s", pasteUrl);
                }
            }
        };
        logPoster.runTaskAsynchronously((Plugin)this.plugin);
    }
    
    private static String postToService(final PasteServiceType type, final boolean isPrivate, final String pasteData, final Map<String, String> pasteFiles) {
        final PasteService ps = PasteServiceFactory.getService(type, isPrivate);
        try {
            String result;
            if (ps.supportsMultiFile()) {
                result = ps.postData(ps.encodeData(pasteFiles), ps.getPostURL());
            }
            else {
                result = ps.postData(ps.encodeData(pasteData), ps.getPostURL());
            }
            return VersionCommand.SHORTENER.shorten(result);
        }
        catch (final PasteFailedException e) {
            System.out.print(e);
            return "Error posting to service";
        }
    }
}
