// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;

public interface SqlAstQueryPartProcessingState extends SqlAstQueryNodeProcessingState
{
    QueryPart getInflightQueryPart();
}
