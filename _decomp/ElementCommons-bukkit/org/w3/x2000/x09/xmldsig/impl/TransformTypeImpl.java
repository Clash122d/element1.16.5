// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.TransformType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class TransformTypeImpl extends XmlComplexContentImpl implements TransformType
{
    private static final long serialVersionUID = 1L;
    private static final QName XPATH$0;
    private static final QName ALGORITHM$2;
    
    public TransformTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<String> getXPathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class XPathList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return TransformTypeImpl.this.getXPathArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = TransformTypeImpl.this.getXPathArray(i);
                    TransformTypeImpl.this.setXPathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    TransformTypeImpl.this.insertXPath(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = TransformTypeImpl.this.getXPathArray(i);
                    TransformTypeImpl.this.removeXPath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return TransformTypeImpl.this.sizeOfXPathArray();
                }
            }
            return new XPathList();
        }
    }
    
    @Override
    public String[] getXPathArray() {
        return this.getObjectArray(TransformTypeImpl.XPATH$0, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getXPathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(TransformTypeImpl.XPATH$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetXPathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class XPathList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return TransformTypeImpl.this.xgetXPathArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = TransformTypeImpl.this.xgetXPathArray(i);
                    TransformTypeImpl.this.xsetXPathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    TransformTypeImpl.this.insertNewXPath(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = TransformTypeImpl.this.xgetXPathArray(i);
                    TransformTypeImpl.this.removeXPath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return TransformTypeImpl.this.sizeOfXPathArray();
                }
            }
            return new XPathList();
        }
    }
    
    @Override
    public XmlString[] xgetXPathArray() {
        return this.xgetArray(TransformTypeImpl.XPATH$0, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetXPathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(TransformTypeImpl.XPATH$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfXPathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(TransformTypeImpl.XPATH$0);
        }
    }
    
    @Override
    public void setXPathArray(final String[] xPathArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(xPathArray, TransformTypeImpl.XPATH$0);
        }
    }
    
    @Override
    public void setXPathArray(final int i, final String xPath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(TransformTypeImpl.XPATH$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(xPath);
        }
    }
    
    @Override
    public void xsetXPathArray(final XmlString[] xPathArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(xPathArray, TransformTypeImpl.XPATH$0);
        }
    }
    
    @Override
    public void xsetXPathArray(final int i, final XmlString xPath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(TransformTypeImpl.XPATH$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(xPath);
        }
    }
    
    @Override
    public void insertXPath(final int i, final String xPath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(TransformTypeImpl.XPATH$0, i);
            target.setStringValue(xPath);
        }
    }
    
    @Override
    public void addXPath(final String xPath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(TransformTypeImpl.XPATH$0);
            target.setStringValue(xPath);
        }
    }
    
    @Override
    public XmlString insertNewXPath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(TransformTypeImpl.XPATH$0, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewXPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(TransformTypeImpl.XPATH$0);
            return target;
        }
    }
    
    @Override
    public void removeXPath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(TransformTypeImpl.XPATH$0, i);
        }
    }
    
    @Override
    public String getAlgorithm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(TransformTypeImpl.ALGORITHM$2);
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
            target = (XmlAnyURI)this.get_store().find_attribute_user(TransformTypeImpl.ALGORITHM$2);
            return target;
        }
    }
    
    @Override
    public void setAlgorithm(final String algorithm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(TransformTypeImpl.ALGORITHM$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(TransformTypeImpl.ALGORITHM$2);
            }
            target.setStringValue(algorithm);
        }
    }
    
    @Override
    public void xsetAlgorithm(final XmlAnyURI algorithm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(TransformTypeImpl.ALGORITHM$2);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(TransformTypeImpl.ALGORITHM$2);
            }
            target.set(algorithm);
        }
    }
    
    static {
        XPATH$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "XPath");
        ALGORITHM$2 = new QName("", "Algorithm");
    }
}
