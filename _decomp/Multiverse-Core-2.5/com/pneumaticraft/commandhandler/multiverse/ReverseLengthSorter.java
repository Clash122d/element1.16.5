// 
// Decompiled by Procyon v0.6.0
// 

package com.pneumaticraft.commandhandler.multiverse;

import java.util.Comparator;

public class ReverseLengthSorter implements Comparator<CommandKey>
{
    @Override
    public int compare(final CommandKey cmdA, final CommandKey cmdB) {
        if (cmdA.getKey().length() > cmdB.getKey().length()) {
            return -1;
        }
        if (cmdA.getKey().length() < cmdB.getKey().length()) {
            return 1;
        }
        return 0;
    }
}
