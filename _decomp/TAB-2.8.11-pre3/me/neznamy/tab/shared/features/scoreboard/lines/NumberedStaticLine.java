// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.features.scoreboard.Scoreboard;

public class NumberedStaticLine extends StaticLine
{
    public NumberedStaticLine(final Scoreboard parent, final int lineNumber, final String text) {
        super(parent, lineNumber, text, "");
    }
    
    @Override
    public void register(final TabPlayer p) {
        p.setProperty(this.teamName, this.text);
        if (p.getVersion().getMinorVersion() >= 13) {
            this.addLine(p, this.teamName, this.playerName, this.text, "", this.parent.lines.size() + 1 - this.lineNumber);
        }
        else if (p.getVersion().getMinorVersion() >= 8) {
            this.addLine(p, this.teamName, this.name, this.prefix, this.suffix, this.parent.lines.size() + 1 - this.lineNumber);
        }
        else {
            this.addLine(p, this.teamName, this.name1_7, this.prefix1_7, this.suffix1_7, this.parent.lines.size() + 1 - this.lineNumber);
        }
    }
    
    @Override
    public void unregister(final TabPlayer p) {
        if (p.getProperty(this.teamName).get().length() > 0) {
            if (p.getVersion().getMinorVersion() >= 8) {
                this.removeLine(p, this.playerName, this.teamName);
            }
            else if (p.getVersion().getMinorVersion() >= 8) {
                this.removeLine(p, this.name, this.teamName);
            }
            else {
                this.removeLine(p, this.name1_7, this.teamName);
            }
        }
    }
}
