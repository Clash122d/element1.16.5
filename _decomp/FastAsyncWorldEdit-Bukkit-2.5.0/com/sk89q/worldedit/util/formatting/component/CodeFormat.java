// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public class CodeFormat extends TextComponentProducer
{
    private CodeFormat() {
        this.getBuilder().content("").color(TextColor.AQUA);
    }
    
    public static TextComponent wrap(final String... texts) {
        final CodeFormat code = new CodeFormat();
        for (final String text : texts) {
            code.append(text);
        }
        return code.create();
    }
}
