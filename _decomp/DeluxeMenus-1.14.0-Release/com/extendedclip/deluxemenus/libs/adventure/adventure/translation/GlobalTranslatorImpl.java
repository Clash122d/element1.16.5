// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.translation;

import com.extendedclip.deluxemenus.libs.adventure.examination.ExaminableProperty;
import java.util.stream.Stream;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.TranslatableComponent;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.text.MessageFormat;
import com.extendedclip.deluxemenus.libs.adventure.adventure.util.TriState;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.Locale;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.renderer.TranslatableComponentRenderer;
import com.extendedclip.deluxemenus.libs.adventure.adventure.key.Key;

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
    
    @NotNull
    @Override
    public Key name() {
        return GlobalTranslatorImpl.NAME;
    }
    
    @NotNull
    @Override
    public Iterable<? extends Translator> sources() {
        return (Iterable<? extends Translator>)Collections.unmodifiableSet((Set<?>)this.sources);
    }
    
    @Override
    public boolean addSource(@NotNull final Translator source) {
        Objects.requireNonNull(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("GlobalTranslationSource");
        }
        return this.sources.add(source);
    }
    
    @Override
    public boolean removeSource(@NotNull final Translator source) {
        Objects.requireNonNull(source, "source");
        return this.sources.remove(source);
    }
    
    @NotNull
    @Override
    public TriState hasAnyTranslations() {
        if (!this.sources.isEmpty()) {
            return TriState.TRUE;
        }
        return TriState.FALSE;
    }
    
    @Nullable
    @Override
    public MessageFormat translate(@NotNull final String key, @NotNull final Locale locale) {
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
    
    @Nullable
    @Override
    public Component translate(@NotNull final TranslatableComponent component, @NotNull final Locale locale) {
        Objects.requireNonNull(component, "component");
        Objects.requireNonNull(locale, "locale");
        for (final Translator source : this.sources) {
            final Component translation = source.translate(component, locale);
            if (translation != null) {
                return translation;
            }
        }
        return null;
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("sources", this.sources));
    }
    
    static {
        NAME = Key.key("adventure", "global");
        INSTANCE = new GlobalTranslatorImpl();
    }
}
