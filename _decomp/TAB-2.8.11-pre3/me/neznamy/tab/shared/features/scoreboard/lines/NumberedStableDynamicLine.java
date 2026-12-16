// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.features.scoreboard.Scoreboard;

public class NumberedStableDynamicLine extends StableDynamicLine
{
    public NumberedStableDynamicLine(final Scoreboard parent, final int lineNumber, final String text) {
        super(parent, lineNumber, text);
    }
    
    @Override
    public int getScoreFor(final TabPlayer p) {
        return this.parent.lines.size() + 1 - this.lineNumber;
    }
}
