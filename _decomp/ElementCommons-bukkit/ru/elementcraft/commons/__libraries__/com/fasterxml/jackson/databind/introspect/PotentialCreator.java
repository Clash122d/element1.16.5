// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;

public class PotentialCreator
{
    private static final PropertyName[] NO_NAMES;
    private final AnnotatedWithParams _creator;
    private final boolean _isAnnotated;
    private JsonCreator.Mode _creatorMode;
    private PropertyName[] _implicitParamNames;
    private PropertyName[] _explicitParamNames;
    private List<BeanPropertyDefinition> propertyDefs;
    
    public PotentialCreator(final AnnotatedWithParams cr, final JsonCreator.Mode cm) {
        this._creator = cr;
        this._isAnnotated = (cm != null);
        this._creatorMode = ((cm == null) ? JsonCreator.Mode.DEFAULT : cm);
    }
    
    public PotentialCreator overrideMode(final JsonCreator.Mode mode) {
        this._creatorMode = mode;
        return this;
    }
    
    public void assignPropertyDefs(final List<? extends BeanPropertyDefinition> propertyDefs) {
        this.propertyDefs = (List<BeanPropertyDefinition>)propertyDefs;
    }
    
    public PotentialCreator introspectParamNames(final MapperConfig<?> config) {
        if (this._implicitParamNames != null) {
            return this;
        }
        final int paramCount = this._creator.getParameterCount();
        if (paramCount == 0) {
            final PropertyName[] no_NAMES = PotentialCreator.NO_NAMES;
            this._explicitParamNames = no_NAMES;
            this._implicitParamNames = no_NAMES;
            return this;
        }
        this._explicitParamNames = new PropertyName[paramCount];
        this._implicitParamNames = new PropertyName[paramCount];
        final AnnotationIntrospector intr = config.getAnnotationIntrospector();
        for (int i = 0; i < paramCount; ++i) {
            final AnnotatedParameter param = this._creator.getParameter(i);
            final String rawImplName = intr.findImplicitPropertyName(param);
            if (rawImplName != null && !rawImplName.isEmpty()) {
                this._implicitParamNames[i] = PropertyName.construct(rawImplName);
            }
            final PropertyName explName = intr.findNameForDeserialization(param);
            if (explName != null && !explName.isEmpty()) {
                this._explicitParamNames[i] = explName;
            }
        }
        return this;
    }
    
    public PotentialCreator introspectParamNames(final MapperConfig<?> config, final PropertyName[] implicits) {
        if (this._implicitParamNames != null) {
            return this;
        }
        final int paramCount = this._creator.getParameterCount();
        if (paramCount == 0) {
            final PropertyName[] no_NAMES = PotentialCreator.NO_NAMES;
            this._explicitParamNames = no_NAMES;
            this._implicitParamNames = no_NAMES;
            return this;
        }
        this._explicitParamNames = new PropertyName[paramCount];
        this._implicitParamNames = implicits;
        final AnnotationIntrospector intr = config.getAnnotationIntrospector();
        for (int i = 0; i < paramCount; ++i) {
            final AnnotatedParameter param = this._creator.getParameter(i);
            final PropertyName explName = intr.findNameForDeserialization(param);
            if (explName != null && !explName.isEmpty()) {
                this._explicitParamNames[i] = explName;
            }
        }
        return this;
    }
    
    public boolean isAnnotated() {
        return this._isAnnotated;
    }
    
    public AnnotatedWithParams creator() {
        return this._creator;
    }
    
    public JsonCreator.Mode creatorMode() {
        return this._creatorMode;
    }
    
    public JsonCreator.Mode creatorModeOrDefault() {
        if (this._creatorMode == null) {
            return JsonCreator.Mode.DEFAULT;
        }
        return this._creatorMode;
    }
    
    public int paramCount() {
        return this._creator.getParameterCount();
    }
    
    public AnnotatedParameter param(final int ix) {
        return this._creator.getParameter(ix);
    }
    
    public boolean hasExplicitNames() {
        for (int i = 0, end = this._explicitParamNames.length; i < end; ++i) {
            if (this._explicitParamNames[i] != null) {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasNameFor(final int ix) {
        return this._explicitParamNames[ix] != null || this._implicitParamNames[ix] != null;
    }
    
    public boolean hasNameOrInjectForAllParams(final MapperConfig<?> config) {
        final AnnotationIntrospector intr = config.getAnnotationIntrospector();
        for (int i = 0, end = this._implicitParamNames.length; i < end; ++i) {
            if (!this.hasNameFor(i) && (intr == null || intr.findInjectableValue(this._creator.getParameter(i)) == null)) {
                return false;
            }
        }
        return true;
    }
    
    public PropertyName explicitName(final int ix) {
        return this._explicitParamNames[ix];
    }
    
    public PropertyName implicitName(final int ix) {
        return this._implicitParamNames[ix];
    }
    
    public String implicitNameSimple(final int ix) {
        final PropertyName pn = this._implicitParamNames[ix];
        return (pn == null) ? null : pn.getSimpleName();
    }
    
    public BeanPropertyDefinition[] propertyDefs() {
        if (this.propertyDefs == null || this.propertyDefs.isEmpty()) {
            return new BeanPropertyDefinition[0];
        }
        return this.propertyDefs.toArray(new BeanPropertyDefinition[this.propertyDefs.size()]);
    }
    
    @Override
    public String toString() {
        return "(mode=" + this._creatorMode + ")" + this._creator;
    }
    
    static {
        NO_NAMES = new PropertyName[0];
    }
}
