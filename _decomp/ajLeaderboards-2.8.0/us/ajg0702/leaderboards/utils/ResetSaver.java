// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import java.io.IOException;
import java.util.logging.Level;
import com.google.gson.Gson;
import java.io.FileWriter;
import us.ajg0702.leaderboards.Debug;
import java.util.regex.Matcher;
import java.io.File;
import java.util.Date;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import us.ajg0702.leaderboards.boards.StatEntry;
import java.util.ArrayList;
import us.ajg0702.leaderboards.boards.TimedType;
import java.text.SimpleDateFormat;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public class ResetSaver
{
    private final LeaderboardPlugin plugin;
    private final SimpleDateFormat dateFormat;
    private final SimpleDateFormat timeDateFormat;
    
    public ResetSaver(final LeaderboardPlugin plugin) {
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        this.timeDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH:mm");
        this.plugin = plugin;
    }
    
    public void save(final String board, final TimedType type) {
        final int count = this.plugin.getAConfig().getInt("reset-save-positions");
        if (count <= 0) {
            return;
        }
        final List<StatEntry> entries = new ArrayList<StatEntry>();
        for (int i = 1; i <= count; ++i) {
            entries.add(this.plugin.getCache().getStat(i, board, type));
        }
        final JsonObject obj = new JsonObject();
        final JsonArray jsonArray = new JsonArray();
        for (final StatEntry entry : entries) {
            jsonArray.add((JsonElement)entry.toJsonObject());
        }
        obj.add("entries", (JsonElement)jsonArray);
        String date = null;
        switch (type) {
            case ALLTIME:
            case HOURLY:
            case DAILY: {
                date = this.timeDateFormat.format(new Date());
                break;
            }
            case WEEKLY:
            case MONTHLY:
            case YEARLY: {
                date = this.dateFormat.format(new Date());
                break;
            }
        }
        final File folder = new File(this.plugin.getDataFolder().getAbsolutePath() + File.separator + "past-resets" + File.separator + type.lowerName() + File.separator);
        final File file = new File(folder, board.replaceAll(Matcher.quoteReplacement(File.separator), "_") + "_" + type.lowerName() + "_" + date + ".json");
        if (folder.mkdirs()) {
            Debug.info("past-resets/" + type.lowerName() + " folder created");
        }
        obj.add("meta", (JsonElement)new EasyJsonObject().add("time", System.currentTimeMillis()).add("type", type.toString()).add("board", board).getHandle());
        try {
            final Writer writer = new FileWriter(file);
            new Gson().toJson((JsonElement)obj, (Appendable)writer);
            writer.close();
        }
        catch (final IOException e) {
            this.plugin.getLogger().log(Level.SEVERE, "An error occurred while writing reset save:", e);
        }
    }
}
