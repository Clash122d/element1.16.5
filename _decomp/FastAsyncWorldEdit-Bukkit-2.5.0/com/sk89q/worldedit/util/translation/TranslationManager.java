// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.translation;

import com.google.gson.reflect.TypeToken;
import com.google.gson.GsonBuilder;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.nio.file.Path;
import java.net.URL;
import java.nio.file.OpenOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Optional;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import java.util.function.Function;
import java.util.stream.Collectors;
import com.google.common.collect.Maps;
import com.sk89q.worldedit.util.io.file.ArchiveUnpacker;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.text.MessageFormat;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import com.sk89q.worldedit.util.io.ResourceLoader;
import com.sk89q.worldedit.util.formatting.text.renderer.TranslatableComponentRenderer;
import java.util.Locale;
import java.util.Map;
import java.lang.reflect.Type;
import com.google.gson.Gson;

public class TranslationManager
{
    private static final Gson gson;
    private static final Type STRING_MAP_TYPE;
    private final Map<Locale, Map<String, String>> translationMap;
    private final TranslatableComponentRenderer<Locale> friendlyComponentRenderer;
    private Locale defaultLocale;
    private final ResourceLoader resourceLoader;
    private final Set<Locale> checkedLocales;
    
    public static String makeTranslationKey(final String type, final String id) {
        final String[] parts = id.split(":", 2);
        return type + "." + parts[0] + "." + parts[1].replace('/', '.');
    }
    
    public TranslationManager(final ResourceLoader resourceLoader) {
        this.translationMap = new ConcurrentHashMap<Locale, Map<String, String>>();
        this.friendlyComponentRenderer = TranslatableComponentRenderer.from((locale, key) -> {
            final String translation = this.getTranslationMap(locale).get(key);
            if (translation == null) {
                return null;
            }
            else {
                return new MessageFormat(translation, locale);
            }
        });
        this.defaultLocale = Locale.ENGLISH;
        this.checkedLocales = new HashSet<Locale>();
        Preconditions.checkNotNull((Object)resourceLoader);
        this.resourceLoader = resourceLoader;
    }
    
    public TranslationManager(final ArchiveUnpacker archiveUnpacker, final ResourceLoader resourceLoader) {
        this(resourceLoader);
    }
    
    public void setDefaultLocale(final Locale defaultLocale) {
        this.defaultLocale = defaultLocale;
    }
    
    private Map<String, String> filterTranslations(final Map<String, String> translations) {
        return translations.entrySet().stream().filter(e -> !e.getValue().isEmpty()).map(e -> Maps.immutableEntry((Object)e.getKey(), (Object)e.getValue().replace("'", "''"))).collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, (Function<? super Object, ? extends String>)Map.Entry::getValue));
    }
    
    private Map<String, String> parseTranslationFile(final InputStream inputStream) throws IOException {
        try (final Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            return this.filterTranslations((Map<String, String>)TranslationManager.gson.fromJson(reader, TranslationManager.STRING_MAP_TYPE));
        }
    }
    
    private Optional<Map<String, String>> loadTranslationFile(final String filename) {
        Map<String, String> baseTranslations = new ConcurrentHashMap<String, String>();
        try {
            final URL resource = this.resourceLoader.getRootResource("lang/" + filename);
            if (resource != null) {
                try (final InputStream stream = resource.openStream()) {
                    baseTranslations = this.parseTranslationFile(stream);
                }
            }
        }
        catch (final IOException ex) {}
        final Path localFile = this.resourceLoader.getLocalResource("lang/" + filename);
        if (Files.exists(localFile, new LinkOption[0])) {
            try (final InputStream stream = Files.newInputStream(localFile, new OpenOption[0])) {
                baseTranslations.putAll(this.parseTranslationFile(stream));
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        return (baseTranslations.size() == 0) ? Optional.empty() : Optional.of(baseTranslations);
    }
    
    private boolean tryLoadTranslations(final Locale locale) {
        if (this.checkedLocales.contains(locale)) {
            return false;
        }
        this.checkedLocales.add(locale);
        final Map<String, String> baseTranslations = new ConcurrentHashMap<String, String>();
        if (!locale.equals(this.defaultLocale)) {
            baseTranslations.putAll(this.getTranslationMap(this.defaultLocale));
        }
        Optional<Map<String, String>> langData = Optional.empty();
        if (!locale.getCountry().isEmpty()) {
            langData = this.loadTranslationFile(locale.getLanguage() + "-" + locale.getCountry() + "/strings.json");
        }
        if (!langData.isPresent()) {
            langData = this.loadTranslationFile(locale.getLanguage() + "/strings.json");
        }
        if (langData.isPresent()) {
            baseTranslations.putAll(langData.get());
            this.translationMap.put(locale, baseTranslations);
            return true;
        }
        if (locale.equals(this.defaultLocale)) {
            this.translationMap.put(Locale.ENGLISH, this.loadTranslationFile("strings.json").orElseThrow(() -> new RuntimeException("Failed to load WorldEdit strings!")));
            return true;
        }
        return false;
    }
    
    public Map<String, String> getTranslationMap(final Locale locale) {
        Map<String, String> translations = this.translationMap.get(locale);
        if (translations == null) {
            if (this.tryLoadTranslations(locale)) {
                return this.getTranslationMap(locale);
            }
            if (!locale.equals(this.defaultLocale)) {
                translations = this.getTranslationMap(this.defaultLocale);
            }
        }
        return translations;
    }
    
    public Component convertText(final Component component, final Locale locale) {
        return this.friendlyComponentRenderer.render(component, locale);
    }
    
    public Locale getDefaultLocale() {
        return this.defaultLocale;
    }
    
    static {
        gson = new GsonBuilder().create();
        STRING_MAP_TYPE = new TypeToken<Map<String, String>>() {}.getType();
    }
}
