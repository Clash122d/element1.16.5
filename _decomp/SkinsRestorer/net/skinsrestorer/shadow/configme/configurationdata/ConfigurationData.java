// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.configurationdata;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Map;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.Property;
import java.util.List;

public interface ConfigurationData
{
    @NotNull
    List<Property<?>> getProperties();
    
    @NotNull
    List<String> getCommentsForSection(final String p0);
    
    @NotNull
    Map<String, List<String>> getAllComments();
    
    @NotNull
    List<String> getFooterComments();
    
    void initializeValues(@NotNull final PropertyReader p0);
    
    @Nullable
     <T> T getValue(@NotNull final Property<T> p0);
    
     <T> void setValue(@NotNull final Property<T> p0, @NotNull final T p1);
    
    boolean areAllValuesValidInResource();
}
