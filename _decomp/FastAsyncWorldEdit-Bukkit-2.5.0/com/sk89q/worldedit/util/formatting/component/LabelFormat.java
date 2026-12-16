// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public class LabelFormat extends TextComponentProducer
{
    private LabelFormat() {
        this.getBuilder().content("").color(TextColor.YELLOW);
    }
    
    public static TextComponent wrap(final String... texts) {
        final LabelFormat label = new LabelFormat();
        for (final String component : texts) {
            label.append(component);
        }
        return label.create();
    }
}
