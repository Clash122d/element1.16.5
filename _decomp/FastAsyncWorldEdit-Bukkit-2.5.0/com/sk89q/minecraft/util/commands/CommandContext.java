// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.List;

public class CommandContext
{
    protected final String command;
    protected final List<String> parsedArgs;
    protected final List<Integer> originalArgIndices;
    protected final String[] originalArgs;
    protected final Set<Character> booleanFlags;
    protected final Map<Character, String> valueFlags;
    protected final SuggestionContext suggestionContext;
    protected final CommandLocals locals;
    
    public static String[] split(final String args) {
        return args.split(" ", -1);
    }
    
    public CommandContext(final String args) throws CommandException {
        this(args.split(" ", -1), null);
    }
    
    public CommandContext(final String[] args) throws CommandException {
        this(args, null);
    }
    
    public CommandContext(final String args, final Set<Character> valueFlags) throws CommandException {
        this(args.split(" ", -1), valueFlags);
    }
    
    public CommandContext(final String args, final Set<Character> valueFlags, final boolean allowHangingFlag) throws CommandException {
        this(args.split(" ", -1), valueFlags, allowHangingFlag, new CommandLocals());
    }
    
    public CommandContext(final String[] args, final Set<Character> valueFlags) throws CommandException {
        this(args, valueFlags, false, null);
    }
    
    public CommandContext(final String[] args, final Set<Character> valueFlags, final boolean allowHangingFlag, final CommandLocals locals) throws CommandException {
        this(args, valueFlags, allowHangingFlag, locals, true);
    }
    
    public CommandContext(final String[] args, Set<Character> valueFlags, final boolean allowHangingFlag, final CommandLocals locals, final boolean parseFlags) throws CommandException {
        this.booleanFlags = new HashSet<Character>();
        this.valueFlags = new HashMap<Character, String>();
        if (valueFlags == null) {
            valueFlags = Collections.emptySet();
        }
        this.originalArgs = args;
        this.command = args[0];
        this.locals = ((locals != null) ? locals : new CommandLocals());
        boolean isHanging = false;
        SuggestionContext suggestionContext = SuggestionContext.hangingValue();
        final List<Integer> argIndexList = new ArrayList<Integer>(args.length);
        final List<String> argList = new ArrayList<String>(args.length);
        for (int i = 1; i < args.length; ++i) {
            isHanging = false;
            String arg = args[i];
            if (arg.isEmpty()) {
                isHanging = true;
            }
            else {
                argIndexList.add(i);
                switch (arg.charAt(0)) {
                    case '\"':
                    case '\'': {
                        final StringBuilder build = new StringBuilder();
                        final char quotedChar = arg.charAt(0);
                        int endIndex;
                        for (endIndex = i; endIndex < args.length; ++endIndex) {
                            final String arg2 = args[endIndex];
                            if (arg2.charAt(arg2.length() - 1) == quotedChar && arg2.length() > 1) {
                                if (endIndex != i) {
                                    build.append(' ');
                                }
                                build.append(arg2, (endIndex == i) ? 1 : 0, arg2.length() - 1);
                                break;
                            }
                            if (endIndex == i) {
                                build.append(arg2.substring(1));
                            }
                            else {
                                build.append(' ').append(arg2);
                            }
                        }
                        if (endIndex < args.length) {
                            arg = build.toString();
                            i = endIndex;
                        }
                        if (arg.isEmpty()) {
                            continue;
                        }
                        break;
                    }
                }
                argList.add(arg);
            }
        }
        this.originalArgIndices = new ArrayList<Integer>(argIndexList.size());
        this.parsedArgs = new ArrayList<String>(argList.size());
        if (parseFlags) {
            int nextArg = 0;
            while (nextArg < argList.size()) {
                final String arg = argList.get(nextArg++);
                suggestionContext = SuggestionContext.hangingValue();
                if (arg.charAt(0) != '-' || arg.length() == 1 || !arg.matches("^-[a-zA-Z\\?]+$")) {
                    if (!isHanging) {
                        suggestionContext = SuggestionContext.lastValue();
                    }
                    this.originalArgIndices.add(argIndexList.get(nextArg - 1));
                    this.parsedArgs.add(arg);
                }
                else {
                    if (arg.equals("--")) {
                        while (nextArg < argList.size()) {
                            this.originalArgIndices.add(argIndexList.get(nextArg));
                            this.parsedArgs.add(argList.get(nextArg++));
                        }
                        break;
                    }
                    for (int j = 1; j < arg.length(); ++j) {
                        final char flagName = arg.charAt(j);
                        if (valueFlags.contains(flagName)) {
                            if (this.valueFlags.containsKey(flagName)) {
                                throw new CommandException("Value flag '" + flagName + "' already given");
                            }
                            if (nextArg >= argList.size()) {
                                if (allowHangingFlag) {
                                    suggestionContext = SuggestionContext.flag(flagName);
                                    break;
                                }
                                throw new CommandException("No value specified for the '-" + flagName + "' flag.");
                            }
                            else {
                                this.valueFlags.put(flagName, argList.get(nextArg++));
                                if (!isHanging) {
                                    suggestionContext = SuggestionContext.flag(flagName);
                                }
                            }
                        }
                        else {
                            this.booleanFlags.add(flagName);
                        }
                    }
                }
            }
        }
        else {
            for (int i = 0; i < argList.size(); ++i) {
                final String arg = argList.get(i);
                this.originalArgIndices.add(argIndexList.get(i));
                this.parsedArgs.add(arg);
            }
        }
        this.suggestionContext = suggestionContext;
    }
    
    public SuggestionContext getSuggestionContext() {
        return this.suggestionContext;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public boolean matches(final String command) {
        return this.command.equalsIgnoreCase(command);
    }
    
    public String getString(final int index) {
        return this.parsedArgs.get(index);
    }
    
    public String getString(final int index, final String def) {
        return (index < this.parsedArgs.size()) ? this.parsedArgs.get(index) : def;
    }
    
    public String getJoinedStrings(int initialIndex) {
        initialIndex = this.originalArgIndices.get(initialIndex);
        final StringBuilder buffer = new StringBuilder(this.originalArgs[initialIndex]);
        for (int i = initialIndex + 1; i < this.originalArgs.length; ++i) {
            buffer.append(" ").append(this.originalArgs[i]);
        }
        return buffer.toString();
    }
    
    public String getRemainingString(final int start) {
        return this.getString(start, this.parsedArgs.size() - 1);
    }
    
    public String getString(final int start, final int end) {
        final StringBuilder buffer = new StringBuilder(this.parsedArgs.get(start));
        for (int i = start + 1; i < end + 1; ++i) {
            buffer.append(" ").append(this.parsedArgs.get(i));
        }
        return buffer.toString();
    }
    
    public int getInteger(final int index) throws NumberFormatException {
        return Integer.parseInt(this.parsedArgs.get(index));
    }
    
    public int getInteger(final int index, final int def) throws NumberFormatException {
        return (index < this.parsedArgs.size()) ? Integer.parseInt(this.parsedArgs.get(index)) : def;
    }
    
    public double getDouble(final int index) throws NumberFormatException {
        return Double.parseDouble(this.parsedArgs.get(index));
    }
    
    public double getDouble(final int index, final double def) throws NumberFormatException {
        return (index < this.parsedArgs.size()) ? Double.parseDouble(this.parsedArgs.get(index)) : def;
    }
    
    public String[] getSlice(final int index) {
        final String[] slice = new String[this.originalArgs.length - index];
        System.arraycopy(this.originalArgs, index, slice, 0, this.originalArgs.length - index);
        return slice;
    }
    
    public String[] getPaddedSlice(final int index, final int padding) {
        final String[] slice = new String[this.originalArgs.length - index + padding];
        System.arraycopy(this.originalArgs, index, slice, padding, this.originalArgs.length - index);
        return slice;
    }
    
    public String[] getParsedSlice(final int index) {
        final String[] slice = new String[this.parsedArgs.size() - index];
        System.arraycopy(this.parsedArgs.toArray(new String[this.parsedArgs.size()]), index, slice, 0, this.parsedArgs.size() - index);
        return slice;
    }
    
    public String[] getParsedPaddedSlice(final int index, final int padding) {
        final String[] slice = new String[this.parsedArgs.size() - index + padding];
        System.arraycopy(this.parsedArgs.toArray(new String[this.parsedArgs.size()]), index, slice, padding, this.parsedArgs.size() - index);
        return slice;
    }
    
    public boolean hasFlag(final char ch) {
        return this.booleanFlags.contains(ch) || this.valueFlags.containsKey(ch);
    }
    
    public Set<Character> getFlags() {
        return this.booleanFlags;
    }
    
    public Map<Character, String> getValueFlags() {
        return this.valueFlags;
    }
    
    public String getFlag(final char ch) {
        return this.valueFlags.get(ch);
    }
    
    public String getFlag(final char ch, final String def) {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return value;
    }
    
    public int getFlagInteger(final char ch) throws NumberFormatException {
        return Integer.parseInt(this.valueFlags.get(ch));
    }
    
    public int getFlagInteger(final char ch, final int def) throws NumberFormatException {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return Integer.parseInt(value);
    }
    
    public double getFlagDouble(final char ch) throws NumberFormatException {
        return Double.parseDouble(this.valueFlags.get(ch));
    }
    
    public double getFlagDouble(final char ch, final double def) throws NumberFormatException {
        final String value = this.valueFlags.get(ch);
        if (value == null) {
            return def;
        }
        return Double.parseDouble(value);
    }
    
    public int argsLength() {
        return this.parsedArgs.size();
    }
    
    public CommandLocals getLocals() {
        return this.locals;
    }
}
