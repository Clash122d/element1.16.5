// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson;

import java.util.Iterator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ru.cwcode.tkach.config.jackson.module.MessageArrSerializer;
import ru.cwcode.tkach.config.jackson.module.MessageArrDeserializer;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.config.jackson.module.MessageSerializer;
import ru.cwcode.tkach.config.jackson.module.MessageDeserializer;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.jackson.module.TranslatableMessageSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.jackson.module.TranslatableMessageDeserializer;
import ru.cwcode.tkach.locale.translatable.TranslatableMessage;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleModule;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.MapperFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonAutoDetect;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.PropertyAccessor;
import java.util.Optional;
import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import java.util.HashMap;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ObjectMapper;
import ru.cwcode.tkach.config.base.manager.ConfigMapper;
import ru.cwcode.tkach.config.base.Config;

public abstract class JacksonConfigMapper<C extends Config<C>> extends ConfigMapper<C>
{
    protected ObjectMapper mapper;
    Map<Object, Module> registeredModules;
    
    public JacksonConfigMapper() {
        this.registeredModules = new HashMap<Object, Module>();
    }
    
    protected abstract ObjectMapper createObjectMapper();
    
    public ObjectMapper getMapper() {
        return this.mapper;
    }
    
    @Override
    public void setConfigManager(final ConfigManager<C> configManager) {
        super.setConfigManager(configManager);
        this.configureObjectMapper(this.mapper = this.createObjectMapper());
    }
    
    @Override
    public <V extends C> Optional<V> map(final String string, final Class<V> configClass, final ConfigPersistOptions persistOptions) {
        return Optional.empty();
    }
    
    @Override
    public Optional<String> map(final C config, final ConfigPersistOptions persistOptions) {
        return Optional.empty();
    }
    
    public void module(final Module module) {
        this.registeredModules.put(module.getModuleName(), module);
        this.mapper.registerModule(module);
    }
    
    public void configureObjectMapper(final ObjectMapper mapper) {
        mapper.findAndRegisterModules();
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
        mapper.setVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.SETTER, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.IS_GETTER, JsonAutoDetect.Visibility.NONE);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true);
        final SimpleModule module = new SimpleModule("cwconfigLocale");
        module.addDeserializer(TranslatableMessage.class, new TranslatableMessageDeserializer());
        module.addSerializer(TranslatableMessage.class, (JsonSerializer<Object>)new TranslatableMessageSerializer());
        module.addDeserializer(Message.class, new MessageDeserializer());
        module.addSerializer(Message.class, (JsonSerializer<Object>)new MessageSerializer());
        module.addDeserializer(MessageArr.class, new MessageArrDeserializer());
        module.addSerializer(MessageArr.class, (JsonSerializer<Object>)new MessageArrSerializer());
        mapper.registerModule(module);
        mapper.registerModule(new JavaTimeModule());
        for (final Module additionalJacksonModule : this.configManager.platform().additionalJacksonModules()) {
            mapper.registerModule(additionalJacksonModule);
        }
    }
}
