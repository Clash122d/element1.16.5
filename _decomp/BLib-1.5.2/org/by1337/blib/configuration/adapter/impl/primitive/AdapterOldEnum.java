// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import java.util.Locale;
import org.by1337.blib.util.OldEnumFixer;
import java.util.Map;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterOldEnum<T> implements PrimitiveAdapter<T>
{
    private final Class<T> clazz;
    private final Map<String, T> nameToValue;
    private final Map<T, String> valueToName;
    
    public AdapterOldEnum(final Class<T> clazz) {
        this.clazz = clazz;
        this.nameToValue = OldEnumFixer.getNameToValueMap(clazz);
        this.valueToName = OldEnumFixer.getValueToNameMap(clazz);
    }
    
    @Override
    public Object serialize(final T obj) {
        return this.valueToName.getOrDefault(obj, obj.toString());
    }
    
    @Override
    public T deserialize(final Object src) {
        final String s = String.valueOf(src);
        return this.nameToValue.getOrDefault(s, this.nameToValue.get(s.toUpperCase(Locale.ENGLISH)));
    }
}
