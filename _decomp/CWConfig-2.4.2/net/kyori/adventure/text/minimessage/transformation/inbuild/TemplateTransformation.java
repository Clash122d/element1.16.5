// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.Iterator;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.Template;
import net.kyori.adventure.text.minimessage.transformation.Inserting;
import net.kyori.adventure.text.minimessage.transformation.InstantApplyTransformation;

public final class TemplateTransformation extends InstantApplyTransformation implements Inserting
{
    private final Template.ComponentTemplate template;
    
    public TemplateTransformation(final Template.ComponentTemplate template) {
        this.template = template;
    }
    
    @Override
    public void applyInstant(final TextComponent.Builder parent, final Deque<Transformation> transformations) {
        Component comp = this.template.value();
        for (final Transformation transformation : transformations) {
            comp = transformation.apply(comp, parent);
        }
        comp = this.merge(this.template.value(), comp);
        parent.append(comp);
    }
    
    @Override
    public boolean allowedInPre() {
        return true;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("template", this.template));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final TemplateTransformation that = (TemplateTransformation)other;
        return Objects.equals(this.template, that.template);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.template);
    }
}
