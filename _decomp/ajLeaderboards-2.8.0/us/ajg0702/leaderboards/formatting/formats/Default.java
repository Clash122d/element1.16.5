// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.formatting.formats;

import us.ajg0702.leaderboards.boards.StatEntry;
import us.ajg0702.leaderboards.formatting.Format;

public class Default extends Format
{
    @Override
    public boolean matches(final String output, final String placeholder) {
        return true;
    }
    
    @Override
    public double toDouble(final String input) {
        return Double.parseDouble(input);
    }
    
    @Override
    public String toFormat(final double input) {
        return StatEntry.addCommas(input);
    }
    
    @Override
    public String getName() {
        return "Default";
    }
}
