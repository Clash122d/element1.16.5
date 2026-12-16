// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

import java.util.StringJoiner;

public class ValueNode implements Node
{
    private final Value[] values;
    private final String field;
    private final String joinString;
    
    public ValueNode(final String field, final String joinstr, final Value... values) {
        this.field = field;
        this.values = values;
        this.joinString = joinstr;
    }
    
    private static Value[] fromStrings(final String[] values) {
        final Value[] objs = new Value[values.length];
        for (int i = 0; i < values.length; ++i) {
            objs[i] = Values.value(values[i]);
        }
        return objs;
    }
    
    public ValueNode(final String field, final String joinstr, final String... values) {
        this(field, joinstr, fromStrings(values));
    }
    
    private String formatField() {
        if (this.field == null || this.field.isEmpty()) {
            return "";
        }
        return '@' + this.field + ':';
    }
    
    private String toStringCombinable(final Parenthesize mode) {
        final StringBuilder sb = new StringBuilder(this.formatField());
        if (this.values.length > 1 || mode == Parenthesize.ALWAYS) {
            sb.append('(');
        }
        final StringJoiner sj = new StringJoiner(this.joinString);
        for (final Value v : this.values) {
            sj.add(v.toString());
        }
        sb.append(sj.toString());
        if (this.values.length > 1 || mode == Parenthesize.ALWAYS) {
            sb.append(')');
        }
        return sb.toString();
    }
    
    private String toStringDefault(final Parenthesize mode) {
        boolean useParen = mode == Parenthesize.ALWAYS;
        if (!useParen) {
            useParen = (mode != Parenthesize.NEVER && this.values.length > 1);
        }
        final StringBuilder sb = new StringBuilder();
        if (useParen) {
            sb.append('(');
        }
        final StringJoiner sj = new StringJoiner(this.joinString);
        for (final Value v : this.values) {
            sj.add(this.formatField() + v.toString());
        }
        sb.append(sj.toString());
        if (useParen) {
            sb.append(')');
        }
        return sb.toString();
    }
    
    @Override
    public String toString(final Parenthesize mode) {
        if (this.values[0].isCombinable()) {
            return this.toStringCombinable(mode);
        }
        return this.toStringDefault(mode);
    }
}
