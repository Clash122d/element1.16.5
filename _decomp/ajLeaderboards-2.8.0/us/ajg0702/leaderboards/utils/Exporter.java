// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.util.Iterator;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import java.util.Map;
import java.sql.SQLException;
import java.util.logging.Level;
import us.ajg0702.leaderboards.cache.helpers.DbRow;
import java.util.List;
import java.util.HashMap;
import org.bukkit.entity.Player;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.Nullable;
import us.ajg0702.leaderboards.libs.kyori.adventure.audience.Audience;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public class Exporter
{
    private final LeaderboardPlugin plugin;
    
    public Exporter(final LeaderboardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public JsonObject export(@Nullable final Audience reportTo) {
        if (reportTo != null) {
            reportTo.sendMessage(this.plugin.getMessages().getComponent("commands.export.starting", new String[0]));
        }
        String takerUUID = "f78a4d8d-d51b-4b39-98a3-230f2de0c670";
        String takerName = "Console";
        if (reportTo instanceof CommandSender && ((CommandSender)reportTo).isPlayer()) {
            final Player taker = (Player)((CommandSender)reportTo).getHandle();
            takerUUID = taker.getUniqueId().toString();
            takerName = taker.getName();
        }
        this.plugin.getLogger().info("Starting export");
        final HashMap<String, List<DbRow>> rows = new HashMap<String, List<DbRow>>();
        int i = 0;
        final List<String> boards = this.plugin.getCache().getBoards();
        for (String board : boards) {
            try {
                DbRow.clearPositionCache();
                rows.put(board, this.plugin.getCache().getRows(board));
                if (reportTo != null) {
                    reportTo.sendMessage(this.plugin.getMessages().getComponent("commands.export.progress", "DONE:" + ++i, "TOTAL:" + boards.size()));
                }
                this.plugin.getLogger().info(String.format("Export progress: %d/%d fetched", i, boards.size()));
            }
            catch (final SQLException e) {
                this.plugin.getLogger().log(Level.SEVERE, "An error occurred while fetching rows from the database:", e);
                return null;
            }
        }
        final JsonObject obj = new JsonObject();
        for (final Map.Entry<String, List<DbRow>> entry : rows.entrySet()) {
            final JsonArray elements = new JsonArray();
            entry.getValue().forEach(t -> elements.add((JsonElement)t.toJsonObject()));
            obj.add((String)entry.getKey(), (JsonElement)elements);
        }
        obj.add("meta", (JsonElement)new Gson().fromJson("{\"version\": \"" + this.plugin.getDescription().getVersion() + "\", \"datestamp\": " + System.currentTimeMillis() + ", \"taker\": {\"uuid\": \"" + takerUUID + "\",\"name\": \"" + takerName + "\"}}", (Class)JsonObject.class));
        return obj;
    }
}
