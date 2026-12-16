// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderBasicModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderBasicValued;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ModelPartResultMementoBasic;

public class ModelPartResultMementoBasicImpl implements ModelPartResultMementoBasic
{
    private final NavigablePath navigablePath;
    private final BasicValuedModelPart modelPart;
    private final String columnName;
    
    public ModelPartResultMementoBasicImpl(final NavigablePath navigablePath, final BasicValuedModelPart modelPart, final String columnName) {
        this.navigablePath = navigablePath;
        this.modelPart = modelPart;
        this.columnName = columnName;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ResultBuilderBasicValued resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return new CompleteResultBuilderBasicModelPart(this.navigablePath, this.modelPart, this.columnName);
    }
}
