// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.signs;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import us.ajg0702.leaderboards.libs.utils.common.Messages;
import us.ajg0702.leaderboards.boards.StatEntry;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.Map;
import java.io.IOException;
import java.util.ArrayList;
import us.ajg0702.leaderboards.boards.TimedType;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.utils.spigot.VersionSupport;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.HashMap;
import java.util.List;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.io.File;
import org.bukkit.configuration.file.YamlConfiguration;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public class SignManager
{
    private final LeaderboardPlugin plugin;
    private YamlConfiguration cfg;
    private File cfgFile;
    private static final LegacyComponentSerializer LEGACY_SIGN_SERIALIZER;
    private final List<BoardSign> signs;
    int updateIntervalId;
    final HashMap<String, String> names;
    
    public SignManager(final LeaderboardPlugin plugin) {
        this.signs = new CopyOnWriteArrayList<BoardSign>();
        this.updateIntervalId = -1;
        this.names = new HashMap<String, String>();
        this.plugin = plugin;
        Bukkit.getScheduler().runTask((Plugin)plugin, this::reload);
    }
    
    public List<BoardSign> getSigns() {
        return this.signs;
    }
    
    public void reload() {
        this.cfgFile = new File(this.plugin.getDataFolder(), "displays.yml");
        this.cfg = YamlConfiguration.loadConfiguration(this.cfgFile);
        final String headerText = "This file is for storing sign location, npcs, and other things in the plugin that might display data";
        if (VersionSupport.getMinorVersion() > 18) {
            this.cfg.options().setHeader((List)Collections.singletonList(headerText));
        }
        else {
            this.cfg.options().header(headerText);
        }
        this.signs.clear();
        if (this.cfg.contains("signs")) {
            final List<String> rawsigns = this.cfg.getStringList("signs");
            for (final String s : rawsigns) {
                try {
                    this.signs.add(BoardSign.deserialize(s));
                }
                catch (final Exception e) {
                    this.plugin.getLogger().log(Level.WARNING, "An error occurred while loading a sign:", e);
                }
            }
        }
        this.updateNameCache();
        if (this.updateIntervalId != -1) {
            try {
                Bukkit.getScheduler().cancelTask(this.updateIntervalId);
                this.updateIntervalId = -1;
            }
            catch (final IllegalStateException e2) {
                this.updateIntervalId = -1;
            }
        }
        this.updateIntervalId = Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, this::updateSigns, 200L, (long)this.plugin.getAConfig().getInt("sign-update")).getTaskId();
    }
    
    public boolean removeSign(final Location l) {
        return this.removeSign(l, true);
    }
    
    public boolean removeSign(final Location l, final boolean removeText) {
        boolean save = false;
        for (final BoardSign s : this.signs) {
            if (l.equals((Object)s.getLocation())) {
                this.signs.remove(s);
                save = true;
                s.setRemoved(true);
                if (removeText) {
                    Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> s.setText("", "", "", ""));
                    break;
                }
                break;
            }
        }
        if (save) {
            this.saveFile();
        }
        return save;
    }
    
    public BoardSign findSign(final Location l) {
        for (final BoardSign s : this.signs) {
            if (l.equals((Object)s.getLocation())) {
                return s;
            }
        }
        return null;
    }
    
    public void addSign(final Location loc, final String board, final int pos, final TimedType type) {
        if (this.findSign(loc) != null) {
            return;
        }
        this.signs.add(new BoardSign(loc, board, pos, type));
        this.saveFile();
    }
    
    public void saveFile() {
        final List<String> signsraw = new ArrayList<String>();
        for (final BoardSign sign : this.signs) {
            if (sign.isRemoved()) {
                continue;
            }
            signsraw.add(sign.serialize());
        }
        this.cfg.set("signs", (Object)signsraw);
        try {
            this.cfg.save(this.cfgFile);
        }
        catch (final IOException e) {
            this.plugin.getLogger().log(Level.WARNING, "An error occurred while saving signs to the file:", e);
        }
    }
    
    public void updateSigns() {
        this.updateNameCache();
        for (final BoardSign sign : this.signs) {
            if (sign.isRemoved()) {
                continue;
            }
            this.updateSign(sign);
        }
    }
    
    public void updateNameCache() {
        final List<String> namesraw = this.plugin.getAConfig().getStringList("value-names");
        for (final String s : namesraw) {
            if (!s.contains("%")) {
                continue;
            }
            final String[] parts = s.split("%");
            this.names.put(parts[0], parts[1]);
        }
    }
    
    public Map<String, String> getNames() {
        return new HashMap<String, String>(this.names);
    }
    
    public void updateSign(final BoardSign sign) {
        if (!this.isSignChunkLoaded(sign)) {
            return;
        }
        try {
            if (!sign.isPlaced()) {
                return;
            }
        }
        catch (final ExecutionException | InterruptedException | TimeoutException e) {
            if (this.plugin.isShuttingDown()) {
                return;
            }
            this.plugin.getLogger().log(Level.SEVERE, "Interrupted while trying to check if sign is placed:", e);
        }
        String name = "";
        if (this.names.containsKey(sign.getBoard())) {
            name = this.names.get(sign.getBoard());
        }
        final StatEntry r = this.plugin.getTopManager().getStat(sign.getPosition(), sign.getBoard(), sign.getType());
        final Messages msgs = this.plugin.getMessages();
        final String[] placeholders = Arrays.asList("POSITION:" + sign.getPosition(), "NAME:" + r.getPlayerName(), "DISPLAYNAME:" + r.getPlayerDisplayName(), "VALUE:" + r.getScorePretty(), "FVALUE:" + r.getScoreFormatted(), "TVALUE:" + r.getTime(), "VALUENAME:" + Matcher.quoteReplacement(name), "TIMEDTYPE:" + sign.getType().lowerName()).toArray(new String[0]);
        List<Component> lines;
        if (msgs.hasMessage("signs.top." + sign.getBoard())) {
            lines = msgs.getComponentList("signs.top." + sign.getBoard(), placeholders);
        }
        else {
            lines = msgs.getComponentList("signs.top.default", placeholders);
        }
        final List<String> pLines = new ArrayList<String>();
        lines.forEach(c -> pLines.add(SignManager.LEGACY_SIGN_SERIALIZER.serialize(c)));
        if (this.plugin.isShuttingDown()) {
            return;
        }
        if (r.hasPlayer()) {
            this.plugin.getHeadManager().search(sign, r.getPlayerName(), r.getPlayerID());
            if (this.plugin.isShuttingDown()) {
                return;
            }
            this.plugin.getArmorStandManager().search(sign, r.getPlayerName(), r.getPlayerID());
        }
        if (this.plugin.isShuttingDown()) {
            return;
        }
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> sign.setText(pLines.get(0), pLines.get(1), pLines.get(2), pLines.get(3)));
    }
    
    public boolean isSignChunkLoaded(final BoardSign sign) {
        return sign.getWorld().isChunkLoaded(sign.getX(), sign.getZ());
    }
    
    static {
        LEGACY_SIGN_SERIALIZER = LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build();
    }
}
