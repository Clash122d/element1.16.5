// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json;

import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Iterator;
import be.dieterblancke.configuration.json.bukkit.BukkitJsonConfigurationSerializer;
import be.dieterblancke.configuration.api.Utils;
import be.dieterblancke.configuration.serialization.ConfigurationSerializable;
import ru.elementcraft.commons.__libraries__.com.google.gson.ExclusionStrategy;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import be.dieterblancke.configuration.api.ISection;
import java.util.LinkedHashMap;
import java.io.Reader;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.reflect.TypeToken;
import java.util.Map;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.IOException;
import be.dieterblancke.configuration.api.ConfigurationOptions;
import java.io.File;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import be.dieterblancke.configuration.api.IConfiguration;

public class JsonConfiguration extends JsonSection implements IConfiguration
{
    private final Gson gson;
    private final JsonConfigurationOptions options;
    private File file;
    
    public JsonConfiguration(final File file) throws IOException {
        this(file, new JsonConfigurationOptions());
    }
    
    public JsonConfiguration(final File file, final ConfigurationOptions configurationOptions) throws IOException {
        this(new FileInputStream(file), configurationOptions);
        this.file = file;
    }
    
    public JsonConfiguration(final InputStream inputStream) throws IOException {
        this(inputStream, new JsonConfigurationOptions());
    }
    
    public JsonConfiguration(final InputStream input, final ConfigurationOptions configurationOptions) throws IOException {
        this.gson = createGson();
        this.options = (JsonConfigurationOptions)configurationOptions;
        if (input == null) {
            return;
        }
        try (final InputStream inputStream = input;
             final InputStreamReader reader = new InputStreamReader(inputStream)) {
            Map<String, Object> values = (Map<String, Object>)this.gson.fromJson((Reader)reader, new TypeToken<HashMap<String, Object>>() {}.getType());
            if (values == null) {
                values = new LinkedHashMap<String, Object>();
            }
            this.loadIntoSections(values, this);
        }
    }
    
    private static Gson createGson() {
        final GsonBuilder builder = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().setExclusionStrategies(new ExclusionStrategy[] { (ExclusionStrategy)new JsonExclusionStrategy() }).registerTypeHierarchyAdapter((Class)JsonSection.class, (Object)new JsonSectionSerializer()).registerTypeHierarchyAdapter((Class)ConfigurationSerializable.class, (Object)new JsonConfigurationSerializer());
        if (Utils.isBukkit()) {
            final Class<?> configurationSerializable = Utils.getClass("org.bukkit.configuration.serialization.ConfigurationSerializable");
            builder.registerTypeHierarchyAdapter((Class)configurationSerializable, (Object)new BukkitJsonConfigurationSerializer());
        }
        return builder.create();
    }
    
    @Override
    public void copyDefaults(final IConfiguration config) throws IOException {
        if (this.file == null) {
            return;
        }
        if (!this.file.exists()) {
            this.file.createNewFile();
        }
        boolean changed = false;
        for (final String key : config.getKeys(true)) {
            if (!this.exists(key)) {
                this.set(key, config.get(key));
                changed = true;
            }
        }
        if (changed) {
            this.save();
        }
    }
    
    @Override
    public void reload() throws IOException {
        if (this.file == null) {
            return;
        }
        this.values.clear();
        try (final FileInputStream input = new FileInputStream(this.file);
             final InputStreamReader reader = new InputStreamReader(input)) {
            Map<String, Object> values = (Map<String, Object>)this.gson.fromJson((Reader)reader, new TypeToken<HashMap<String, Object>>() {}.getType());
            if (values == null) {
                values = new LinkedHashMap<String, Object>();
            }
            this.loadIntoSections(values, this);
        }
    }
    
    @Override
    public void save() throws IOException {
        try (final FileWriter fileWriter = new FileWriter(this.file);
             final BufferedWriter writer = new BufferedWriter(fileWriter)) {
            writer.write(this.gson.toJson((Object)this.values));
            writer.flush();
        }
    }
}
