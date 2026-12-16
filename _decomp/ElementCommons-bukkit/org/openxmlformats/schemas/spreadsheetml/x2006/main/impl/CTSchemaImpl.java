// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSchema;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSchemaImpl extends XmlComplexContentImpl implements CTSchema
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName SCHEMAREF$2;
    private static final QName NAMESPACE$4;
    private static final QName SCHEMALANGUAGE$6;
    
    public CTSchemaImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.ID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSchemaImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public void setID(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSchemaImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetID(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSchemaImpl.ID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSchemaImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getSchemaRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMAREF$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSchemaRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMAREF$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetSchemaRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSchemaImpl.SCHEMAREF$2) != null;
        }
    }
    
    @Override
    public void setSchemaRef(final String schemaRef) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMAREF$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSchemaImpl.SCHEMAREF$2);
            }
            target.setStringValue(schemaRef);
        }
    }
    
    @Override
    public void xsetSchemaRef(final XmlString schemaRef) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMAREF$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSchemaImpl.SCHEMAREF$2);
            }
            target.set(schemaRef);
        }
    }
    
    @Override
    public void unsetSchemaRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSchemaImpl.SCHEMAREF$2);
        }
    }
    
    @Override
    public String getNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.NAMESPACE$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSchemaImpl.NAMESPACE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSchemaImpl.NAMESPACE$4) != null;
        }
    }
    
    @Override
    public void setNamespace(final String namespace) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.NAMESPACE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSchemaImpl.NAMESPACE$4);
            }
            target.setStringValue(namespace);
        }
    }
    
    @Override
    public void xsetNamespace(final XmlString namespace) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSchemaImpl.NAMESPACE$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSchemaImpl.NAMESPACE$4);
            }
            target.set(namespace);
        }
    }
    
    @Override
    public void unsetNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSchemaImpl.NAMESPACE$4);
        }
    }
    
    @Override
    public String getSchemaLanguage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlToken xgetSchemaLanguage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSchemaLanguage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6) != null;
        }
    }
    
    @Override
    public void setSchemaLanguage(final String schemaLanguage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6);
            }
            target.setStringValue(schemaLanguage);
        }
    }
    
    @Override
    public void xsetSchemaLanguage(final XmlToken schemaLanguage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6);
            if (target == null) {
                target = (XmlToken)this.get_store().add_attribute_user(CTSchemaImpl.SCHEMALANGUAGE$6);
            }
            target.set(schemaLanguage);
        }
    }
    
    @Override
    public void unsetSchemaLanguage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSchemaImpl.SCHEMALANGUAGE$6);
        }
    }
    
    static {
        ID$0 = new QName("", "ID");
        SCHEMAREF$2 = new QName("", "SchemaRef");
        NAMESPACE$4 = new QName("", "Namespace");
        SCHEMALANGUAGE$6 = new QName("", "SchemaLanguage");
    }
}
