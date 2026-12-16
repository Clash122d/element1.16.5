// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.internal.serializer;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface ClaimConsumer
{
    void style(@NotNull final String claimKey, @NotNull final Emitable styleClaim);
    
    boolean component(@NotNull final Emitable componentClaim);
    
    boolean styleClaimed(@NotNull final String claimId);
    
    boolean componentClaimed();
}
