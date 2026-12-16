// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public interface MultiIdEntityLoader<T> extends EntityMultiLoader<T>
{
     <K> List<T> load(final K[] p0, final MultiIdLoadOptions p1, final EventSource p2);
}
