// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;

public class NotABlockException extends WorldEditException
{
    public NotABlockException() {
        super(Caption.of("worldedit.error.not-a-block", new Object[0]));
    }
    
    @Deprecated
    public NotABlockException(final String input) {
        super(Caption.of("worldedit.error.not-a-block.item", TextComponent.of(input)));
    }
    
    @Deprecated
    public NotABlockException(final int input) {
        super(Caption.of("worldedit.error.not-a-block.item", TextComponent.of(input)));
    }
    
    public NotABlockException(final ItemType input) {
        super(Caption.of("worldedit.error.not-a-block.item", input.getRichName()));
    }
}
