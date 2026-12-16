// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.translation;

import net.kyori.adventure.text.Component;
import java.util.Locale;
import net.kyori.adventure.text.renderer.TranslatableComponentRenderer;
import net.kyori.examination.Examinable;

public interface GlobalTranslator extends Translator, Examinable
{
    default GlobalTranslator get() {
        return GlobalTranslatorImpl.INSTANCE;
    }
    
    default TranslatableComponentRenderer<Locale> renderer() {
        return GlobalTranslatorImpl.INSTANCE.renderer;
    }
    
    default Component render(final Component component, final Locale locale) {
        return renderer().render(component, locale);
    }
    
    Iterable<? extends Translator> sources();
    
    boolean addSource(final Translator source);
    
    boolean removeSource(final Translator source);
}
