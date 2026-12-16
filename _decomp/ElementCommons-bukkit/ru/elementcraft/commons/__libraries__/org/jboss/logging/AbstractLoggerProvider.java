// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.ArrayDeque;

abstract class AbstractLoggerProvider
{
    private final ThreadLocal<ArrayDeque<Entry>> ndcStack;
    
    AbstractLoggerProvider() {
        this.ndcStack = new ThreadLocal<ArrayDeque<Entry>>();
    }
    
    public void clearNdc() {
        final ArrayDeque<Entry> stack = this.ndcStack.get();
        if (stack != null) {
            stack.clear();
        }
    }
    
    public String getNdc() {
        final ArrayDeque<Entry> stack = this.ndcStack.get();
        return (stack == null || stack.isEmpty()) ? null : stack.peek().merged;
    }
    
    public int getNdcDepth() {
        final ArrayDeque<Entry> stack = this.ndcStack.get();
        return (stack == null) ? 0 : stack.size();
    }
    
    public String peekNdc() {
        final ArrayDeque<Entry> stack = this.ndcStack.get();
        return (stack == null || stack.isEmpty()) ? "" : stack.peek().current;
    }
    
    public String popNdc() {
        final ArrayDeque<Entry> stack = this.ndcStack.get();
        return (stack == null || stack.isEmpty()) ? "" : stack.pop().current;
    }
    
    public void pushNdc(final String message) {
        ArrayDeque<Entry> stack = this.ndcStack.get();
        if (stack == null) {
            stack = new ArrayDeque<Entry>();
            this.ndcStack.set(stack);
        }
        stack.push(stack.isEmpty() ? new Entry(message) : new Entry(stack.peek(), message));
    }
    
    public void setNdcMaxDepth(final int maxDepth) {
        final ArrayDeque<Entry> stack = this.ndcStack.get();
        if (stack != null) {
            while (stack.size() > maxDepth) {
                stack.pop();
            }
        }
    }
    
    private static class Entry
    {
        private String merged;
        private String current;
        
        Entry(final String current) {
            this.merged = current;
            this.current = current;
        }
        
        Entry(final Entry parent, final String current) {
            this.merged = parent.merged + " " + current;
            this.current = current;
        }
    }
}
