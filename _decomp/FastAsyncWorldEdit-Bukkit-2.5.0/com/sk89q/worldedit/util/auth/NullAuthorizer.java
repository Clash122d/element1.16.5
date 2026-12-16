// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.auth;

import com.sk89q.minecraft.util.commands.CommandLocals;

public class NullAuthorizer implements Authorizer
{
    @Override
    public boolean testPermission(final CommandLocals locals, final String permission) {
        return false;
    }
}
