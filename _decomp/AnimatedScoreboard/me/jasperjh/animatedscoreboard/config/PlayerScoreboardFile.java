// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.config;

import java.util.regex.Matcher;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import me.jasperjh.animatedscoreboard.enums.LineType;
import me.jasperjh.animatedscoreboard.enums.PatternType;
import java.util.Iterator;
import me.jasperjh.animatedscoreboard.display.attribute.ConfigAttribute;
import me.jasperjh.animatedscoreboard.enums.AttributeType;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardTag;
import me.jasperjh.animatedscoreboard.objects.format.FormattedLine;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Function;
import me.jasperjh.animatedscoreboard.enums.ScoreboardFormat;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardLineTemplate;
import java.util.List;
import java.io.OutputStream;
import java.io.InputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import java.io.File;
import org.bukkit.configuration.file.YamlConfiguration;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PlayerScoreboardFile extends BasicConfig
{
    public PlayerScoreboardFile(final AnimatedScoreboard plugin, final String name) {
        super(plugin, "scoreboards", name);
    }
    
    @Override
    public void loadConfig(final YamlConfiguration configuration, final boolean newFile) {
    }
    
    @Override
    public void loadFile(final File configFile, final boolean newFile) {
        if (!newFile) {
            return;
        }
        try (final InputStream in = this.plugin.getResource("defaultscoreboard.yml")) {
            if (in != null) {
                try (final OutputStream out = new FileOutputStream(configFile)) {
                    ByteStreams.copy(in, out);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<PlayerScoreboardLineTemplate> loadLines() {
        final ScoreboardFormat format = ScoreboardFormat.getFormat(this);
        if (format == null) {
            throw new RuntimeException("Scoreboard file '" + this.fileName + "' has an invalid syntax!");
        }
        return format.parse(this).stream().limit(16L).map((Function<? super Object, ?>)this::build).collect((Collector<? super Object, ?, List<PlayerScoreboardLineTemplate>>)Collectors.toCollection((Supplier<R>)ArrayList::new));
    }
    
    public boolean isHidingScores() {
        return this.getBoolean("scores.hidden", true);
    }
    
    private PlayerScoreboardLineTemplate build(final FormattedLine line) {
        final List<PlayerScoreboardTag> tags = new ArrayList<PlayerScoreboardTag>();
        final ConfigAttribute attribute = new ConfigAttribute("score", AttributeType.DOUBLE, line.getScore());
        for (final String displaytext : line.getText()) {
            tags.add(this.build(displaytext, line.getUpdate()));
        }
        return new PlayerScoreboardLineTemplate(tags, line.getUpdate(), line.isRandom(), attribute);
    }
    
    private PlayerScoreboardTag build(final String text, final int update) {
        final Matcher matcher = PatternType.TAG.getMatcher(text);
        PlayerScoreboardTag tag = null;
        if (matcher.find()) {
            final String tagName = matcher.group(1);
            for (final LineType type : LineType.values()) {
                if (type != LineType.DEFAULT) {
                    if (type.getName().equalsIgnoreCase(tagName)) {
                        final TagAttributes attributes = type.newAttributes();
                        final Matcher m = PatternType.ATTRIBUTE.getMatcher(matcher.group(2).trim());
                        while (m.find()) {
                            final String[] attribute = m.group(0).trim().split("=");
                            attributes.applyValue(attributes.getAttribute(attribute[0]), attribute[1]);
                        }
                        if (type.equals(LineType.UPDATE) && attributes.getValue("stay").equalsIgnoreCase("60")) {
                            attributes.applyValue("stay", "" + update);
                        }
                        tag = type.newTag(this.plugin, attributes, matcher.group(3));
                        break;
                    }
                }
            }
        }
        if (tag == null) {
            tag = LineType.DEFAULT.newTag(this.plugin, null, text);
        }
        return tag;
    }
}
