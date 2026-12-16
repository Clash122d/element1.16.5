// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.velocity;

import net.kyori.adventure.text.serializer.ComponentSerializer;
import ru.cwcode.tkach.locale.Utils;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.Placeholders;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.format.TextDecoration;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.minimessage.Context;
import net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import java.util.function.BiFunction;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.cwcode.tkach.locale.wrapper.adventure.MiniMessageWrapper;

public class MiniMessageWrapperVelocity implements MiniMessageWrapper
{
    private final MiniMessage mm;
    
    public MiniMessageWrapperVelocity() {
        this.mm = MiniMessage.builder().editTags(x -> x.tag("legacy", (BiFunction)MiniMessageWrapperVelocity::getLegacyTagFormatter)).build();
    }
    
    private static Tag getLegacyTagFormatter(final ArgumentQueue aq, final Context ctx) {
        return Tag.selfClosingInserting((Component)LegacyComponentSerializer.legacyAmpersand().deserialize(aq.popOr("").value()));
    }
    
    @Override
    public String serialize(final Component component) {
        return ((ComponentSerializer<Component, O, String>)this.mm).serialize(component);
    }
    
    @Override
    public List<String> serialize(final Component... component) {
        final List<String> strings = new ArrayList<String>();
        for (final Component c : component) {
            strings.add(((ComponentSerializer<Component, O, String>)this.mm).serialize(c));
        }
        return strings;
    }
    
    @Override
    public List<String> serialize(final List<Component> components) {
        final List<String> strings = new ArrayList<String>();
        for (final Component c : components) {
            strings.add(((ComponentSerializer<Component, O, String>)this.mm).serialize(c));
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
            components.add(((ComponentSerializer<I, Component, String>)this.mm).deserialize(this.replaceSection(s)));
        }
        return components;
    }
    
    @Override
    public List<Component> deserialize(final String... string) {
        final List<Component> components = new ArrayList<Component>();
        for (final String s : string) {
            components.add(((ComponentSerializer<I, Component, String>)this.mm).deserialize(this.replaceSection(s)));
        }
        return components;
    }
    
    @Override
    public Component deserialize(final String string) {
        if (string == null) {
            return null;
        }
        return ((ComponentSerializer<I, Component, String>)this.mm).deserialize(this.replaceSection(string));
    }
    
    @Override
    public Component deserialize(final String string, final boolean disableItalic) {
        if (string == null) {
            return null;
        }
        final Component deserialized = ((ComponentSerializer<I, Component, String>)this.mm).deserialize(this.replaceSection(string));
        if (disableItalic) {
            return deserialized.decoration(TextDecoration.ITALIC, false);
        }
        return deserialized;
    }
    
    @NotNull
    private String replaceSection(final String string) {
        return string.replace('§', '&');
    }
    
    @Override
    public Component deserialize(final String string, final Placeholders placeholders) {
        if (string == null) {
            return null;
        }
        return this.mm.deserialize(this.replaceSection(string), (TagResolver[])placeholders.getResolvers());
    }
    
    @Override
    public Component deserialize(final String string, final Placeholders placeholders, final boolean disableItalic) {
        if (string == null) {
            return null;
        }
        final Component deserialized = this.mm.deserialize(this.replaceSection(string), (TagResolver[])placeholders.getResolvers());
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
            Component deserialized = this.mm.deserialize(this.replaceSection(s), (TagResolver[])placeholders.getResolvers());
            if (disableItalic) {
                deserialized = deserialized.decoration(italicDecoration, false);
            }
            components.add(deserialized);
        }
        return components;
    }
}
