// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi.AttributeSource;

@Deprecated(forRemoval = true)
public abstract class AbstractNonIdentifierAttribute extends AbstractAttribute implements NonIdentifierAttribute
{
    private final AttributeSource source;
    private final SessionFactoryImplementor sessionFactory;
    private final int attributeNumber;
    private final BaselineAttributeInformation attributeInformation;
    
    protected AbstractNonIdentifierAttribute(final AttributeSource source, final SessionFactoryImplementor sessionFactory, final int attributeNumber, final String attributeName, final Type attributeType, final BaselineAttributeInformation attributeInformation) {
        super(attributeName, attributeType);
        this.source = source;
        this.sessionFactory = sessionFactory;
        this.attributeNumber = attributeNumber;
        this.attributeInformation = attributeInformation;
    }
    
    public AttributeSource getSource() {
        return this.source();
    }
    
    protected AttributeSource source() {
        return this.source;
    }
    
    protected SessionFactoryImplementor sessionFactory() {
        return this.sessionFactory;
    }
    
    protected int attributeNumber() {
        return this.attributeNumber;
    }
    
    @Override
    public boolean isLazy() {
        return this.attributeInformation.isLazy();
    }
    
    @Override
    public boolean isInsertable() {
        return this.attributeInformation.isInsertable();
    }
    
    @Override
    public boolean isUpdateable() {
        return this.attributeInformation.isUpdateable();
    }
    
    @Override
    public boolean isNullable() {
        return this.attributeInformation.isNullable();
    }
    
    @Override
    public boolean isDirtyCheckable() {
        return this.attributeInformation.isDirtyCheckable();
    }
    
    @Override
    public boolean isDirtyCheckable(final boolean hasUninitializedProperties) {
        return this.isDirtyCheckable();
    }
    
    @Override
    public boolean isVersionable() {
        return this.attributeInformation.isVersionable();
    }
    
    @Override
    public CascadeStyle getCascadeStyle() {
        return this.attributeInformation.getCascadeStyle();
    }
    
    @Override
    public FetchMode getFetchMode() {
        return this.attributeInformation.getFetchMode();
    }
    
    protected String loggableMetadata() {
        return "non-identifier";
    }
    
    @Override
    public String toString() {
        return "Attribute(name=" + this.getName() + ", type=" + this.getType().getName() + " [" + this.loggableMetadata() + "])";
    }
}
