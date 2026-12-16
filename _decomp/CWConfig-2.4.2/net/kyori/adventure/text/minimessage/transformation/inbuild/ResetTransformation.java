// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.transformation.InstantApplyTransformation;

public final class ResetTransformation extends InstantApplyTransformation
{
    private static final ResetTransformation INSTANCE;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("reset") || name.equalsIgnoreCase("r");
    }
    
    private ResetTransformation() {
    }
    
    @Override
    public void applyInstant(final TextComponent.Builder parent, final Deque<Transformation> transformations) {
        transformations.clear();
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.empty();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ResetTransformation;
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
    
    static {
        INSTANCE = new ResetTransformation();
    }
    
    public static final class Parser implements TransformationParser<ResetTransformation>
    {
        @Override
        public ResetTransformation parse() {
            return ResetTransformation.INSTANCE;
        }
    }
}
