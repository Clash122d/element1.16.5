// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.DerivedValueSource;

class FormulaImpl extends AbstractHbmSourceNode implements DerivedValueSource
{
    private String tableName;
    private final String expression;
    
    FormulaImpl(final MappingDocument mappingDocument, final String tableName, final String expression) {
        super(mappingDocument);
        this.tableName = tableName;
        this.expression = expression;
    }
    
    @Override
    public RelationalValueSource.Nature getNature() {
        return RelationalValueSource.Nature.DERIVED;
    }
    
    @Override
    public String getExpression() {
        return this.expression;
    }
    
    @Override
    public String getContainingTableName() {
        return this.tableName;
    }
}
