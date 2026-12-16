// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import net.ess3.api.TranslatableException;

public class PlayerNotFoundException extends TranslatableException
{
    public PlayerNotFoundException() {
        super("playerNotFound", new Object[0]);
    }
}
