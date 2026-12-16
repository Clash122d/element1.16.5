// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public abstract class AbstractSqmPathInterpretation<T> implements SqmPathInterpretation<T>
{
    private final NavigablePath navigablePath;
    private final ModelPart mapping;
    private final TableGroup tableGroup;
    
    public AbstractSqmPathInterpretation(final NavigablePath navigablePath, final ModelPart mapping, final TableGroup tableGroup) {
        assert navigablePath != null;
        assert mapping != null;
        assert tableGroup != null;
        this.navigablePath = navigablePath;
        this.mapping = mapping;
        this.tableGroup = tableGroup;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ModelPart getExpressionType() {
        return this.mapping;
    }
    
    public TableGroup getTableGroup() {
        return this.tableGroup;
    }
    
    @Override
    public DomainResult<T> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return this.mapping.createDomainResult(this.getNavigablePath(), this.tableGroup, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        this.mapping.applySqlSelections(this.getNavigablePath(), this.tableGroup, creationState);
    }
}
