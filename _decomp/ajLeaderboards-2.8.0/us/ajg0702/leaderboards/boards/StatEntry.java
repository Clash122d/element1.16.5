// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.boards;

import us.ajg0702.leaderboards.utils.EasyJsonObject;
import com.google.gson.JsonObject;
import org.bukkit.OfflinePlayer;
import us.ajg0702.leaderboards.boards.keys.BoardType;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import us.ajg0702.leaderboards.TimeUtils;
import java.text.NumberFormat;
import org.jetbrains.annotations.NotNull;
import us.ajg0702.leaderboards.libs.utils.common.Messages;
import us.ajg0702.leaderboards.cache.Cache;
import java.util.UUID;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public class StatEntry
{
    public static final String BOARD_DOES_NOT_EXIST = "Board does not exist";
    public static final String AN_ERROR_OCCURRED = "An error occurred";
    private static LeaderboardPlugin plugin;
    final String playerName;
    final String playerDisplayName;
    String prefix;
    String suffix;
    final UUID playerID;
    final int position;
    final String board;
    private final Cache cache;
    private final TimedType type;
    static boolean formatStringsSet;
    static String k;
    static String m;
    static String b;
    static String t;
    static String q;
    static String qi;
    static String sx;
    static String sp;
    static String o;
    static String n;
    static String d;
    static String ud;
    double score;
    String scorePretty;
    
    public StatEntry(final int position, final String board, final String prefix, final String playerName, final String playerDisplayName, final UUID playerID, final String suffix, final double score, final TimedType type) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if (suffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        this.playerName = ((playerName == null) ? "" : playerName);
        this.playerDisplayName = ((playerDisplayName == null) ? "" : playerDisplayName);
        this.score = score;
        this.prefix = prefix;
        this.suffix = suffix;
        this.type = type;
        this.playerID = playerID;
        this.cache = StatEntry.plugin.getCache();
        if (StatEntry.plugin != null && !StatEntry.formatStringsSet) {
            StatEntry.formatStringsSet = true;
            try {
                final Messages msgs = StatEntry.plugin.getMessages();
                StatEntry.k = msgs.getString("formatted.k", new String[0]);
                StatEntry.m = msgs.getString("formatted.m", new String[0]);
                StatEntry.b = msgs.getString("formatted.b", new String[0]);
                StatEntry.t = msgs.getString("formatted.t", new String[0]);
                StatEntry.q = msgs.getString("formatted.q", new String[0]);
                StatEntry.qi = msgs.getString("formatted.qi", new String[0]);
                StatEntry.sx = msgs.getString("formatted.sx", new String[0]);
                StatEntry.sp = msgs.getString("formatted.sp", new String[0]);
                StatEntry.o = msgs.getString("formatted.o", new String[0]);
                StatEntry.n = msgs.getString("formatted.n", new String[0]);
                StatEntry.d = msgs.getString("formatted.d", new String[0]);
                StatEntry.ud = msgs.getString("formatted.ud", new String[0]);
            }
            catch (final NoClassDefFoundError noClassDefFoundError) {}
        }
        this.position = position;
        this.board = board;
        this.scorePretty = this.calcPrettyScore();
    }
    
    private String calcPrettyScore() {
        if (this.score == 0.0 && this.playerName.equals("Board does not exist")) {
            return "BDNE";
        }
        if (this.score == 0.0 && this.playerName.equals(StatEntry.plugin.getMessages().getRawString("loading.text", new String[0]))) {
            return "...";
        }
        final Messages messages = this.cache.getPlugin().getMessages();
        if (this.hasPlayer()) {
            return StatEntry.plugin.getPlaceholderFormatter().toFormat(this.score, this.board);
        }
        if (this.score == -1.0) {
            return messages.getRawString("no-data.lb.value", new String[0]);
        }
        if (this.score == -2.0) {
            return messages.getRawString("no-data.rel.value", new String[0]);
        }
        return StatEntry.plugin.getMessages().getRawString("loading.short", new String[0]);
    }
    
    public void changeScore(final double newScore, final String newPrefix, final String newSuffix) {
        if (newPrefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        if (newSuffix == null) {
            throw new IllegalArgumentException("Suffix cannot be null");
        }
        this.score = newScore;
        this.prefix = newPrefix;
        this.suffix = newSuffix;
        this.scorePretty = this.calcPrettyScore();
    }
    
    public boolean hasPlayer() {
        return this.getPlayerID() != null;
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public String getSuffix() {
        return this.suffix;
    }
    
    public String getPlayerName() {
        return this.playerName;
    }
    
    public String getSkin() {
        if (this.playerID != null) {
            return this.playerName;
        }
        if (StatEntry.plugin.getMessages().hasMessage("no-player-skin." + this.board)) {
            return StatEntry.plugin.getMessages().getRawString("no-player-skin." + this.board, new String[0]);
        }
        return StatEntry.plugin.getMessages().getRawString("no-player-skin.default", new String[0]);
    }
    
    @NotNull
    public String getPlayerDisplayName() {
        return this.playerDisplayName;
    }
    
    public UUID getPlayerID() {
        return this.playerID;
    }
    
    public int getPosition() {
        return this.position;
    }
    
    public String getBoard() {
        return this.board;
    }
    
    public TimedType getType() {
        return this.type;
    }
    
    public double getScore() {
        return this.score;
    }
    
    public String getScoreFormatted() {
        if (this.score == 0.0 && this.playerName.equals("Board does not exist")) {
            return "BDNE";
        }
        if (this.hasPlayer()) {
            return formatDouble(this.score);
        }
        if (this.cache == null) {
            return "---";
        }
        if (this.score == -1.0) {
            return StatEntry.plugin.getMessages().getRawString("no-data.lb.value", new String[0]);
        }
        if (this.score == -2.0) {
            return StatEntry.plugin.getMessages().getRawString("no-data.rel.value", new String[0]);
        }
        return StatEntry.plugin.getMessages().getRawString("loading.short", new String[0]);
    }
    
    public String getColor() {
        if (this.prefix.isEmpty()) {
            return "";
        }
        final StringBuilder colors = new StringBuilder();
        int i = 0;
        for (final char c : this.prefix.toCharArray()) {
            if (i == this.prefix.length() - 1) {
                break;
            }
            if (c == '&' || c == '§') {
                colors.append(c);
                colors.append(this.prefix.charAt(i + 1));
            }
            ++i;
        }
        return colors.toString();
    }
    
    public static String formatDouble(final double number) {
        if (number < 1000.0) {
            return formatNumber(number);
        }
        if (number < 1000000.0) {
            return formatNumber(number / 1000.0) + StatEntry.k;
        }
        if (number < 1.0E9) {
            return formatNumber(number / 1000000.0) + StatEntry.m;
        }
        if (number < 1.0E12) {
            return formatNumber(number / 1.0E9) + StatEntry.b;
        }
        if (number < 1.0E15) {
            return formatNumber(number / 1.0E12) + StatEntry.t;
        }
        if (number < 1.0E18) {
            return formatNumber(number / 1.0E15) + StatEntry.q;
        }
        if (number < 1.0E21) {
            return formatNumber(number / 1.0E18) + StatEntry.qi;
        }
        if (number < 1.0E24) {
            return formatNumber(number / 1.0E21) + StatEntry.sx;
        }
        if (number < 1.0E27) {
            return formatNumber(number / 1.0E24) + StatEntry.sp;
        }
        if (number < 1.0E30) {
            return formatNumber(number / 1.0E27) + StatEntry.o;
        }
        if (number < 1.0E33) {
            return formatNumber(number / 1.0E30) + StatEntry.n;
        }
        if (number < 1.0E36) {
            return formatNumber(number / 1.0E33) + StatEntry.d;
        }
        if (number < 1.0E39) {
            return formatNumber(number / 1.0E36) + StatEntry.ud;
        }
        return addCommas(number);
    }
    
    private static String formatNumber(final double d) {
        final NumberFormat format = NumberFormat.getInstance();
        format.setMaximumFractionDigits(2);
        format.setMinimumFractionDigits(0);
        return format.format(d);
    }
    
    public String getScorePretty() {
        return this.scorePretty;
    }
    
    public String getTime() {
        if (this.score == 0.0 && this.playerName.equals("Board does not exist")) {
            return "BDNE";
        }
        if (this.hasPlayer()) {
            return TimeUtils.formatTimeSeconds(Math.round(this.getScore()));
        }
        if (this.score == -1.0) {
            return StatEntry.plugin.getMessages().getRawString("no-data.lb.value", new String[0]);
        }
        if (this.score == -2.0) {
            return StatEntry.plugin.getMessages().getRawString("no-data.rel.value", new String[0]);
        }
        return StatEntry.plugin.getMessages().getRawString("loading.short", new String[0]);
    }
    
    public static String addCommas(final double number) {
        boolean useComma = true;
        char comma = '\0';
        char decimal;
        if (StatEntry.plugin != null) {
            final String commaString = StatEntry.plugin.getAConfig().getString("comma");
            useComma = !commaString.isEmpty();
            if (useComma) {
                comma = commaString.charAt(0);
            }
            decimal = StatEntry.plugin.getAConfig().getString("decimal").charAt(0);
        }
        else {
            comma = ',';
            decimal = '.';
        }
        final DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.getDefault(Locale.Category.FORMAT));
        if (useComma) {
            symbols.setGroupingSeparator(comma);
        }
        symbols.setDecimalSeparator(decimal);
        final DecimalFormat df = new DecimalFormat("#,###.##", symbols);
        df.setGroupingUsed(useComma);
        return df.format(number);
    }
    
    @Deprecated
    public String getPlayer() {
        return this.playerName;
    }
    
    public static StatEntry boardNotFound(final int position, final String board, final TimedType type) {
        return new StatEntry(position, board, "", "Board does not exist", "Board does not exist", null, "", 0.0, type);
    }
    
    public static StatEntry error(final int position, final String board, final TimedType type) {
        return new StatEntry(position, board, "", "An error occurred", "An error occurred", null, "", 0.0, type);
    }
    
    public static StatEntry noData(final LeaderboardPlugin plugin, final int position, final String board, final TimedType type) {
        return new StatEntry(position, board, "", plugin.getMessages().getRawString("no-data.lb.name", new String[0]), plugin.getMessages().getRawString("no-data.lb.name", new String[0]), null, "", -1.0, type);
    }
    
    public static StatEntry noRelData(final LeaderboardPlugin plugin, final int position, final String board, final TimedType type) {
        return new StatEntry(position, board, "", plugin.getMessages().getRawString("no-data.rel.name", new String[0]), plugin.getMessages().getRawString("no-data.rel.name", new String[0]), null, "", -2.0, type);
    }
    
    public static StatEntry loading(final LeaderboardPlugin plugin, final int position, final String board, final TimedType type) {
        return new StatEntry(position, board, "", plugin.getMessages().getRawString("loading.text", new String[0]), plugin.getMessages().getRawString("loading.text", new String[0]), null, "", 0.0, type);
    }
    
    public static StatEntry loading(final LeaderboardPlugin plugin, final String board, final TimedType type) {
        return new StatEntry(-2, board, "", plugin.getMessages().getRawString("loading.text", new String[0]), plugin.getMessages().getRawString("loading.text", new String[0]), null, "", 0.0, type);
    }
    
    public static StatEntry loading(final LeaderboardPlugin plugin, final BoardType boardType) {
        return new StatEntry(-2, boardType.getBoard(), "", plugin.getMessages().getRawString("loading.text", new String[0]), plugin.getMessages().getRawString("loading.text", new String[0]), null, "", 0.0, boardType.getType());
    }
    
    public static StatEntry loading(final OfflinePlayer player, final BoardType boardType) {
        return new StatEntry(-2, boardType.getBoard(), "", player.getName(), player.getName(), player.getUniqueId(), "", 0.0, boardType.getType());
    }
    
    public JsonObject toJsonObject() {
        return new EasyJsonObject().add("playerName", this.playerName).add("playerDisplayName", this.playerDisplayName).add("prefix", this.prefix).add("suffix", this.suffix).add("playerID", this.nullString(this.playerID)).add("position", this.position).add("board", this.board).add("type", this.nullString(this.type)).add("score", this.score).getHandle();
    }
    
    public static StatEntry fromJsonObject(final LeaderboardPlugin plugin, final JsonObject object) {
        return new StatEntry(object.get("position").getAsInt(), object.get("board").getAsString(), object.get("prefix").getAsString(), object.get("playerName").getAsString(), object.get("playerDisplayName").getAsString(), UUID.fromString(object.get("playerID").getAsString()), object.get("suffix").getAsString(), object.get("score").getAsDouble(), TimedType.valueOf(object.get("type").getAsString().toUpperCase(Locale.ROOT)));
    }
    
    public static void setPlugin(final LeaderboardPlugin leaderboardPlugin) {
        StatEntry.plugin = leaderboardPlugin;
    }
    
    private String nullString(final Object o) {
        if (o == null) {
            return null;
        }
        return o.toString();
    }
    
    static {
        StatEntry.formatStringsSet = false;
        StatEntry.k = "k";
        StatEntry.m = "m";
        StatEntry.b = "b";
        StatEntry.t = "t";
        StatEntry.q = "q";
        StatEntry.qi = "qi";
        StatEntry.sx = "sx";
        StatEntry.sp = "sp";
        StatEntry.o = "o";
        StatEntry.n = "n";
        StatEntry.d = "d";
        StatEntry.ud = "ud";
    }
}
