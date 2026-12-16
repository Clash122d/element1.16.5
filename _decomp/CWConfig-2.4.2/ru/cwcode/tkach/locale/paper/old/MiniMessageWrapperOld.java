// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old;

import net.kyori.adventure.text.serializer.ComponentSerializer;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.tkach.locale.Utils;
import ru.cwcode.tkach.locale.Placeholders;
import net.kyori.adventure.text.format.TextDecoration;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.cwcode.tkach.locale.wrapper.adventure.MiniMessageWrapper;

public class MiniMessageWrapperOld implements MiniMessageWrapper
{
    private static final MiniMessage mm;
    
    @Override
    public String serialize(final Component component) {
        return ((ComponentSerializer<Component, O, String>)MiniMessageWrapperOld.mm).serialize(component);
    }
    
    @Override
    public List<String> serialize(final Component... component) {
        final List<String> strings = new ArrayList<String>();
        for (final Component c : component) {
            strings.add(((ComponentSerializer<Component, O, String>)MiniMessageWrapperOld.mm).serialize(c));
        }
        return strings;
    }
    
    @Override
    public List<String> serialize(final List<Component> components) {
        final List<String> strings = new ArrayList<String>();
        for (final Component c : components) {
            strings.add(((ComponentSerializer<Component, O, String>)MiniMessageWrapperOld.mm).serialize(c));
        }
        return strings;
    }
    
    @Override
    public List<Component> deserialize(final List<String> strings) {
        if (strings == null) {
            return null;
        }
        final List<Component> components = new ArrayList<Component>();
        for (final String s : strings) {
            components.add(((ComponentSerializer<I, Component, String>)MiniMessageWrapperOld.mm).deserialize(this.replaceSection(s)));
        }
        return components;
    }
    
    @Override
    public List<Component> deserialize(final String... string) {
        final List<Component> components = new ArrayList<Component>();
        for (final String s : string) {
            components.add(((ComponentSerializer<I, Component, String>)MiniMessageWrapperOld.mm).deserialize(this.replaceSection(s)));
        }
        return components;
    }
    
    @Override
    public Component deserialize(final String string) {
        if (string == null) {
            return null;
        }
        return ((ComponentSerializer<I, Component, String>)MiniMessageWrapperOld.mm).deserialize(this.replaceSection(string));
    }
    
    @Override
    public Component deserialize(final String string, final boolean disableItalic) {
        if (string == null) {
            return null;
        }
        final Component deserialized = ((ComponentSerializer<I, Component, String>)MiniMessageWrapperOld.mm).deserialize(this.replaceSection(string));
        if (disableItalic) {
            return deserialized.decoration(TextDecoration.ITALIC, false);
        }
        return deserialized;
    }
    
    @Override
    public Component deserialize(final String string, final Placeholders placeholders) {
        if (string == null) {
            return null;
        }
        return MiniMessageWrapperOld.mm.parse(this.replaceSection(string), placeholders.getResolvers());
    }
    
    @Override
    public Component deserialize(final String string, final Placeholders placeholders, final boolean disableItalic) {
        if (string == null) {
            return null;
        }
        final Component deserialized = MiniMessageWrapperOld.mm.parse(this.replaceSection(string), placeholders.getResolvers());
        if (disableItalic) {
            return deserialized.decoration(TextDecoration.ITALIC, false);
        }
        return deserialized;
    }
    
    @Override
    public List<Component> deserialize(List<String> strings, final Placeholders placeholders, final boolean disableItalic) {
        if (strings == null) {
            return null;
        }
        strings = Utils.replaceMultilinePlaceholders(strings, placeholders);
        final List<Component> components = new ArrayList<Component>();
        final TextDecoration italicDecoration = TextDecoration.ITALIC;
        for (final String s : strings) {
            Component deserialized = MiniMessageWrapperOld.mm.parse(this.replaceSection(s), placeholders.getResolvers());
            if (disableItalic) {
                deserialized = deserialized.decoration(italicDecoration, false);
            }
            components.add(deserialized);
        }
        return components;
    }
    
    @NotNull
    private String replaceSection(final String string) {
        return string.replace('§', '&');
    }
    
    static {
        mm = MiniMessage.get();
    }
}
