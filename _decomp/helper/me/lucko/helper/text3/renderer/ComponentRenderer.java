// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.renderer;

import me.lucko.helper.text3.Component;

public interface ComponentRenderer<C>
{
    Component render(final Component component, final C context);
}
