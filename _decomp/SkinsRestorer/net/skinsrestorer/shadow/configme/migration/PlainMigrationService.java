// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.migration;

import net.skinsrestorer.shadow.configme.properties.convertresult.PropertyValue;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;

public class PlainMigrationService implements MigrationService
{
    @Override
    public boolean checkAndMigrate(@NotNull final PropertyReader reader, @NotNull final ConfigurationData configurationData) {
        return this.performMigrations(reader, configurationData) || !configurationData.areAllValuesValidInResource();
    }
    
    protected boolean performMigrations(@NotNull final PropertyReader reader, @NotNull final ConfigurationData configurationData) {
        return false;
    }
    
    protected static <T> boolean moveProperty(@NotNull final Property<T> oldProperty, @NotNull final Property<T> newProperty, @NotNull final PropertyReader reader, @NotNull final ConfigurationData configurationData) {
        if (reader.contains(oldProperty.getPath())) {
            if (!reader.contains(newProperty.getPath())) {
                final PropertyValue<T> value = oldProperty.determineValue(reader);
                configurationData.setValue(newProperty, value.getValue());
            }
            return true;
        }
        return false;
    }
}
