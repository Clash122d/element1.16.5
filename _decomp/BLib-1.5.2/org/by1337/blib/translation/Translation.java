// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.translation;

import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import java.util.stream.Stream;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import org.by1337.blib.text.MessageFormatter;
import java.util.function.Function;
import java.util.Objects;
import net.kyori.adventure.text.TranslatableComponent;
import org.bukkit.OfflinePlayer;
import net.kyori.adventure.text.Component;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.Gson;
import java.io.Reader;
import java.util.HashMap;
import org.by1337.blib.chat.util.Message;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import java.util.Locale;

public class Translation
{
    @Nullable
    private final Locale useLocale;
    private final Locale defaultLocale;
    private final Map<Locale, Map<String, String>> messages;
    private final Map<String, Map<String, String>> byLanguage;
    private final Message message;
    
    public Translation(@Nullable final Locale useLocale, final Locale defaultLocale, final Map<Locale, Map<String, String>> messages, final Message message) {
        this.useLocale = useLocale;
        this.defaultLocale = defaultLocale;
        this.messages = messages;
        this.message = message;
        this.byLanguage = new HashMap<String, Map<String, String>>();
        messages.forEach((k, v) -> this.byLanguage.put(k.getLanguage(), v));
    }
    
    public void saveDefaults(final Reader reader) {
        final Gson gson = new Gson();
        this.saveDefaults((JsonObject)gson.fromJson(reader, (Class)JsonObject.class));
    }
    
    public void saveDefaults(final JsonObject jsonObject) {
        final JsonObject object = jsonObject.getAsJsonObject("messages");
        for (final Map.Entry<String, JsonElement> key : object.entrySet()) {
            final JsonObject lang = key.getValue().getAsJsonObject();
            for (final Map.Entry<String, JsonElement> locale : lang.entrySet()) {
                final String[] arr = locale.getKey().split("_");
                this.putTranslationIfNotExist(new Locale(arr[0], arr[1]), key.getKey(), locale.getValue().getAsString());
            }
        }
    }
    
    public void putTranslationIfNotExist(@NotNull final Locale locale, @NotNull final String key, @NotNull final String message) {
        if (!this.messages.getOrDefault(locale, Collections.emptyMap()).containsKey(key)) {
            this.putTranslation(locale, key, message);
        }
    }
    
    public void putTranslation(@NotNull final Locale locale, @NotNull final String key, @NotNull final String message) {
        this.messages.computeIfAbsent(locale, k -> new HashMap()).put(key, message);
        this.byLanguage.put(locale.getLanguage(), this.messages.get(locale));
    }
    
    public static Translation fromJson(final Reader reader, final Message message) {
        return (Translation)createGson(message).fromJson(reader, (Class)Translation.class);
    }
    
    public static Gson createGson(final Message message) {
        return new GsonBuilder().registerTypeAdapter((Type)Translation.class, (Object)new TranslationAdapter(message)).create();
    }
    
    @Nullable
    public String translate(final String s, @Nullable final Locale locale) {
        return this.translateByLocale(s, (this.useLocale == null) ? locale : this.useLocale);
    }
    
    @Nullable
    public String translate(final String s) {
        return this.translateByLocale(s, this.useLocale);
    }
    
    @Nullable
    public String translateByLocale(final String s, @Nullable final Locale locale) {
        Map<String, String> map = null;
        if (locale != null) {
            map = this.messages.get(locale);
            if (map == null) {
                map = this.byLanguage.get(locale.getLanguage());
            }
        }
        if (map == null) {
            map = this.messages.get(this.defaultLocale);
        }
        return (map == null) ? s : map.get(s);
    }
    
    @NotNull
    public Component translate(@NotNull final Component component) {
        return this.translate(component, null, null);
    }
    
    @NotNull
    public Component translate(@NotNull final Component component, @Nullable final Locale locale, @Nullable final OfflinePlayer player) {
        Component component2;
        if (component instanceof final TranslatableComponent translatable) {
            final String key = translatable.key();
            final String translation = this.translate(key, locale);
            if (translation != null) {
                final Stream stream = translatable.args().stream();
                final Message message = this.message;
                Objects.requireNonNull(message);
                final Object[] args = stream.map(message::getContent).toArray();
                if (args.length != 0) {
                    component2 = this.message.componentBuilderNoTranslate(MessageFormatter.apply(translation, args), player);
                }
                else {
                    component2 = this.message.componentBuilderNoTranslate(translation, player);
                }
            }
            else {
                component2 = component;
            }
        }
        else {
            component2 = component;
        }
        final List<Component> children = new ArrayList<Component>(component2.children());
        children.replaceAll(c -> this.translate(c, locale, player));
        return component2.children((List)children);
    }
    
    public Locale getUseLocale() {
        return this.useLocale;
    }
    
    public Locale getDefaultLocale() {
        return this.defaultLocale;
    }
    
    public Map<Locale, Map<String, String>> getMessages() {
        return this.messages;
    }
    
    public Map<String, Map<String, String>> getByLanguage() {
        return this.byLanguage;
    }
    
    public Message getMessage() {
        return this.message;
    }
    
    static class TranslationAdapter implements JsonDeserializer<Translation>
    {
        private final Message message;
        
        public TranslationAdapter(final Message message) {
            this.message = message;
        }
        
        public Translation deserialize(final JsonElement jsonElement, final Type type, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject jsonObject = jsonElement.getAsJsonObject();
            final String rawUseLocale = jsonObject.getAsJsonPrimitive("use-locale").getAsString();
            final String rawDefaultLocale = jsonObject.getAsJsonPrimitive("default-locale").getAsString();
            final Type mapType = new TypeToken<Map<String, Map<String, String>>>() {}.getType();
            final Map<String, Map<String, String>> rawMessages = (Map<String, Map<String, String>>)context.deserialize((JsonElement)jsonObject.getAsJsonObject("messages"), mapType);
            Locale useLocale;
            if (!rawUseLocale.equals("auto-detect")) {
                final String[] arr = rawUseLocale.split("_");
                useLocale = new Locale(arr[0], arr[1]);
            }
            else {
                useLocale = null;
            }
            final String[] arr = rawDefaultLocale.split("_");
            final Locale defaultLocale = new Locale(arr[0], arr[1]);
            final Map<Locale, Map<String, String>> messages = new HashMap<Locale, Map<String, String>>();
            rawMessages.forEach((k, v) -> v.forEach((locale, msg) -> {
                final String[] arr2 = locale.split("_");
                final Locale l = new Locale(arr2[0], arr2[1]);
                final Map<String, String> map = (Map<String, String>)messages.getOrDefault(l, new HashMap());
                map.put(k, msg);
                messages.put(l, map);
            }));
            return new Translation(useLocale, defaultLocale, messages, this.message);
        }
    }
}
