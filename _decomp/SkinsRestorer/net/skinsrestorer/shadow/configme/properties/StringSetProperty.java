// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.Set;
import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class StringSetProperty extends SetProperty<String>
{
    public StringSetProperty(@NotNull final String path, @NotNull final String... defaultValue) {
        super(path, PrimitivePropertyType.STRING, defaultValue);
    }
    
    public StringSetProperty(@NotNull final String path, @NotNull final Set<String> defaultValue) {
        super(path, PrimitivePropertyType.STRING, defaultValue);
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final Set<String> value) {
        return value;
    }
}
