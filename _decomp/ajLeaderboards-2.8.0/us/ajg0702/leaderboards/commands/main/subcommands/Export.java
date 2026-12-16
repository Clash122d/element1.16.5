// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import java.io.Writer;
import com.google.gson.JsonObject;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import java.util.logging.Level;
import com.google.gson.JsonElement;
import com.google.gson.Gson;
import java.io.FileWriter;
import us.ajg0702.leaderboards.libs.kyori.adventure.audience.Audience;
import java.io.File;
import org.bukkit.Bukkit;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Export extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Export(final LeaderboardPlugin plugin) {
        super("export", Collections.emptyList(), null, "Export cache to a .json file that can be imported later");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        if (args.length == 1 && !args[0].isEmpty()) {
            return Collections.singletonList(this.addJsonEnding(args[0]));
        }
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 1) {
            sender.sendMessage(LeaderboardPlugin.message("&cPlease provide a file name.\n&7Usage: /" + label + " export <file>"));
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            final String fileName = this.addJsonEnding(args[0]);
            final File file = new File(this.plugin.getDataFolder(), fileName);
            if (file.exists()) {
                sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.fileexists", "FILE:" + fileName));
            }
            else {
                final JsonObject obj = this.plugin.getExporter().export(sender);
                if (obj == null) {
                    sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.fail", new String[0]));
                }
                else {
                    try {
                        final Writer writer = new FileWriter(file);
                        new Gson().toJson((JsonElement)obj, (Appendable)writer);
                        writer.close();
                    }
                    catch (final IOException e) {
                        this.plugin.getLogger().log(Level.SEVERE, "An error occurred while writing:", e);
                        sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.fail", new String[0]));
                        return;
                    }
                    sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.success", "FILE:" + fileName));
                    this.plugin.getLogger().info("Exporting to file " + fileName + " complete!");
                }
            }
        });
    }
    
    private String addJsonEnding(final String has) {
        if (has.endsWith(".json")) {
            return has;
        }
        final int lastDot = has.lastIndexOf(46);
        if (lastDot == -1) {
            return has + ".json";
        }
        final String afterDot = has.substring(lastDot);
        if (this.recursiveEquals(afterDot) && afterDot.length() < 5) {
            return has + ".json".substring(afterDot.length());
        }
        return has + ".json";
    }
    
    private boolean recursiveEquals(final String thing) {
        for (int i = ".json".length(); i >= 0; --i) {
            final String s = ".json".substring(0, i);
            if (thing.equals(s)) {
                return true;
            }
        }
        return false;
    }
}
