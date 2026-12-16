// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.json;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonAutoDetect;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.PropertyAccessor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.DefaultIndenter;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.Separators;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.PrettyPrinter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.Module;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.module.SimpleModule;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectWriter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;

public final class JsonUtil
{
    private static final ObjectMapper OBJECT_MAPPER;
    private static final ObjectWriter OBJECT_WRITER;
    
    private JsonUtil() {
    }
    
    public static ObjectMapper getObjectMapper() {
        return JsonUtil.OBJECT_MAPPER;
    }
    
    public static ObjectWriter getObjectWriter() {
        return JsonUtil.OBJECT_WRITER;
    }
    
    public static <T> void registerDeserializer(final Class<T> type, final Class<? extends DefaultBasedDeserializer<T>> deserializerClass) {
        final SimpleModule module = new SimpleModule();
        module.setDeserializerModifier((BeanDeserializerModifier)new BeanDeserializerModifier() {
            public JsonDeserializer<?> modifyDeserializer(final DeserializationConfig config, final BeanDescription description, final JsonDeserializer<?> deserializer) {
                if (description.getBeanClass().equals(type)) {
                    try {
                        return (JsonDeserializer<?>)deserializerClass.getConstructor(JsonDeserializer.class).newInstance(deserializer);
                    }
                    catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
                        ex.printStackTrace();
                        return deserializer;
                    }
                }
                return deserializer;
            }
        });
        JsonUtil.OBJECT_MAPPER.registerModule((Module)module);
    }
    
    private static PrettyPrinter buildDefaultPrettyPrinter() {
        final DefaultPrettyPrinter printer = new DefaultPrettyPrinter() {
            public DefaultPrettyPrinter withSeparators(final Separators separators) {
                this._separators = separators;
                this._objectFieldValueSeparatorWithSpaces = "" + separators.getObjectFieldValueSeparator();
                return this;
            }
            
            @NotNull
            public DefaultPrettyPrinter createInstance() {
                return new DefaultPrettyPrinter((DefaultPrettyPrinter)this);
            }
        };
        printer.indentArraysWith((DefaultPrettyPrinter.Indenter)DefaultIndenter.SYSTEM_LINEFEED_INSTANCE);
        printer.indentObjectsWith((DefaultPrettyPrinter.Indenter)DefaultIndenter.SYSTEM_LINEFEED_INSTANCE);
        return (PrettyPrinter)printer;
    }
    
    static {
        final JsonFactory factory = new JsonFactory();
        factory.disable(JsonGenerator.Feature.AUTO_CLOSE_TARGET);
        factory.disable(JsonParser.Feature.AUTO_CLOSE_SOURCE);
        (OBJECT_MAPPER = new ObjectMapper(factory)).disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
        JsonUtil.OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS);
        JsonUtil.OBJECT_MAPPER.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE);
        JsonUtil.OBJECT_MAPPER.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
        OBJECT_WRITER = JsonUtil.OBJECT_MAPPER.writer(buildDefaultPrettyPrinter());
    }
}
