// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.translation;

import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.util.function.Function;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ResourceBundle;
import java.io.Reader;
import java.util.PropertyResourceBundle;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Set;
import java.util.Map;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.Objects;
import net.kyori.adventure.key.Key;
import java.util.regex.Pattern;

public interface TranslationRegistry extends Translator
{
    public static final Pattern SINGLE_QUOTE_PATTERN = Pattern.compile("'");
    
    default TranslationRegistry create(final Key name) {
        return new TranslationRegistryImpl(Objects.requireNonNull(name, "name"));
    }
    
    boolean contains(final String key);
    
    MessageFormat translate(final String key, final Locale locale);
    
    void defaultLocale(final Locale locale);
    
    void register(final String key, final Locale locale, final MessageFormat format);
    
    default void registerAll(final Locale locale, final Map<String, MessageFormat> formats) {
        final Set<String> keySet = formats.keySet();
        Objects.requireNonNull(formats);
        this.registerAll(locale, keySet, formats::get);
    }
    
    default void registerAll(final Locale locale, final Path path, final boolean escapeSingleQuotes) {
        try (final BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            this.registerAll(locale, new PropertyResourceBundle(reader), escapeSingleQuotes);
        }
        catch (final IOException ex) {}
    }
    
    default void registerAll(final Locale locale, final ResourceBundle bundle, final boolean escapeSingleQuotes) {
        this.registerAll(locale, bundle.keySet(), key -> {
            final String format = bundle.getString(key);
            new MessageFormat(escapeSingleQuotes ? TranslationRegistry.SINGLE_QUOTE_PATTERN.matcher(format).replaceAll("''") : format, locale);
            return;
        });
    }
    
    default void registerAll(final Locale locale, final Set<String> keys, final Function<String, MessageFormat> function) {
        List<IllegalArgumentException> errors = null;
        for (final String key : keys) {
            try {
                this.register(key, locale, function.apply(key));
            }
            catch (final IllegalArgumentException e) {
                if (errors == null) {
                    errors = new LinkedList<IllegalArgumentException>();
                }
                errors.add(e);
            }
        }
        if (errors != null) {
            final int size = errors.size();
            if (size == 1) {
                throw errors.get(0);
            }
            if (size > 1) {
                throw new IllegalArgumentException(String.format("Invalid key (and %d more)", size - 1), errors.get(0));
            }
        }
    }
    
    void unregister(final String key);
}
