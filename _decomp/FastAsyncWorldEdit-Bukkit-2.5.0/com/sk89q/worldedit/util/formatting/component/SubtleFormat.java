// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public class SubtleFormat extends TextComponentProducer
{
    private SubtleFormat() {
        this.getBuilder().content("").color(TextColor.GRAY);
    }
    
    public static TextComponent wrap(final String... texts) {
        final SubtleFormat subtle = new SubtleFormat();
        for (final String component : texts) {
            subtle.append(component);
        }
        return subtle.create();
    }
}
