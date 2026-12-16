// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.format;

import java.util.List;
import me.jasperjh.animatedscoreboard.config.PlayerScoreboardFile;

public interface FileSyntax
{
    boolean isApplicable(final PlayerScoreboardFile p0);
    
    List<FormattedLine> parse(final PlayerScoreboardFile p0);
}
