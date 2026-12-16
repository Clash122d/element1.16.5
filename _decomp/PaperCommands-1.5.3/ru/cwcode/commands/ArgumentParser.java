// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import java.util.Arrays;

public class ArgumentParser
{
    public final Argument[] args;
    
    public ArgumentParser(String[] raw, final ArgumentSet set) {
        this.args = set.arguments;
        if (set.spacedLastArgument) {
            final String[] copy = Arrays.copyOfRange(raw, 0, this.args.length);
            copy[this.args.length - 1] = String.join(" ", (CharSequence[])Arrays.copyOfRange(raw, this.args.length - 1, raw.length));
            raw = copy;
        }
        for (int i = 0; i < raw.length; ++i) {
            this.args[i].raw = raw[i];
        }
    }
    
    public Argument get(final int index) {
        if (this.isPresent(index)) {
            return this.args[index];
        }
        return null;
    }
    
    public Argument get(final String tag) {
        for (final Argument arg : this.args) {
            if (arg.getTag().equals(tag)) {
                return arg;
            }
        }
        return null;
    }
    
    public boolean isPresent(final int index) {
        return index >= 0 && index < this.args.length;
    }
}
