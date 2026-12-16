// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ClassUtils;
import java.util.Collection;

public class RecursiveToStringStyle extends ToStringStyle
{
    private static final long serialVersionUID = 1L;
    
    protected boolean accept(final Class<?> clazz) {
        return true;
    }
    
    @Override
    protected void appendDetail(final StringBuffer buffer, final String fieldName, final Collection<?> coll) {
        this.appendClassName(buffer, coll);
        this.appendIdentityHashCode(buffer, coll);
        this.appendDetail(buffer, fieldName, coll.toArray());
    }
    
    public void appendDetail(final StringBuffer buffer, final String fieldName, final Object value) {
        if (!ClassUtils.isPrimitiveWrapper(value.getClass()) && !String.class.equals(value.getClass()) && this.accept(value.getClass())) {
            buffer.append(ReflectionToStringBuilder.toString(value, this));
        }
        else {
            super.appendDetail(buffer, fieldName, value);
        }
    }
}
