// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitModelPartResultBuilderEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitModelPartResultBuilderEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitModelPartResultBuilderBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ModelPartResultMemento;

public class ImplicitModelPartResultMemento implements ModelPartResultMemento
{
    private final NavigablePath navigablePath;
    private final ModelPart referencedModelPart;
    
    public ImplicitModelPartResultMemento(final NavigablePath navigablePath, final ModelPart referencedModelPart) {
        this.navigablePath = navigablePath;
        this.referencedModelPart = referencedModelPart;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ResultBuilder resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final BasicValuedModelPart basicPart = this.referencedModelPart.asBasicValuedModelPart();
        if (basicPart != null) {
            return new ImplicitModelPartResultBuilderBasic(this.navigablePath, basicPart);
        }
        if (this.referencedModelPart instanceof EmbeddableValuedModelPart) {
            return new ImplicitModelPartResultBuilderEmbeddable(this.navigablePath, (EmbeddableValuedModelPart)this.referencedModelPart);
        }
        if (this.referencedModelPart instanceof EntityValuedModelPart) {
            return new ImplicitModelPartResultBuilderEntity(this.navigablePath, (EntityValuedModelPart)this.referencedModelPart);
        }
        throw new IllegalStateException("Unknown type of model part : " + this.referencedModelPart);
    }
}
