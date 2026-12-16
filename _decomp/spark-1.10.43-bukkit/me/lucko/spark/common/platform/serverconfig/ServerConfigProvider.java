// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.platform.serverconfig;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonElement;
import java.util.Collection;
import java.util.Map;
import me.lucko.spark.common.platform.MetadataProvider;

public abstract class ServerConfigProvider implements MetadataProvider
{
    private final Map<String, ConfigParser> files;
    private final ExcludedConfigFilter hiddenPathFilters;
    
    protected ServerConfigProvider(final Map<String, ConfigParser> files, final Collection<String> hiddenPaths) {
        this.files = files;
        this.hiddenPathFilters = new ExcludedConfigFilter(hiddenPaths);
    }
    
    @Override
    public final Map<String, JsonElement> get() {
        final ImmutableMap.Builder<String, JsonElement> builder = (ImmutableMap.Builder<String, JsonElement>)ImmutableMap.builder();
        this.files.forEach((path, parser) -> {
            try {
                final JsonElement json = parser.load(path, this.hiddenPathFilters);
                if (json != null) {
                    builder.put((Object)path, (Object)json);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return;
        });
        return (Map<String, JsonElement>)builder.build();
    }
    
    protected static List<String> getSystemPropertyList(final String property) {
        final String value = System.getProperty(property);
        return (value == null) ? Collections.emptyList() : Arrays.asList(value.split(","));
    }
}
