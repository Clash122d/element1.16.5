// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import net.ess3.api.TranslatableException;

public class WarpNotFoundException extends TranslatableException
{
    public WarpNotFoundException() {
        super("warpNotExist", new Object[0]);
    }
}
