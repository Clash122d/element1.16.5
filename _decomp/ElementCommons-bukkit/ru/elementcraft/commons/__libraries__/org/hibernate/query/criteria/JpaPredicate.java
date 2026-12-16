// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;

public interface JpaPredicate extends JpaExpression<Boolean>, Predicate
{
    JpaPredicate not();
}
