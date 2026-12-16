// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface MultiNaturalIdLoader<E> extends EntityMultiLoader<E>
{
     <K> List<E> multiLoad(final K[] p0, final MultiNaturalIdLoadOptions p1, final SharedSessionContractImplementor p2);
}
