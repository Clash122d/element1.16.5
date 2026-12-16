// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.util;

import java.util.List;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import java.util.Iterator;
import java.util.HashMap;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import java.util.ArrayList;

public class TagReader
{
    public static boolean isClosedString(final String[] args) {
        StringBuilder currentValue = new StringBuilder();
        boolean inQuotes = false;
        for (final String arg : args) {
            if (arg.contains(":") && !inQuotes) {
                final int colonIndex = arg.indexOf(58);
                currentValue = new StringBuilder(arg.substring(colonIndex + 1));
                inQuotes = currentValue.toString().startsWith("\"");
            }
            else {
                if (!currentValue.isEmpty()) {
                    currentValue.append(" ");
                }
                currentValue.append(arg);
            }
            if (inQuotes && arg.endsWith("\"")) {
                inQuotes = false;
            }
        }
        return inQuotes;
    }
    
    public static ArrayList<DataTag> getTagsFromArgs(final String[] args) {
        final HashMap<String, ArrayList<String>> tagMap = new HashMap<String, ArrayList<String>>();
        StringBuilder currentValue = new StringBuilder();
        String currentIdentifier = null;
        boolean inQuotes = false;
        for (final String arg : args) {
            if (arg.contains(":") && !inQuotes) {
                if (currentIdentifier != null) {
                    ArrayList<String> tags;
                    if (tagMap.containsKey(currentIdentifier)) {
                        tags = tagMap.get(currentIdentifier);
                    }
                    else {
                        tags = new ArrayList<String>();
                        tagMap.put(currentIdentifier, tags);
                    }
                    tags.add(currentValue.toString());
                }
                final int colonIndex = arg.indexOf(58);
                currentIdentifier = arg.substring(0, colonIndex);
                currentValue = new StringBuilder(arg.substring(colonIndex + 1));
                inQuotes = currentValue.toString().startsWith("\"");
                if (inQuotes) {
                    currentValue.deleteCharAt(0);
                }
            }
            else {
                if (!currentValue.isEmpty()) {
                    currentValue.append(" ");
                }
                currentValue.append(arg);
            }
            if (inQuotes && arg.endsWith("\"")) {
                inQuotes = false;
                if (currentValue.length() > 1) {
                    currentValue.deleteCharAt(currentValue.length() - 1);
                }
            }
        }
        if (currentIdentifier != null) {
            ArrayList<String> tags2;
            if (tagMap.containsKey(currentIdentifier)) {
                tags2 = tagMap.get(currentIdentifier);
            }
            else {
                tags2 = new ArrayList<String>();
                tagMap.put(currentIdentifier, tags2);
            }
            tags2.add(currentValue.toString().replace("\"", ""));
        }
        final ArrayList<DataTag> tags3 = new ArrayList<DataTag>();
        for (final String key : tagMap.keySet()) {
            tags3.add(new DataTag(key, (String[])tagMap.get(key).toArray(new String[0])));
        }
        return tags3;
    }
    
    public static String getTag(final String arg) {
        final int splitLoc = arg.indexOf(":");
        if (splitLoc != -1) {
            return arg.substring(0, splitLoc);
        }
        return null;
    }
    
    public static void printArgs(final CommandSenderContainer sender, final List<DataTag> dataTags) {
        for (DataTag tag : dataTags) {
            if (tag.VALUES.length == 1) {
                sender.sendMessage(" §a" + tag.NAME + "§7:§e" + tag.VALUES[0]);
            }
            else {
                for (int i = 0; i < tag.VALUES.length; ++i) {
                    sender.sendMessage(" §a" + tag.NAME + "§7[" + i + "]:§e" + tag.VALUES[i]);
                }
            }
        }
    }
}
