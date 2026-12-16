// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.List;

public interface JoinedSubclassEntitySource extends SubclassEntitySource, ForeignKeyContributingSource
{
    List<ColumnSource> getPrimaryKeyColumnSources();
}
