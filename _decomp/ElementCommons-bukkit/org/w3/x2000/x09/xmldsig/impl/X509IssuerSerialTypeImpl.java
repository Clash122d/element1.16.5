// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.X509IssuerSerialType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class X509IssuerSerialTypeImpl extends XmlComplexContentImpl implements X509IssuerSerialType
{
    private static final long serialVersionUID = 1L;
    private static final QName X509ISSUERNAME$0;
    private static final QName X509SERIALNUMBER$2;
    
    public X509IssuerSerialTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getX509IssuerName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509ISSUERNAME$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetX509IssuerName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509ISSUERNAME$0, 0);
            return target;
        }
    }
    
    @Override
    public void setX509IssuerName(final String x509IssuerName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509ISSUERNAME$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(X509IssuerSerialTypeImpl.X509ISSUERNAME$0);
            }
            target.setStringValue(x509IssuerName);
        }
    }
    
    @Override
    public void xsetX509IssuerName(final XmlString x509IssuerName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509ISSUERNAME$0, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(X509IssuerSerialTypeImpl.X509ISSUERNAME$0);
            }
            target.set(x509IssuerName);
        }
    }
    
    @Override
    public BigInteger getX509SerialNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509SERIALNUMBER$2, 0);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public XmlInteger xgetX509SerialNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509SERIALNUMBER$2, 0);
            return target;
        }
    }
    
    @Override
    public void setX509SerialNumber(final BigInteger x509SerialNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509SERIALNUMBER$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(X509IssuerSerialTypeImpl.X509SERIALNUMBER$2);
            }
            target.setBigIntegerValue(x509SerialNumber);
        }
    }
    
    @Override
    public void xsetX509SerialNumber(final XmlInteger x509SerialNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(X509IssuerSerialTypeImpl.X509SERIALNUMBER$2, 0);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_element_user(X509IssuerSerialTypeImpl.X509SERIALNUMBER$2);
            }
            target.set(x509SerialNumber);
        }
    }
    
    static {
        X509ISSUERNAME$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "X509IssuerName");
        X509SERIALNUMBER$2 = new QName("http://www.w3.org/2000/09/xmldsig#", "X509SerialNumber");
    }
}
