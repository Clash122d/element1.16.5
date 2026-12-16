// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeIndexSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSource;

public interface IndexedPluralAttributeSource extends PluralAttributeSource
{
    PluralAttributeIndexSource getIndexSource();
}
