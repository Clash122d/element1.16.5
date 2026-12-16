// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.yaml;

import ru.cwcode.tkach.config.base.Config;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonFactory;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml.YAMLGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.LoaderOptions;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ObjectMapper;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonProcessingException;
import java.util.Optional;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.jackson.JacksonConfigMapper;

public class YmlConfigMapper extends JacksonConfigMapper<YmlConfig>
{
    @Override
    public <V extends YmlConfig> Optional<V> map(final String string, final Class<V> configClass, final ConfigPersistOptions persistOptions) {
        try {
            return Optional.ofNullable((V)this.mapper.readValue(string, (Class<T>)configClass));
        }
        catch (final JsonProcessingException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    
    @Override
    public Optional<String> map(final YmlConfig config, final ConfigPersistOptions persistOptions) {
        try {
            return Optional.ofNullable(this.mapper.writeValueAsString(config));
        }
        catch (final JsonProcessingException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    
    @Override
    protected ObjectMapper createObjectMapper() {
        final LoaderOptions loaderOptions = new LoaderOptions();
        loaderOptions.setCodePointLimit(104857600);
        final YAMLFactory yaml = YAMLFactory.builder().disable(YAMLGenerator.Feature.SPLIT_LINES).enable(YAMLGenerator.Feature.MINIMIZE_QUOTES).loaderOptions(loaderOptions).build();
        return new ObjectMapper(yaml);
    }
}
