// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.api;

import java.lang.reflect.Constructor;
import be.dieterblancke.configuration.yaml.YamlConfigurationOptions;
import be.dieterblancke.configuration.yaml.YamlConfiguration;
import be.dieterblancke.configuration.json.JsonConfigurationOptions;
import be.dieterblancke.configuration.json.JsonConfiguration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.nio.file.Paths;
import java.io.File;
import java.io.InputStream;

public interface IConfiguration extends ISection
{
    default File createDefaultFile(final InputStream input, final File targetFile) {
        if (targetFile.exists()) {
            throw new RuntimeException("Failed to create an already existing file!");
        }
        if (targetFile.isDirectory()) {
            throw new RuntimeException("Failed to create a file from default!");
        }
        if (input == null) {
            throw new RuntimeException("Cannot create a default file from a null value!");
        }
        if (!targetFile.getParentFile().exists()) {
            targetFile.getParentFile().mkdirs();
        }
        try {
            Files.copy(input, Paths.get(targetFile.toURI()), new CopyOption[0]);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return targetFile;
    }
    
    default JsonConfiguration loadJsonConfiguration(final File file) {
        try {
            return new JsonConfiguration(file);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default JsonConfiguration loadJsonConfiguration(final InputStream input) {
        try {
            return new JsonConfiguration(input);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default JsonConfiguration loadJsonConfiguration(final File file, final JsonConfigurationOptions configurationOptions) {
        try {
            return new JsonConfiguration(file, configurationOptions);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default JsonConfiguration loadJsonConfiguration(final InputStream input, final JsonConfigurationOptions configurationOptions) {
        try {
            return new JsonConfiguration(input, configurationOptions);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default YamlConfiguration loadYamlConfiguration(final File file) {
        try {
            return new YamlConfiguration(file);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default YamlConfiguration loadYamlConfiguration(final InputStream input) {
        try {
            return new YamlConfiguration(input);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default YamlConfiguration loadYamlConfiguration(final File file, final YamlConfigurationOptions configurationOptions) {
        try {
            return new YamlConfiguration(file, configurationOptions);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default YamlConfiguration loadYamlConfiguration(final InputStream input, final YamlConfigurationOptions configurationOptions) {
        try {
            return new YamlConfiguration(input, configurationOptions);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    default <T extends IConfiguration> T loadConfiguration(final FileStorageType type, final File file) {
        try {
            final Constructor<?> constructor = Utils.getConstructor(getConfigurationClass(type), File.class);
            return (T)constructor.newInstance(file);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    default <T extends IConfiguration> T loadConfiguration(final FileStorageType type, final InputStream stream) {
        try {
            final Constructor<?> constructor = Utils.getConstructor(getConfigurationClass(type), InputStream.class);
            return (T)constructor.newInstance(stream);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    default <T extends IConfiguration> T loadConfiguration(final FileStorageType type, final File file, final ConfigurationOptions configurationOptions) {
        try {
            final Constructor<?> constructor = Utils.getConstructor(getConfigurationClass(type), File.class, ConfigurationOptions.class);
            return (T)constructor.newInstance(file, configurationOptions);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    default <T extends IConfiguration> T loadConfiguration(final FileStorageType type, final InputStream stream, final ConfigurationOptions configurationOptions) {
        try {
            final Constructor<?> constructor = Utils.getConstructor(getConfigurationClass(type), InputStream.class, ConfigurationOptions.class);
            return (T)constructor.newInstance(stream, constructor);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    default Class<?> getConfigurationClass(final FileStorageType type) {
        switch (type) {
            default: {
                return Utils.getClass("be.dieterblancke.configuration.json.JsonConfiguration");
            }
            case YAML: {
                return Utils.getClass("be.dieterblancke.configuration.yaml.YamlConfiguration");
            }
        }
    }
    
    void copyDefaults(final IConfiguration p0) throws IOException;
    
    void reload() throws IOException;
    
    void save() throws IOException;
}
