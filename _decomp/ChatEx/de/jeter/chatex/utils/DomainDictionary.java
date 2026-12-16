// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import java.util.Collection;
import java.util.HashSet;

public class DomainDictionary
{
    private static final HashSet<String> endingSet;
    
    public static boolean containsTopLevelEnding(final String checkString) {
        final String[] parts = checkString.split("\\.");
        final String ending = parts[parts.length - 1];
        final StringBuilder stringBuilder = new StringBuilder();
        for (final char Character : ending.toCharArray()) {
            stringBuilder.append(Character);
            if (DomainDictionary.endingSet.contains(stringBuilder.toString())) {
                return true;
            }
        }
        return false;
    }
    
    static {
        endingSet = new HashSet<String>(Config.ADS_SMART_DOMAIN_ENDINGS.getStringList());
    }
}
