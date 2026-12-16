// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import java.util.function.Consumer;

public class PredicateCollector implements Consumer<Predicate>
{
    private Predicate predicate;
    
    public PredicateCollector() {
    }
    
    public PredicateCollector(final Predicate predicate) {
        this.predicate = predicate;
    }
    
    public void applyPredicate(final Predicate incomingPredicate) {
        this.predicate = Predicate.combinePredicates(this.predicate, incomingPredicate);
    }
    
    @Override
    public void accept(final Predicate predicate) {
        this.applyPredicate(predicate);
    }
    
    public Predicate getPredicate() {
        return this.predicate;
    }
}
