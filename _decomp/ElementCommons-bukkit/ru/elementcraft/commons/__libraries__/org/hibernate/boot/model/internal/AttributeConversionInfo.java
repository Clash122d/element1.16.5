// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

public class AttributeConversionInfo
{
    private final Class<? extends AttributeConverter<?, ?>> converterClass;
    private final boolean conversionDisabled;
    private final String attributeName;
    private final XAnnotatedElement source;
    
    public AttributeConversionInfo(final Class<? extends AttributeConverter<?, ?>> converterClass, final boolean conversionDisabled, final String attributeName, final XAnnotatedElement source) {
        this.converterClass = converterClass;
        this.conversionDisabled = conversionDisabled;
        this.attributeName = attributeName;
        this.source = source;
    }
    
    public AttributeConversionInfo(final Convert convertAnnotation, final XAnnotatedElement xAnnotatedElement) {
        this(convertAnnotation.converter(), convertAnnotation.disableConversion(), convertAnnotation.attributeName(), xAnnotatedElement);
    }
    
    public String getAttributeName() {
        return this.attributeName;
    }
    
    public Class<? extends AttributeConverter<?, ?>> getConverterClass() {
        return this.converterClass;
    }
    
    public boolean isConversionDisabled() {
        return this.conversionDisabled;
    }
    
    public XAnnotatedElement getSource() {
        return this.source;
    }
}
