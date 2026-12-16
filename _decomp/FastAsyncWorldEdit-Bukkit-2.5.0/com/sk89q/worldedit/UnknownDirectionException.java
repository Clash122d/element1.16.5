// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;

public class UnknownDirectionException extends WorldEditException
{
    private final String dir;
    
    public UnknownDirectionException(final String dir) {
        super(Caption.of("worldedit.error.unknown-direction", TextComponent.of(dir)));
        this.dir = dir;
    }
    
    public String getDirection() {
        return this.dir;
    }
}
