// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm.impl;

import com.earth2me.essentials.Essentials;

public class GenericVaultHandler extends AbstractVaultHandler
{
    @Override
    public boolean tryProvider(final Essentials ess) {
        return super.canLoad();
    }
}
