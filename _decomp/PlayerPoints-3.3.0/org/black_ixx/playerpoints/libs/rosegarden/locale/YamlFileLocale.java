// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.locale;

import java.io.Reader;
import org.black_ixx.playerpoints.libs.rosegarden.config.CommentedFileConfiguration;
import java.io.File;
import java.util.Map;

public class YamlFileLocale implements Locale
{
    private final String localeName;
    private final Map<String, Object> configuration;
    
    public YamlFileLocale(final File file) {
        this.localeName = file.getName();
        this.configuration = CommentedFileConfiguration.loadConfiguration(file).getValues(true);
    }
    
    public YamlFileLocale(final String localeName, final Reader reader) {
        this.localeName = localeName;
        this.configuration = CommentedFileConfiguration.loadConfiguration(reader).getValues(true);
    }
    
    @Override
    public String getLocaleName() {
        return this.localeName;
    }
    
    @Override
    public Map<String, Object> getLocaleValues() {
        return this.configuration;
    }
}
