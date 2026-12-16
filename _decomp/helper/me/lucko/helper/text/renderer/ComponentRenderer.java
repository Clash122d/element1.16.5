// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.renderer;

import java.util.Locale;
import me.lucko.helper.text.Component;

public interface ComponentRenderer<C extends Context>
{
    Component render(final Component component, final C context);
    
    public interface Context
    {
        Locale locale();
    }
}
