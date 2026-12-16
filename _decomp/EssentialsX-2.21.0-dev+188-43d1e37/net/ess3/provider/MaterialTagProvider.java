// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.Material;
import net.essentialsx.providers.NullableProvider;

@NullableProvider
public interface MaterialTagProvider extends Provider
{
    boolean tagExists(final String tagName);
    
    boolean isTagged(final String tagName, final Material material);
}
