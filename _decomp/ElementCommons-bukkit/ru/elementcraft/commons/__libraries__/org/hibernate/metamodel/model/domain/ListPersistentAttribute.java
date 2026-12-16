// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;

public interface ListPersistentAttribute<D, E> extends ListAttribute<D, E>, PluralPersistentAttribute<D, List<E>, E>
{
    SqmPathSource<Integer> getIndexPathSource();
}
