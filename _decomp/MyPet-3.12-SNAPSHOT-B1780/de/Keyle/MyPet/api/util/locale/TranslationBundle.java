// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.locale;

import java.util.Iterator;
import java.io.IOException;
import java.util.Properties;
import java.io.Reader;
import java.util.HashMap;

public class TranslationBundle
{
    HashMap<String, String> translations;
    
    public TranslationBundle() {
        this.translations = new HashMap<String, String>();
    }
    
    public TranslationBundle(final Reader reader) {
        this.translations = new HashMap<String, String>();
        this.load(reader);
    }
    
    public void load(final Reader reader) {
        final Properties properties = new Properties();
        try {
            properties.load(reader);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        for (final Object o : properties.keySet()) {
            this.translations.put(o.toString().toLowerCase(), properties.get(o).toString());
        }
    }
    
    public boolean containsKey(final String key) {
        return this.translations.containsKey(key.toLowerCase());
    }
    
    public String getString(final String key) {
        return this.translations.get(key.toLowerCase());
    }
}
