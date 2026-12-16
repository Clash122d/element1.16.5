// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation;

import net.kyori.adventure.text.Component;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;

public abstract class InstantApplyTransformation extends Transformation
{
    public abstract void applyInstant(final TextComponent.Builder parent, final Deque<Transformation> transformations);
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return null;
    }
}
