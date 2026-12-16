// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

public interface PersistentClassVisitor
{
    Object accept(final RootClass p0);
    
    Object accept(final UnionSubclass p0);
    
    Object accept(final SingleTableSubclass p0);
    
    Object accept(final JoinedSubclass p0);
    
    Object accept(final Subclass p0);
}
