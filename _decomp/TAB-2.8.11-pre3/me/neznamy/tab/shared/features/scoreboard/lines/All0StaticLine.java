// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.scoreboard.Scoreboard;

public class All0StaticLine extends StaticLine
{
    private Scoreboard parent;
    private String originalText;
    
    public All0StaticLine(final Scoreboard parent, final int lineNumber, final String text) {
        super(parent, lineNumber, text, ScoreboardLine.getPlayerName(lineNumber));
        this.parent = parent;
        this.originalText = TAB.getInstance().getPlaceholderManager().color(text);
    }
    
    @Override
    public void register(final TabPlayer p) {
        p.setProperty(this.teamName, this.text);
        if (p.getVersion().getMinorVersion() >= 13) {
            this.addLine(p, this.teamName, this.getPlayerName(), this.originalText, "", this.parent.manager.staticNumber);
        }
        else if (p.getVersion().getMinorVersion() >= 8) {
            this.addLine(p, this.teamName, this.name, this.prefix, this.suffix, this.parent.manager.staticNumber);
        }
        else {
            this.addLine(p, this.teamName, this.name1_7, this.prefix1_7, this.suffix1_7, this.parent.lines.size() + 1 - this.lineNumber);
        }
    }
    
    @Override
    public void unregister(final TabPlayer p) {
        if (p.getProperty(this.teamName).get().length() > 0) {
            this.removeLine(p, (p.getVersion().getMinorVersion() >= 13) ? this.getPlayerName() : ((p.getVersion().getMinorVersion() >= 8) ? this.name : this.name1_7), this.teamName);
        }
    }
}
