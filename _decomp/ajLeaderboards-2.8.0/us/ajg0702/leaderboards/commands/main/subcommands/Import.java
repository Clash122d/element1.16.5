// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import com.google.gson.JsonArray;
import java.util.Iterator;
import java.util.Set;
import java.io.Reader;
import org.bukkit.plugin.Plugin;
import java.util.logging.Level;
import us.ajg0702.leaderboards.cache.helpers.DbRow;
import us.ajg0702.leaderboards.Debug;
import com.google.gson.JsonElement;
import java.util.Map;
import java.util.HashSet;
import com.google.gson.JsonObject;
import java.io.FileReader;
import com.google.gson.Gson;
import org.bukkit.Bukkit;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Import extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Import(final LeaderboardPlugin plugin) {
        super("import", Collections.emptyList(), null, "Import cache data from a file");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }
        final List<String> fileNames = new ArrayList<String>();
        final File[] files = this.plugin.getDataFolder().listFiles((dir, name) -> name.endsWith(".json"));
        if (files == null) {
            return Collections.emptyList();
        }
        for (final File file : files) {
            fileNames.add(file.getName());
        }
        return this.filterCompletion(fileNames, args[0]);
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 1) {
            sender.sendMessage(LeaderboardPlugin.message("&cPlease provide a file name.\n&7Usage: /" + label + " import <file>"));
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            final File file = new File(this.plugin.getDataFolder(), args[0]);
            if (!file.exists()) {
                sender.sendMessage(this.plugin.getMessages().getComponent("commands.import.nofile", "FILE:" + file.getName()));
            }
            else {
                this.plugin.getLogger().info("Starting import from " + args[0]);
                sender.sendMessage(this.plugin.getMessages().getComponent("commands.import.starting", "FILE:" + file.getName()));
                try {
                    final Gson gson = new Gson();
                    final Reader fileReader = new FileReader(file);
                    final JsonObject object = (JsonObject)gson.fromJson(fileReader, (Class)JsonObject.class);
                    Set boards;
                    try {
                        boards = object.keySet();
                    }
                    catch (final NoSuchMethodError e) {
                        boards = new HashSet<String>();
                        object.entrySet().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Map.Entry<String, JsonElement> entry = iterator.next();
                            boards.add(entry.getKey());
                        }
                    }
                    boards.remove("meta");
                    int i = 0;
                    boards.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final String board = iterator2.next();
                        if (!this.plugin.getCache().boardExists(board)) {
                            this.plugin.getCache().createBoard(board);
                        }
                        Debug.info("Importing " + board);
                        final ArrayList<DbRow> rows = new ArrayList<DbRow>();
                        final JsonArray jsonRowList = object.getAsJsonArray(board);
                        jsonRowList.iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final JsonElement element = iterator3.next();
                            Debug.info(gson.toJson(element));
                            rows.add(DbRow.fromJsonObject(element.getAsJsonObject()));
                        }
                        this.plugin.getCache().insertRows(board, rows);
                        sender.sendMessage(this.plugin.getMessages().getComponent("commands.import.insertprogress", "DONE:" + ++i, "TOTAL:" + boards.size()));
                        this.plugin.getLogger().info(String.format("Import progress: %d/%d fetched", i, boards.size()));
                    }
                    fileReader.close();
                    sender.sendMessage(this.plugin.getMessages().getComponent("commands.import.success", "FILE:" + file.getName()));
                    this.plugin.getLogger().info("Import from " + args[0] + " finished");
                }
                catch (final Exception e2) {
                    this.plugin.getLogger().log(Level.SEVERE, "Error while importing cache:", e2);
                    sender.sendMessage(this.plugin.getMessages().getComponent("commands.import.fail", new String[0]));
                }
            }
        });
    }
}
