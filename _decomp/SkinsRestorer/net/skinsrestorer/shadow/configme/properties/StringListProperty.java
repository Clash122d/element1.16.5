// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.List;
import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class StringListProperty extends ListProperty<String>
{
    public StringListProperty(@NotNull final String path, @NotNull final String... defaultValue) {
        super(path, PrimitivePropertyType.STRING, defaultValue);
    }
    
    public StringListProperty(@NotNull final String path, @NotNull final List<String> defaultValue) {
        super(path, PrimitivePropertyType.STRING, defaultValue);
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final List<String> value) {
        return value;
    }
}
