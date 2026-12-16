// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import com.google.common.io.Files;
import com.google.common.io.FileWriteMode;
import com.google.common.io.Resources;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.Writer;
import java.util.Iterator;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.util.ListResourceBundle;
import java.util.PropertyResourceBundle;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.Reader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import java.util.MissingResourceException;
import com.google.common.collect.Maps;
import java.util.regex.Pattern;
import java.io.File;
import java.util.ResourceBundle;
import java.text.MessageFormat;
import java.util.Map;
import java.util.Locale;

public class Translator
{
    private final Locale defaultLocale;
    private final Map<String, MessageFormat> messageFormatCache;
    private ResourceBundle preferredBundle;
    private final File resourceFile;
    private static ResourceBundle defaultBundle;
    private static Translator instance;
    private static final Pattern JAPANESE_PATTERN;
    private static final String PREFIX = "messages";
    
    private Translator(final File resourceFile, final Locale locale) {
        this.messageFormatCache = Maps.newHashMap();
        this.resourceFile = resourceFile;
        this.defaultLocale = locale;
        try {
            this.preferredBundle = ResourceBundle.getBundle("messages", this.defaultLocale, new FileClassLoader(Translator.class.getClassLoader(), resourceFile));
        }
        catch (final MissingResourceException e) {
            this.preferredBundle = this.getDefaultBundle();
            Messaging.log("No translation for system language (" + this.defaultLocale + "): defaulting to English");
        }
    }
    
    private String format(final String key, final Locale locale, final Object... msg) {
        final String unreplaced = this.translate(key, locale);
        final MessageFormat formatter = this.getFormatter(unreplaced);
        return formatter.format(msg);
    }
    
    private ResourceBundle getBundle(final Locale locale) {
        try {
            final ResourceBundle bundle = ResourceBundle.getBundle("messages", locale, new FileClassLoader(Translator.class.getClassLoader(), this.resourceFile));
            return (bundle == null) ? this.preferredBundle : bundle;
        }
        catch (final MissingResourceException e) {
            return this.preferredBundle;
        }
    }
    
    private ResourceBundle getDefaultBundle() {
        return getDefaultResourceBundle(this.resourceFile, "messages_en.properties");
    }
    
    private MessageFormat getFormatter(final String unreplaced) {
        MessageFormat formatter = this.messageFormatCache.get(unreplaced);
        if (formatter == null) {
            this.messageFormatCache.put(unreplaced, formatter = new MessageFormat(unreplaced));
        }
        return formatter;
    }
    
    private String translate(final String key, final Locale locale) {
        ResourceBundle bundle = this.preferredBundle;
        if (locale != this.defaultLocale) {
            bundle = this.getBundle(locale);
        }
        try {
            return bundle.getString(key);
        }
        catch (final MissingResourceException e) {
            try {
                return this.getDefaultBundle().getString(key);
            }
            catch (final MissingResourceException ex) {
                return "?" + key + "?";
            }
        }
    }
    
    public static String format(final String msg, final Object... objects) {
        final MessageFormat formatter = Translator.instance.getFormatter(msg);
        return formatter.format(objects);
    }
    
    private static Charset getCharset(final String fileName) {
        final Charset charset = (Translator.JAPANESE_PATTERN.matcher(fileName).find() && Charset.isSupported("Shift-JIS")) ? Charset.forName("Shift-JIS") : StandardCharsets.UTF_8;
        return charset;
    }
    
    private static Properties getDefaultBundleProperties() {
        final Properties defaults = new Properties();
        try (final Reader in = new InputStreamReader(Translator.class.getResourceAsStream("/messages_en.properties"), StandardCharsets.UTF_8)) {
            defaults.load(in);
        }
        catch (final IOException ex) {}
        return defaults;
    }
    
    private static ResourceBundle getDefaultResourceBundle(final File resourceDirectory, final String fileName) {
        if (Translator.defaultBundle != null) {
            return Translator.defaultBundle;
        }
        resourceDirectory.mkdirs();
        final File bundleFile = new File(resourceDirectory, fileName);
        if (!bundleFile.exists()) {
            try {
                bundleFile.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        populateDefaults(bundleFile);
        try (final Reader reader = new InputStreamReader(new FileInputStream(bundleFile), getCharset(fileName))) {
            Translator.defaultBundle = new PropertyResourceBundle(reader);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
            Translator.defaultBundle = getFallbackResourceBundle();
        }
        return Translator.defaultBundle;
    }
    
    private static ResourceBundle getFallbackResourceBundle() {
        return new ListResourceBundle() {
            @Override
            protected Object[][] getContents() {
                return new Object[0][0];
            }
        };
    }
    
    private static void populateDefaults(final File bundleFile) {
        final Properties properties = new Properties();
        try (final Reader reader = new InputStreamReader(new FileInputStream(bundleFile), getCharset(bundleFile.getName()))) {
            properties.load(reader);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final Properties defaults = getDefaultBundleProperties();
        for (final Map.Entry<Object, Object> entry : defaults.entrySet()) {
            if (!properties.containsKey(entry.getKey())) {
                properties.put(entry.getKey(), entry.getValue());
            }
        }
        try (final Writer stream = new OutputStreamWriter(new FileOutputStream(bundleFile), getCharset(bundleFile.getName()))) {
            properties.store(stream, "");
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public static void setInstance(final File dataFolder, final Locale preferredLocale) {
        Translator.instance = new Translator(dataFolder, preferredLocale);
    }
    
    public static String translate(final String key, final Locale preferredLocale, final Object... msg) {
        return (msg.length == 0) ? Translator.instance.translate(key, preferredLocale) : Translator.instance.format(key, preferredLocale, msg);
    }
    
    public static String translate(final String key, final Object... msg) {
        return translate(key, Translator.instance.defaultLocale, msg);
    }
    
    static {
        JAPANESE_PATTERN = Pattern.compile(".*?_ja(_jp)?\\.properties", 2);
    }
    
    private static class FileClassLoader extends ClassLoader
    {
        private final File folder;
        
        public FileClassLoader(final ClassLoader classLoader, final File folder) {
            super(classLoader);
            this.folder = folder;
        }
        
        @Override
        public URL getResource(String string) {
            final File file = new File(this.folder, string);
            if (file.exists()) {
                try {
                    return file.toURI().toURL();
                }
                catch (final MalformedURLException ex) {
                    return super.getResource(string);
                }
            }
            string = string.replaceFirst("/", "");
            final URL test = Translator.class.getResource('/' + string);
            if (test != null) {
                return test;
            }
            return super.getResource(string);
        }
        
        @Override
        public InputStream getResourceAsStream(String string) {
            final File file = new File(this.folder, string);
            if (file.exists()) {
                try {
                    return new FileInputStream(file);
                }
                catch (final FileNotFoundException ex) {
                    return super.getResourceAsStream(string);
                }
            }
            string = string.replaceFirst("/", "");
            final InputStream stream = Translator.class.getResourceAsStream('/' + string);
            if (stream != null) {
                new Thread(new SaveResource(this.folder, string)).start();
                return stream;
            }
            return super.getResourceAsStream(string);
        }
    }
    
    private static class SaveResource implements Runnable
    {
        private final String fileName;
        private final File rootFolder;
        
        private SaveResource(final File rootFolder, final String fileName) {
            this.rootFolder = rootFolder;
            this.fileName = fileName;
        }
        
        @Override
        public void run() {
            final File file = new File(this.rootFolder, this.fileName);
            if (file.exists()) {
                return;
            }
            try {
                this.rootFolder.mkdirs();
                final File to = File.createTempFile(this.fileName, null, this.rootFolder);
                to.deleteOnExit();
                Resources.asByteSource(Resources.getResource((Class)Translator.class, '/' + this.fileName)).copyTo(Files.asByteSink(to, new FileWriteMode[0]));
                if (!file.exists()) {
                    to.renameTo(file);
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public interface TranslationProvider
    {
        InputStream createInputStream();
        
        String getName();
    }
}
