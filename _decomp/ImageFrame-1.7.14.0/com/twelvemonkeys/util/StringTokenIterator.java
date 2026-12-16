// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.NoSuchElementException;

public class StringTokenIterator extends AbstractTokenIterator
{
    private final String string;
    private final char[] delimiters;
    private int position;
    private final int maxPosition;
    private String next;
    private String nextDelimiter;
    private final boolean includeDelimiters;
    private final boolean includeEmpty;
    private final boolean reverse;
    public static final int FORWARD = 1;
    public static final int REVERSE = -1;
    private final char maxDelimiter;
    
    public StringTokenIterator(final String s) {
        this(s, " \t\n\r\f".toCharArray(), 1, false, false);
    }
    
    public StringTokenIterator(final String s, final String s2) {
        this(s, toCharArray(s2), 1, false, false);
    }
    
    public StringTokenIterator(final String s, final String s2, final int n) {
        this(s, toCharArray(s2), n, false, false);
    }
    
    public StringTokenIterator(final String s, final String s2, final boolean b) {
        this(s, toCharArray(s2), 1, b, false);
    }
    
    public StringTokenIterator(final String s, final String s2, final int n, final boolean b, final boolean b2) {
        this(s, toCharArray(s2), n, b, b2);
    }
    
    private StringTokenIterator(final String string, final char[] delimiters, final int n, final boolean includeDelimiters, final boolean includeEmpty) {
        if (string == null) {
            throw new IllegalArgumentException("string == null");
        }
        this.string = string;
        this.maxPosition = string.length();
        this.delimiters = delimiters;
        this.includeDelimiters = includeDelimiters;
        this.reverse = (n == -1);
        this.includeEmpty = includeEmpty;
        this.maxDelimiter = initMaxDelimiter(delimiters);
        this.reset();
    }
    
    private static char[] toCharArray(final String s) {
        if (s == null) {
            throw new IllegalArgumentException("delimiters == null");
        }
        return s.toCharArray();
    }
    
    private static char initMaxDelimiter(final char[] array) {
        if (array == null) {
            return '\0';
        }
        char c = '\0';
        for (final char c2 : array) {
            if (c < c2) {
                c = c2;
            }
        }
        return c;
    }
    
    @Override
    public void reset() {
        this.position = 0;
        this.next = null;
        this.nextDelimiter = null;
    }
    
    @Override
    public boolean hasNext() {
        return this.next != null || this.fetchNext() != null;
    }
    
    private String fetchNext() {
        if (this.nextDelimiter != null) {
            this.next = this.nextDelimiter;
            this.nextDelimiter = null;
            return this.next;
        }
        if (this.position >= this.maxPosition) {
            return null;
        }
        return this.reverse ? this.fetchReverse() : this.fetchForward();
    }
    
    private String fetchReverse() {
        final int scanForPrev = this.scanForPrev();
        this.next = this.string.substring(scanForPrev + 1, this.maxPosition - this.position);
        if (this.includeDelimiters && scanForPrev >= 0 && scanForPrev < this.maxPosition) {
            this.nextDelimiter = this.string.substring(scanForPrev, scanForPrev + 1);
        }
        this.position = this.maxPosition - scanForPrev;
        if (this.next.length() == 0 && !this.includeEmpty) {
            return this.fetchNext();
        }
        return this.next;
    }
    
    private String fetchForward() {
        int scanForNext = this.scanForNext();
        this.next = this.string.substring(this.position, scanForNext);
        if (this.includeDelimiters && scanForNext >= 0 && scanForNext < this.maxPosition) {
            this.nextDelimiter = this.string.substring(scanForNext, scanForNext + 1);
        }
        this.position = ++scanForNext;
        if (this.next.length() == 0 && !this.includeEmpty) {
            return this.fetchNext();
        }
        return this.next;
    }
    
    private int scanForNext() {
        int i;
        for (i = this.position; i < this.maxPosition; ++i) {
            final char char1 = this.string.charAt(i);
            if (char1 <= this.maxDelimiter) {
                final char[] delimiters = this.delimiters;
                for (int length = delimiters.length, j = 0; j < length; ++j) {
                    if (char1 == delimiters[j]) {
                        return i;
                    }
                }
            }
        }
        return i;
    }
    
    private int scanForPrev() {
        int i;
        for (i = this.maxPosition - 1 - this.position; i >= 0; --i) {
            final char char1 = this.string.charAt(i);
            if (char1 <= this.maxDelimiter) {
                final char[] delimiters = this.delimiters;
                for (int length = delimiters.length, j = 0; j < length; ++j) {
                    if (char1 == delimiters[j]) {
                        return i;
                    }
                }
            }
        }
        return i;
    }
    
    @Override
    public String next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        final String next = this.next;
        this.next = this.fetchNext();
        return next;
    }
}
