// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;

public class MissingWorldException extends WorldEditException
{
    public MissingWorldException() {
        super(Caption.of("worldedit.error.missing-world", new Object[0]));
    }
}
