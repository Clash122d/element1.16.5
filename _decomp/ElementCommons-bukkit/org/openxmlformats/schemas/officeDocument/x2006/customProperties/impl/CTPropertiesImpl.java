// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.customProperties.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.officeDocument.x2006.customProperties.CTProperty;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.customProperties.CTProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPropertiesImpl extends XmlComplexContentImpl implements CTProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName PROPERTY$0;
    
    public CTPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTProperty> getPropertyList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PropertyList extends AbstractList<CTProperty>
            {
                @Override
                public CTProperty get(final int i) {
                    return CTPropertiesImpl.this.getPropertyArray(i);
                }
                
                @Override
                public CTProperty set(final int i, final CTProperty o) {
                    final CTProperty old = CTPropertiesImpl.this.getPropertyArray(i);
                    CTPropertiesImpl.this.setPropertyArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTProperty o) {
                    CTPropertiesImpl.this.insertNewProperty(i).set(o);
                }
                
                @Override
                public CTProperty remove(final int i) {
                    final CTProperty old = CTPropertiesImpl.this.getPropertyArray(i);
                    CTPropertiesImpl.this.removeProperty(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPropertiesImpl.this.sizeOfPropertyArray();
                }
            }
            return new PropertyList();
        }
    }
    
    @Override
    public CTProperty[] getPropertyArray() {
        return this.getXmlObjectArray(CTPropertiesImpl.PROPERTY$0, new CTProperty[0]);
    }
    
    @Override
    public CTProperty getPropertyArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProperty target = null;
            target = (CTProperty)this.get_store().find_element_user(CTPropertiesImpl.PROPERTY$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPropertyArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPropertiesImpl.PROPERTY$0);
        }
    }
    
    @Override
    public void setPropertyArray(final CTProperty[] propertyArray) {
        this.check_orphaned();
        this.arraySetterHelper(propertyArray, CTPropertiesImpl.PROPERTY$0);
    }
    
    @Override
    public void setPropertyArray(final int i, final CTProperty property) {
        this.generatedSetterHelperImpl(property, CTPropertiesImpl.PROPERTY$0, i, (short)2);
    }
    
    @Override
    public CTProperty insertNewProperty(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProperty target = null;
            target = (CTProperty)this.get_store().insert_element_user(CTPropertiesImpl.PROPERTY$0, i);
            return target;
        }
    }
    
    @Override
    public CTProperty addNewProperty() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProperty target = null;
            target = (CTProperty)this.get_store().add_element_user(CTPropertiesImpl.PROPERTY$0);
            return target;
        }
    }
    
    @Override
    public void removeProperty(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPropertiesImpl.PROPERTY$0, i);
        }
    }
    
    static {
        PROPERTY$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/custom-properties", "property");
    }
}
