// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.IdentityHashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;

public class GeneratedValuesImpl implements GeneratedValues
{
    private final Map<ModelPart, Object> generatedValuesMap;
    
    public GeneratedValuesImpl(final List<? extends ModelPart> generatedProperties) {
        this.generatedValuesMap = new IdentityHashMap<ModelPart, Object>(generatedProperties.size());
    }
    
    @Override
    public void addGeneratedValue(final ModelPart modelPart, final Object value) {
        this.generatedValuesMap.put(modelPart, value);
    }
    
    @Override
    public Object getGeneratedValue(final ModelPart modelPart) {
        return this.generatedValuesMap.get(modelPart);
    }
    
    @Override
    public List<Object> getGeneratedValues(final List<? extends ModelPart> modelParts) {
        if (CollectionHelper.isEmpty(modelParts)) {
            return Collections.emptyList();
        }
        final List<Object> generatedValues = new ArrayList<Object>(modelParts.size());
        for (final ModelPart modelPart : modelParts) {
            assert this.generatedValuesMap.containsKey(modelPart);
            generatedValues.add(this.generatedValuesMap.get(modelPart));
        }
        return generatedValues;
    }
}
