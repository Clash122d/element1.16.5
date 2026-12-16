// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.locale;

public class Country
{
    private Language language;
    private String code;
    private TranslationBundle translations;
    
    public Country(final Language language, final String code) {
        this.language = language;
        this.code = code;
        this.translations = Translation.loadLocale(language.getCode() + "_" + this.getCode());
    }
    
    public String translate(final String key) {
        if (this.translations.containsKey(key)) {
            return this.translations.getString(key);
        }
        return key;
    }
    
    public Language getLanguage() {
        return this.language;
    }
    
    public String getCode() {
        return this.code;
    }
}
