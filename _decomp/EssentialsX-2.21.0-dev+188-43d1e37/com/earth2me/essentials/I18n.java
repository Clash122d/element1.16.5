// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.io.IOException;
import java.net.URLConnection;
import java.io.Reader;
import java.util.PropertyResourceBundle;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import java.util.Enumeration;
import java.util.concurrent.Executors;
import java.util.Date;
import java.util.function.Function;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.logging.Level;
import java.util.MissingResourceException;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.text.MessageFormat;
import java.util.List;
import java.util.Map;
import net.ess3.api.IEssentials;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import net.ess3.api.II18n;

public class I18n implements II18n
{
    private static final String MESSAGES = "messages";
    private static final Pattern NODOUBLEMARK;
    private static final ExecutorService BUNDLE_LOADER_EXECUTOR;
    private static final ResourceBundle NULL_BUNDLE;
    private static I18n instance;
    private final transient Locale defaultLocale;
    private final transient ResourceBundle defaultBundle;
    private final transient IEssentials ess;
    private transient Locale currentLocale;
    private final transient Map<Locale, ResourceBundle> loadedBundles;
    private final transient List<Locale> loadingBundles;
    private transient ResourceBundle localeBundle;
    private final transient Map<Locale, Map<String, MessageFormat>> messageFormatCache;
    
    public I18n(final IEssentials ess) {
        this.defaultLocale = Locale.getDefault();
        this.currentLocale = this.defaultLocale;
        this.loadedBundles = new ConcurrentHashMap<Locale, ResourceBundle>();
        this.loadingBundles = new ArrayList<Locale>();
        this.messageFormatCache = new HashMap<Locale, Map<String, MessageFormat>>();
        this.ess = ess;
        this.defaultBundle = ResourceBundle.getBundle("messages", Locale.ENGLISH, new UTF8PropertiesControl());
        this.localeBundle = this.defaultBundle;
    }
    
    public static String tlLiteral(final String tlKey, final Object... objects) {
        if (I18n.instance == null) {
            return "";
        }
        return tlLocale(I18n.instance.currentLocale, tlKey, objects);
    }
    
    public static String tlLocale(final Locale locale, final String tlKey, final Object... objects) {
        if (I18n.instance == null) {
            return "";
        }
        if (objects.length == 0) {
            return I18n.NODOUBLEMARK.matcher(I18n.instance.translate(locale, tlKey)).replaceAll("'");
        }
        return I18n.instance.format(tlKey, objects);
    }
    
    public static String capitalCase(final String input) {
        return (input == null || input.isEmpty()) ? input : (input.toUpperCase(Locale.ENGLISH).charAt(0) + input.toLowerCase(Locale.ENGLISH).substring(1));
    }
    
    public void onEnable() {
        I18n.instance = this;
    }
    
    public void onDisable() {
        I18n.instance = null;
    }
    
    @Override
    public Locale getCurrentLocale() {
        return this.currentLocale;
    }
    
    private ResourceBundle getBundle(final Locale locale) {
        if (this.loadedBundles.containsKey(locale)) {
            return this.loadedBundles.get(locale);
        }
        synchronized (this.loadingBundles) {
            if (!this.loadingBundles.contains(locale)) {
                this.loadingBundles.add(locale);
                I18n.BUNDLE_LOADER_EXECUTOR.submit(() -> {
                    ResourceBundle bundle;
                    try {
                        bundle = ResourceBundle.getBundle("messages", locale, new FileResClassLoader(I18n.class.getClassLoader(), this.ess), new UTF8PropertiesControl());
                    }
                    catch (final MissingResourceException ex) {
                        try {
                            bundle = ResourceBundle.getBundle("messages", locale, new UTF8PropertiesControl());
                        }
                        catch (final MissingResourceException ex2) {
                            bundle = I18n.NULL_BUNDLE;
                        }
                    }
                    this.loadedBundles.put(locale, bundle);
                    synchronized (this.loadingBundles) {
                        this.loadingBundles.remove(locale);
                    }
                    return;
                });
            }
        }
        return this.defaultBundle;
    }
    
    private String translate(final Locale locale, final String string) {
        try {
            try {
                return this.getBundle(locale).getString(string);
            }
            catch (final MissingResourceException ex) {
                return this.localeBundle.getString(string);
            }
        }
        catch (final MissingResourceException ex) {
            if (this.ess != null && this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.WARNING, String.format("Missing translation key \"%s\" in translation file %s", ex.getKey(), this.localeBundle.getLocale().toString()), ex);
            }
            return this.defaultBundle.getString(string);
        }
    }
    
    private String format(final String string, final Object... objects) {
        return this.format(this.currentLocale, string, objects);
    }
    
    private String format(final Locale locale, final String string, final Object... objects) {
        String format = this.translate(locale, string);
        MessageFormat messageFormat = (MessageFormat)this.messageFormatCache.computeIfAbsent(locale, l -> new HashMap()).get(format);
        if (messageFormat == null) {
            try {
                messageFormat = new MessageFormat(format);
            }
            catch (final IllegalArgumentException e) {
                this.ess.getLogger().log(Level.SEVERE, "Invalid Translation key for '" + string + "': " + e.getMessage());
                format = format.replaceAll("\\{(\\D*?)}", "\\[$1\\]");
                messageFormat = new MessageFormat(format);
            }
            this.messageFormatCache.get(locale).put(format, messageFormat);
        }
        final Object[] processedArgs = mutateArgs(objects, arg -> {
            if (arg instanceof AdventureUtil.ParsedPlaceholder) {
                return arg.toString();
            }
            else {
                return AdventureUtil.legacyToMini(AdventureUtil.miniMessage().escapeTags(arg.toString()));
            }
        });
        return messageFormat.format(processedArgs).replace(' ', ' ');
    }
    
    public static Object[] mutateArgs(final Object[] objects, final Function<Object, String> mutator) {
        final Object[] args = new Object[objects.length];
        for (int i = 0; i < objects.length; ++i) {
            final Object object = objects[i];
            if (object instanceof Number || object instanceof Date || object == null) {
                args[i] = object;
            }
            else {
                args[i] = mutator.apply(object);
            }
        }
        return args;
    }
    
    public void updateLocale(final String loc) {
        if (loc != null && !loc.isEmpty()) {
            this.currentLocale = getLocale(loc);
        }
        ResourceBundle.clearCache();
        this.loadedBundles.clear();
        this.messageFormatCache.clear();
        this.ess.getLogger().log(Level.INFO, String.format("Using locale %s", this.currentLocale.toString()));
        try {
            this.localeBundle = ResourceBundle.getBundle("messages", this.currentLocale, new UTF8PropertiesControl());
        }
        catch (final MissingResourceException ex) {
            this.localeBundle = I18n.NULL_BUNDLE;
        }
    }
    
    public static Locale getLocale(final String loc) {
        if (loc == null || loc.isEmpty()) {
            return I18n.instance.currentLocale;
        }
        final String[] parts = loc.split("[_.]");
        if (parts.length == 1) {
            return new Locale(parts[0]);
        }
        if (parts.length == 2) {
            return new Locale(parts[0], parts[1]);
        }
        if (parts.length == 3) {
            return new Locale(parts[0], parts[1], parts[2]);
        }
        return I18n.instance.currentLocale;
    }
    
    static {
        NODOUBLEMARK = Pattern.compile("''");
        BUNDLE_LOADER_EXECUTOR = Executors.newFixedThreadPool(2);
        NULL_BUNDLE = new ResourceBundle() {
            @Override
            public Enumeration<String> getKeys() {
                return null;
            }
            
            @Override
            protected Object handleGetObject(@NotNull final String key) {
                return null;
            }
        };
    }
    
    private static class FileResClassLoader extends ClassLoader
    {
        private final transient File messagesFolder;
        
        FileResClassLoader(final ClassLoader classLoader, final IEssentials ess) {
            super(classLoader);
            (this.messagesFolder = new File(ess.getDataFolder(), "messages")).mkdirs();
        }
        
        @Override
        public URL getResource(final String string) {
            final File file = new File(this.messagesFolder, string);
            if (file.exists()) {
                try {
                    return file.toURI().toURL();
                }
                catch (final MalformedURLException ex) {}
            }
            return null;
        }
        
        @Override
        public InputStream getResourceAsStream(final String string) {
            final File file = new File(this.messagesFolder, string);
            if (file.exists()) {
                try {
                    return new FileInputStream(file);
                }
                catch (final FileNotFoundException ex) {}
            }
            return null;
        }
    }
    
    private static class UTF8PropertiesControl extends ResourceBundle.Control
    {
        @Override
        public ResourceBundle newBundle(final String baseName, final Locale locale, final String format, final ClassLoader loader, final boolean reload) throws IOException {
            final String resourceName = this.toResourceName(this.toBundleName(baseName, locale), "properties");
            ResourceBundle bundle = null;
            InputStream stream = null;
            if (reload) {
                final URL url = loader.getResource(resourceName);
                if (url != null) {
                    final URLConnection connection = url.openConnection();
                    if (connection != null) {
                        connection.setUseCaches(false);
                        stream = connection.getInputStream();
                    }
                }
            }
            else {
                stream = loader.getResourceAsStream(resourceName);
            }
            if (stream != null) {
                try {
                    bundle = new PropertyResourceBundle(new InputStreamReader(stream, StandardCharsets.UTF_8));
                }
                finally {
                    stream.close();
                }
            }
            return bundle;
        }
        
        @Override
        public Locale getFallbackLocale(final String baseName, final Locale locale) {
            if (baseName == null || locale == null) {
                throw new NullPointerException();
            }
            return null;
        }
    }
}
