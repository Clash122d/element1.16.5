// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public abstract class AbstractTableGroup extends AbstractColumnReferenceQualifier implements TableGroup
{
    private final boolean canUseInnerJoins;
    private final NavigablePath navigablePath;
    private final ModelPartContainer modelPartContainer;
    private final String sourceAlias;
    private final SqlAliasBase sqlAliasBase;
    private List<TableGroupJoin> tableGroupJoins;
    private List<TableGroupJoin> nestedTableGroupJoins;
    private final SessionFactoryImplementor sessionFactory;
    
    public AbstractTableGroup(final boolean canUseInnerJoins, final NavigablePath navigablePath, final ModelPartContainer modelPartContainer, final String sourceAlias, final SqlAliasBase sqlAliasBase, final SessionFactoryImplementor sessionFactory) {
        this.canUseInnerJoins = canUseInnerJoins;
        this.navigablePath = navigablePath;
        this.modelPartContainer = modelPartContainer;
        this.sourceAlias = sourceAlias;
        this.sqlAliasBase = sqlAliasBase;
        this.sessionFactory = sessionFactory;
    }
    
    public SqlAliasBase getSqlAliasBase() {
        return this.sqlAliasBase;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public String getGroupAlias() {
        return (this.sqlAliasBase == null) ? null : this.sqlAliasBase.getAliasStem();
    }
    
    @Override
    public ModelPartContainer getModelPart() {
        return this.modelPartContainer;
    }
    
    @Override
    public ModelPart getExpressionType() {
        return this.getModelPart();
    }
    
    @Override
    public String getSourceAlias() {
        return this.sourceAlias;
    }
    
    @Override
    protected SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    @Override
    public List<TableGroupJoin> getTableGroupJoins() {
        return (this.tableGroupJoins == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends TableGroupJoin>)this.tableGroupJoins);
    }
    
    @Override
    public List<TableGroupJoin> getNestedTableGroupJoins() {
        return (this.nestedTableGroupJoins == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends TableGroupJoin>)this.nestedTableGroupJoins);
    }
    
    @Override
    public boolean isRealTableGroup() {
        return this.nestedTableGroupJoins != null && !this.nestedTableGroupJoins.isEmpty();
    }
    
    @Override
    public boolean canUseInnerJoins() {
        return this.canUseInnerJoins;
    }
    
    @Override
    public void addTableGroupJoin(final TableGroupJoin join) {
        if (this.tableGroupJoins == null) {
            this.tableGroupJoins = new ArrayList<TableGroupJoin>();
        }
        assert !this.tableGroupJoins.contains(join);
        this.tableGroupJoins.add(join);
    }
    
    @Override
    public void prependTableGroupJoin(final NavigablePath navigablePath, final TableGroupJoin join) {
        int i = 0;
        if (this.tableGroupJoins != null) {
            while (i < this.tableGroupJoins.size()) {
                if (this.tableGroupJoins.get(i).getNavigablePath() == navigablePath) {
                    this.tableGroupJoins.add(i, join);
                    return;
                }
                ++i;
            }
        }
        i = 0;
        if (this.nestedTableGroupJoins != null) {
            while (i < this.nestedTableGroupJoins.size()) {
                if (this.nestedTableGroupJoins.get(i).getNavigablePath() == navigablePath) {
                    this.nestedTableGroupJoins.add(i, join);
                    return;
                }
                ++i;
            }
        }
        throw new NoSuchElementException("Table group for navigable path not found: " + navigablePath);
    }
    
    @Override
    public void addNestedTableGroupJoin(final TableGroupJoin join) {
        if (this.nestedTableGroupJoins == null) {
            this.nestedTableGroupJoins = new ArrayList<TableGroupJoin>();
        }
        assert !this.nestedTableGroupJoins.contains(join);
        this.nestedTableGroupJoins.add(join);
    }
    
    @Override
    public void visitTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
        if (this.tableGroupJoins != null) {
            this.tableGroupJoins.forEach(consumer);
        }
    }
    
    @Override
    public void visitNestedTableGroupJoins(final Consumer<TableGroupJoin> consumer) {
        if (this.nestedTableGroupJoins != null) {
            this.nestedTableGroupJoins.forEach(consumer);
        }
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getNavigablePath();
    }
}
