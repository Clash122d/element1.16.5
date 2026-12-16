// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shared.utils.LocaleParser;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Locale;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;

public class LocaleProperty implements PropertyType<Locale>
{
    public static LocaleProperty instance() {
        return new LocaleProperty();
    }
    
    @Nullable
    @Override
    public Locale convert(@Nullable final Object object, @NotNull final ConvertErrorRecorder errorRecorder) {
        return LocaleParser.parseLocale((object == null) ? null : object.toString()).orElse(null);
    }
    
    @NotNull
    @Override
    public Object toExportValue(final Locale value) {
        return value.toString();
    }
    
    private LocaleProperty() {
    }
}
