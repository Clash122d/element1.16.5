// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.leangen.geantyref;

import java.util.function.Function;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.lang.reflect.Type;
import java.util.stream.Stream;
import java.util.Arrays;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.AnnotatedTypeVariable;
import java.lang.reflect.AnnotatedWildcardType;

class AnnotatedCaptureTypeImpl extends AnnotatedTypeImpl implements AnnotatedCaptureType
{
    private final AnnotatedWildcardType wildcard;
    private final AnnotatedTypeVariable variable;
    private final AnnotatedType[] lowerBounds;
    private AnnotatedType[] upperBounds;
    private final CaptureType type;
    private final Annotation[] declaredAnnotations;
    
    AnnotatedCaptureTypeImpl(final AnnotatedWildcardType wildcard, final AnnotatedTypeVariable variable) {
        this(new CaptureTypeImpl((WildcardType)wildcard.getType(), (TypeVariable<?>)variable.getType()), wildcard, variable);
    }
    
    AnnotatedCaptureTypeImpl(final CaptureType type, final AnnotatedWildcardType wildcard, final AnnotatedTypeVariable variable) {
        this(type, wildcard, variable, null, null);
    }
    
    AnnotatedCaptureTypeImpl(final CaptureType type, final AnnotatedWildcardType wildcard, final AnnotatedTypeVariable variable, final AnnotatedType[] upperBounds, final Annotation[] annotations) {
        this(type, wildcard, variable, wildcard.getAnnotatedLowerBounds(), upperBounds, annotations);
    }
    
    AnnotatedCaptureTypeImpl(final CaptureType type, final AnnotatedWildcardType wildcard, final AnnotatedTypeVariable variable, final AnnotatedType[] lowerBounds, final AnnotatedType[] upperBounds, final Annotation[] annotations) {
        super(type, (annotations != null) ? annotations : Stream.concat((Stream<?>)Arrays.stream(wildcard.getAnnotations()), (Stream<?>)Arrays.stream(variable.getAnnotations())).toArray(Annotation[]::new));
        this.type = type;
        this.wildcard = wildcard;
        this.variable = variable;
        this.lowerBounds = lowerBounds;
        this.upperBounds = upperBounds;
        this.declaredAnnotations = Stream.concat((Stream<?>)Arrays.stream(wildcard.getDeclaredAnnotations()), (Stream<?>)Arrays.stream(variable.getDeclaredAnnotations())).toArray(Annotation[]::new);
    }
    
    void init(final VarMap varMap) {
        final ArrayList<AnnotatedType> upperBoundsList = new ArrayList<AnnotatedType>(Arrays.asList(varMap.map(this.variable.getAnnotatedBounds())));
        final List<AnnotatedType> wildcardUpperBounds = Arrays.asList(this.wildcard.getAnnotatedUpperBounds());
        if (!wildcardUpperBounds.isEmpty() && wildcardUpperBounds.get(0).getType() == Object.class) {
            upperBoundsList.addAll(wildcardUpperBounds.subList(1, wildcardUpperBounds.size()));
        }
        else {
            upperBoundsList.addAll(wildcardUpperBounds);
        }
        upperBoundsList.toArray(this.upperBounds = new AnnotatedType[upperBoundsList.size()]);
        ((CaptureTypeImpl)this.type).init(varMap);
    }
    
    AnnotatedCaptureTypeImpl setAnnotations(final Annotation[] annotations) {
        this.annotations = this.toMap(annotations);
        return this;
    }
    
    @Override
    public Annotation[] getDeclaredAnnotations() {
        return this.declaredAnnotations;
    }
    
    @Override
    public AnnotatedType[] getAnnotatedUpperBounds() {
        assert this.upperBounds != null;
        return this.upperBounds.clone();
    }
    
    @Override
    public void setAnnotatedUpperBounds(final AnnotatedType[] upperBounds) {
        this.upperBounds = upperBounds;
        this.type.setUpperBounds(Arrays.stream(upperBounds).map((Function<? super AnnotatedType, ?>)AnnotatedType::getType).toArray(Type[]::new));
    }
    
    @Override
    public AnnotatedType[] getAnnotatedLowerBounds() {
        return this.lowerBounds.clone();
    }
    
    @Override
    public AnnotatedTypeVariable getAnnotatedTypeVariable() {
        return this.variable;
    }
    
    @Override
    public AnnotatedWildcardType getAnnotatedWildcardType() {
        return this.wildcard;
    }
}
