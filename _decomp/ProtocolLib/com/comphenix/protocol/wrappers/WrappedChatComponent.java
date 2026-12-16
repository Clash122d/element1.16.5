// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.google.gson.JsonObject;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.io.StringReader;
import com.comphenix.protocol.utility.MinecraftRegistryAccess;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.Optional;

public class WrappedChatComponent extends AbstractWrapper implements ClonableWrapper
{
    private static final Class<?> SERIALIZER;
    private static final Class<?> COMPONENT;
    private static final Class<?> GSON_CLASS;
    private static final Optional<Class<?>> MUTABLE_COMPONENT_CLASS;
    private static Object GSON;
    private static MethodAccessor DESERIALIZE;
    private static MethodAccessor SERIALIZE_COMPONENT;
    private static MethodAccessor CONSTRUCT_COMPONENT;
    private static ConstructorAccessor CONSTRUCT_TEXT_COMPONENT;
    private transient String cache;
    
    private static Object serialize(final Object handle) {
        if (MinecraftVersion.v1_20_5.atOrAbove()) {
            return WrappedChatComponent.SERIALIZE_COMPONENT.invoke(null, handle, MinecraftRegistryAccess.get());
        }
        return WrappedChatComponent.SERIALIZE_COMPONENT.invoke(null, handle);
    }
    
    private static Object deserialize(final String json) {
        if (MinecraftVersion.v1_20_5.atOrAbove()) {
            return WrappedChatComponent.DESERIALIZE.invoke(null, json, MinecraftRegistryAccess.get());
        }
        if (MinecraftVersion.v1_20_4.atOrAbove()) {
            return WrappedChatComponent.DESERIALIZE.invoke(null, json);
        }
        if (WrappedChatComponent.DESERIALIZE != null) {
            return WrappedChatComponent.DESERIALIZE.invoke(null, WrappedChatComponent.GSON, json, WrappedChatComponent.COMPONENT, true);
        }
        final StringReader str = new StringReader(json);
        return ComponentParser.deserialize(WrappedChatComponent.GSON, WrappedChatComponent.COMPONENT, str);
    }
    
    private WrappedChatComponent(final Object handle, final String cache) {
        super(MinecraftReflection.getIChatBaseComponentClass());
        this.setHandle(handle);
        this.cache = cache;
    }
    
    public static WrappedChatComponent fromHandle(final Object handle) {
        return new WrappedChatComponent(handle, null);
    }
    
    public static WrappedChatComponent fromJson(final String json) {
        return new WrappedChatComponent(deserialize(json), json);
    }
    
    public static WrappedChatComponent fromText(final String text) {
        Preconditions.checkNotNull((Object)text, (Object)"text cannot be NULL.");
        if (WrappedChatComponent.CONSTRUCT_TEXT_COMPONENT != null) {
            return fromHandle(WrappedChatComponent.CONSTRUCT_TEXT_COMPONENT.invoke(text));
        }
        final JsonObject object = new JsonObject();
        object.addProperty("text", text);
        return fromJson(object.toString());
    }
    
    public static WrappedChatComponent[] fromChatMessage(final String message) {
        final Object[] components = (Object[])WrappedChatComponent.CONSTRUCT_COMPONENT.invoke(null, message, false);
        final WrappedChatComponent[] result = new WrappedChatComponent[components.length];
        for (int i = 0; i < components.length; ++i) {
            result[i] = fromHandle(components[i]);
        }
        return result;
    }
    
    public static WrappedChatComponent fromLegacyText(final String message) {
        final Object[] components = (Object[])WrappedChatComponent.CONSTRUCT_COMPONENT.invoke(null, message, true);
        return fromHandle(components[0]);
    }
    
    public String getJson() {
        if (this.cache == null) {
            this.cache = (String)serialize(this.handle);
        }
        return this.cache;
    }
    
    public void setJson(final String obj) {
        this.handle = deserialize(obj);
        this.cache = obj;
    }
    
    @Override
    public WrappedChatComponent deepClone() {
        return fromJson(this.getJson());
    }
    
    @Override
    public String toString() {
        return "WrappedChatComponent[json=" + this.getJson() + "]";
    }
    
    static {
        SERIALIZER = MinecraftReflection.getChatSerializerClass();
        COMPONENT = MinecraftReflection.getIChatBaseComponentClass();
        GSON_CLASS = MinecraftReflection.getMinecraftGsonClass();
        MUTABLE_COMPONENT_CLASS = MinecraftReflection.getOptionalNMS("network.chat.IChatMutableComponent", new String[0]);
        WrappedChatComponent.GSON = null;
        WrappedChatComponent.DESERIALIZE = null;
        WrappedChatComponent.SERIALIZE_COMPONENT = null;
        WrappedChatComponent.CONSTRUCT_COMPONENT = null;
        WrappedChatComponent.CONSTRUCT_TEXT_COMPONENT = null;
        final FuzzyReflection reflection = FuzzyReflection.fromClass(WrappedChatComponent.SERIALIZER, true);
        if (MinecraftVersion.v1_20_5.atOrAbove()) {
            WrappedChatComponent.SERIALIZE_COMPONENT = Accessors.getMethodAccessor(reflection.getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(String.class).parameterDerivedOf(WrappedChatComponent.COMPONENT).parameterDerivedOf(MinecraftReflection.getHolderLookupProviderClass()).build()));
        }
        else {
            WrappedChatComponent.SERIALIZE_COMPONENT = Accessors.getMethodAccessor(reflection.getMethodByReturnTypeAndParameters("serialize", String.class, WrappedChatComponent.COMPONENT));
        }
        WrappedChatComponent.GSON = Accessors.getFieldAccessor(reflection.getFieldByType("gson", WrappedChatComponent.GSON_CLASS)).get(null);
        if (MinecraftVersion.v1_20_5.atOrAbove()) {
            WrappedChatComponent.DESERIALIZE = Accessors.getMethodAccessor(reflection.getMethod(FuzzyMethodContract.newBuilder().returnDerivedOf(WrappedChatComponent.COMPONENT).parameterExactType(String.class).parameterDerivedOf(MinecraftReflection.getHolderLookupProviderClass()).build()));
        }
        else if (MinecraftVersion.v1_20_4.atOrAbove()) {
            WrappedChatComponent.DESERIALIZE = Accessors.getMethodAccessor(reflection.getMethodByReturnTypeAndParameters("fromJson", WrappedChatComponent.MUTABLE_COMPONENT_CLASS.get(), String.class));
        }
        else {
            try {
                WrappedChatComponent.DESERIALIZE = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getChatDeserializer(), true).getMethodByReturnTypeAndParameters("deserialize", Object.class, WrappedChatComponent.GSON_CLASS, String.class, Class.class, Boolean.TYPE));
            }
            catch (final IllegalArgumentException ex) {
                WrappedChatComponent.DESERIALIZE = null;
            }
        }
        WrappedChatComponent.CONSTRUCT_COMPONENT = Accessors.getMethodAccessor(MinecraftReflection.getCraftChatMessage(), "fromString", String.class, Boolean.TYPE);
        try {
            WrappedChatComponent.CONSTRUCT_TEXT_COMPONENT = Accessors.getConstructorAccessor(MinecraftReflection.getChatComponentTextClass(), String.class);
        }
        catch (final Exception ex2) {}
    }
}
