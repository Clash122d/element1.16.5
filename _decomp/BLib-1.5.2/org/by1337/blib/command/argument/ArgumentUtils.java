// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.StringReader;
import org.by1337.blib.nbt.NBTToString;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class ArgumentUtils
{
    public static List<String> quoteAndEscapeIfNeeded(final List<String> arguments) {
        final ArrayList<String> list = new ArrayList<String>(arguments);
        list.replaceAll(s -> s.contains(" ") ? NBTToString.quoteAndEscape(s, false) : s);
        return list;
    }
    
    public static String readString(final StringReader reader) {
        final StringBuilder sb = new StringBuilder();
        char c = reader.next();
        final boolean isEscaped = c == '\"' || c == '\'';
        char quoteChar;
        if (!isEscaped) {
            reader.back();
            quoteChar = '\0';
        }
        else {
            quoteChar = c;
        }
        char last = '\0';
        while (reader.hasNext()) {
            c = reader.next();
            if (isEscaped && c == quoteChar) {
                if (last == '\\') {
                    sb.setLength();
                    sb.append(quoteChar);
                }
                else if (reader.hasNext()) {
                    final char next = reader.next();
                    if (next == ' ') {
                        reader.back();
                        return sb.toString();
                    }
                    reader.back();
                    sb.append(quoteChar);
                }
            }
            else {
                if (!isEscaped && c == ' ') {
                    reader.back();
                    return sb.toString();
                }
                sb.append(c);
            }
            last = c;
        }
        return sb.toString();
    }
}
