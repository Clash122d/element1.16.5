// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class StringSetMatcher extends ElementMatcher.Junction.ForNonNullValues<String>
{
    private final Set<String> values;
    
    public StringSetMatcher(final Set<String> values) {
        this.values = values;
    }
    
    @Override
    protected boolean doMatch(final String target) {
        return this.values.contains(target);
    }
    
    @Override
    public String toString() {
        final StringBuilder stringBuilder = new StringBuilder().append("in(");
        boolean first = true;
        for (final String value : this.values) {
            if (first) {
                first = false;
            }
            else {
                stringBuilder.append(", ");
            }
            stringBuilder.append(value);
        }
        return stringBuilder.append(")").toString();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.values.equals(((StringSetMatcher)o).values)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.values.hashCode();
    }
}
