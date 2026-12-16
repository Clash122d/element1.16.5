// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CRLIdentifierType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CRLIdentifierTypeImpl extends XmlComplexContentImpl implements CRLIdentifierType
{
    private static final long serialVersionUID = 1L;
    private static final QName ISSUER$0;
    private static final QName ISSUETIME$2;
    private static final QName NUMBER$4;
    private static final QName URI$6;
    
    public CRLIdentifierTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getIssuer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUER$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetIssuer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUER$0, 0);
            return target;
        }
    }
    
    @Override
    public void setIssuer(final String issuer) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUER$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CRLIdentifierTypeImpl.ISSUER$0);
            }
            target.setStringValue(issuer);
        }
    }
    
    @Override
    public void xsetIssuer(final XmlString issuer) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUER$0, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CRLIdentifierTypeImpl.ISSUER$0);
            }
            target.set(issuer);
        }
    }
    
    @Override
    public Calendar getIssueTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUETIME$2, 0);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetIssueTime() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUETIME$2, 0);
            return target;
        }
    }
    
    @Override
    public void setIssueTime(final Calendar issueTime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUETIME$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CRLIdentifierTypeImpl.ISSUETIME$2);
            }
            target.setCalendarValue(issueTime);
        }
    }
    
    @Override
    public void xsetIssueTime(final XmlDateTime issueTime) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_element_user(CRLIdentifierTypeImpl.ISSUETIME$2, 0);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_element_user(CRLIdentifierTypeImpl.ISSUETIME$2);
            }
            target.set(issueTime);
        }
    }
    
    @Override
    public BigInteger getNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CRLIdentifierTypeImpl.NUMBER$4, 0);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public XmlInteger xgetNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CRLIdentifierTypeImpl.NUMBER$4, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CRLIdentifierTypeImpl.NUMBER$4) != 0;
        }
    }
    
    @Override
    public void setNumber(final BigInteger number) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CRLIdentifierTypeImpl.NUMBER$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CRLIdentifierTypeImpl.NUMBER$4);
            }
            target.setBigIntegerValue(number);
        }
    }
    
    @Override
    public void xsetNumber(final XmlInteger number) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CRLIdentifierTypeImpl.NUMBER$4, 0);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_element_user(CRLIdentifierTypeImpl.NUMBER$4);
            }
            target.set(number);
        }
    }
    
    @Override
    public void unsetNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CRLIdentifierTypeImpl.NUMBER$4, 0);
        }
    }
    
    @Override
    public String getURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CRLIdentifierTypeImpl.URI$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(CRLIdentifierTypeImpl.URI$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CRLIdentifierTypeImpl.URI$6) != null;
        }
    }
    
    @Override
    public void setURI(final String uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CRLIdentifierTypeImpl.URI$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CRLIdentifierTypeImpl.URI$6);
            }
            target.setStringValue(uri);
        }
    }
    
    @Override
    public void xsetURI(final XmlAnyURI uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(CRLIdentifierTypeImpl.URI$6);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(CRLIdentifierTypeImpl.URI$6);
            }
            target.set(uri);
        }
    }
    
    @Override
    public void unsetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CRLIdentifierTypeImpl.URI$6);
        }
    }
    
    static {
        ISSUER$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "Issuer");
        ISSUETIME$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "IssueTime");
        NUMBER$4 = new QName("http://uri.etsi.org/01903/v1.3.2#", "Number");
        URI$6 = new QName("", "URI");
    }
}
