// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.VirtualTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;

public class TableGroupJoinHelper
{
    public static TableGroupJoin determineJoinForPredicateApply(final TableGroupJoin mainTableGroupJoin) {
        final TableGroup mainTableGroup = mainTableGroupJoin.getJoinedGroup();
        if (!mainTableGroup.getNestedTableGroupJoins().isEmpty() || mainTableGroup.getTableGroupJoins().isEmpty()) {
            return mainTableGroupJoin;
        }
        final TableGroupJoin lastTableGroupJoin = mainTableGroup.getTableGroupJoins().get(mainTableGroup.getTableGroupJoins().size() - 1);
        if (!(lastTableGroupJoin.getJoinedGroup().getModelPart() instanceof EmbeddedCollectionPart)) {
            return lastTableGroupJoin;
        }
        assert lastTableGroupJoin.getJoinedGroup() instanceof VirtualTableGroup && ((VirtualTableGroup)lastTableGroupJoin.getJoinedGroup()).getUnderlyingTableGroup() == mainTableGroup;
        return mainTableGroupJoin;
    }
}
