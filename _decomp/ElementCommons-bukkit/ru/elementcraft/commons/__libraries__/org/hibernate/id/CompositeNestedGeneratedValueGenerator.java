// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

@Internal
public class CompositeNestedGeneratedValueGenerator implements IdentifierGenerator, StandardGenerator, IdentifierGeneratorAggregator, Serializable
{
    private final GenerationContextLocator generationContextLocator;
    private final CompositeType compositeType;
    private final List<GenerationPlan> generationPlans;
    
    public CompositeNestedGeneratedValueGenerator(final GenerationContextLocator generationContextLocator, final CompositeType compositeType) {
        this.generationPlans = new ArrayList<GenerationPlan>();
        this.generationContextLocator = generationContextLocator;
        this.compositeType = compositeType;
    }
    
    public void addGeneratedValuePlan(final GenerationPlan plan) {
        this.generationPlans.add(plan);
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object object) throws HibernateException {
        final Object context = this.generationContextLocator.locateGenerationContext(session, object);
        final List<Object> generatedValues = this.compositeType.isMutable() ? null : new ArrayList<Object>(this.generationPlans.size());
        for (final GenerationPlan generationPlan : this.generationPlans) {
            final Object generated = generationPlan.execute(session, object);
            if (generatedValues != null) {
                generatedValues.add(generated);
            }
            else {
                generationPlan.getInjector().set(context, generated);
            }
        }
        if (generatedValues != null) {
            final Object[] values = this.compositeType.getPropertyValues(context);
            for (int i = 0; i < generatedValues.size(); ++i) {
                values[this.generationPlans.get(i).getPropertyIndex()] = generatedValues.get(i);
            }
            return this.compositeType.replacePropertyValues(context, values, session);
        }
        return context;
    }
    
    @Override
    public void registerExportables(final Database database) {
        for (final GenerationPlan plan : this.generationPlans) {
            plan.registerExportables(database);
        }
    }
    
    @Override
    public void initialize(final SqlStringGenerationContext context) {
        for (final GenerationPlan plan : this.generationPlans) {
            plan.initialize(context);
        }
    }
    
    public interface GenerationPlan extends ExportableProducer
    {
        void initialize(final SqlStringGenerationContext p0);
        
        Object execute(final SharedSessionContractImplementor p0, final Object p1);
        
        Setter getInjector();
        
        int getPropertyIndex();
    }
    
    public interface GenerationContextLocator
    {
        Object locateGenerationContext(final SharedSessionContractImplementor p0, final Object p1);
    }
}
