// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public class ErrorFormat extends TextComponentProducer
{
    private ErrorFormat() {
        this.getBuilder().content("").color(TextColor.RED);
    }
    
    public static TextComponent wrap(final String... texts) {
        final ErrorFormat error = new ErrorFormat();
        for (final String component : texts) {
            error.append(component);
        }
        return error.create();
    }
}
