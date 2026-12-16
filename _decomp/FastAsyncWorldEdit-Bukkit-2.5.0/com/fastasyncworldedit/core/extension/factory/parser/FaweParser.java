// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser;

import com.sk89q.worldedit.extension.platform.PlatformCommandManager;
import java.util.AbstractMap;
import java.util.Collections;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.internal.registry.InputParser;

public abstract class FaweParser<T> extends InputParser<T> implements AliasedParser
{
    protected FaweParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    public static List<Map.Entry<ParseEntry, List<String>>> parse(String toParse) throws InputParseException {
        final List<Map.Entry<ParseEntry, List<String>>> keys = new ArrayList<Map.Entry<ParseEntry, List<String>>>();
        final List<String> inputs = new ArrayList<String>();
        final List<Boolean> and = new ArrayList<Boolean>();
        int last = 0;
        boolean expression = false;
        for (int i = 0; i < toParse.length(); ++i) {
            final char c = toParse.charAt(i);
            switch (c) {
                case '&':
                case ',': {
                    if (expression) {
                        break;
                    }
                    final String result = toParse.substring(last, i);
                    if (!result.isEmpty()) {
                        inputs.add(result);
                        and.add(c == '&');
                        last = i + 1;
                        break;
                    }
                    throw new InputParseException(Caption.of("fawe.error.parse.invalid-dangling-character", c));
                }
                case '=': {
                    expression = true;
                    break;
                }
                default: {
                    if (c == '[') {
                        final int next = StringMan.findMatchingBracket(toParse, i);
                        if (next != -1) {
                            i = next;
                        }
                        else {
                            toParse = toParse;
                            i = toParse.length();
                        }
                        expression = false;
                        break;
                    }
                    break;
                }
            }
        }
        inputs.add(toParse.substring(last));
        for (int i = 0; i < inputs.size(); ++i) {
            String command;
            final String full = command = inputs.get(i);
            final List<String> args = new ArrayList<String>();
            while (!command.isEmpty() && command.charAt(command.length() - 1) == ']') {
                final int startPos = StringMan.findMatchingBracket(command, command.length() - 1);
                if (startPos == -1) {
                    break;
                }
                final String arg = command.substring(startPos + 1, command.length() - 1);
                args.add(arg);
                command = full.substring(0, startPos);
            }
            Collections.reverse(args);
            final ParseEntry entry = new ParseEntry(full, command, i > 0 && and.get(i - 1));
            keys.add(new AbstractMap.SimpleEntry<ParseEntry, List<String>>(entry, args));
        }
        return keys;
    }
    
    protected PlatformCommandManager getPlatform() {
        return PlatformCommandManager.getInstance();
    }
    
    public static class ParseEntry
    {
        private final boolean and;
        private final String input;
        private final String full;
        
        public ParseEntry(final String full, final String input, final boolean type) {
            this.full = full;
            this.input = input;
            this.and = type;
        }
        
        public boolean isAnd() {
            return this.and;
        }
        
        public String getInput() {
            return this.input;
        }
        
        public String getFull() {
            return this.full;
        }
        
        @Override
        public String toString() {
            return this.input + " | " + this.and;
        }
    }
}
