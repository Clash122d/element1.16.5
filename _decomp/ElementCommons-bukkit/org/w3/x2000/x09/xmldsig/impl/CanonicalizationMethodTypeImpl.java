// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.CanonicalizationMethodType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CanonicalizationMethodTypeImpl extends XmlComplexContentImpl implements CanonicalizationMethodType
{
    private static final long serialVersionUID = 1L;
    private static final QName ALGORITHM$0;
    
    public CanonicalizationMethodTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CanonicalizationMethodTypeImpl.ALGORITHM$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(CanonicalizationMethodTypeImpl.ALGORITHM$0);
            return target;
        }
    }
    
    @Override
    public void setAlgorithm(final String algorithm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CanonicalizationMethodTypeImpl.ALGORITHM$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CanonicalizationMethodTypeImpl.ALGORITHM$0);
            }
            target.setStringValue(algorithm);
        }
    }
    
    @Override
    public void xsetAlgorithm(final XmlAnyURI algorithm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(CanonicalizationMethodTypeImpl.ALGORITHM$0);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(CanonicalizationMethodTypeImpl.ALGORITHM$0);
            }
            target.set(algorithm);
        }
    }
    
    static {
        ALGORITHM$0 = new QName("", "Algorithm");
    }
}
