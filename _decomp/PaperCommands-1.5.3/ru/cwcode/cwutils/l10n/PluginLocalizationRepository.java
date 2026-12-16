// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.l10n;

import java.util.Collections;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import java.util.Iterator;
import java.util.Set;
import ru.cwcode.cwutils.reflection.ReflectionUtils;
import java.util.HashMap;
import java.util.Map;

public class PluginLocalizationRepository implements LocalizationRepository
{
    private static final String DEFAULT_LOCALE = "en";
    Map<String, Map<String, String>> locales;
    Map<String, String> defaultLocale;
    
    public PluginLocalizationRepository(final L10nPlatform l10nPlatform) {
        this.locales = new HashMap<String, Map<String, String>>();
        final Set<String> localePropertiesFiles = ReflectionUtils.findMatchingResources(l10nPlatform.getFile(), x -> x.startsWith("locale/") && x.endsWith("/locale.properties"));
        for (final String localePropertiesFile : localePropertiesFiles) {
            this.loadLocalePropertyFile(l10nPlatform, localePropertiesFile);
        }
        if (this.locales.isEmpty()) {
            l10nPlatform.getLogger().info("No locale properties files were found.");
        }
        else {
            l10nPlatform.getLogger().info("Loaded " + this.locales.size() + " locales.");
        }
    }
    
    private void loadLocalePropertyFile(final L10nPlatform l10nPlatform, final String localePropertiesFile) {
        final Properties properties = new Properties();
        try {
            final InputStream localePropertiesStream = l10nPlatform.getResource(localePropertiesFile);
            if (localePropertiesStream == null) {
                l10nPlatform.getLogger().warn("Could not find locale properties file: " + localePropertiesFile);
                return;
            }
            properties.load(new InputStreamReader(localePropertiesStream, StandardCharsets.UTF_8));
            for (final String languageCode : properties.stringPropertyNames()) {
                this.loadLocale(l10nPlatform, languageCode, properties.getProperty(languageCode));
            }
        }
        catch (final IOException e) {
            l10nPlatform.getLogger().error("Failed to load locale properties file: " + localePropertiesFile);
            e.printStackTrace();
        }
    }
    
    @Override
    public String getEntry(final String locale, final String key) {
        final Map<String, String> localeMap = this.locales.getOrDefault(locale, this.getDefaultLocale());
        final String value = localeMap.get(key);
        if (localeMap == this.getDefaultLocale()) {
            return value;
        }
        if (value == null) {
            return this.getDefaultLocale().get(key);
        }
        return value;
    }
    
    @Override
    public Set<String> getAvailableLocales() {
        return this.locales.keySet();
    }
    
    private Map<String, String> getDefaultLocale() {
        if (this.defaultLocale != null) {
            return this.defaultLocale;
        }
        this.defaultLocale = this.locales.get("en");
        if (this.defaultLocale == null) {
            this.defaultLocale = this.locales.values().stream().findFirst().orElseGet(() -> Collections.EMPTY_MAP);
        }
        return this.defaultLocale;
    }
    
    private void loadLocale(final L10nPlatform l10nPlatform, final String languageCode, final String path) {
        final InputStream localeStream = l10nPlatform.getResource(path);
        if (localeStream == null) {
            l10nPlatform.getLogger().warn("Cannot find locale `" + languageCode + "` at `" + path);
            return;
        }
        final Properties locale = new Properties();
        try {
            locale.load(new InputStreamReader(localeStream, StandardCharsets.UTF_8));
            this.locales.computeIfAbsent(languageCode, k -> new HashMap()).putAll(locale);
            l10nPlatform.getLogger().info("Loaded locale `" + languageCode + "` from `" + path);
        }
        catch (final IOException e) {
            l10nPlatform.getLogger().warn("Cannot load locale `" + languageCode + "`: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
