// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import com.viaversion.viaversion.libs.mcstructs.text.components.KeybindComponent;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.AHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.EntityHoverEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.hover.impl.TextHoverEvent;
import java.util.function.Consumer;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import java.util.List;
import java.util.regex.Matcher;
import java.util.ArrayList;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import java.util.regex.Pattern;
import java.util.Iterator;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEventAction;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class TextUtils
{
    private static final String URL_PATTERN = "(?:https?://)?[\\w._-]+\\.\\w{2,}(?:/\\S*)?";
    
    public static ATextComponent makeURLsClickable(final ATextComponent component) {
        return replace(component, "(?:https?://)?[\\w._-]+\\.\\w{2,}(?:/\\S*)?", comp -> {
            comp.getStyle().setClickEvent(new ClickEvent(ClickEventAction.OPEN_URL, comp.asSingleString()));
            return comp;
        });
    }
    
    public static ATextComponent replace(final ATextComponent component, final Function<ATextComponent, ATextComponent> replaceFunction) {
        ATextComponent out = component.shallowCopy();
        out = replaceFunction.apply(out);
        if (out instanceof TranslationComponent) {
            final Object[] args = ((TranslationComponent)out).getArgs();
            for (int i = 0; i < args.length; ++i) {
                if (args[i] instanceof ATextComponent) {
                    args[i] = replace((ATextComponent)args[i], replaceFunction);
                }
            }
        }
        for (final ATextComponent sibling : component.getSiblings()) {
            out.append(replace(sibling, replaceFunction));
        }
        return out;
    }
    
    public static ATextComponent replace(final ATextComponent component, final String searchRegex, final Function<ATextComponent, ATextComponent> replaceFunction) {
        final Pattern pattern = Pattern.compile(searchRegex);
        ATextComponent out;
        if (component instanceof StringComponent) {
            final String text = component.asSingleString();
            final Matcher matcher = pattern.matcher(text);
            final List<ATextComponent> parts = new ArrayList<ATextComponent>();
            int last = 0;
            while (matcher.find()) {
                final int start = matcher.start();
                final String match = matcher.group();
                if (start > last) {
                    parts.add(new StringComponent(text.substring(last, start)).setStyle(component.getStyle().copy()));
                }
                final ATextComponent replace = replaceFunction.apply(new StringComponent(match).setStyle(component.getStyle().copy()));
                if (replace != null) {
                    parts.add(replace);
                }
                last = matcher.end();
            }
            if (last < text.length()) {
                parts.add(new StringComponent(text.substring(last)).setStyle(component.getStyle().copy()));
            }
            if (parts.size() > 1) {
                out = new StringComponent("");
                for (final ATextComponent part : parts) {
                    out.append(part);
                }
            }
            else if (parts.size() == 1) {
                out = parts.get(0).shallowCopy();
            }
            else {
                out = component.shallowCopy();
            }
        }
        else {
            out = component.shallowCopy();
        }
        for (final ATextComponent sibling : component.getSiblings()) {
            final ATextComponent replace2 = replace(sibling, searchRegex, replaceFunction);
            out.append(replace2);
        }
        return out;
    }
    
    public static ATextComponent replaceRGBColors(final ATextComponent component) {
        final ATextComponent out = component.copy();
        out.forEach(comp -> {
            if (comp.getStyle().getColor() != null && comp.getStyle().getColor().isRGBColor()) {
                comp.getStyle().setFormatting(TextFormatting.getClosestFormattingColor(comp.getStyle().getColor().getRgbValue()));
            }
            return;
        });
        return out;
    }
    
    public static ATextComponent join(final ATextComponent separator, final ATextComponent... components) {
        if (components.length == 0) {
            return new StringComponent("");
        }
        if (components.length == 1) {
            return components[0].copy();
        }
        ATextComponent out = null;
        for (final ATextComponent component : components) {
            if (out == null) {
                out = new StringComponent("").append(component.copy());
            }
            else {
                out.append(separator.copy()).append(component.copy());
            }
        }
        return out;
    }
    
    public static void iterateAll(final ATextComponent component, final Consumer<ATextComponent> consumer) {
        consumer.accept(component);
        if (component instanceof TranslationComponent) {
            final TranslationComponent translationComponent = (TranslationComponent)component;
            for (final Object arg : translationComponent.getArgs()) {
                if (arg instanceof ATextComponent) {
                    iterateAll((ATextComponent)arg, consumer);
                }
            }
        }
        if (component.getStyle().getHoverEvent() != null) {
            final AHoverEvent hoverEvent = component.getStyle().getHoverEvent();
            if (hoverEvent instanceof TextHoverEvent) {
                iterateAll(((TextHoverEvent)hoverEvent).getText(), consumer);
            }
            else if (hoverEvent instanceof EntityHoverEvent) {
                final ATextComponent name = ((EntityHoverEvent)hoverEvent).getName();
                if (name != null) {
                    iterateAll(name, consumer);
                }
            }
        }
        for (final ATextComponent sibling : component.getSiblings()) {
            iterateAll(sibling, consumer);
        }
    }
    
    public static void setTranslator(final ATextComponent component, @Nullable final Function<String, String> translator) {
        setTranslator(component, translator, translator);
    }
    
    public static void setTranslator(final ATextComponent component, @Nullable final Function<String, String> textTranslator, @Nullable final Function<String, String> keyTranslator) {
        iterateAll(component, comp -> {
            if (comp instanceof TranslationComponent) {
                final TranslationComponent translationComponent = (TranslationComponent)comp;
                translationComponent.setTranslator(textTranslator);
            }
            else if (comp instanceof KeybindComponent) {
                final KeybindComponent keybindComponent = (KeybindComponent)comp;
                keybindComponent.setTranslator(keyTranslator);
            }
        });
    }
    
    public static ATextComponent[] split(final ATextComponent component, final String split, final boolean resolveTranslations) {
        final ATextComponent rootCopy = component.copy();
        rootCopy.applyParentStyle();
        final List<ATextComponent> components = new ArrayList<ATextComponent>();
        final List<ATextComponent> current = new ArrayList<ATextComponent>();
        final Runnable addCurrent = () -> {
            final boolean wasEmpty = current.isEmpty();
            current.removeIf(comp -> comp instanceof StringComponent && comp.asSingleString().isEmpty());
            if (current.size() == 1) {
                components.add(current.get(0));
            }
            else if (!wasEmpty) {
                final ATextComponent part = new StringComponent("");
                current.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final ATextComponent textComponent = iterator.next();
                    part.append(textComponent);
                }
                components.add(part);
            }
            current.clear();
            return;
        };
        rootCopy.forEach(comp -> {
            if (comp instanceof StringComponent || (comp instanceof TranslationComponent && resolveTranslations)) {
                final String text = comp.asSingleString();
                if (text.contains(split)) {
                    final String[] parts = text.split(split, -1);
                    for (int i = 0; i < parts.length; ++i) {
                        final String part2 = parts[i];
                        final ATextComponent partComp = new StringComponent(part2).setStyle(comp.getStyle().copy());
                        current.add(partComp);
                        if (i != parts.length - 1) {
                            addCurrent.run();
                        }
                    }
                }
                else {
                    current.add(comp.shallowCopy());
                }
            }
            else {
                current.add(comp.shallowCopy());
            }
            return;
        });
        addCurrent.run();
        return components.toArray(new ATextComponent[0]);
    }
}
