// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.exception;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;

public class FaweBlockBagException extends FaweException
{
    public FaweBlockBagException() {
        super(Caption.of("fawe.error.worldedit.some.fails.blockbag", new Object[0]), Type.BLOCK_BAG);
    }
}
