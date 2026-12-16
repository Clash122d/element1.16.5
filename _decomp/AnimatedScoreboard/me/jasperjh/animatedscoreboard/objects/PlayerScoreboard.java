// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import me.jasperjh.animatedscoreboard.enums.Line;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.Optional;
import me.jasperjh.animatedscoreboard.display.attribute.ConfigAttribute;
import me.jasperjh.animatedscoreboard.enums.AttributeType;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import java.util.EnumSet;
import me.jasperjh.animatedscoreboard.enums.LineType;
import me.jasperjh.animatedscoreboard.enums.PatternType;
import org.bukkit.ChatColor;
import me.jasperjh.animatedscoreboard.util.Strings;
import org.bukkit.entity.Player;
import java.util.stream.Stream;
import java.util.Collections;
import java.util.function.Function;
import java.util.Objects;
import me.jasperjh.animatedscoreboard.enums.ConfigSetting;
import me.jasperjh.animatedscoreboard.enums.ScoreboardState;
import java.util.List;
import me.jasperjh.animatedscoreboard.core.PlaceholderHandler;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PlayerScoreboard
{
    private static final int ARTIFICIAL_MAX = 15000;
    private static final String MEMBER_PREFIX;
    private final AnimatedScoreboard plugin;
    private final ScoreboardImplementation implementation;
    private final String name;
    private PlaceholderHandler placeholderHandler;
    private ScoreboardPlayer scoreboardPlayer;
    private List<PlayerScoreboardLine> lines;
    private ScoreboardState state;
    private boolean legacyServer;
    private boolean forceLegacy;
    private final boolean hidingScores;
    
    @Deprecated
    public PlayerScoreboard(final AnimatedScoreboard plugin, final String name, final ScoreboardPlayer player, final List<PlayerScoreboardLine> lines) {
        this(plugin, name, player, lines, true);
    }
    
    public PlayerScoreboard(final AnimatedScoreboard plugin, final String name, final ScoreboardPlayer player, final List<PlayerScoreboardLine> lines, final boolean hideScores) {
        this.plugin = plugin;
        this.implementation = plugin.getScoreboardImplementation();
        this.name = name;
        this.placeholderHandler = plugin.getPlaceholderHandler();
        this.scoreboardPlayer = player;
        this.lines = lines;
        this.state = ScoreboardState.UNINITIALIZED;
        this.legacyServer = (this.implementation.hasMaxLength() || ServerVersion.current().isLegacy());
        this.forceLegacy = (!this.legacyServer && ConfigSetting.FORCE_LEGACY.getValue());
        this.hidingScores = hideScores;
    }
    
    public PlayerScoreboardLine getLine(final int index) {
        return this.lines.get(index);
    }
    
    public void update() {
        if (this.scoreboardPlayer == null) {
            return;
        }
        boolean clearTemp = false;
        if (this.lines == null) {
            return;
        }
        PlayerScoreboardLine line = null;
        for (int current = 0; current < this.lines.size(); ++current) {
            line = this.lines.get(current);
            if (line.shouldUpdate()) {
                final String text = line.update(false, this.placeholderHandler);
                if (current > 0) {
                    if (line.getTeamColorName() == -1) {
                        line.setTeamColorName(this.findFreeColor());
                    }
                    final int color = line.getTeamColorName();
                    if (line.hasTextChanged()) {
                        this.setLine(text, color);
                    }
                    if (line.hasScoreChanged()) {
                        this.implementation.updateScore(this, this.toMemberName(color), line.getCurrentScore(), this.hidingScores);
                    }
                }
                else if (line.hasTextChanged()) {
                    this.setTitle(text);
                }
            }
            if (line instanceof PlayerScoreboardTemporaryLine) {
                final PlayerScoreboardTemporaryLine tempLine = (PlayerScoreboardTemporaryLine)line;
                tempLine.setStayTime(tempLine.getStayTime() - 1L);
                if (tempLine.getStayTime() <= 0L) {
                    clearTemp = true;
                }
            }
            line.updateStay();
        }
        if (clearTemp) {
            final Stream<Object> filter = this.lines.stream().filter(line -> line instanceof PlayerScoreboardTemporaryLine && ((PlayerScoreboardTemporaryLine)line).getStayTime() <= 0L);
            final Class<PlayerScoreboardTemporaryLine> obj = PlayerScoreboardTemporaryLine.class;
            Objects.requireNonNull(obj);
            final Stream<PlayerScoreboardTemporaryLine> stream = (Stream<PlayerScoreboardTemporaryLine>)filter.map((Function<? super Object, ?>)obj::cast);
            stream.forEach(line -> {
                if (line.getOldLine() == null) {
                    final Player player = this.scoreboardPlayer.getPlayer();
                    this.implementation.resetScores(player, this, this.toMemberName(line.getTeamColorName()));
                    this.implementation.unregisterTeam(player, "ASB-" + line.getTeamColorName());
                    return;
                }
                else {
                    Collections.replaceAll(this.lines, line, line.getOldLine());
                    return;
                }
            });
            this.lines.removeIf(line -> line instanceof PlayerScoreboardTemporaryLine && ((PlayerScoreboardTemporaryLine)line).getStayTime() <= 0L);
            this.forceUpdate();
        }
    }
    
    public void forceUpdate() {
        if (this.scoreboardPlayer == null) {
            return;
        }
        for (int size = this.lines.size(), current = 0; current < size; ++current) {
            final PlayerScoreboardLine line = this.lines.get(current);
            final String text = line.update(true, this.placeholderHandler);
            if (current > 0) {
                if (line.getTeamColorName() == -1) {
                    line.setTeamColorName(this.findFreeColor());
                }
                final int color = line.getTeamColorName();
                this.setLine(text, color);
                if (line.hasScoreChanged()) {
                    this.implementation.updateScore(this, this.toMemberName(color), line.getCurrentScore(), this.hidingScores);
                }
            }
            else {
                this.setTitle(text);
            }
        }
    }
    
    protected void initialize() {
        if (this.scoreboardPlayer == null || this.implementation.isInitialized(this)) {
            return;
        }
        final String title = (this.lines.size() > 0) ? this.lines.get(0).update(true, this.placeholderHandler) : null;
        this.implementation.initialize(this, (title == null) ? "" : title);
    }
    
    public void setState(final ScoreboardState state) {
        this.state = state;
        if (state == ScoreboardState.INITIALIZED) {
            this.registerTeams();
        }
    }
    
    public void registerTeams() {
        for (int current = 1; current < this.lines.size(); ++current) {
            final PlayerScoreboardLine line = this.lines.get(current);
            if (line.getTeamColorName() == -1) {
                line.setTeamColorName(this.findFreeColor());
            }
            final int color = line.getTeamColorName();
            final String name = "ASB-" + color;
            this.implementation.registerTeam(this.scoreboardPlayer.getPlayer(), name, this.toMemberName(color), this.forceLegacy);
        }
        this.forceUpdate();
    }
    
    private void setTitle(String text) {
        if (!this.implementation.isValid(this)) {
            this.initialize();
            return;
        }
        if (text == null) {
            text = " ";
        }
        int maxLength = ServerVersion.current().getTitleLength();
        if (!this.hasMaxLength()) {
            maxLength = 15000;
        }
        if (text.length() >= maxLength) {
            text = text.substring(0, maxLength);
        }
        this.implementation.setTitle(this, text);
    }
    
    private void setLine(String text, final int line) {
        if (!this.implementation.isValid(this)) {
            this.initialize();
            return;
        }
        if (text == null) {
            text = Strings.spaces(line);
        }
        final Player player = this.scoreboardPlayer.getPlayer();
        if (line >= ChatColor.values().length) {
            return;
        }
        final String[] display = this.splitString(text);
        final String teamName = "ASB-" + line;
        this.implementation.setLine(player, teamName, display[0], display[1], this.forceLegacy);
    }
    
    protected void remove() {
        if (this.scoreboardPlayer == null) {
            return;
        }
        PlayerScoreboardLine line = null;
        for (int current = 1; current < this.lines.size(); ++current) {
            line = this.lines.get(current);
            if (line.getTeamColorName() == -1) {
                line.setTeamColorName(this.findFreeColor());
            }
            final int color = line.getTeamColorName();
            final String name = "ASB-" + color;
            this.implementation.unregisterTeam(this.scoreboardPlayer.getPlayer(), name);
            this.implementation.resetScores(this.scoreboardPlayer.getPlayer(), this, this.toMemberName(color));
        }
        this.implementation.remove(this);
        this.lines.removeIf(line -> {
            line.removeAll();
            return true;
        });
        this.lines = Collections.emptyList();
        this.scoreboardPlayer = null;
        this.state = ScoreboardState.UNINITIALIZED;
    }
    
    public void replace(final int score, final String text, final int update, final long time) {
        final Optional<PlayerScoreboardLine> oldLine = this.lines.subList(1, this.lines.size()).stream().filter(line -> line.getCurrentScore() == score).findFirst();
        final Matcher matcher = PatternType.TAG.getMatcher(text);
        PlayerScoreboardTag tag = null;
        if (matcher.find()) {
            final String name = matcher.group(1);
            for (final LineType type : EnumSet.range(LineType.values()[1], LineType.values()[LineType.values().length - 1])) {
                if (type.getName().equalsIgnoreCase(name)) {
                    final TagAttributes attributes = type.newAttributes();
                    final Matcher m = PatternType.ATTRIBUTE.getMatcher(matcher.group(2).trim());
                    while (m.find()) {
                        final String[] attribute = m.group(0).trim().split("=");
                        attributes.applyValue(attributes.getAttribute(attribute[0]), attribute[1]);
                    }
                    tag = type.newTag(this.plugin, attributes, matcher.group(3));
                    break;
                }
            }
        }
        if (tag == null) {
            tag = LineType.DEFAULT.newTag(this.plugin, null, text);
        }
        final PlayerScoreboardLine currentLine = oldLine.isPresent() ? oldLine.get() : null;
        PlayerScoreboardTemporaryLine newLine = null;
        if (currentLine != null) {
            newLine = new PlayerScoreboardTemporaryLine(this.scoreboardPlayer.getPlayer(), update, currentLine.getScoreAttribute(), currentLine.isRandom(), this.asList(tag.getLine(this.scoreboardPlayer.getPlayer())), time, currentLine);
        }
        else {
            newLine = new PlayerScoreboardTemporaryLine(this.scoreboardPlayer.getPlayer(), update, new ConfigAttribute(this.scoreboardPlayer.getObjectiveName(), AttributeType.INTEGER, "" + score), false, this.asList(tag.getLine(this.scoreboardPlayer.getPlayer())), time, null);
        }
        this.replace(currentLine, newLine);
    }
    
    private List<PlayerScoreboardDisplayLine> asList(final PlayerScoreboardDisplayLine line) {
        final ArrayList<PlayerScoreboardDisplayLine> lines = new ArrayList<PlayerScoreboardDisplayLine>(1);
        lines.add(line);
        return lines;
    }
    
    public void replace(final Line line, final String text, final int update, final long time) {
        final Matcher matcher = PatternType.TAG.getMatcher(text);
        PlayerScoreboardTag tag = null;
        if (matcher.find()) {
            final String name = matcher.group(1);
            for (final LineType type : EnumSet.range(LineType.values()[1], LineType.values()[LineType.values().length - 1])) {
                if (type.getName().equalsIgnoreCase(name)) {
                    final TagAttributes attributes = type.newAttributes();
                    final Matcher m = PatternType.ATTRIBUTE.getMatcher(matcher.group(2).trim());
                    while (m.find()) {
                        final String[] attribute = m.group(0).trim().split("=");
                        attributes.applyValue(attributes.getAttribute(attribute[0]), attribute[1]);
                    }
                    tag = type.newTag(this.plugin, attributes, matcher.group(3));
                    break;
                }
            }
        }
        if (tag == null) {
            tag = LineType.DEFAULT.newTag(this.plugin, null, text);
        }
        this.replace(line, tag, update, time);
    }
    
    public void replace(final Line line, final PlayerScoreboardTag tag, final int update, final long time) {
        final PlayerScoreboardLine currentLine = line.getLine(this.lines);
        PlayerScoreboardTemporaryLine newLine = null;
        if (currentLine != null) {
            newLine = new PlayerScoreboardTemporaryLine(this.scoreboardPlayer.getPlayer(), update, currentLine.getScoreAttribute(), currentLine.isRandom(), this.asList(tag.getLine(this.scoreboardPlayer.getPlayer())), time, currentLine);
        }
        else {
            newLine = new PlayerScoreboardTemporaryLine(this.scoreboardPlayer.getPlayer(), update, new ConfigAttribute(this.scoreboardPlayer.getObjectiveName(), AttributeType.INTEGER, "" + line.getDefaultScore()), false, this.asList(tag.getLine(this.scoreboardPlayer.getPlayer())), time, null);
        }
        this.replace(currentLine, newLine);
    }
    
    private void replace(final PlayerScoreboardLine currentLine, final PlayerScoreboardTemporaryLine newLine) {
        if (currentLine != null) {
            newLine.setTeamColorName(currentLine.getTeamColorName());
            Collections.replaceAll(this.lines, currentLine, newLine);
            this.forceUpdate();
            return;
        }
        this.lines.add(newLine);
        this.forceUpdate();
    }
    
    private int findFreeColor() {
        for (int current = 0; current < ChatColor.values().length; ++current) {
            boolean match = false;
            for (final PlayerScoreboardLine line : this.lines) {
                if (line.getTeamColorName() == current) {
                    match = true;
                }
            }
            if (!match) {
                return current;
            }
        }
        return 0;
    }
    
    private String[] splitString(final String string) {
        if (string == null || string.trim().isEmpty()) {
            return new String[] { " ", " " };
        }
        if (!this.hasMaxLength()) {
            if (string.length() >= 15000) {
                return new String[] { string.substring(0, 15000), "" };
            }
            return new String[] { string, "" };
        }
        else {
            final int suffixLength = ServerVersion.current().getScoreboardLength();
            final int prefixLength = this.forceLegacy ? (suffixLength - 2) : suffixLength;
            StringBuilder prefix = new StringBuilder(string.substring(0, (string.length() >= prefixLength) ? prefixLength : string.length()));
            StringBuilder suffix = new StringBuilder((string.length() > prefixLength) ? string.substring(prefixLength) : "");
            if (prefix.charAt() == '§') {
                suffix = suffix.insert(0, '§');
                prefix = prefix.deleteCharAt(prefix.length() - 1);
            }
            if (suffix.length() > 0) {
                boolean applyColor = true;
                if (suffix.charAt() == '§' && suffix.length() >= 2) {
                    final ChatColor chatColor = ChatColor.getByChar(suffix.charAt());
                    applyColor = (chatColor == null || chatColor.isFormat());
                }
                if (applyColor) {
                    final String colors = ChatColor.getLastColors(prefix.toString());
                    suffix = suffix.insert(0, colors);
                }
            }
            if (suffix.length() >= suffixLength) {
                suffix = new StringBuilder(suffix.substring());
                if (suffix.charAt() == '§') {
                    suffix = suffix.deleteCharAt(suffix.length() - 1);
                }
            }
            if (this.forceLegacy) {
                return new String[] { prefix.append(ChatColor.WHITE).toString(), suffix.toString() };
            }
            return new String[] { prefix.toString(), suffix.toString() };
        }
    }
    
    private String toMemberName(final int color) {
        return PlayerScoreboard.MEMBER_PREFIX + ChatColor.values()[color] + ChatColor.RESET;
    }
    
    private boolean hasMaxLength() {
        return this.forceLegacy || this.legacyServer;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ScoreboardPlayer getScoreboardPlayer() {
        return this.scoreboardPlayer;
    }
    
    public ScoreboardState getState() {
        return this.state;
    }
    
    public boolean isLegacyServer() {
        return this.legacyServer;
    }
    
    public boolean isForceLegacy() {
        return this.forceLegacy;
    }
    
    public boolean isHidingScores() {
        return this.hidingScores;
    }
    
    static {
        MEMBER_PREFIX = ChatColor.translateAlternateColorCodes('&', "&A&5&B");
    }
}
