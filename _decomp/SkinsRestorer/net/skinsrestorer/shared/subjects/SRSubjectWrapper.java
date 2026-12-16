// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects;

public interface SRSubjectWrapper<C, P, S extends SRPlayer>
{
    SRCommandSender commandSender(final C commandSender);
    
    S player(final P player);
}
