// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.scripting;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import java.util.Collection;
import java.util.Set;

public interface JSObject
{
    Object call(final Object thiz, final Object... args);
    
    Object newObject(final Object... args);
    
    Object eval(final String s);
    
    Object getMember(final String name);
    
    Object getSlot(final int index);
    
    boolean hasMember(final String name);
    
    boolean hasSlot(final int slot);
    
    void removeMember(final String name);
    
    void setMember(final String name, final Object value);
    
    void setSlot(final int index, final Object value);
    
    Set<String> keySet();
    
    Collection<Object> values();
    
    boolean isInstance(final Object instance);
    
    boolean isInstanceOf(final Object clazz);
    
    String getClassName();
    
    boolean isFunction();
    
    boolean isStrictFunction();
    
    boolean isArray();
    
    @Deprecated
    default double toNumber() {
        return JSType.toNumber(JSType.toPrimitive(this, Number.class));
    }
    
    default Object getDefaultValue(final Class<?> hint) throws UnsupportedOperationException {
        return DefaultValueImpl.getDefaultValue(this, hint);
    }
}
