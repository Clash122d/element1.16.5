// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson;

import me.lucko.helper.gson.typeadapters.BukkitSerializableAdapterFactory;
import com.google.gson.TypeAdapterFactory;
import me.lucko.helper.gson.typeadapters.GsonSerializableAdapterFactory;
import me.lucko.helper.gson.typeadapters.JsonElementTreeSerializer;
import me.lucko.helper.datatree.DataTree;
import me.lucko.helper.text3.serializer.gson.GsonComponentSerializer;
import com.google.gson.GsonBuilder;
import java.util.Objects;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.Reader;
import javax.annotation.Nonnull;
import com.google.gson.JsonParser;
import com.google.gson.Gson;

public final class GsonProvider
{
    private static final Gson STANDARD_GSON;
    private static final Gson PRETTY_PRINT_GSON;
    private static final JsonParser PARSER;
    
    @Nonnull
    public static Gson standard() {
        return GsonProvider.STANDARD_GSON;
    }
    
    @Nonnull
    public static Gson prettyPrinting() {
        return GsonProvider.PRETTY_PRINT_GSON;
    }
    
    @Nonnull
    public static JsonParser parser() {
        return GsonProvider.PARSER;
    }
    
    @Nonnull
    public static JsonObject readObject(@Nonnull final Reader reader) {
        return GsonProvider.PARSER.parse(reader).getAsJsonObject();
    }
    
    @Nonnull
    public static JsonObject readObject(@Nonnull final String s) {
        return GsonProvider.PARSER.parse(s).getAsJsonObject();
    }
    
    public static void writeObject(@Nonnull final Appendable writer, @Nonnull final JsonObject object) {
        standard().toJson((JsonElement)object, writer);
    }
    
    public static void writeObjectPretty(@Nonnull final Appendable writer, @Nonnull final JsonObject object) {
        prettyPrinting().toJson((JsonElement)object, writer);
    }
    
    public static void writeElement(@Nonnull final Appendable writer, @Nonnull final JsonElement element) {
        standard().toJson(element, writer);
    }
    
    public static void writeElementPretty(@Nonnull final Appendable writer, @Nonnull final JsonElement element) {
        prettyPrinting().toJson(element, writer);
    }
    
    @Nonnull
    public static String toString(@Nonnull final JsonElement element) {
        return Objects.requireNonNull(standard().toJson(element));
    }
    
    @Nonnull
    public static String toStringPretty(@Nonnull final JsonElement element) {
        return Objects.requireNonNull(prettyPrinting().toJson(element));
    }
    
    private GsonProvider() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    @Nonnull
    @Deprecated
    public static Gson get() {
        return standard();
    }
    
    @Nonnull
    @Deprecated
    public static Gson getPrettyPrinting() {
        return prettyPrinting();
    }
    
    static {
        STANDARD_GSON = GsonComponentSerializer.populate(new GsonBuilder()).registerTypeHierarchyAdapter((Class)DataTree.class, (Object)JsonElementTreeSerializer.INSTANCE).registerTypeAdapterFactory((TypeAdapterFactory)GsonSerializableAdapterFactory.INSTANCE).registerTypeAdapterFactory((TypeAdapterFactory)BukkitSerializableAdapterFactory.INSTANCE).serializeNulls().disableHtmlEscaping().create();
        PRETTY_PRINT_GSON = GsonComponentSerializer.populate(new GsonBuilder()).registerTypeHierarchyAdapter((Class)DataTree.class, (Object)JsonElementTreeSerializer.INSTANCE).registerTypeAdapterFactory((TypeAdapterFactory)GsonSerializableAdapterFactory.INSTANCE).registerTypeAdapterFactory((TypeAdapterFactory)BukkitSerializableAdapterFactory.INSTANCE).serializeNulls().disableHtmlEscaping().setPrettyPrinting().create();
        PARSER = new JsonParser();
    }
}
