// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.format.syntax;

import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;
import me.jasperjh.animatedscoreboard.objects.format.FormattedLine;
import java.util.List;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;
import me.jasperjh.animatedscoreboard.objects.format.FileSyntax;

public class ExpandedSyntax implements FileSyntax
{
    @Override
    public boolean isApplicable(final PlayerScoreboardFile file) {
        return file.isConfigurationSection("display") && !file.isList("display.title") && !file.isList("display.board");
    }
    
    @Override
    public List<FormattedLine> parse(final PlayerScoreboardFile file) {
        if (!file.contains("display")) {
            throw new RuntimeException("Display is null in '" + file.getFileName() + "'!");
        }
        final Set<String> keys = file.getConfigurationSection("display").getKeys(false);
        final List<FormattedLine> lines = new ArrayList<FormattedLine>();
        final int max = Math.min(15, keys.size() - 1);
        for (final String display : keys) {
            final List<String> text = file.getStringList("display." + display + ".text");
            final int update = file.getInt("display." + display + ".interval", 0);
            final boolean random = file.getBoolean("display." + display + ".random", false);
            final String score = file.getString("display." + display + ".score", String.valueOf(max - lines.size()));
            lines.add(new FormattedLine(text, update, random, score));
        }
        return lines;
    }
}
