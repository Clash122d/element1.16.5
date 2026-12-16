// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.configuration;

import java.nio.charset.StandardCharsets;
import io.github.gonalez.znpcs.utility.Utils;
import org.bukkit.command.CommandSender;
import java.io.Writer;
import java.nio.file.OpenOption;
import java.util.Iterator;
import com.google.gson.JsonElement;
import java.io.Reader;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import com.google.gson.internal.$Gson$Types;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.util.function.Function;
import java.util.stream.Collectors;
import com.google.common.collect.ImmutableSet;
import io.github.gonalez.znpcs.ServersNPC;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.nio.file.Path;
import java.nio.charset.Charset;
import com.google.gson.JsonParser;

public class Configuration
{
    static final String CONFIG_FORMAT = ".json";
    private static final JsonParser JSON_PARSER;
    private static final Charset CHARSET;
    private final String name;
    private final Path path;
    private final Map<ConfigurationValue, Object> configurationValues;
    public static final Configuration CONFIGURATION;
    public static final Configuration MESSAGES;
    public static final Configuration CONVERSATIONS;
    public static final Configuration DATA;
    public static final ImmutableList<Configuration> SAVE_CONFIGURATIONS;
    
    protected Configuration(final String name) {
        this(name, ServersNPC.PLUGIN_FOLDER.toPath().resolve(name + ".json"));
    }
    
    private Configuration(final String name, final Path path) {
        if (!path.getFileName().toString().endsWith(".json")) {
            throw new IllegalStateException("invalid configuration format for: " + path.getFileName());
        }
        this.name = name;
        this.path = path;
        this.configurationValues = ConfigurationValue.VALUES_BY_NAME.get(name).stream().collect(Collectors.toMap(c -> c, (Function<? super Object, ?>)ConfigurationValue::getValue));
        this.onLoad();
    }
    
    protected void onLoad() {
        synchronized (this.path) {
            try (final Reader reader = Files.newBufferedReader(this.path, Configuration.CHARSET)) {
                final JsonElement data = Configuration.JSON_PARSER.parse(reader);
                if (data == null) {
                    if (reader != null) {
                        reader.close();
                    }
                    return;
                }
                for (final ConfigurationValue configValue : this.configurationValues.keySet()) {
                    final boolean single = this.configurationValues.size() == 1;
                    final JsonElement jsonElement = single ? data : (data.isJsonObject() ? data.getAsJsonObject().get(configValue.name()) : null);
                    if (jsonElement != null && !jsonElement.isJsonNull()) {
                        if (!single && configValue.getPrimitiveType().isEnum()) {
                            this.configurationValues.put(configValue, ServersNPC.GSON.fromJson(jsonElement, (Class)configValue.getPrimitiveType()));
                        }
                        else {
                            this.configurationValues.put(configValue, ServersNPC.GSON.fromJson(jsonElement, (Type)$Gson$Types.newParameterizedTypeWithOwner((Type)null, (Type)configValue.getValue().getClass(), new Type[] { configValue.getPrimitiveType() })));
                        }
                    }
                }
            }
            catch (final NoSuchFileException ex) {}
            catch (final IOException e) {
                throw new IllegalStateException("Failed to read config: " + this.name);
            }
            finally {
                this.save();
            }
        }
    }
    
    public void save() {
        synchronized (this.path) {
            try (final Writer writer = Files.newBufferedWriter(this.path, Configuration.CHARSET, new OpenOption[0])) {
                ServersNPC.GSON.toJson((Object)((this.configurationValues.size() == 1) ? this.configurationValues.values().iterator().next() : this.configurationValues), (Appendable)writer);
            }
            catch (final IOException e) {
                throw new IllegalStateException("Failed to save config: " + this.name);
            }
        }
    }
    
    public <T> T getValue(final ConfigurationValue configValue) {
        synchronized (this.path) {
            return (T)this.configurationValues.get(configValue);
        }
    }
    
    public void sendMessage(final CommandSender sender, final ConfigurationValue configValue, final Object... replaces) {
        sender.sendMessage(Utils.toColor(String.format(this.getValue(configValue), replaces)));
    }
    
    static {
        JSON_PARSER = new JsonParser();
        CHARSET = StandardCharsets.UTF_8;
        CONFIGURATION = new Configuration("config");
        MESSAGES = new Configuration("messages");
        CONVERSATIONS = new Configuration("conversations");
        DATA = new Configuration("data");
        SAVE_CONFIGURATIONS = ImmutableList.of((Object)Configuration.CONVERSATIONS, (Object)Configuration.DATA);
    }
}
