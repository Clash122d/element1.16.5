// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation;

import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;

public abstract class OneTimeTransformation extends Transformation
{
    public abstract Component applyOneTime(final Component current, final TextComponent.Builder parent, final Deque<Transformation> transformations);
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return null;
    }
}
