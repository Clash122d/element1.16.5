// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme;

import java.util.Objects;
import net.skinsrestorer.shadow.configme.migration.PlainMigrationService;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationDataBuilder;
import net.skinsrestorer.shadow.configme.resource.YamlFileResource;
import net.skinsrestorer.shadow.configme.utils.Utils;
import java.io.File;
import net.skinsrestorer.shadow.configme.resource.YamlFileResourceOptions;
import java.nio.file.Path;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.migration.MigrationService;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;
import net.skinsrestorer.shadow.configme.resource.PropertyResource;

public final class SettingsManagerBuilder
{
    private final PropertyResource resource;
    private ConfigurationData configurationData;
    @Nullable
    private MigrationService migrationService;
    
    private SettingsManagerBuilder(@NotNull final PropertyResource resource) {
        this.resource = resource;
    }
    
    @NotNull
    public static SettingsManagerBuilder withYamlFile(@NotNull final Path file) {
        return withYamlFile(file, YamlFileResourceOptions.builder().build());
    }
    
    @NotNull
    public static SettingsManagerBuilder withYamlFile(@NotNull final File file) {
        return withYamlFile(file.toPath());
    }
    
    @NotNull
    public static SettingsManagerBuilder withYamlFile(@NotNull final Path path, @NotNull final YamlFileResourceOptions resourceOptions) {
        Utils.createFileIfNotExists(path);
        return new SettingsManagerBuilder(new YamlFileResource(path, resourceOptions));
    }
    
    @NotNull
    public static SettingsManagerBuilder withYamlFile(@NotNull final File file, @NotNull final YamlFileResourceOptions resourceOptions) {
        return withYamlFile(file.toPath(), resourceOptions);
    }
    
    @NotNull
    public static SettingsManagerBuilder withResource(@NotNull final PropertyResource resource) {
        return new SettingsManagerBuilder(resource);
    }
    
    @SafeVarargs
    @NotNull
    public final SettingsManagerBuilder configurationData(@NotNull final Class<? extends SettingsHolder>... classes) {
        this.configurationData = ConfigurationDataBuilder.createConfiguration(classes);
        return this;
    }
    
    @NotNull
    public SettingsManagerBuilder configurationData(@NotNull final ConfigurationData configurationData) {
        this.configurationData = configurationData;
        return this;
    }
    
    @NotNull
    public SettingsManagerBuilder migrationService(@Nullable final MigrationService migrationService) {
        this.migrationService = migrationService;
        return this;
    }
    
    @NotNull
    public SettingsManagerBuilder useDefaultMigrationService() {
        this.migrationService = new PlainMigrationService();
        return this;
    }
    
    @NotNull
    public SettingsManager create() {
        Objects.requireNonNull(this.resource, "resource");
        Objects.requireNonNull(this.configurationData, "configurationData");
        return new SettingsManagerImpl(this.resource, this.configurationData, this.migrationService);
    }
}
