// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.platform.facet;

import com.extendedclip.deluxemenus.libs.adventure.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;
import java.util.function.Consumer;
import java.util.List;
import java.util.regex.Matcher;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import java.util.Locale;
import com.extendedclip.deluxemenus.libs.adventure.adventure.translation.TranslationRegistry;
import com.extendedclip.deluxemenus.libs.adventure.adventure.translation.Translator;
import com.extendedclip.deluxemenus.libs.adventure.adventure.translation.GlobalTranslator;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.TranslatableComponent;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.flattener.ComponentFlattener;
import java.util.Collection;
import java.util.regex.Pattern;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class FacetComponentFlattener
{
    private static final Pattern LOCALIZATION_PATTERN;
    
    private FacetComponentFlattener() {
    }
    
    public static <V> ComponentFlattener get(final V instance, final Collection<? extends Translator<V>> candidates) {
        final Translator<V> translator = Facet.of(candidates, instance);
        final ComponentFlattener.Builder flattenerBuilder = ((Buildable<R, ComponentFlattener.Builder>)ComponentFlattener.basic()).toBuilder();
        flattenerBuilder.complexMapper(TranslatableComponent.class, (translatable, consumer) -> {
            final String key = translatable.key();
            GlobalTranslator.translator().sources().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final com.extendedclip.deluxemenus.libs.adventure.adventure.translation.Translator registry = iterator.next();
                if (registry instanceof TranslationRegistry && ((TranslationRegistry)registry).contains(key)) {
                    consumer.accept(GlobalTranslator.render(translatable, Locale.getDefault()));
                    return;
                }
            }
            final String translated = (translator == null) ? key : translator.valueOrDefault(instance, key);
            final Matcher matcher = FacetComponentFlattener.LOCALIZATION_PATTERN.matcher(translated);
            final List<Component> args = translatable.args();
            int argPosition = 0;
            int lastIdx = 0;
            while (matcher.find()) {
                if (lastIdx < matcher.start()) {
                    consumer.accept(Component.text(translated.substring(lastIdx, matcher.start())));
                }
                lastIdx = matcher.end();
                final String argIdx = matcher.group(1);
                if (argIdx != null) {
                    try {
                        final int idx = Integer.parseInt(argIdx) - 1;
                        if (idx < args.size()) {
                            consumer.accept(args.get(idx));
                        }
                        else {
                            continue;
                        }
                    }
                    catch (final NumberFormatException ex) {}
                }
                else {
                    final int idx2 = argPosition++;
                    if (idx2 < args.size()) {
                        consumer.accept(args.get(idx2));
                    }
                    else {
                        continue;
                    }
                }
            }
            if (lastIdx < translated.length()) {
                consumer.accept(Component.text(translated.substring(lastIdx)));
            }
            return;
        });
        return flattenerBuilder.build();
    }
    
    static {
        LOCALIZATION_PATTERN = Pattern.compile("%(?:(\\d+)\\$)?s");
    }
    
    public interface Translator<V> extends Facet<V>
    {
        @NotNull
        String valueOrDefault(@NotNull final V game, @NotNull final String key);
    }
}
