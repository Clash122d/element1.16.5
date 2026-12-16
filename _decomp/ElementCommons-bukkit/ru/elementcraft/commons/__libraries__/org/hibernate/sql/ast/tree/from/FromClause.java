// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class FromClause implements SqlAstNode
{
    private final List<TableGroup> roots;
    
    public FromClause() {
        this.roots = new ArrayList<TableGroup>();
    }
    
    public FromClause(final int expectedNumberOfRoots) {
        this.roots = (List<TableGroup>)CollectionHelper.arrayList(expectedNumberOfRoots);
    }
    
    public List<TableGroup> getRoots() {
        return this.roots;
    }
    
    public void addRoot(final TableGroup tableGroup) {
        this.roots.add(tableGroup);
    }
    
    public void visitRoots(final Consumer<TableGroup> action) {
        this.roots.forEach(action);
    }
    
    public void visitTableGroups(final Consumer<TableGroup> action) {
        this.queryTableGroups(tableGroup -> {
            action.accept(tableGroup);
            return null;
        });
    }
    
    public <T> T queryTableGroups(final Function<TableGroup, T> action) {
        for (int i = 0; i < this.roots.size(); ++i) {
            final T result = this.queryTableGroups(this.roots.get(i), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    private <T> T queryTableGroups(final TableGroup tableGroup, final Function<TableGroup, T> action) {
        final T result = action.apply(tableGroup);
        if (result != null) {
            return result;
        }
        final List<TableGroupJoin> tableGroupJoins = tableGroup.getTableGroupJoins();
        for (int i = 0; i < tableGroupJoins.size(); ++i) {
            final T nestedResult = (T)this.queryTableGroups(tableGroupJoins.get(i).getJoinedGroup(), (Function<TableGroup, Object>)action);
            if (nestedResult != null) {
                return nestedResult;
            }
        }
        final List<TableGroupJoin> nestedTableGroupJoins = tableGroup.getNestedTableGroupJoins();
        for (int j = 0; j < nestedTableGroupJoins.size(); ++j) {
            final T nestedResult2 = (T)this.queryTableGroups(nestedTableGroupJoins.get(j).getJoinedGroup(), (Function<TableGroup, Object>)action);
            if (nestedResult2 != null) {
                return nestedResult2;
            }
        }
        return null;
    }
    
    public void visitTableJoins(final Consumer<TableJoin> action) {
        this.queryTableJoins(tableGroupJoin -> {
            action.accept(tableGroupJoin);
            return null;
        });
    }
    
    public <T> T queryTableJoins(final Function<TableJoin, T> action) {
        for (int i = 0; i < this.roots.size(); ++i) {
            final T result = this.queryTableJoins(this.roots.get(i), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    private <T> T queryTableJoins(final TableGroup tableGroup, final Function<TableJoin, T> action) {
        for (final TableReferenceJoin tableReferenceJoin : tableGroup.getTableReferenceJoins()) {
            final T result = action.apply(tableReferenceJoin);
            if (result != null) {
                return result;
            }
        }
        final T result2 = this.queryTableJoins(tableGroup.getTableGroupJoins(), action);
        if (result2 != null) {
            return result2;
        }
        return this.queryTableJoins(tableGroup.getNestedTableGroupJoins(), action);
    }
    
    private <T> T queryTableJoins(final List<TableGroupJoin> tableGroupJoins, final Function<TableJoin, T> action) {
        for (int i = 0; i < tableGroupJoins.size(); ++i) {
            final TableGroupJoin tableGroupJoin = tableGroupJoins.get(i);
            T result = action.apply(tableGroupJoin);
            if (result != null) {
                return result;
            }
            result = this.queryTableJoins(tableGroupJoin.getJoinedGroup(), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    public void visitTableGroupJoins(final Consumer<TableGroupJoin> action) {
        this.queryTableGroupJoins(tableGroupJoin -> {
            action.accept(tableGroupJoin);
            return null;
        });
    }
    
    public <T> T queryTableGroupJoins(final Function<TableGroupJoin, T> action) {
        for (int i = 0; i < this.roots.size(); ++i) {
            final T result = this.queryTableGroupJoins(this.roots.get(i), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    private <T> T queryTableGroupJoins(final TableGroup tableGroup, final Function<TableGroupJoin, T> action) {
        final T result = this.queryTableGroupJoins(tableGroup.getTableGroupJoins(), action);
        if (result != null) {
            return result;
        }
        return this.queryTableGroupJoins(tableGroup.getNestedTableGroupJoins(), action);
    }
    
    private <T> T queryTableGroupJoins(final List<TableGroupJoin> tableGroupJoins, final Function<TableGroupJoin, T> action) {
        for (int i = 0; i < tableGroupJoins.size(); ++i) {
            final TableGroupJoin tableGroupJoin = tableGroupJoins.get(i);
            T result = action.apply(tableGroupJoin);
            if (result != null) {
                return result;
            }
            result = this.queryTableGroupJoins(tableGroupJoin.getJoinedGroup(), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    public void visitTableReferences(final Consumer<TableReference> action) {
        this.queryTableReferences(tableGroupJoin -> {
            action.accept(tableGroupJoin);
            return null;
        });
    }
    
    public <T> T queryTableReferences(final Function<TableReference, T> action) {
        for (int i = 0; i < this.roots.size(); ++i) {
            final T result = this.queryTableReferences(this.roots.get(i), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    private <T> T queryTableReferences(final TableGroup tableGroup, final Function<TableReference, T> action) {
        final T result = action.apply(tableGroup.getPrimaryTableReference());
        if (result != null) {
            return result;
        }
        for (final TableReferenceJoin tableReferenceJoin : tableGroup.getTableReferenceJoins()) {
            final T nestedResult = action.apply(tableReferenceJoin.getJoinedTableReference());
            if (nestedResult != null) {
                return nestedResult;
            }
        }
        final T nestedResult2 = this.queryTableReferences(tableGroup.getTableGroupJoins(), action);
        if (nestedResult2 != null) {
            return nestedResult2;
        }
        return this.queryTableReferences(tableGroup.getNestedTableGroupJoins(), action);
    }
    
    private <T> T queryTableReferences(final List<TableGroupJoin> tableGroupJoins, final Function<TableReference, T> action) {
        for (int i = 0; i < tableGroupJoins.size(); ++i) {
            final TableGroupJoin tableGroupJoin = tableGroupJoins.get(i);
            final T result = this.queryTableReferences(tableGroupJoin.getJoinedGroup(), action);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    public TableGroup findTableGroup(final NavigablePath navigablePath) {
        return this.queryTableGroups(tg -> {
            if (navigablePath.equals(tg.getNavigablePath())) {
                return tg;
            }
            else if (tg instanceof OneToManyTableGroup && tg.getNavigablePath().equals(navigablePath.getParent())) {
                return ((OneToManyTableGroup)tg).getTableGroup(CollectionPart.Nature.fromName(navigablePath.getLocalName()));
            }
            else {
                return null;
            }
        });
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitFromClause(this);
    }
    
    public boolean hasJoins() {
        for (int i = 0; i < this.roots.size(); ++i) {
            final TableGroup tableGroup = this.roots.get(i);
            if (!tableGroup.getTableReferenceJoins().isEmpty()) {
                return true;
            }
            if (this.hasJoins(tableGroup.getTableGroupJoins())) {
                return true;
            }
            if (this.hasJoins(tableGroup.getNestedTableGroupJoins())) {
                return true;
            }
        }
        return false;
    }
    
    private boolean hasJoins(final List<TableGroupJoin> tableGroupJoins) {
        for (final TableGroupJoin tableGroupJoin : tableGroupJoins) {
            final TableGroup joinedGroup = tableGroupJoin.getJoinedGroup();
            if (joinedGroup.isVirtual()) {
                if (this.hasJoins(joinedGroup.getTableGroupJoins())) {
                    return true;
                }
                if (this.hasJoins(joinedGroup.getNestedTableGroupJoins())) {
                    return true;
                }
                continue;
            }
            else {
                if (joinedGroup.isInitialized()) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
}
