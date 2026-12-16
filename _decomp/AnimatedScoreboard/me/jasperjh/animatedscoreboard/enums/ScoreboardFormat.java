// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import me.jasperjh.animatedscoreboard.objects.format.syntax.ExpandedListSyntax;
import me.jasperjh.animatedscoreboard.objects.format.syntax.CompactListSyntax;
import me.jasperjh.animatedscoreboard.objects.format.syntax.ExpandedSyntax;
import java.util.logging.Level;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.objects.format.FormattedLine;
import java.util.List;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;
import me.jasperjh.animatedscoreboard.objects.format.FileSyntax;

public enum ScoreboardFormat
{
    EXPANDED_SYNTAX((FileSyntax)new ExpandedSyntax()), 
    COMPACT_LIST_SYNTAX((FileSyntax)new CompactListSyntax()), 
    EXPANDED_LIST_SYNTAX((FileSyntax)new ExpandedListSyntax());
    
    private final FileSyntax syntax;
    
    public List<FormattedLine> parse(final PlayerScoreboardFile file) {
        AnimatedScoreboard.getInstance().log(Level.INFO, "Loading scoreboard {0} with {1} format!", file.getFileNameWithoutExtension(), this.name());
        return this.syntax.parse(file);
    }
    
    public static ScoreboardFormat getFormat(final PlayerScoreboardFile file) {
        for (final ScoreboardFormat format : values()) {
            if (format.syntax.isApplicable(file)) {
                return format;
            }
        }
        return null;
    }
    
    private ScoreboardFormat(final FileSyntax syntax) {
        this.syntax = syntax;
    }
}
