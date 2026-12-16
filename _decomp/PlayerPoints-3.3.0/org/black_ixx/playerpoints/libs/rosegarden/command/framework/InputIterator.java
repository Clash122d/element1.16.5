// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import java.util.Collections;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;

public class InputIterator implements Iterator<String>, Cloneable
{
    private List<String> input;
    private List<String> stack;
    
    public InputIterator(final Collection<String> input) {
        this.input = new LinkedList<String>(input);
        this.stack = new ArrayList<String>(input.size());
    }
    
    @Override
    public boolean hasNext() {
        return !this.input.isEmpty();
    }
    
    @Override
    public String next() {
        if (!this.hasNext()) {
            return "";
        }
        final String value = this.input.remove(0);
        this.stack.add(value);
        return value;
    }
    
    public String[] next(final int amount) {
        final String[] result = new String[amount];
        for (int i = 0; i < amount; ++i) {
            result[i] = this.next();
        }
        return result;
    }
    
    public String peek() {
        if (!this.hasNext()) {
            return "";
        }
        return this.input.get(0);
    }
    
    public String[] peek(final int amount) {
        final String[] result = new String[amount];
        final InputIterator it = this.clone();
        for (int i = 0; i < amount; ++i) {
            result[i] = it.next();
        }
        return result;
    }
    
    protected List<String> getStack() {
        return Collections.unmodifiableList((List<? extends String>)this.stack);
    }
    
    protected void clearStack() {
        this.stack.clear();
    }
    
    protected void restore(final InputIterator other) {
        this.input = new LinkedList<String>(other.input);
        this.stack = new ArrayList<String>(other.stack);
    }
    
    public InputIterator clone() {
        try {
            final InputIterator clone = (InputIterator)super.clone();
            clone.restore(this);
            return clone;
        }
        catch (final CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
