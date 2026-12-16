// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme;

import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.migration.MigrationService;
import net.skinsrestorer.shadow.configme.resource.PropertyResource;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;

public class SettingsManagerImpl implements SettingsManager
{
    private final ConfigurationData configurationData;
    private final PropertyResource resource;
    private final MigrationService migrationService;
    
    protected SettingsManagerImpl(@NotNull final PropertyResource resource, @NotNull final ConfigurationData configurationData, @Nullable final MigrationService migrationService) {
        this.configurationData = configurationData;
        this.resource = resource;
        this.migrationService = migrationService;
        this.loadFromResourceAndValidate();
    }
    
    @Override
    public <T> T getProperty(@NotNull final Property<T> property) {
        return this.configurationData.getValue(property);
    }
    
    @Override
    public <T> void setProperty(@NotNull final Property<T> property, @NotNull final T value) {
        this.configurationData.setValue(property, value);
    }
    
    @Override
    public void reload() {
        this.loadFromResourceAndValidate();
    }
    
    @Override
    public void save() {
        this.resource.exportProperties(this.configurationData);
    }
    
    protected void loadFromResourceAndValidate() {
        final PropertyReader reader = this.resource.createReader();
        this.configurationData.initializeValues(reader);
        if (this.migrationService != null && this.migrationService.checkAndMigrate(reader, this.configurationData)) {
            this.save();
        }
    }
    
    @NotNull
    protected final PropertyResource getPropertyResource() {
        return this.resource;
    }
    
    @NotNull
    protected final ConfigurationData getConfigurationData() {
        return this.configurationData;
    }
    
    @Nullable
    protected final MigrationService getMigrationService() {
        return this.migrationService;
    }
}
