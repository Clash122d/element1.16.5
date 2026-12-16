// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.AnyType;
import org.etsi.uri.x01903.v13.EncapsulatedPKIDataType;
import org.w3.x2000.x09.xmldsig.CanonicalizationMethodType;
import org.etsi.uri.x01903.v13.ReferenceInfoType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.IncludeType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.GenericTimeStampType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class GenericTimeStampTypeImpl extends XmlComplexContentImpl implements GenericTimeStampType
{
    private static final long serialVersionUID = 1L;
    private static final QName INCLUDE$0;
    private static final QName REFERENCEINFO$2;
    private static final QName CANONICALIZATIONMETHOD$4;
    private static final QName ENCAPSULATEDTIMESTAMP$6;
    private static final QName XMLTIMESTAMP$8;
    private static final QName ID$10;
    
    public GenericTimeStampTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<IncludeType> getIncludeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IncludeList extends AbstractList<IncludeType>
            {
                @Override
                public IncludeType get(final int i) {
                    return GenericTimeStampTypeImpl.this.getIncludeArray(i);
                }
                
                @Override
                public IncludeType set(final int i, final IncludeType o) {
                    final IncludeType old = GenericTimeStampTypeImpl.this.getIncludeArray(i);
                    GenericTimeStampTypeImpl.this.setIncludeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final IncludeType o) {
                    GenericTimeStampTypeImpl.this.insertNewInclude(i).set((XmlObject)o);
                }
                
                @Override
                public IncludeType remove(final int i) {
                    final IncludeType old = GenericTimeStampTypeImpl.this.getIncludeArray(i);
                    GenericTimeStampTypeImpl.this.removeInclude(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return GenericTimeStampTypeImpl.this.sizeOfIncludeArray();
                }
            }
            return new IncludeList();
        }
    }
    
    @Override
    public IncludeType[] getIncludeArray() {
        return this.getXmlObjectArray(GenericTimeStampTypeImpl.INCLUDE$0, new IncludeType[0]);
    }
    
    @Override
    public IncludeType getIncludeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            IncludeType target = null;
            target = (IncludeType)this.get_store().find_element_user(GenericTimeStampTypeImpl.INCLUDE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfIncludeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(GenericTimeStampTypeImpl.INCLUDE$0);
        }
    }
    
    @Override
    public void setIncludeArray(final IncludeType[] includeArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])includeArray, GenericTimeStampTypeImpl.INCLUDE$0);
    }
    
    @Override
    public void setIncludeArray(final int i, final IncludeType include) {
        this.generatedSetterHelperImpl((XmlObject)include, GenericTimeStampTypeImpl.INCLUDE$0, i, (short)2);
    }
    
    @Override
    public IncludeType insertNewInclude(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            IncludeType target = null;
            target = (IncludeType)this.get_store().insert_element_user(GenericTimeStampTypeImpl.INCLUDE$0, i);
            return target;
        }
    }
    
    @Override
    public IncludeType addNewInclude() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            IncludeType target = null;
            target = (IncludeType)this.get_store().add_element_user(GenericTimeStampTypeImpl.INCLUDE$0);
            return target;
        }
    }
    
    @Override
    public void removeInclude(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(GenericTimeStampTypeImpl.INCLUDE$0, i);
        }
    }
    
    @Override
    public List<ReferenceInfoType> getReferenceInfoList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ReferenceInfoList extends AbstractList<ReferenceInfoType>
            {
                @Override
                public ReferenceInfoType get(final int i) {
                    return GenericTimeStampTypeImpl.this.getReferenceInfoArray(i);
                }
                
                @Override
                public ReferenceInfoType set(final int i, final ReferenceInfoType o) {
                    final ReferenceInfoType old = GenericTimeStampTypeImpl.this.getReferenceInfoArray(i);
                    GenericTimeStampTypeImpl.this.setReferenceInfoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final ReferenceInfoType o) {
                    GenericTimeStampTypeImpl.this.insertNewReferenceInfo(i).set((XmlObject)o);
                }
                
                @Override
                public ReferenceInfoType remove(final int i) {
                    final ReferenceInfoType old = GenericTimeStampTypeImpl.this.getReferenceInfoArray(i);
                    GenericTimeStampTypeImpl.this.removeReferenceInfo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return GenericTimeStampTypeImpl.this.sizeOfReferenceInfoArray();
                }
            }
            return new ReferenceInfoList();
        }
    }
    
    @Override
    public ReferenceInfoType[] getReferenceInfoArray() {
        return this.getXmlObjectArray(GenericTimeStampTypeImpl.REFERENCEINFO$2, new ReferenceInfoType[0]);
    }
    
    @Override
    public ReferenceInfoType getReferenceInfoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ReferenceInfoType target = null;
            target = (ReferenceInfoType)this.get_store().find_element_user(GenericTimeStampTypeImpl.REFERENCEINFO$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfReferenceInfoArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(GenericTimeStampTypeImpl.REFERENCEINFO$2);
        }
    }
    
    @Override
    public void setReferenceInfoArray(final ReferenceInfoType[] referenceInfoArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])referenceInfoArray, GenericTimeStampTypeImpl.REFERENCEINFO$2);
    }
    
    @Override
    public void setReferenceInfoArray(final int i, final ReferenceInfoType referenceInfo) {
        this.generatedSetterHelperImpl((XmlObject)referenceInfo, GenericTimeStampTypeImpl.REFERENCEINFO$2, i, (short)2);
    }
    
    @Override
    public ReferenceInfoType insertNewReferenceInfo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ReferenceInfoType target = null;
            target = (ReferenceInfoType)this.get_store().insert_element_user(GenericTimeStampTypeImpl.REFERENCEINFO$2, i);
            return target;
        }
    }
    
    @Override
    public ReferenceInfoType addNewReferenceInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ReferenceInfoType target = null;
            target = (ReferenceInfoType)this.get_store().add_element_user(GenericTimeStampTypeImpl.REFERENCEINFO$2);
            return target;
        }
    }
    
    @Override
    public void removeReferenceInfo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(GenericTimeStampTypeImpl.REFERENCEINFO$2, i);
        }
    }
    
    @Override
    public CanonicalizationMethodType getCanonicalizationMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CanonicalizationMethodType target = null;
            target = (CanonicalizationMethodType)this.get_store().find_element_user(GenericTimeStampTypeImpl.CANONICALIZATIONMETHOD$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCanonicalizationMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(GenericTimeStampTypeImpl.CANONICALIZATIONMETHOD$4) != 0;
        }
    }
    
    @Override
    public void setCanonicalizationMethod(final CanonicalizationMethodType canonicalizationMethod) {
        this.generatedSetterHelperImpl(canonicalizationMethod, GenericTimeStampTypeImpl.CANONICALIZATIONMETHOD$4, 0, (short)1);
    }
    
    @Override
    public CanonicalizationMethodType addNewCanonicalizationMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CanonicalizationMethodType target = null;
            target = (CanonicalizationMethodType)this.get_store().add_element_user(GenericTimeStampTypeImpl.CANONICALIZATIONMETHOD$4);
            return target;
        }
    }
    
    @Override
    public void unsetCanonicalizationMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(GenericTimeStampTypeImpl.CANONICALIZATIONMETHOD$4, 0);
        }
    }
    
    @Override
    public List<EncapsulatedPKIDataType> getEncapsulatedTimeStampList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EncapsulatedTimeStampList extends AbstractList<EncapsulatedPKIDataType>
            {
                @Override
                public EncapsulatedPKIDataType get(final int i) {
                    return GenericTimeStampTypeImpl.this.getEncapsulatedTimeStampArray(i);
                }
                
                @Override
                public EncapsulatedPKIDataType set(final int i, final EncapsulatedPKIDataType o) {
                    final EncapsulatedPKIDataType old = GenericTimeStampTypeImpl.this.getEncapsulatedTimeStampArray(i);
                    GenericTimeStampTypeImpl.this.setEncapsulatedTimeStampArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final EncapsulatedPKIDataType o) {
                    GenericTimeStampTypeImpl.this.insertNewEncapsulatedTimeStamp(i).set(o);
                }
                
                @Override
                public EncapsulatedPKIDataType remove(final int i) {
                    final EncapsulatedPKIDataType old = GenericTimeStampTypeImpl.this.getEncapsulatedTimeStampArray(i);
                    GenericTimeStampTypeImpl.this.removeEncapsulatedTimeStamp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return GenericTimeStampTypeImpl.this.sizeOfEncapsulatedTimeStampArray();
                }
            }
            return new EncapsulatedTimeStampList();
        }
    }
    
    @Override
    public EncapsulatedPKIDataType[] getEncapsulatedTimeStampArray() {
        return this.getXmlObjectArray(GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6, new EncapsulatedPKIDataType[0]);
    }
    
    @Override
    public EncapsulatedPKIDataType getEncapsulatedTimeStampArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().find_element_user(GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEncapsulatedTimeStampArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6);
        }
    }
    
    @Override
    public void setEncapsulatedTimeStampArray(final EncapsulatedPKIDataType[] encapsulatedTimeStampArray) {
        this.check_orphaned();
        this.arraySetterHelper(encapsulatedTimeStampArray, GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6);
    }
    
    @Override
    public void setEncapsulatedTimeStampArray(final int i, final EncapsulatedPKIDataType encapsulatedTimeStamp) {
        this.generatedSetterHelperImpl(encapsulatedTimeStamp, GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6, i, (short)2);
    }
    
    @Override
    public EncapsulatedPKIDataType insertNewEncapsulatedTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().insert_element_user(GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6, i);
            return target;
        }
    }
    
    @Override
    public EncapsulatedPKIDataType addNewEncapsulatedTimeStamp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().add_element_user(GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6);
            return target;
        }
    }
    
    @Override
    public void removeEncapsulatedTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(GenericTimeStampTypeImpl.ENCAPSULATEDTIMESTAMP$6, i);
        }
    }
    
    @Override
    public List<AnyType> getXMLTimeStampList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class XMLTimeStampList extends AbstractList<AnyType>
            {
                @Override
                public AnyType get(final int i) {
                    return GenericTimeStampTypeImpl.this.getXMLTimeStampArray(i);
                }
                
                @Override
                public AnyType set(final int i, final AnyType o) {
                    final AnyType old = GenericTimeStampTypeImpl.this.getXMLTimeStampArray(i);
                    GenericTimeStampTypeImpl.this.setXMLTimeStampArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final AnyType o) {
                    GenericTimeStampTypeImpl.this.insertNewXMLTimeStamp(i).set(o);
                }
                
                @Override
                public AnyType remove(final int i) {
                    final AnyType old = GenericTimeStampTypeImpl.this.getXMLTimeStampArray(i);
                    GenericTimeStampTypeImpl.this.removeXMLTimeStamp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return GenericTimeStampTypeImpl.this.sizeOfXMLTimeStampArray();
                }
            }
            return new XMLTimeStampList();
        }
    }
    
    @Override
    public AnyType[] getXMLTimeStampArray() {
        return this.getXmlObjectArray(GenericTimeStampTypeImpl.XMLTIMESTAMP$8, new AnyType[0]);
    }
    
    @Override
    public AnyType getXMLTimeStampArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().find_element_user(GenericTimeStampTypeImpl.XMLTIMESTAMP$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfXMLTimeStampArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(GenericTimeStampTypeImpl.XMLTIMESTAMP$8);
        }
    }
    
    @Override
    public void setXMLTimeStampArray(final AnyType[] xmlTimeStampArray) {
        this.check_orphaned();
        this.arraySetterHelper(xmlTimeStampArray, GenericTimeStampTypeImpl.XMLTIMESTAMP$8);
    }
    
    @Override
    public void setXMLTimeStampArray(final int i, final AnyType xmlTimeStamp) {
        this.generatedSetterHelperImpl(xmlTimeStamp, GenericTimeStampTypeImpl.XMLTIMESTAMP$8, i, (short)2);
    }
    
    @Override
    public AnyType insertNewXMLTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().insert_element_user(GenericTimeStampTypeImpl.XMLTIMESTAMP$8, i);
            return target;
        }
    }
    
    @Override
    public AnyType addNewXMLTimeStamp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().add_element_user(GenericTimeStampTypeImpl.XMLTIMESTAMP$8);
            return target;
        }
    }
    
    @Override
    public void removeXMLTimeStamp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(GenericTimeStampTypeImpl.XMLTIMESTAMP$8, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(GenericTimeStampTypeImpl.ID$10);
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
            target = (XmlID)this.get_store().find_attribute_user(GenericTimeStampTypeImpl.ID$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(GenericTimeStampTypeImpl.ID$10) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(GenericTimeStampTypeImpl.ID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(GenericTimeStampTypeImpl.ID$10);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(GenericTimeStampTypeImpl.ID$10);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(GenericTimeStampTypeImpl.ID$10);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(GenericTimeStampTypeImpl.ID$10);
        }
    }
    
    static {
        INCLUDE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "Include");
        REFERENCEINFO$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ReferenceInfo");
        CANONICALIZATIONMETHOD$4 = new QName("http://www.w3.org/2000/09/xmldsig#", "CanonicalizationMethod");
        ENCAPSULATEDTIMESTAMP$6 = new QName("http://uri.etsi.org/01903/v1.3.2#", "EncapsulatedTimeStamp");
        XMLTIMESTAMP$8 = new QName("http://uri.etsi.org/01903/v1.3.2#", "XMLTimeStamp");
        ID$10 = new QName("", "Id");
    }
}
