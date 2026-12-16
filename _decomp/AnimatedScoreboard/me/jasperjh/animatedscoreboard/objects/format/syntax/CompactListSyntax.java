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

public class CompactListSyntax implements FileSyntax
{
    @Override
    public boolean isApplicable(final PlayerScoreboardFile file) {
        return file.isList("display");
    }
    
    @Override
    public List<FormattedLine> parse(final PlayerScoreboardFile file) {
        final List<String> displayLines = file.getStringList("display");
        final List<FormattedLine> lines = new ArrayList<FormattedLine>();
        final int max = Math.min(15, displayLines.size() - 1);
        for (final String display : displayLines) {
            lines.add(new FormattedLine(Arrays.asList(display), 1, false, String.valueOf(max - lines.size())));
        }
        return lines;
    }
}
