// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

final class DummyNodeEqualityPredicate implements NodeEqualityPredicate
{
    private final String name;
    
    DummyNodeEqualityPredicate(final String name) {
        this.name = name;
    }
    
    @Override
    public boolean areEqual(final Node o1, final Node o2) {
        return o1.equals(o2, this);
    }
    
    @Override
    public String toString() {
        return "NodeEqualityPredicate#" + this.name;
    }
}
