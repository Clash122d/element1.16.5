// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.format.syntax;

import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import me.jasperjh.animatedscoreboard.objects.format.FormattedLine;
import java.util.List;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;
import me.jasperjh.animatedscoreboard.objects.format.FileSyntax;

public class ExpandedListSyntax implements FileSyntax
{
    @Override
    public boolean isApplicable(final PlayerScoreboardFile file) {
        return file.isConfigurationSection("display") && file.isList("display.title") && file.isList("display.board");
    }
    
    @Override
    public List<FormattedLine> parse(final PlayerScoreboardFile file) {
        final List<FormattedLine> lines = new ArrayList<FormattedLine>();
        lines.add(new FormattedLine(file.getStringList("display.title"), file.getInt("display.title-interval", 1), false, "0"));
        final List<String> displayLines = file.getStringList("display.board");
        final int max = Math.min(15, displayLines.size());
        for (final String display : displayLines) {
            lines.add(new FormattedLine(Arrays.asList(display), 1, false, String.valueOf(max - lines.size())));
        }
        return lines;
    }
}
