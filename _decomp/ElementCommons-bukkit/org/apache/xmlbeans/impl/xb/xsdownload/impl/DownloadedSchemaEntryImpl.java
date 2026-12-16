// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdownload.impl;

import org.apache.xmlbeans.XmlAnyURI;
import java.util.AbstractList;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.xb.xsdownload.DownloadedSchemaEntry;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class DownloadedSchemaEntryImpl extends XmlComplexContentImpl implements DownloadedSchemaEntry
{
    private static final long serialVersionUID = 1L;
    private static final QName FILENAME$0;
    private static final QName SHA1$2;
    private static final QName SCHEMALOCATION$4;
    private static final QName NAMESPACE$6;
    
    public DownloadedSchemaEntryImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getFilename() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.FILENAME$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlToken xgetFilename() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_element_user(DownloadedSchemaEntryImpl.FILENAME$0, 0);
            return target;
        }
    }
    
    @Override
    public void setFilename(final String filename) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.FILENAME$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(DownloadedSchemaEntryImpl.FILENAME$0);
            }
            target.setStringValue(filename);
        }
    }
    
    @Override
    public void xsetFilename(final XmlToken filename) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_element_user(DownloadedSchemaEntryImpl.FILENAME$0, 0);
            if (target == null) {
                target = (XmlToken)this.get_store().add_element_user(DownloadedSchemaEntryImpl.FILENAME$0);
            }
            target.set(filename);
        }
    }
    
    @Override
    public String getSha1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SHA1$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlToken xgetSha1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SHA1$2, 0);
            return target;
        }
    }
    
    @Override
    public void setSha1(final String sha1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SHA1$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(DownloadedSchemaEntryImpl.SHA1$2);
            }
            target.setStringValue(sha1);
        }
    }
    
    @Override
    public void xsetSha1(final XmlToken sha1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SHA1$2, 0);
            if (target == null) {
                target = (XmlToken)this.get_store().add_element_user(DownloadedSchemaEntryImpl.SHA1$2);
            }
            target.set(sha1);
        }
    }
    
    @Override
    public List<String> getSchemaLocationList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SchemaLocationList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return DownloadedSchemaEntryImpl.this.getSchemaLocationArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = DownloadedSchemaEntryImpl.this.getSchemaLocationArray(i);
                    DownloadedSchemaEntryImpl.this.setSchemaLocationArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    DownloadedSchemaEntryImpl.this.insertSchemaLocation(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = DownloadedSchemaEntryImpl.this.getSchemaLocationArray(i);
                    DownloadedSchemaEntryImpl.this.removeSchemaLocation(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return DownloadedSchemaEntryImpl.this.sizeOfSchemaLocationArray();
                }
            }
            return new SchemaLocationList();
        }
    }
    
    @Override
    public String[] getSchemaLocationArray() {
        return this.getObjectArray(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getSchemaLocationArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlAnyURI> xgetSchemaLocationList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SchemaLocationList extends AbstractList<XmlAnyURI>
            {
                @Override
                public XmlAnyURI get(final int i) {
                    return DownloadedSchemaEntryImpl.this.xgetSchemaLocationArray(i);
                }
                
                @Override
                public XmlAnyURI set(final int i, final XmlAnyURI o) {
                    final XmlAnyURI old = DownloadedSchemaEntryImpl.this.xgetSchemaLocationArray(i);
                    DownloadedSchemaEntryImpl.this.xsetSchemaLocationArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlAnyURI o) {
                    DownloadedSchemaEntryImpl.this.insertNewSchemaLocation(i).set(o);
                }
                
                @Override
                public XmlAnyURI remove(final int i) {
                    final XmlAnyURI old = DownloadedSchemaEntryImpl.this.xgetSchemaLocationArray(i);
                    DownloadedSchemaEntryImpl.this.removeSchemaLocation(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return DownloadedSchemaEntryImpl.this.sizeOfSchemaLocationArray();
                }
            }
            return new SchemaLocationList();
        }
    }
    
    @Override
    public XmlAnyURI[] xgetSchemaLocationArray() {
        return this.xgetArray(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, XmlAnyURI[]::new);
    }
    
    @Override
    public XmlAnyURI xgetSchemaLocationArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSchemaLocationArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DownloadedSchemaEntryImpl.SCHEMALOCATION$4);
        }
    }
    
    @Override
    public void setSchemaLocationArray(final String[] schemaLocationArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(schemaLocationArray, DownloadedSchemaEntryImpl.SCHEMALOCATION$4);
        }
    }
    
    @Override
    public void setSchemaLocationArray(final int i, final String schemaLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(schemaLocation);
        }
    }
    
    @Override
    public void xsetSchemaLocationArray(final XmlAnyURI[] schemaLocationArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(schemaLocationArray, DownloadedSchemaEntryImpl.SCHEMALOCATION$4);
        }
    }
    
    @Override
    public void xsetSchemaLocationArray(final int i, final XmlAnyURI schemaLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(schemaLocation);
        }
    }
    
    @Override
    public void insertSchemaLocation(final int i, final String schemaLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
            target.setStringValue(schemaLocation);
        }
    }
    
    @Override
    public void addSchemaLocation(final String schemaLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4);
            target.setStringValue(schemaLocation);
        }
    }
    
    @Override
    public XmlAnyURI insertNewSchemaLocation(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().insert_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
            return target;
        }
    }
    
    @Override
    public XmlAnyURI addNewSchemaLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().add_element_user(DownloadedSchemaEntryImpl.SCHEMALOCATION$4);
            return target;
        }
    }
    
    @Override
    public void removeSchemaLocation(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DownloadedSchemaEntryImpl.SCHEMALOCATION$4, i);
        }
    }
    
    @Override
    public String getNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.NAMESPACE$6, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_element_user(DownloadedSchemaEntryImpl.NAMESPACE$6, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DownloadedSchemaEntryImpl.NAMESPACE$6) != 0;
        }
    }
    
    @Override
    public void setNamespace(final String namespace) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DownloadedSchemaEntryImpl.NAMESPACE$6, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(DownloadedSchemaEntryImpl.NAMESPACE$6);
            }
            target.setStringValue(namespace);
        }
    }
    
    @Override
    public void xsetNamespace(final XmlAnyURI namespace) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_element_user(DownloadedSchemaEntryImpl.NAMESPACE$6, 0);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_element_user(DownloadedSchemaEntryImpl.NAMESPACE$6);
            }
            target.set(namespace);
        }
    }
    
    @Override
    public void unsetNamespace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DownloadedSchemaEntryImpl.NAMESPACE$6, 0);
        }
    }
    
    static {
        FILENAME$0 = new QName("http://www.bea.com/2003/01/xmlbean/xsdownload", "filename");
        SHA1$2 = new QName("http://www.bea.com/2003/01/xmlbean/xsdownload", "sha1");
        SCHEMALOCATION$4 = new QName("http://www.bea.com/2003/01/xmlbean/xsdownload", "schemaLocation");
        NAMESPACE$6 = new QName("http://www.bea.com/2003/01/xmlbean/xsdownload", "namespace");
    }
}
