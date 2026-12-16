// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Comparator;

public class ObjectArrayJavaType extends AbstractClassJavaType<Object[]>
{
    private final JavaType[] components;
    
    public ObjectArrayJavaType(final JavaType[] components) {
        super(Object[].class, ImmutableMutabilityPlan.instance(), new ComponentArrayComparator(components));
        this.components = components;
    }
    
    @Override
    public String toString(final Object[] value) {
        final StringBuilder sb = new StringBuilder();
        sb.append('(');
        this.append(sb, this.components, value, 0);
        for (int i = 1; i < this.components.length; ++i) {
            sb.append(", ");
            this.append(sb, this.components, value, i);
        }
        sb.append(')');
        return sb.toString();
    }
    
    private void append(final StringBuilder sb, final JavaType[] components, final Object[] value, final int i) {
        final Object o = value[i];
        if (o == null) {
            sb.append("null");
        }
        else {
            sb.append(components[i].toString(o));
        }
    }
    
    @Override
    public boolean areEqual(final Object[] one, final Object[] another) {
        if (one == another) {
            return true;
        }
        if (one != null && another != null && one.length == another.length) {
            for (int i = 0; i < this.components.length; ++i) {
                if (!this.components[i].areEqual(one[i], another[i])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public int extractHashCode(final Object[] objects) {
        int hashCode = 1;
        for (int i = 0; i < objects.length; ++i) {
            hashCode = 31 * hashCode + this.components[i].extractHashCode(objects[i]);
        }
        return hashCode;
    }
    
    @Override
    public <X> X unwrap(final Object[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Object[].class.isAssignableFrom(type)) {
            return (X)value;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Object[] wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Object[]) {
            return (Object[])(Object)value;
        }
        throw this.unknownWrap(value.getClass());
    }
}
