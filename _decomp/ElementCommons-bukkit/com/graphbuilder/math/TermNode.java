// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public abstract class TermNode extends Expression
{
    protected String name;
    protected boolean negate;
    
    public TermNode(final String name, final boolean negate) {
        this.name = null;
        this.negate = false;
        this.setName(name);
        this.setNegate(negate);
    }
    
    public boolean getNegate() {
        return this.negate;
    }
    
    public void setNegate(final boolean b) {
        this.negate = b;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String s) {
        if (s == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        if (!isValidName(s)) {
            throw new IllegalArgumentException("invalid name: " + s);
        }
        this.name = s;
    }
    
    private static boolean isValidName(final String s) {
        if (s.length() == 0) {
            return false;
        }
        char c = s.charAt(0);
        if ((c >= '0' && c <= '9') || c == '.' || c == ',' || c == '(' || c == ')' || c == '^' || c == '*' || c == '/' || c == '+' || c == '-' || c == ' ' || c == '\t' || c == '\n') {
            return false;
        }
        for (int i = 1; i < s.length(); ++i) {
            c = s.charAt(i);
            if (c == ',' || c == '(' || c == ')' || c == '^' || c == '*' || c == '/' || c == '+' || c == '-' || c == ' ' || c == '\t' || c == '\n') {
                return false;
            }
        }
        return true;
    }
}
