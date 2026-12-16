// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

public class BlacklistNotify extends Notify
{
    public BlacklistNotify(final BlacklistEvent event, final String comment) {
        super(event.getCauseName(), " (" + event.getDescription() + ") ");
        this.append((Component)TextComponent.of(event.getTarget().getFriendlyName() + ((comment != null) ? (" (" + comment + ")") : "") + ".", TextColor.WHITE));
    }
}
