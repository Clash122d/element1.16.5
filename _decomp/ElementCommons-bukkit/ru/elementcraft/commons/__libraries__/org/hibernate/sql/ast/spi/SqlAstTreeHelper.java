// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;

public final class SqlAstTreeHelper
{
    private SqlAstTreeHelper() {
    }
    
    public static Predicate combinePredicates(final Predicate baseRestriction, final Predicate incomingRestriction) {
        if (baseRestriction == null) {
            return incomingRestriction;
        }
        if (incomingRestriction == null) {
            return baseRestriction;
        }
        Junction combinedPredicate;
        if (baseRestriction instanceof Junction) {
            final Junction junction = (Junction)baseRestriction;
            if (junction.isEmpty()) {
                return incomingRestriction;
            }
            if (junction.getNature() == Junction.Nature.CONJUNCTION) {
                combinedPredicate = junction;
            }
            else {
                combinedPredicate = new Junction(Junction.Nature.CONJUNCTION);
                combinedPredicate.add(baseRestriction);
            }
        }
        else {
            combinedPredicate = new Junction(Junction.Nature.CONJUNCTION);
            combinedPredicate.add(baseRestriction);
        }
        final Junction secondJunction;
        if (incomingRestriction instanceof Junction && (secondJunction = (Junction)incomingRestriction).getNature() == Junction.Nature.CONJUNCTION) {
            for (final Predicate predicate : secondJunction.getPredicates()) {
                combinedPredicate.add(predicate);
            }
        }
        else {
            combinedPredicate.add(incomingRestriction);
        }
        return combinedPredicate;
    }
}
