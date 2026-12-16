// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Util;

import java.io.InputStream;
import java.net.URLConnection;
import net.Zrips.CMILib.Messages.CMIMessages;
import org.bukkit.ChatColor;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.entity.Player;

public class CMIVersionChecker
{
    public static String s1;
    public static String s2;
    public static String s3;
    
    public static Integer convertVersion(String v) {
        v = v.replaceAll("[^\\d.]", "");
        Integer version = 0;
        if (v.contains(".")) {
            final StringBuilder lVersion = new StringBuilder();
            for (String s : v.split("\\.")) {
                final String one = s;
                if (s.length() == 1) {
                    s = "0" + s;
                }
                lVersion.append(s);
            }
            try {
                version = Integer.parseInt(lVersion.toString());
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                version = Integer.parseInt(v);
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        return version;
    }
    
    public static String deconvertVersion(final Integer v) {
        final StringBuilder version = new StringBuilder();
        for (String vs = String.valueOf(v); vs.length() > 0; vs = vs.substring(0, vs.length() - 2)) {
            int subv = 0;
            try {
                if (vs.length() > 2) {
                    subv = Integer.parseInt(vs.substring(vs.length() - 2));
                    version.insert(0, "." + subv);
                }
                else {
                    subv = Integer.parseInt(vs);
                    version.insert(0, subv);
                }
            }
            catch (final Throwable t) {}
            if (vs.length() <= 2) {
                break;
            }
        }
        return version.toString();
    }
    
    public static void VersionCheck(final Player player, final int resource, final PluginDescriptionFile dec) {
        CMIScheduler.get().runTaskAsynchronously(() -> {
            final String currentVersion = dec.getVersion();
            final String newVersion = getOfficialVersion(resource, dec.getName());
            if (newVersion != null && convertVersion(newVersion) > convertVersion(currentVersion)) {
                final RawMessage rm = new RawMessage();
                rm.addText(CMIChatColor.GRAY + "_________________/ " + dec.getName() + " \\_________________\n");
                rm.addText(CMIChatColor.GRAY + "| " + newVersion + " is now available! Your version: " + currentVersion + "\n").addHover(dec.getWebsite()).addUrl(dec.getWebsite());
                rm.addText(CMIChatColor.GRAY + "----------------------------------------");
                rm.show((CommandSender)((player == null) ? Bukkit.getConsoleSender() : player));
            }
        });
    }
    
    public static String getOfficialVersion(final int resource, final String pluginName) {
        String version = null;
        try {
            final URLConnection con = new URL("https://api.spigotmc.org/legacy/update.php?resource=" + resource).openConnection();
            final InputStream stream = con.getInputStream();
            final InputStreamReader reader = new InputStreamReader(stream);
            final BufferedReader buffer = new BufferedReader(reader);
            version = buffer.readLine();
            if (version.length() > 12) {
                version = null;
            }
            buffer.close();
        }
        catch (final Throwable ex) {
            CMIMessages.consoleMessage(ChatColor.RED + "Failed to check for " + pluginName + " update on spigot web page.");
        }
        return version;
    }
    
    static {
        CMIVersionChecker.s1 = "%%__USER__%%";
        CMIVersionChecker.s2 = "%%__RESOURCE__%%";
        CMIVersionChecker.s3 = "%%__NONCE__%%";
    }
}
