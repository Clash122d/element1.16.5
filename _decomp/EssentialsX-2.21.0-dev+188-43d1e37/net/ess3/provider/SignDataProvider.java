// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.block.Sign;
import net.essentialsx.providers.NullableProvider;

@NullableProvider
public interface SignDataProvider extends Provider
{
    void setSignData(final Sign sign, final String key, final String value);
    
    String getSignData(final Sign sign, final String key);
}
