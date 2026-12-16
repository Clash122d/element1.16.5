// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text;

import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.Arrays;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import java.util.ArrayList;
import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.core.ICopyable;

public abstract class ATextComponent implements ICopyable<ATextComponent>
{
    private final List<ATextComponent> siblings;
    private Style style;
    private int level;
    
    public ATextComponent() {
        this.siblings = new ArrayList<ATextComponent>();
        this.style = new Style();
        this.level = 1;
    }
    
    private void setLevel(final int level) {
        this.level = Math.max(this.level, level);
        if (this.level > 512) {
            throw new IllegalArgumentException("Too deep");
        }
    }
    
    public ATextComponent append(final String s) {
        this.append(new StringComponent(s));
        return this;
    }
    
    public ATextComponent append(final ATextComponent component) {
        this.siblings.add(component);
        component.setLevel(this.level + 1);
        return this;
    }
    
    public ATextComponent append(final ATextComponent... components) {
        this.siblings.addAll(Arrays.asList(components));
        for (final ATextComponent component : components) {
            component.setLevel(this.level + 1);
        }
        return this;
    }
    
    public List<ATextComponent> getSiblings() {
        return this.siblings;
    }
    
    public ATextComponent forEach(final Consumer<ATextComponent> consumer) {
        consumer.accept(this);
        for (final ATextComponent sibling : this.siblings) {
            sibling.forEach(consumer);
        }
        return this;
    }
    
    @Nonnull
    public Style getStyle() {
        return this.style;
    }
    
    public ATextComponent setStyle(@Nonnull final Style style) {
        this.style = style;
        return this;
    }
    
    public ATextComponent modifyStyle(final Consumer<Style> styleConsumer) {
        styleConsumer.accept(this.style);
        return this;
    }
    
    public ATextComponent setParentStyle(@Nonnull final Style style) {
        this.style.setParent(style);
        return this;
    }
    
    public ATextComponent copyParentStyle() {
        for (final ATextComponent sibling : this.siblings) {
            sibling.getStyle().setParent(this.style);
            sibling.copyParentStyle();
        }
        return this;
    }
    
    public ATextComponent applyParentStyle() {
        for (final ATextComponent sibling : this.siblings) {
            sibling.getStyle().setParent(this.style);
            sibling.getStyle().applyParent();
            sibling.applyParentStyle();
        }
        return this;
    }
    
    public <C extends ATextComponent> C putMetaCopy(final C component) {
        component.setStyle(this.style.copy());
        for (final ATextComponent sibling : this.siblings) {
            component.append(sibling.copy());
        }
        return component;
    }
    
    public String asUnformattedString() {
        final StringBuilder out = new StringBuilder(this.asSingleString());
        for (final ATextComponent sibling : this.siblings) {
            out.append(sibling.asUnformattedString());
        }
        return out.toString();
    }
    
    public void visit(final Consumer<String> consumer) {
        if (this.style.getColor() != null && this.style.getColor().isFormattingColor()) {
            consumer.accept(Character.toString('§') + this.style.getColor().getCode());
        }
        else {
            consumer.accept("§r");
        }
        if (this.style.isObfuscated()) {
            consumer.accept(Character.toString('§') + TextFormatting.OBFUSCATED.getCode());
        }
        if (this.style.isBold()) {
            consumer.accept(Character.toString('§') + TextFormatting.BOLD.getCode());
        }
        if (this.style.isStrikethrough()) {
            consumer.accept(Character.toString('§') + TextFormatting.STRIKETHROUGH.getCode());
        }
        if (this.style.isUnderlined()) {
            consumer.accept(Character.toString('§') + TextFormatting.UNDERLINE.getCode());
        }
        if (this.style.isItalic()) {
            consumer.accept(Character.toString('§') + TextFormatting.ITALIC.getCode());
        }
        consumer.accept(this.asSingleString());
        for (final ATextComponent sibling : this.siblings) {
            final ATextComponent copy = sibling.copy();
            copy.getStyle().setParent(this.style);
            copy.visit(consumer);
        }
    }
    
    public final String asLegacyFormatString() {
        final StringBuilder out = new StringBuilder();
        this.visit(out::append);
        return out.toString();
    }
    
    public abstract String asSingleString();
    
    @Override
    public abstract ATextComponent copy();
    
    public ATextComponent shallowCopy() {
        final ATextComponent copy = this.copy();
        copy.getSiblings().clear();
        return copy;
    }
    
    @Override
    public abstract boolean equals(final Object p0);
    
    @Override
    public abstract int hashCode();
    
    @Override
    public abstract String toString();
}
