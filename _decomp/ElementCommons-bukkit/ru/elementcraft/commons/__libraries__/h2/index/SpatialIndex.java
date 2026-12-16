// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public interface SpatialIndex
{
    Cursor findByGeometry(final SessionLocal p0, final SearchRow p1, final SearchRow p2, final SearchRow p3);
}
