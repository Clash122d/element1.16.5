// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class PreTransformation extends Transformation
{
    private static final PreTransformation INSTANCE;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("pre");
    }
    
    private PreTransformation() {
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof PreTransformation;
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.empty();
    }
    
    static {
        INSTANCE = new PreTransformation();
    }
    
    public static class Parser implements TransformationParser<PreTransformation>
    {
        @Override
        public PreTransformation parse() {
            return PreTransformation.INSTANCE;
        }
    }
}
