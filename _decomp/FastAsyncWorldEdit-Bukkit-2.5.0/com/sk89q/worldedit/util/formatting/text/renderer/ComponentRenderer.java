// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.renderer;

import com.sk89q.worldedit.util.formatting.text.Component;

public interface ComponentRenderer<C>
{
    Component render(final Component component, final C context);
}
