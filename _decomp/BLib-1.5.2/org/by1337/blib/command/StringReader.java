// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

public class StringReader
{
    private final String string;
    private int cursor;
    
    public StringReader(final String string) {
        this.cursor = 0;
        this.string = string;
    }
    
    public boolean hasNext() {
        return this.cursor < this.string.length();
    }
    
    public char next() {
        final char ch = this.string.charAt(this.cursor++);
        this.boundCheck();
        return ch;
    }
    
    private void boundCheck() {
        if (this.cursor < 0) {
            this.cursor = 0;
        }
        if (this.cursor > this.string.length()) {
            this.cursor = this.string.length();
        }
    }
    
    public void skipSpace() {
        if (!this.hasNext()) {
            throw new IndexOutOfBoundsException("index " + this.cursor + "1 is out of bounds");
        }
        if (this.next() != ' ') {
            throw new IndexOutOfBoundsException("index " + this.cursor + "1 is not space '" + this.peek());
        }
    }
    
    public void pop() {
        this.skip();
    }
    
    public char peek() {
        return this.string.charAt(this.cursor);
    }
    
    public void skip() {
        this.skip(1);
    }
    
    public void skip(final int n) {
        this.cursor += n;
        this.boundCheck();
    }
    
    public void reset() {
        this.cursor = 0;
    }
    
    public char back() {
        if (this.cursor == 0) {
            return this.string.charAt(0);
        }
        final String string = this.string;
        final int n = this.cursor - 1;
        this.cursor = n;
        return string.charAt(n);
    }
    
    public char peekPrevious() {
        return this.string.charAt(this.cursor - 1);
    }
    
    public String getString() {
        return this.string;
    }
    
    public int getCursor() {
        return this.cursor;
    }
    
    public String readToSpace() {
        return this.readTo(' ');
    }
    
    public String getExtra() {
        return this.string.substring(this.cursor);
    }
    
    public String readTo(final char c) {
        final StringBuilder sb = new StringBuilder();
        while (this.hasNext() && this.peek() != c) {
            sb.append(this.next());
        }
        return sb.toString();
    }
    
    public String readAll() {
        if (!this.hasNext()) {
            return "";
        }
        final String s = this.string.substring(this.cursor);
        this.cursor = this.string.length();
        return s;
    }
    
    public void setCursor(final int cursor) {
        this.cursor = cursor;
    }
    
    @Override
    public String toString() {
        if (this.cursor == 0) {
            return ">>" + this.string;
        }
        return this.string.substring(0, this.cursor - 1) + ">>" + this.string.substring(this.cursor - 1);
    }
}
