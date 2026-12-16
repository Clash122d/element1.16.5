// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

public interface ValueVisitor
{
    Object accept(final Bag p0);
    
    Object accept(final IdentifierBag p0);
    
    Object accept(final List p0);
    
    Object accept(final PrimitiveArray p0);
    
    Object accept(final Array p0);
    
    Object accept(final Map p0);
    
    Object accept(final OneToMany p0);
    
    Object accept(final Set p0);
    
    Object accept(final Any p0);
    
    Object accept(final SimpleValue p0);
    
    default Object accept(final BasicValue value) {
        return null;
    }
    
    Object accept(final DependantValue p0);
    
    Object accept(final Component p0);
    
    Object accept(final ManyToOne p0);
    
    Object accept(final OneToOne p0);
}
