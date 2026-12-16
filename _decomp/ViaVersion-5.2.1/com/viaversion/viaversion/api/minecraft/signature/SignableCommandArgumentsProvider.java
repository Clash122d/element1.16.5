// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.signature;

import com.viaversion.viaversion.util.Pair;
import java.util.List;
import com.viaversion.viaversion.api.platform.providers.Provider;

public abstract class SignableCommandArgumentsProvider implements Provider
{
    public abstract List<Pair<String, String>> getSignableArguments(final String p0);
}
