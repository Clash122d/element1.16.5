// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElementRef;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlList;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.IllegalAnnotationException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ID;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.Adapter;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimePropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;

abstract class SingleTypePropertyInfoImpl<T, C, F, M> extends PropertyInfoImpl<T, C, F, M>
{
    private NonElement<T, C> type;
    private final Accessor acc;
    private Transducer xducer;
    
    public SingleTypePropertyInfoImpl(final ClassInfoImpl<T, C, F, M> classInfo, final PropertySeed<T, C, F, M> seed) {
        super(classInfo, seed);
        if (this instanceof RuntimePropertyInfo) {
            Accessor rawAcc = ((RuntimeClassInfoImpl.RuntimePropertySeed)seed).getAccessor();
            if (this.getAdapter() != null && !this.isCollection()) {
                rawAcc = rawAcc.adapt(((RuntimePropertyInfo)this).getAdapter());
            }
            this.acc = rawAcc;
        }
        else {
            this.acc = null;
        }
    }
    
    @Override
    public List<? extends NonElement<T, C>> ref() {
        return Collections.singletonList(this.getTarget());
    }
    
    public NonElement<T, C> getTarget() {
        if (this.type == null) {
            assert this.parent.builder != null : "this method must be called during the build stage";
            this.type = this.parent.builder.getTypeInfo(this.getIndividualType(), this);
        }
        return this.type;
    }
    
    public PropertyInfo<T, C> getSource() {
        return this;
    }
    
    public void link() {
        super.link();
        if (!NonElement.ANYTYPE_NAME.equals(this.type.getTypeName()) && !this.type.isSimpleType() && this.id() != ID.IDREF) {
            this.parent.builder.reportError(new IllegalAnnotationException(Messages.SIMPLE_TYPE_IS_REQUIRED.format(new Object[0]), this.seed));
        }
        if (!this.isCollection() && this.seed.hasAnnotation(XmlList.class)) {
            this.parent.builder.reportError(new IllegalAnnotationException(Messages.XMLLIST_ON_SINGLE_PROPERTY.format(new Object[0]), this));
        }
    }
    
    public Accessor getAccessor() {
        return this.acc;
    }
    
    public Transducer getTransducer() {
        if (this.xducer == null) {
            this.xducer = RuntimeModelBuilder.createTransducer((RuntimeNonElementRef)this);
            if (this.xducer == null) {
                this.xducer = RuntimeBuiltinLeafInfoImpl.STRING;
            }
        }
        return this.xducer;
    }
}
