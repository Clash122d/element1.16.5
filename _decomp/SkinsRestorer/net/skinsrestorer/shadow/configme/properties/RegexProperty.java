// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.regex.Matcher;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.regex.PatternSyntaxException;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.regex.Pattern;

public class RegexProperty extends BaseProperty<Pattern>
{
    public RegexProperty(@NotNull final String path, @NotNull final Pattern defaultValue) {
        super(path, defaultValue);
    }
    
    public RegexProperty(@NotNull final String path, @NotNull final String defaultRegexValue) {
        this(path, Pattern.compile(defaultRegexValue));
    }
    
    @Nullable
    @Override
    protected Pattern getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        final String pattern = reader.getString(this.getPath());
        if (pattern != null) {
            try {
                return Pattern.compile(pattern);
            }
            catch (final PatternSyntaxException ex) {}
        }
        return null;
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final Pattern value) {
        return value.pattern();
    }
    
    public boolean matches(@NotNull final String value, @NotNull final SettingsManager settingsManager) {
        final Matcher matcher = settingsManager.getProperty((Property<Pattern>)this).matcher(value);
        return matcher.matches();
    }
}
