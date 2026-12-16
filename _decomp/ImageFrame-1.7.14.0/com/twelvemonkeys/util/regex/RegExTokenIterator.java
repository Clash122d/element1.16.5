// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.regex;

import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import com.twelvemonkeys.util.AbstractTokenIterator;

public class RegExTokenIterator extends AbstractTokenIterator
{
    private final Matcher matcher;
    private boolean next;
    
    public RegExTokenIterator(final String s) {
        this(s, "\\S+");
    }
    
    public RegExTokenIterator(final String input, final String regex) {
        this.next = false;
        if (input == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (regex == null) {
            throw new IllegalArgumentException("pattern == null");
        }
        this.matcher = Pattern.compile(regex).matcher(input);
    }
    
    @Override
    public void reset() {
        this.matcher.reset();
    }
    
    @Override
    public boolean hasNext() {
        return this.next || (this.next = this.matcher.find());
    }
    
    @Override
    public String next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.next = false;
        return this.matcher.group();
    }
}
