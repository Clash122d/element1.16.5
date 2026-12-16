// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.translation;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Iterator;
import java.text.MessageFormat;
import java.util.Objects;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.Locale;
import net.kyori.adventure.text.renderer.TranslatableComponentRenderer;
import net.kyori.adventure.key.Key;

final class GlobalTranslatorImpl implements GlobalTranslator
{
    private static final Key NAME;
    static final GlobalTranslatorImpl INSTANCE;
    final TranslatableComponentRenderer<Locale> renderer;
    private final Set<Translator> sources;
    
    private GlobalTranslatorImpl() {
        this.renderer = TranslatableComponentRenderer.usingTranslationSource(this);
        this.sources = Collections.newSetFromMap(new ConcurrentHashMap<Translator, Boolean>());
    }
    
    @Override
    public Key name() {
        return GlobalTranslatorImpl.NAME;
    }
    
    @Override
    public Iterable<? extends Translator> sources() {
        return (Iterable<? extends Translator>)Collections.unmodifiableSet((Set<?>)this.sources);
    }
    
    @Override
    public boolean addSource(final Translator source) {
        Objects.requireNonNull(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("GlobalTranslationSource");
        }
        return this.sources.add(source);
    }
    
    @Override
    public boolean removeSource(final Translator source) {
        Objects.requireNonNull(source, "source");
        return this.sources.remove(source);
    }
    
    @Override
    public MessageFormat translate(final String key, final Locale locale) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(locale, "locale");
        for (final Translator source : this.sources) {
            final MessageFormat translation = source.translate(key, locale);
            if (translation != null) {
                return translation;
            }
        }
        return null;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("sources", this.sources));
    }
    
    static {
        NAME = Key.key("adventure", "global");
        INSTANCE = new GlobalTranslatorImpl();
    }
}
