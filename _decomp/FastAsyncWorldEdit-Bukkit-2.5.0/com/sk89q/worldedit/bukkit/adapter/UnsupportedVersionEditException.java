// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.WorldEditException;

public class UnsupportedVersionEditException extends WorldEditException
{
    public UnsupportedVersionEditException() {
        super(Caption.of("worldedit.bukkit.no-edit-without-adapter", new Object[0]));
    }
}
