// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.configurationdata;

import net.skinsrestorer.shadow.configme.properties.convertresult.PropertyValue;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import net.skinsrestorer.shadow.configme.exception.ConfigMeException;
import net.skinsrestorer.shadow.configme.SettingsHolder;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.Property;
import java.util.List;

public class ConfigurationDataImpl implements ConfigurationData
{
    @NotNull
    private final List<Property<?>> properties;
    @NotNull
    private final Map<String, List<String>> allComments;
    @NotNull
    private final List<String> footerComments;
    @NotNull
    private final Map<String, Object> values;
    private boolean allPropertiesValidInResource;
    
    protected ConfigurationDataImpl(@NotNull final List<? extends Property<?>> allProperties, @NotNull final Map<String, List<String>> allComments, @NotNull final List<String> footerComments) {
        this.properties = Collections.unmodifiableList(allProperties);
        this.allComments = Collections.unmodifiableMap((Map<? extends String, ? extends List<String>>)allComments);
        this.footerComments = Collections.unmodifiableList((List<? extends String>)footerComments);
        this.values = new HashMap<String, Object>();
    }
    
    @NotNull
    @Override
    public List<Property<?>> getProperties() {
        return this.properties;
    }
    
    @NotNull
    @Override
    public List<String> getCommentsForSection(final String path) {
        return this.allComments.getOrDefault(path, Collections.emptyList());
    }
    
    @NotNull
    @Override
    public Map<String, List<String>> getAllComments() {
        return this.allComments;
    }
    
    @NotNull
    @Override
    public List<String> getFooterComments() {
        return this.footerComments;
    }
    
    @Override
    public <T> T getValue(@NotNull final Property<T> property) {
        final Object value = this.values.get(property.getPath());
        if (value == null) {
            throw new ConfigMeException(String.format("No value exists for property with path '%s'. This may happen if the property belongs to a %s class which was not passed to the settings manager.", property.getPath(), SettingsHolder.class.getSimpleName()));
        }
        return (T)value;
    }
    
    @Override
    public <T> void setValue(@NotNull final Property<T> property, @NotNull final T value) {
        if (property.isValidValue(value)) {
            this.values.put(property.getPath(), value);
            return;
        }
        throw new ConfigMeException("Invalid value for property '" + property + "': " + value);
    }
    
    @Override
    public void initializeValues(@NotNull final PropertyReader reader) {
        this.values.clear();
        this.allPropertiesValidInResource = this.getProperties().stream().map(property -> this.setValueForProperty((Property<Object>)property, reader)).reduce(true, Boolean::logicalAnd);
    }
    
    protected <T> boolean setValueForProperty(@NotNull final Property<T> property, @NotNull final PropertyReader reader) {
        final PropertyValue<T> propertyValue = property.determineValue(reader);
        this.setValue(property, propertyValue.getValue());
        return propertyValue.isValidInResource();
    }
    
    @Override
    public boolean areAllValuesValidInResource() {
        return this.allPropertiesValidInResource;
    }
    
    @NotNull
    protected Map<String, Object> getValues() {
        return this.values;
    }
}
