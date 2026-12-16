// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.RevocationValuesType;
import org.etsi.uri.x01903.v13.CertificateValuesType;
import org.etsi.uri.x01903.v13.CompleteRevocationRefsType;
import org.etsi.uri.x01903.v13.CompleteCertificateRefsType;
import org.etsi.uri.x01903.v13.XAdESTimeStampType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.CounterSignatureType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.UnsignedSignaturePropertiesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class UnsignedSignaturePropertiesTypeImpl extends XmlComplexContentImpl implements UnsignedSignaturePropertiesType
{
    private static final long serialVersionUID = 1L;
    private static final QName COUNTERSIGNATURE$0;
    private static final QName SIGNATURETIMESTAMP$2;
    private static final QName COMPLETECERTIFICATEREFS$4;
    private static final QName COMPLETEREVOCATIONREFS$6;
    private static final QName ATTRIBUTECERTIFICATEREFS$8;
    private static final QName ATTRIBUTEREVOCATIONREFS$10;
    private static final QName SIGANDREFSTIMESTAMP$12;
    private static final QName REFSONLYTIMESTAMP$14;
    private static final QName CERTIFICATEVALUES$16;
    private static final QName REVOCATIONVALUES$18;
    private static final QName ATTRAUTHORITIESCERTVALUES$20;
    private static final QName ATTRIBUTEREVOCATIONVALUES$22;
    private static final QName ARCHIVETIMESTAMP$24;
    private static final QName ID$26;
    
    public UnsignedSignaturePropertiesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CounterSignatureType> getCounterSignatureList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CounterSignatureList extends AbstractList<CounterSignatureType>
            {
                @Override
                public CounterSignatureType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getCounterSignatureArray(i);
                }
                
                @Override
                public CounterSignatureType set(final int i, final CounterSignatureType o) {
                    final CounterSignatureType old = UnsignedSignaturePropertiesTypeImpl.this.getCounterSignatureArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setCounterSignatureArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CounterSignatureType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewCounterSignature(i).set((XmlObject)o);
                }
                
                @Override
                public CounterSignatureType remove(final int i) {
                    final CounterSignatureType old = UnsignedSignaturePropertiesTypeImpl.this.getCounterSignatureArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeCounterSignature(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfCounterSignatureArray();
                }
            }
            return new CounterSignatureList();
        }
    }
    
    @Override
    public CounterSignatureType[] getCounterSignatureArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0, new CounterSignatureType[0]);
    }
    
    @Override
    public CounterSignatureType getCounterSignatureArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CounterSignatureType target = null;
            target = (CounterSignatureType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCounterSignatureArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0);
        }
    }
    
    @Override
    public void setCounterSignatureArray(final CounterSignatureType[] counterSignatureArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])counterSignatureArray, UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0);
    }
    
    @Override
    public void setCounterSignatureArray(final int i, final CounterSignatureType counterSignature) {
        this.generatedSetterHelperImpl((XmlObject)counterSignature, UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0, i, (short)2);
    }
    
    @Override
    public CounterSignatureType insertNewCounterSignature(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CounterSignatureType target = null;
            target = (CounterSignatureType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0, i);
            return target;
        }
    }
    
    @Override
    public CounterSignatureType addNewCounterSignature() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CounterSignatureType target = null;
            target = (CounterSignatureType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0);
            return target;
        }
    }
    
    @Override
    public void removeCounterSignature(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.COUNTERSIGNATURE$0, i);
        }
    }
    
    @Override
    public List<XAdESTimeStampType> getSignatureTimeStampList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SignatureTimeStampList extends AbstractList<XAdESTimeStampType>
            {
                @Override
                public XAdESTimeStampType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getSignatureTimeStampArray(i);
                }
                
                @Override
                public XAdESTimeStampType set(final int i, final XAdESTimeStampType o) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getSignatureTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setSignatureTimeStampArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XAdESTimeStampType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewSignatureTimeStamp(i).set(o);
                }
                
                @Override
                public XAdESTimeStampType remove(final int i) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getSignatureTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeSignatureTimeStamp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfSignatureTimeStampArray();
                }
            }
            return new SignatureTimeStampList();
        }
    }
    
    @Override
    public XAdESTimeStampType[] getSignatureTimeStampArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2, new XAdESTimeStampType[0]);
    }
    
    @Override
    public XAdESTimeStampType getSignatureTimeStampArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSignatureTimeStampArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2);
        }
    }
    
    @Override
    public void setSignatureTimeStampArray(final XAdESTimeStampType[] signatureTimeStampArray) {
        this.check_orphaned();
        this.arraySetterHelper(signatureTimeStampArray, UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2);
    }
    
    @Override
    public void setSignatureTimeStampArray(final int i, final XAdESTimeStampType signatureTimeStamp) {
        this.generatedSetterHelperImpl(signatureTimeStamp, UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2, i, (short)2);
    }
    
    @Override
    public XAdESTimeStampType insertNewSignatureTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2, i);
            return target;
        }
    }
    
    @Override
    public XAdESTimeStampType addNewSignatureTimeStamp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2);
            return target;
        }
    }
    
    @Override
    public void removeSignatureTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.SIGNATURETIMESTAMP$2, i);
        }
    }
    
    @Override
    public List<CompleteCertificateRefsType> getCompleteCertificateRefsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CompleteCertificateRefsList extends AbstractList<CompleteCertificateRefsType>
            {
                @Override
                public CompleteCertificateRefsType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getCompleteCertificateRefsArray(i);
                }
                
                @Override
                public CompleteCertificateRefsType set(final int i, final CompleteCertificateRefsType o) {
                    final CompleteCertificateRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getCompleteCertificateRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setCompleteCertificateRefsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CompleteCertificateRefsType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewCompleteCertificateRefs(i).set(o);
                }
                
                @Override
                public CompleteCertificateRefsType remove(final int i) {
                    final CompleteCertificateRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getCompleteCertificateRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeCompleteCertificateRefs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfCompleteCertificateRefsArray();
                }
            }
            return new CompleteCertificateRefsList();
        }
    }
    
    @Override
    public CompleteCertificateRefsType[] getCompleteCertificateRefsArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4, new CompleteCertificateRefsType[0]);
    }
    
    @Override
    public CompleteCertificateRefsType getCompleteCertificateRefsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteCertificateRefsType target = null;
            target = (CompleteCertificateRefsType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCompleteCertificateRefsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4);
        }
    }
    
    @Override
    public void setCompleteCertificateRefsArray(final CompleteCertificateRefsType[] completeCertificateRefsArray) {
        this.check_orphaned();
        this.arraySetterHelper(completeCertificateRefsArray, UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4);
    }
    
    @Override
    public void setCompleteCertificateRefsArray(final int i, final CompleteCertificateRefsType completeCertificateRefs) {
        this.generatedSetterHelperImpl(completeCertificateRefs, UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4, i, (short)2);
    }
    
    @Override
    public CompleteCertificateRefsType insertNewCompleteCertificateRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteCertificateRefsType target = null;
            target = (CompleteCertificateRefsType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4, i);
            return target;
        }
    }
    
    @Override
    public CompleteCertificateRefsType addNewCompleteCertificateRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteCertificateRefsType target = null;
            target = (CompleteCertificateRefsType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4);
            return target;
        }
    }
    
    @Override
    public void removeCompleteCertificateRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.COMPLETECERTIFICATEREFS$4, i);
        }
    }
    
    @Override
    public List<CompleteRevocationRefsType> getCompleteRevocationRefsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CompleteRevocationRefsList extends AbstractList<CompleteRevocationRefsType>
            {
                @Override
                public CompleteRevocationRefsType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getCompleteRevocationRefsArray(i);
                }
                
                @Override
                public CompleteRevocationRefsType set(final int i, final CompleteRevocationRefsType o) {
                    final CompleteRevocationRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getCompleteRevocationRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setCompleteRevocationRefsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CompleteRevocationRefsType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewCompleteRevocationRefs(i).set(o);
                }
                
                @Override
                public CompleteRevocationRefsType remove(final int i) {
                    final CompleteRevocationRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getCompleteRevocationRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeCompleteRevocationRefs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfCompleteRevocationRefsArray();
                }
            }
            return new CompleteRevocationRefsList();
        }
    }
    
    @Override
    public CompleteRevocationRefsType[] getCompleteRevocationRefsArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6, new CompleteRevocationRefsType[0]);
    }
    
    @Override
    public CompleteRevocationRefsType getCompleteRevocationRefsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteRevocationRefsType target = null;
            target = (CompleteRevocationRefsType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCompleteRevocationRefsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6);
        }
    }
    
    @Override
    public void setCompleteRevocationRefsArray(final CompleteRevocationRefsType[] completeRevocationRefsArray) {
        this.check_orphaned();
        this.arraySetterHelper(completeRevocationRefsArray, UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6);
    }
    
    @Override
    public void setCompleteRevocationRefsArray(final int i, final CompleteRevocationRefsType completeRevocationRefs) {
        this.generatedSetterHelperImpl(completeRevocationRefs, UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6, i, (short)2);
    }
    
    @Override
    public CompleteRevocationRefsType insertNewCompleteRevocationRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteRevocationRefsType target = null;
            target = (CompleteRevocationRefsType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6, i);
            return target;
        }
    }
    
    @Override
    public CompleteRevocationRefsType addNewCompleteRevocationRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteRevocationRefsType target = null;
            target = (CompleteRevocationRefsType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6);
            return target;
        }
    }
    
    @Override
    public void removeCompleteRevocationRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.COMPLETEREVOCATIONREFS$6, i);
        }
    }
    
    @Override
    public List<CompleteCertificateRefsType> getAttributeCertificateRefsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttributeCertificateRefsList extends AbstractList<CompleteCertificateRefsType>
            {
                @Override
                public CompleteCertificateRefsType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getAttributeCertificateRefsArray(i);
                }
                
                @Override
                public CompleteCertificateRefsType set(final int i, final CompleteCertificateRefsType o) {
                    final CompleteCertificateRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getAttributeCertificateRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setAttributeCertificateRefsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CompleteCertificateRefsType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewAttributeCertificateRefs(i).set(o);
                }
                
                @Override
                public CompleteCertificateRefsType remove(final int i) {
                    final CompleteCertificateRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getAttributeCertificateRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeAttributeCertificateRefs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfAttributeCertificateRefsArray();
                }
            }
            return new AttributeCertificateRefsList();
        }
    }
    
    @Override
    public CompleteCertificateRefsType[] getAttributeCertificateRefsArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8, new CompleteCertificateRefsType[0]);
    }
    
    @Override
    public CompleteCertificateRefsType getAttributeCertificateRefsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteCertificateRefsType target = null;
            target = (CompleteCertificateRefsType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttributeCertificateRefsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8);
        }
    }
    
    @Override
    public void setAttributeCertificateRefsArray(final CompleteCertificateRefsType[] attributeCertificateRefsArray) {
        this.check_orphaned();
        this.arraySetterHelper(attributeCertificateRefsArray, UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8);
    }
    
    @Override
    public void setAttributeCertificateRefsArray(final int i, final CompleteCertificateRefsType attributeCertificateRefs) {
        this.generatedSetterHelperImpl(attributeCertificateRefs, UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8, i, (short)2);
    }
    
    @Override
    public CompleteCertificateRefsType insertNewAttributeCertificateRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteCertificateRefsType target = null;
            target = (CompleteCertificateRefsType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8, i);
            return target;
        }
    }
    
    @Override
    public CompleteCertificateRefsType addNewAttributeCertificateRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteCertificateRefsType target = null;
            target = (CompleteCertificateRefsType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8);
            return target;
        }
    }
    
    @Override
    public void removeAttributeCertificateRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTECERTIFICATEREFS$8, i);
        }
    }
    
    @Override
    public List<CompleteRevocationRefsType> getAttributeRevocationRefsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttributeRevocationRefsList extends AbstractList<CompleteRevocationRefsType>
            {
                @Override
                public CompleteRevocationRefsType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getAttributeRevocationRefsArray(i);
                }
                
                @Override
                public CompleteRevocationRefsType set(final int i, final CompleteRevocationRefsType o) {
                    final CompleteRevocationRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getAttributeRevocationRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setAttributeRevocationRefsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CompleteRevocationRefsType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewAttributeRevocationRefs(i).set(o);
                }
                
                @Override
                public CompleteRevocationRefsType remove(final int i) {
                    final CompleteRevocationRefsType old = UnsignedSignaturePropertiesTypeImpl.this.getAttributeRevocationRefsArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeAttributeRevocationRefs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfAttributeRevocationRefsArray();
                }
            }
            return new AttributeRevocationRefsList();
        }
    }
    
    @Override
    public CompleteRevocationRefsType[] getAttributeRevocationRefsArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10, new CompleteRevocationRefsType[0]);
    }
    
    @Override
    public CompleteRevocationRefsType getAttributeRevocationRefsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteRevocationRefsType target = null;
            target = (CompleteRevocationRefsType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttributeRevocationRefsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10);
        }
    }
    
    @Override
    public void setAttributeRevocationRefsArray(final CompleteRevocationRefsType[] attributeRevocationRefsArray) {
        this.check_orphaned();
        this.arraySetterHelper(attributeRevocationRefsArray, UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10);
    }
    
    @Override
    public void setAttributeRevocationRefsArray(final int i, final CompleteRevocationRefsType attributeRevocationRefs) {
        this.generatedSetterHelperImpl(attributeRevocationRefs, UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10, i, (short)2);
    }
    
    @Override
    public CompleteRevocationRefsType insertNewAttributeRevocationRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteRevocationRefsType target = null;
            target = (CompleteRevocationRefsType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10, i);
            return target;
        }
    }
    
    @Override
    public CompleteRevocationRefsType addNewAttributeRevocationRefs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CompleteRevocationRefsType target = null;
            target = (CompleteRevocationRefsType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10);
            return target;
        }
    }
    
    @Override
    public void removeAttributeRevocationRefs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONREFS$10, i);
        }
    }
    
    @Override
    public List<XAdESTimeStampType> getSigAndRefsTimeStampList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SigAndRefsTimeStampList extends AbstractList<XAdESTimeStampType>
            {
                @Override
                public XAdESTimeStampType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getSigAndRefsTimeStampArray(i);
                }
                
                @Override
                public XAdESTimeStampType set(final int i, final XAdESTimeStampType o) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getSigAndRefsTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setSigAndRefsTimeStampArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XAdESTimeStampType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewSigAndRefsTimeStamp(i).set(o);
                }
                
                @Override
                public XAdESTimeStampType remove(final int i) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getSigAndRefsTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeSigAndRefsTimeStamp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfSigAndRefsTimeStampArray();
                }
            }
            return new SigAndRefsTimeStampList();
        }
    }
    
    @Override
    public XAdESTimeStampType[] getSigAndRefsTimeStampArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12, new XAdESTimeStampType[0]);
    }
    
    @Override
    public XAdESTimeStampType getSigAndRefsTimeStampArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSigAndRefsTimeStampArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12);
        }
    }
    
    @Override
    public void setSigAndRefsTimeStampArray(final XAdESTimeStampType[] sigAndRefsTimeStampArray) {
        this.check_orphaned();
        this.arraySetterHelper(sigAndRefsTimeStampArray, UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12);
    }
    
    @Override
    public void setSigAndRefsTimeStampArray(final int i, final XAdESTimeStampType sigAndRefsTimeStamp) {
        this.generatedSetterHelperImpl(sigAndRefsTimeStamp, UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12, i, (short)2);
    }
    
    @Override
    public XAdESTimeStampType insertNewSigAndRefsTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12, i);
            return target;
        }
    }
    
    @Override
    public XAdESTimeStampType addNewSigAndRefsTimeStamp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12);
            return target;
        }
    }
    
    @Override
    public void removeSigAndRefsTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.SIGANDREFSTIMESTAMP$12, i);
        }
    }
    
    @Override
    public List<XAdESTimeStampType> getRefsOnlyTimeStampList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RefsOnlyTimeStampList extends AbstractList<XAdESTimeStampType>
            {
                @Override
                public XAdESTimeStampType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getRefsOnlyTimeStampArray(i);
                }
                
                @Override
                public XAdESTimeStampType set(final int i, final XAdESTimeStampType o) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getRefsOnlyTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setRefsOnlyTimeStampArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XAdESTimeStampType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewRefsOnlyTimeStamp(i).set(o);
                }
                
                @Override
                public XAdESTimeStampType remove(final int i) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getRefsOnlyTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeRefsOnlyTimeStamp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfRefsOnlyTimeStampArray();
                }
            }
            return new RefsOnlyTimeStampList();
        }
    }
    
    @Override
    public XAdESTimeStampType[] getRefsOnlyTimeStampArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14, new XAdESTimeStampType[0]);
    }
    
    @Override
    public XAdESTimeStampType getRefsOnlyTimeStampArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRefsOnlyTimeStampArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14);
        }
    }
    
    @Override
    public void setRefsOnlyTimeStampArray(final XAdESTimeStampType[] refsOnlyTimeStampArray) {
        this.check_orphaned();
        this.arraySetterHelper(refsOnlyTimeStampArray, UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14);
    }
    
    @Override
    public void setRefsOnlyTimeStampArray(final int i, final XAdESTimeStampType refsOnlyTimeStamp) {
        this.generatedSetterHelperImpl(refsOnlyTimeStamp, UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14, i, (short)2);
    }
    
    @Override
    public XAdESTimeStampType insertNewRefsOnlyTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14, i);
            return target;
        }
    }
    
    @Override
    public XAdESTimeStampType addNewRefsOnlyTimeStamp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14);
            return target;
        }
    }
    
    @Override
    public void removeRefsOnlyTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.REFSONLYTIMESTAMP$14, i);
        }
    }
    
    @Override
    public List<CertificateValuesType> getCertificateValuesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CertificateValuesList extends AbstractList<CertificateValuesType>
            {
                @Override
                public CertificateValuesType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getCertificateValuesArray(i);
                }
                
                @Override
                public CertificateValuesType set(final int i, final CertificateValuesType o) {
                    final CertificateValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getCertificateValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setCertificateValuesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CertificateValuesType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewCertificateValues(i).set(o);
                }
                
                @Override
                public CertificateValuesType remove(final int i) {
                    final CertificateValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getCertificateValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeCertificateValues(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfCertificateValuesArray();
                }
            }
            return new CertificateValuesList();
        }
    }
    
    @Override
    public CertificateValuesType[] getCertificateValuesArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16, new CertificateValuesType[0]);
    }
    
    @Override
    public CertificateValuesType getCertificateValuesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertificateValuesType target = null;
            target = (CertificateValuesType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCertificateValuesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16);
        }
    }
    
    @Override
    public void setCertificateValuesArray(final CertificateValuesType[] certificateValuesArray) {
        this.check_orphaned();
        this.arraySetterHelper(certificateValuesArray, UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16);
    }
    
    @Override
    public void setCertificateValuesArray(final int i, final CertificateValuesType certificateValues) {
        this.generatedSetterHelperImpl(certificateValues, UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16, i, (short)2);
    }
    
    @Override
    public CertificateValuesType insertNewCertificateValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertificateValuesType target = null;
            target = (CertificateValuesType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16, i);
            return target;
        }
    }
    
    @Override
    public CertificateValuesType addNewCertificateValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertificateValuesType target = null;
            target = (CertificateValuesType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16);
            return target;
        }
    }
    
    @Override
    public void removeCertificateValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.CERTIFICATEVALUES$16, i);
        }
    }
    
    @Override
    public List<RevocationValuesType> getRevocationValuesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RevocationValuesList extends AbstractList<RevocationValuesType>
            {
                @Override
                public RevocationValuesType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getRevocationValuesArray(i);
                }
                
                @Override
                public RevocationValuesType set(final int i, final RevocationValuesType o) {
                    final RevocationValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getRevocationValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setRevocationValuesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final RevocationValuesType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewRevocationValues(i).set(o);
                }
                
                @Override
                public RevocationValuesType remove(final int i) {
                    final RevocationValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getRevocationValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeRevocationValues(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfRevocationValuesArray();
                }
            }
            return new RevocationValuesList();
        }
    }
    
    @Override
    public RevocationValuesType[] getRevocationValuesArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18, new RevocationValuesType[0]);
    }
    
    @Override
    public RevocationValuesType getRevocationValuesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RevocationValuesType target = null;
            target = (RevocationValuesType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRevocationValuesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18);
        }
    }
    
    @Override
    public void setRevocationValuesArray(final RevocationValuesType[] revocationValuesArray) {
        this.check_orphaned();
        this.arraySetterHelper(revocationValuesArray, UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18);
    }
    
    @Override
    public void setRevocationValuesArray(final int i, final RevocationValuesType revocationValues) {
        this.generatedSetterHelperImpl(revocationValues, UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18, i, (short)2);
    }
    
    @Override
    public RevocationValuesType insertNewRevocationValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RevocationValuesType target = null;
            target = (RevocationValuesType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18, i);
            return target;
        }
    }
    
    @Override
    public RevocationValuesType addNewRevocationValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RevocationValuesType target = null;
            target = (RevocationValuesType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18);
            return target;
        }
    }
    
    @Override
    public void removeRevocationValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.REVOCATIONVALUES$18, i);
        }
    }
    
    @Override
    public List<CertificateValuesType> getAttrAuthoritiesCertValuesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttrAuthoritiesCertValuesList extends AbstractList<CertificateValuesType>
            {
                @Override
                public CertificateValuesType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getAttrAuthoritiesCertValuesArray(i);
                }
                
                @Override
                public CertificateValuesType set(final int i, final CertificateValuesType o) {
                    final CertificateValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getAttrAuthoritiesCertValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setAttrAuthoritiesCertValuesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CertificateValuesType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewAttrAuthoritiesCertValues(i).set(o);
                }
                
                @Override
                public CertificateValuesType remove(final int i) {
                    final CertificateValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getAttrAuthoritiesCertValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeAttrAuthoritiesCertValues(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfAttrAuthoritiesCertValuesArray();
                }
            }
            return new AttrAuthoritiesCertValuesList();
        }
    }
    
    @Override
    public CertificateValuesType[] getAttrAuthoritiesCertValuesArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20, new CertificateValuesType[0]);
    }
    
    @Override
    public CertificateValuesType getAttrAuthoritiesCertValuesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertificateValuesType target = null;
            target = (CertificateValuesType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttrAuthoritiesCertValuesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20);
        }
    }
    
    @Override
    public void setAttrAuthoritiesCertValuesArray(final CertificateValuesType[] attrAuthoritiesCertValuesArray) {
        this.check_orphaned();
        this.arraySetterHelper(attrAuthoritiesCertValuesArray, UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20);
    }
    
    @Override
    public void setAttrAuthoritiesCertValuesArray(final int i, final CertificateValuesType attrAuthoritiesCertValues) {
        this.generatedSetterHelperImpl(attrAuthoritiesCertValues, UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20, i, (short)2);
    }
    
    @Override
    public CertificateValuesType insertNewAttrAuthoritiesCertValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertificateValuesType target = null;
            target = (CertificateValuesType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20, i);
            return target;
        }
    }
    
    @Override
    public CertificateValuesType addNewAttrAuthoritiesCertValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertificateValuesType target = null;
            target = (CertificateValuesType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20);
            return target;
        }
    }
    
    @Override
    public void removeAttrAuthoritiesCertValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.ATTRAUTHORITIESCERTVALUES$20, i);
        }
    }
    
    @Override
    public List<RevocationValuesType> getAttributeRevocationValuesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttributeRevocationValuesList extends AbstractList<RevocationValuesType>
            {
                @Override
                public RevocationValuesType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getAttributeRevocationValuesArray(i);
                }
                
                @Override
                public RevocationValuesType set(final int i, final RevocationValuesType o) {
                    final RevocationValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getAttributeRevocationValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setAttributeRevocationValuesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final RevocationValuesType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewAttributeRevocationValues(i).set(o);
                }
                
                @Override
                public RevocationValuesType remove(final int i) {
                    final RevocationValuesType old = UnsignedSignaturePropertiesTypeImpl.this.getAttributeRevocationValuesArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeAttributeRevocationValues(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfAttributeRevocationValuesArray();
                }
            }
            return new AttributeRevocationValuesList();
        }
    }
    
    @Override
    public RevocationValuesType[] getAttributeRevocationValuesArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22, new RevocationValuesType[0]);
    }
    
    @Override
    public RevocationValuesType getAttributeRevocationValuesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RevocationValuesType target = null;
            target = (RevocationValuesType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttributeRevocationValuesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22);
        }
    }
    
    @Override
    public void setAttributeRevocationValuesArray(final RevocationValuesType[] attributeRevocationValuesArray) {
        this.check_orphaned();
        this.arraySetterHelper(attributeRevocationValuesArray, UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22);
    }
    
    @Override
    public void setAttributeRevocationValuesArray(final int i, final RevocationValuesType attributeRevocationValues) {
        this.generatedSetterHelperImpl(attributeRevocationValues, UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22, i, (short)2);
    }
    
    @Override
    public RevocationValuesType insertNewAttributeRevocationValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RevocationValuesType target = null;
            target = (RevocationValuesType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22, i);
            return target;
        }
    }
    
    @Override
    public RevocationValuesType addNewAttributeRevocationValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RevocationValuesType target = null;
            target = (RevocationValuesType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22);
            return target;
        }
    }
    
    @Override
    public void removeAttributeRevocationValues(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.ATTRIBUTEREVOCATIONVALUES$22, i);
        }
    }
    
    @Override
    public List<XAdESTimeStampType> getArchiveTimeStampList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ArchiveTimeStampList extends AbstractList<XAdESTimeStampType>
            {
                @Override
                public XAdESTimeStampType get(final int i) {
                    return UnsignedSignaturePropertiesTypeImpl.this.getArchiveTimeStampArray(i);
                }
                
                @Override
                public XAdESTimeStampType set(final int i, final XAdESTimeStampType o) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getArchiveTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.setArchiveTimeStampArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XAdESTimeStampType o) {
                    UnsignedSignaturePropertiesTypeImpl.this.insertNewArchiveTimeStamp(i).set(o);
                }
                
                @Override
                public XAdESTimeStampType remove(final int i) {
                    final XAdESTimeStampType old = UnsignedSignaturePropertiesTypeImpl.this.getArchiveTimeStampArray(i);
                    UnsignedSignaturePropertiesTypeImpl.this.removeArchiveTimeStamp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return UnsignedSignaturePropertiesTypeImpl.this.sizeOfArchiveTimeStampArray();
                }
            }
            return new ArchiveTimeStampList();
        }
    }
    
    @Override
    public XAdESTimeStampType[] getArchiveTimeStampArray() {
        return this.getXmlObjectArray(UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24, new XAdESTimeStampType[0]);
    }
    
    @Override
    public XAdESTimeStampType getArchiveTimeStampArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().find_element_user(UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfArchiveTimeStampArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24);
        }
    }
    
    @Override
    public void setArchiveTimeStampArray(final XAdESTimeStampType[] archiveTimeStampArray) {
        this.check_orphaned();
        this.arraySetterHelper(archiveTimeStampArray, UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24);
    }
    
    @Override
    public void setArchiveTimeStampArray(final int i, final XAdESTimeStampType archiveTimeStamp) {
        this.generatedSetterHelperImpl(archiveTimeStamp, UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24, i, (short)2);
    }
    
    @Override
    public XAdESTimeStampType insertNewArchiveTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().insert_element_user(UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24, i);
            return target;
        }
    }
    
    @Override
    public XAdESTimeStampType addNewArchiveTimeStamp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XAdESTimeStampType target = null;
            target = (XAdESTimeStampType)this.get_store().add_element_user(UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24);
            return target;
        }
    }
    
    @Override
    public void removeArchiveTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(UnsignedSignaturePropertiesTypeImpl.ARCHIVETIMESTAMP$24, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlID xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(UnsignedSignaturePropertiesTypeImpl.ID$26);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(UnsignedSignaturePropertiesTypeImpl.ID$26);
        }
    }
    
    static {
        COUNTERSIGNATURE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CounterSignature");
        SIGNATURETIMESTAMP$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SignatureTimeStamp");
        COMPLETECERTIFICATEREFS$4 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CompleteCertificateRefs");
        COMPLETEREVOCATIONREFS$6 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CompleteRevocationRefs");
        ATTRIBUTECERTIFICATEREFS$8 = new QName("http://uri.etsi.org/01903/v1.3.2#", "AttributeCertificateRefs");
        ATTRIBUTEREVOCATIONREFS$10 = new QName("http://uri.etsi.org/01903/v1.3.2#", "AttributeRevocationRefs");
        SIGANDREFSTIMESTAMP$12 = new QName("http://uri.etsi.org/01903/v1.3.2#", "SigAndRefsTimeStamp");
        REFSONLYTIMESTAMP$14 = new QName("http://uri.etsi.org/01903/v1.3.2#", "RefsOnlyTimeStamp");
        CERTIFICATEVALUES$16 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CertificateValues");
        REVOCATIONVALUES$18 = new QName("http://uri.etsi.org/01903/v1.3.2#", "RevocationValues");
        ATTRAUTHORITIESCERTVALUES$20 = new QName("http://uri.etsi.org/01903/v1.3.2#", "AttrAuthoritiesCertValues");
        ATTRIBUTEREVOCATIONVALUES$22 = new QName("http://uri.etsi.org/01903/v1.3.2#", "AttributeRevocationValues");
        ARCHIVETIMESTAMP$24 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ArchiveTimeStamp");
        ID$26 = new QName("", "Id");
    }
}
