// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared.lang;

import java.util.Enumeration;
import java.net.MalformedURLException;
import java.net.URLClassLoader;
import java.net.URL;
import java.io.File;
import java.util.ResourceBundle;
import java.util.HashMap;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import java.util.Map;
import java.util.Locale;

public class LangManager
{
    public Locale locale;
    public Map convertedStrings;
    ChatFilter chatFilter;
    private Locale SpanishLocale;
    private Locale PolishLocale;
    private Locale DanishLocale;
    
    public LangManager(final ChatFilter instance) {
        this.convertedStrings = new HashMap();
        this.SpanishLocale = new Locale("es");
        this.PolishLocale = new Locale("pl");
        this.DanishLocale = new Locale("da");
        this.chatFilter = instance;
    }
    
    public String mapToString(final String s) {
        return this.convertedStrings.get(s).toString();
    }
    
    public String stringArrayToString(final String[] strArr) {
        final StringBuilder sb = new StringBuilder();
        String prefix = "";
        for (final String str : strArr) {
            if (strArr.length > 1) {
                sb.append(prefix);
                prefix = ", ";
                sb.append(str.replace(" ", ""));
            }
            else {
                sb.append(str.replace(" ", ""));
            }
        }
        return sb.toString();
    }
    
    public ResourceBundle fromClassLoader() throws MalformedURLException {
        final String bundleName = "messages";
        final File file = new File(this.chatFilter.getDataFolder().getAbsolutePath());
        final URL[] urls = { file.toURI().toURL() };
        final ClassLoader loader = new URLClassLoader(urls);
        return ResourceBundle.getBundle(bundleName, this.locale, loader);
    }
    
    public void loadLang() throws MalformedURLException {
        this.setupLanguageFiles();
        final ResourceBundle resource = this.fromClassLoader();
        this.convertedStrings = this.convertResourceBundleToMap(resource);
    }
    
    Map<String, String> convertResourceBundleToMap(final ResourceBundle resource) {
        final Map<String, String> map = new HashMap<String, String>();
        final Enumeration<String> keys = resource.getKeys();
        while (keys.hasMoreElements()) {
            final String key = keys.nextElement();
            map.put(key, resource.getString(key));
        }
        return map;
    }
    
    private void setupLanguageFiles() {
        final String lang = this.chatFilter.getConfig().getString("locale");
        assert lang != null;
        final File lang_enFile = new File(this.chatFilter.getDataFolder().getAbsolutePath(), "messages_en.properties");
        final String s = lang;
        switch (s) {
            case "en": {
                this.locale = Locale.ENGLISH;
                if (!lang_enFile.exists()) {
                    this.chatFilter.saveResource("messages_en.properties", false);
                    break;
                }
                break;
            }
            case "zh": {
                this.locale = Locale.CHINESE;
                final File lang_cnFile = new File(this.chatFilter.getDataFolder().getAbsolutePath(), "messages_zh.properties");
                if (!lang_cnFile.exists()) {
                    this.chatFilter.saveResource("messages_zh.properties", false);
                    break;
                }
                break;
            }
            case "es": {
                this.locale = this.SpanishLocale;
                final File lang_esFile = new File(this.chatFilter.getDataFolder().getAbsolutePath(), "messages_es.properties");
                if (!lang_esFile.exists()) {
                    this.chatFilter.saveResource("messages_es.properties", false);
                    break;
                }
                break;
            }
            case "pl": {
                this.locale = this.PolishLocale;
                final File lang_plFile = new File(this.chatFilter.getDataFolder().getAbsolutePath(), "messages_pl.properties");
                if (!lang_plFile.exists()) {
                    this.chatFilter.saveResource("messages_pl.properties", false);
                }
            }
            case "da": {
                this.locale = this.DanishLocale;
                final File lang_daFile = new File(this.chatFilter.getDataFolder().getAbsolutePath(), "messages_da.properties");
                if (!lang_daFile.exists()) {
                    this.chatFilter.saveResource("messages_da.properties", false);
                    break;
                }
                break;
            }
            default: {
                this.locale = Locale.ENGLISH;
                if (!lang_enFile.exists()) {
                    this.chatFilter.saveResource("messages_en.properties", false);
                    break;
                }
                break;
            }
        }
    }
}
