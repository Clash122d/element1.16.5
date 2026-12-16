// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

class CaptureTypeImpl implements CaptureType
{
    private final WildcardType wildcard;
    private final TypeVariable<?> variable;
    private final Type[] lowerBounds;
    private Type[] upperBounds;
    
    CaptureTypeImpl(final WildcardType wildcard, final TypeVariable<?> variable) {
        this.wildcard = wildcard;
        this.variable = variable;
        this.lowerBounds = wildcard.getLowerBounds();
    }
    
    void init(final VarMap varMap) {
        final ArrayList<Type> upperBoundsList = new ArrayList<Type>(Arrays.asList(varMap.map(this.variable.getBounds())));
        final List<Type> wildcardUpperBounds = Arrays.asList(this.wildcard.getUpperBounds());
        if (wildcardUpperBounds.size() > 0 && wildcardUpperBounds.get(0) == Object.class) {
            upperBoundsList.addAll(wildcardUpperBounds.subList(1, wildcardUpperBounds.size()));
        }
        else {
            upperBoundsList.addAll(wildcardUpperBounds);
        }
        upperBoundsList.toArray(this.upperBounds = new Type[upperBoundsList.size()]);
    }
    
    @Override
    public Type[] getLowerBounds() {
        return this.lowerBounds.clone();
    }
    
    @Override
    public Type[] getUpperBounds() {
        assert this.upperBounds != null;
        return this.upperBounds.clone();
    }
    
    @Override
    public void setUpperBounds(final Type[] upperBounds) {
        this.upperBounds = upperBounds;
    }
    
    @Override
    public TypeVariable<?> getTypeVariable() {
        return this.variable;
    }
    
    @Override
    public WildcardType getWildcardType() {
        return this.wildcard;
    }
    
    @Override
    public String toString() {
        return "capture of " + this.wildcard;
    }
}
