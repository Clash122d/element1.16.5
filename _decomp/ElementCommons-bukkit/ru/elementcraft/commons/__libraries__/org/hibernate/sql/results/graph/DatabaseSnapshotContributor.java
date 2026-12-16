// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface DatabaseSnapshotContributor extends Fetchable
{
    default <T> DomainResult<T> createSnapshotDomainResult(final NavigablePath navigablePath, final TableGroup parentTableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return this.createDomainResult(navigablePath, parentTableGroup, null, creationState);
    }
}
