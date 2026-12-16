// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.locale;

import java.util.HashMap;
import java.util.Map;

public class Language
{
    private String code;
    private Map<String, Country> countries;
    private TranslationBundle translations;
    
    public Language(final String code) {
        this.countries = new HashMap<String, Country>();
        this.code = code;
        this.translations = Translation.loadLocale(this.getCode());
    }
    
    public String translate(final String key, final String country) {
        if (!this.countries.containsKey(country)) {
            this.countries.put(country, new Country(this, country));
        }
        String translated = this.countries.get(country).translate(key);
        if (!translated.equals(key)) {
            return translated;
        }
        if (this.translations != null && this.translations.containsKey(key)) {
            translated = this.translations.getString(key);
        }
        return translated;
    }
    
    public String translate(final String key) {
        String translated = key;
        if (this.translations != null && this.translations.containsKey(key)) {
            translated = this.translations.getString(key);
        }
        return translated;
    }
    
    public String getCode() {
        return this.code;
    }
}
