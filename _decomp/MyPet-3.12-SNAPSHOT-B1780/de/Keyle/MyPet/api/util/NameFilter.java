// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Iterator;
import de.Keyle.MyPet.MyPetApi;
import java.util.List;

public class NameFilter
{
    public static List<String> NAME_FILTER;
    
    public static boolean isClean(String text) {
        text = Colorizer.stripColors(text);
        for (final String pattern : NameFilter.NAME_FILTER) {
            try {
                if (findRegEx(pattern, text)) {
                    return false;
                }
                continue;
            }
            catch (final Exception ignored) {
                MyPetApi.getLogger().info("This name filter pattern caused a problem: " + pattern);
            }
        }
        return true;
    }
    
    private static boolean findRegEx(final String pattern, final String text) {
        final Pattern regex = Pattern.compile(pattern, 66);
        final Matcher regexMatcher = regex.matcher(text);
        return regexMatcher.find();
    }
    
    static {
        NameFilter.NAME_FILTER = new ArrayList<String>();
    }
}
