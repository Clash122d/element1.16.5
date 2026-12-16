// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import java.util.Iterator;
import java.util.Collections;
import java.util.Objects;
import java.util.List;

public class DiffResult<T> implements Iterable<Diff<?>>
{
    public static final String OBJECTS_SAME_STRING = "";
    private final List<Diff<?>> diffList;
    private final T lhs;
    private final T rhs;
    private final ToStringStyle style;
    private final String toStringFormat;
    
    DiffResult(final T lhs, final T rhs, final List<Diff<?>> diffList, final ToStringStyle style, final String toStringFormat) {
        this.diffList = Objects.requireNonNull(diffList, "diffList");
        this.lhs = Objects.requireNonNull(lhs, "lhs");
        this.rhs = Objects.requireNonNull(rhs, "rhs");
        this.style = Objects.requireNonNull(style, "style");
        this.toStringFormat = Objects.requireNonNull(toStringFormat, "toStringFormat");
    }
    
    public List<Diff<?>> getDiffs() {
        return Collections.unmodifiableList((List<? extends Diff<?>>)this.diffList);
    }
    
    public T getLeft() {
        return this.lhs;
    }
    
    public int getNumberOfDiffs() {
        return this.diffList.size();
    }
    
    public T getRight() {
        return this.rhs;
    }
    
    public ToStringStyle getToStringStyle() {
        return this.style;
    }
    
    @Override
    public Iterator<Diff<?>> iterator() {
        return this.diffList.iterator();
    }
    
    @Override
    public String toString() {
        return this.toString(this.style);
    }
    
    public String toString(final ToStringStyle style) {
        if (this.diffList.isEmpty()) {
            return "";
        }
        final ToStringBuilder lhsBuilder = new ToStringBuilder(this.lhs, style);
        final ToStringBuilder rhsBuilder = new ToStringBuilder(this.rhs, style);
        this.diffList.forEach(diff -> {
            lhsBuilder.append(diff.getFieldName(), diff.getLeft());
            rhsBuilder.append(diff.getFieldName(), diff.getRight());
            return;
        });
        return String.format(this.toStringFormat, lhsBuilder.build(), rhsBuilder.build());
    }
}
