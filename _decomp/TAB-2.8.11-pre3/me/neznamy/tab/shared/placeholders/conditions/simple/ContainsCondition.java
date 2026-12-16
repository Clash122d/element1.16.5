// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders.conditions.simple;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;

public class ContainsCondition extends SimpleCondition
{
    public ContainsCondition(final String line) {
        final String[] arr = line.split("<-");
        String arg = "";
        if (arr.length >= 2) {
            arg = arr[1];
        }
        this.setSides(arr[0], arg);
    }
    
    @Override
    public boolean isMet(final TabPlayer p) {
        return TAB.getInstance().getPlaceholderManager().color(this.parseLeftSide(p)).contains(TAB.getInstance().getPlaceholderManager().color(this.parseRightSide(p)));
    }
}
