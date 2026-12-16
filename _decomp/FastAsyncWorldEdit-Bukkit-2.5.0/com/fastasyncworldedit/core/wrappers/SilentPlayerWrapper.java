// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.wrappers;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.entity.Player;

public class SilentPlayerWrapper extends AsyncPlayer
{
    public SilentPlayerWrapper(final Player parent) {
        super(parent);
    }
    
    @Override
    public void print(final String msg) {
    }
    
    @Override
    public void print(final Component component) {
    }
    
    @Override
    public void printDebug(final String msg) {
    }
    
    @Override
    public void printError(final String msg) {
    }
    
    @Override
    public void printRaw(final String msg) {
    }
}
