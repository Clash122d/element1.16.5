// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.Iterator;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import java.util.List;
import com.sk89q.worldedit.internal.util.Substring;
import java.util.stream.Stream;

public class CommandArgParser
{
    private final Stream.Builder<Substring> args;
    private final List<Substring> input;
    private final List<Substring> currentArg;
    private int index;
    private State state;
    
    public static CommandArgParser forArgString(final String argString) {
        return new CommandArgParser((List<Substring>)spaceSplit(argString));
    }
    
    public static ImmutableList<Substring> spaceSplit(final String string) {
        final ImmutableList.Builder<Substring> result = (ImmutableList.Builder<Substring>)ImmutableList.builder();
        int index = 0;
        for (final String part : Splitter.on(' ').split((CharSequence)string)) {
            result.add((Object)Substring.from(string, index, index + part.length()));
            index += part.length() + 1;
        }
        return (ImmutableList<Substring>)result.build();
    }
    
    public CommandArgParser(final List<Substring> input) {
        this.args = Stream.builder();
        this.currentArg = new ArrayList<Substring>();
        this.index = 0;
        this.state = State.NORMAL;
        this.input = input;
    }
    
    public Stream<Substring> parseArgs() {
        while (this.index < this.input.size()) {
            final Substring nextPart = this.input.get(this.index);
            switch (this.state) {
                case NORMAL: {
                    this.handleNormal(nextPart);
                    break;
                }
                case QUOTE: {
                    this.handleQuote(nextPart);
                    break;
                }
            }
            ++this.index;
        }
        if (this.currentArg.size() > 0) {
            this.finishArg();
        }
        return this.args.build();
    }
    
    private void handleNormal(final Substring part) {
        final String strPart = part.getSubstring();
        if (strPart.startsWith("\"")) {
            if (strPart.endsWith("\"") && strPart.length() > 1) {
                this.currentArg.add(Substring.wrap(strPart.substring(1, strPart.length() - 1), part.getStart() + 1, part.getEnd() - 1));
                this.finishArg();
            }
            else {
                this.state = State.QUOTE;
                this.currentArg.add(Substring.wrap(strPart.substring(1), part.getStart() + 1, part.getEnd()));
            }
        }
        else {
            this.currentArg.add(part);
            this.finishArg();
        }
    }
    
    private void handleQuote(final Substring part) {
        if (part.getSubstring().endsWith("\"")) {
            this.state = State.NORMAL;
            this.currentArg.add(Substring.wrap(part.getSubstring().substring(0, part.getSubstring().length() - 1), part.getStart(), part.getEnd() - 1));
            this.finishArg();
        }
        else {
            this.currentArg.add(part);
        }
    }
    
    private void finishArg() {
        final int start = this.currentArg.get(0).getStart();
        final int end = ((Substring)Iterables.getLast((Iterable)this.currentArg)).getEnd();
        this.args.add(Substring.wrap(this.currentArg.stream().map((Function<? super Object, ?>)Substring::getSubstring).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")), start, end));
        this.currentArg.clear();
    }
    
    private enum State
    {
        NORMAL, 
        QUOTE;
    }
}
