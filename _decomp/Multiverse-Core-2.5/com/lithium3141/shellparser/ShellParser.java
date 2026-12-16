// 
// Decompiled by Procyon v0.6.0
// 

package com.lithium3141.shellparser;

import com.lithium3141.shellparser.states.State;
import java.util.ArrayList;
import com.lithium3141.shellparser.states.StartState;
import java.util.List;

public class ShellParser
{
    public static List<String> parseString(final String string) throws ParseException {
        return new StartState().parse(string, "", new ArrayList<String>(), null);
    }
    
    public static List<String> safeParseString(final String string) {
        try {
            return parseString(string);
        }
        catch (final ParseException e) {
            return null;
        }
    }
}
