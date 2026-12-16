// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.google.gson.internal.bind;

import net.skinsrestorer.shadow.google.gson.JsonDeserializer;
import net.skinsrestorer.shadow.google.gson.JsonSerializer;
import net.skinsrestorer.shadow.google.gson.annotations.JsonAdapter;
import net.skinsrestorer.shadow.google.gson.TypeAdapter;
import net.skinsrestorer.shadow.google.gson.reflect.TypeToken;
import net.skinsrestorer.shadow.google.gson.Gson;
import net.skinsrestorer.shadow.google.gson.internal.ConstructorConstructor;
import net.skinsrestorer.shadow.google.gson.TypeAdapterFactory;

public final class JsonAdapterAnnotationTypeAdapterFactory implements TypeAdapterFactory
{
    private final ConstructorConstructor constructorConstructor;
    
    public JsonAdapterAnnotationTypeAdapterFactory(final ConstructorConstructor constructorConstructor) {
        this.constructorConstructor = constructorConstructor;
    }
    
    @Override
    public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> targetType) {
        final Class<? super T> rawType = targetType.getRawType();
        final JsonAdapter annotation = rawType.getAnnotation(JsonAdapter.class);
        if (annotation == null) {
            return null;
        }
        return (TypeAdapter<T>)this.getTypeAdapter(this.constructorConstructor, gson, targetType, annotation);
    }
    
    TypeAdapter<?> getTypeAdapter(final ConstructorConstructor constructorConstructor, final Gson gson, final TypeToken<?> type, final JsonAdapter annotation) {
        final Object instance = constructorConstructor.get((TypeToken<Object>)TypeToken.get(annotation.value())).construct();
        boolean nullSafe = annotation.nullSafe();
        TypeAdapter<?> typeAdapter;
        if (instance instanceof TypeAdapter) {
            typeAdapter = (TypeAdapter)instance;
        }
        else if (instance instanceof TypeAdapterFactory) {
            typeAdapter = ((TypeAdapterFactory)instance).create(gson, type);
        }
        else {
            if (!(instance instanceof JsonSerializer) && !(instance instanceof JsonDeserializer)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + instance.getClass().getName() + " as a @JsonAdapter for " + type.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            final JsonSerializer<?> serializer = (instance instanceof JsonSerializer) ? ((JsonSerializer)instance) : null;
            final JsonDeserializer<?> deserializer = (instance instanceof JsonDeserializer) ? ((JsonDeserializer)instance) : null;
            final TypeAdapter<?> tempAdapter = typeAdapter = new TreeTypeAdapter<Object>(serializer, deserializer, gson, type, null, nullSafe);
            nullSafe = false;
        }
        if (typeAdapter != null && nullSafe) {
            typeAdapter = typeAdapter.nullSafe();
        }
        return typeAdapter;
    }
}
