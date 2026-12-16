// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders.conditions.simple;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;

public class LessThanOrEqualsCondition extends SimpleCondition
{
    public LessThanOrEqualsCondition(final String line) {
        final String[] arr = line.split("<=");
        this.setSides(arr[0], arr[1]);
    }
    
    @Override
    public boolean isMet(final TabPlayer p) {
        return TAB.getInstance().getErrorManager().parseDouble(this.parseLeftSide(p).replace(",", ""), 0.0, "left side of <= condition") <= TAB.getInstance().getErrorManager().parseDouble(this.parseRightSide(p), 0.0, "right side of <= condition");
    }
}
