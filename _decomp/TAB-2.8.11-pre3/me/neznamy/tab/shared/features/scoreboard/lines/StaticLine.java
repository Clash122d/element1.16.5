// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.features.scoreboard.Scoreboard;

public abstract class StaticLine extends ScoreboardLine
{
    protected Scoreboard parent;
    protected int lineNumber;
    protected String text;
    protected String prefix1_7;
    protected String name1_7;
    protected String suffix1_7;
    protected String prefix;
    protected String name;
    protected String suffix;
    
    public StaticLine(final Scoreboard parent, final int lineNumber, final String text, final String forcedNameStart) {
        super(lineNumber);
        this.parent = parent;
        this.lineNumber = lineNumber;
        this.text = text;
        final String legacy = IChatBaseComponent.fromColoredText(text).toLegacyText();
        final String[] v1_8 = this.splitText(forcedNameStart, legacy, 40);
        this.prefix = v1_8[0];
        this.name = v1_8[1];
        this.suffix = v1_8[2];
        final String[] v1_9 = this.splitText(forcedNameStart, legacy, 16);
        this.prefix1_7 = v1_9[0];
        this.name1_7 = v1_9[1];
        this.suffix1_7 = v1_9[2];
    }
    
    private String[] splitText(final String playerNameStart, final String text, final int maxNameLength) {
        String prefix;
        String name;
        String suffix;
        if (text.length() <= maxNameLength - playerNameStart.length()) {
            prefix = "";
            name = playerNameStart + text;
            suffix = "";
        }
        else {
            final String[] prefix_other = this.split(text, 16);
            prefix = prefix_other[0];
            String other = prefix_other[1];
            if (playerNameStart.length() > 0) {
                other = playerNameStart + TAB.getInstance().getPlaceholderManager().getLastColors(prefix) + other;
            }
            final String[] name_suffix = this.split(other, maxNameLength);
            name = name_suffix[0];
            suffix = name_suffix[1];
        }
        return new String[] { prefix, name, suffix };
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
    }
    
    @Override
    public void refreshUsedPlaceholders() {
    }
}
