// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;

public class Notify extends TextComponentProducer
{
    public Notify(final String cause, final String description) {
        this.append((Component)TextComponent.of("WG: ", TextColor.GRAY));
        this.append((Component)TextComponent.of(cause, TextColor.LIGHT_PURPLE));
        this.append((Component)TextComponent.of(description, TextColor.GOLD));
    }
}
