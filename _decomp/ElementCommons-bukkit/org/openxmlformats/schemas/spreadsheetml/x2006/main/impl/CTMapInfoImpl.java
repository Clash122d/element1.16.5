// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMap;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSchema;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMapInfo;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTMapInfoImpl extends XmlComplexContentImpl implements CTMapInfo
{
    private static final long serialVersionUID = 1L;
    private static final QName SCHEMA$0;
    private static final QName MAP$2;
    private static final QName SELECTIONNAMESPACES$4;
    
    public CTMapInfoImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTSchema> getSchemaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SchemaList extends AbstractList<CTSchema>
            {
                @Override
                public CTSchema get(final int i) {
                    return CTMapInfoImpl.this.getSchemaArray(i);
                }
                
                @Override
                public CTSchema set(final int i, final CTSchema o) {
                    final CTSchema old = CTMapInfoImpl.this.getSchemaArray(i);
                    CTMapInfoImpl.this.setSchemaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSchema o) {
                    CTMapInfoImpl.this.insertNewSchema(i).set(o);
                }
                
                @Override
                public CTSchema remove(final int i) {
                    final CTSchema old = CTMapInfoImpl.this.getSchemaArray(i);
                    CTMapInfoImpl.this.removeSchema(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTMapInfoImpl.this.sizeOfSchemaArray();
                }
            }
            return new SchemaList();
        }
    }
    
    @Override
    public CTSchema[] getSchemaArray() {
        return this.getXmlObjectArray(CTMapInfoImpl.SCHEMA$0, new CTSchema[0]);
    }
    
    @Override
    public CTSchema getSchemaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchema target = null;
            target = (CTSchema)this.get_store().find_element_user(CTMapInfoImpl.SCHEMA$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSchemaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMapInfoImpl.SCHEMA$0);
        }
    }
    
    @Override
    public void setSchemaArray(final CTSchema[] schemaArray) {
        this.check_orphaned();
        this.arraySetterHelper(schemaArray, CTMapInfoImpl.SCHEMA$0);
    }
    
    @Override
    public void setSchemaArray(final int i, final CTSchema schema) {
        this.generatedSetterHelperImpl(schema, CTMapInfoImpl.SCHEMA$0, i, (short)2);
    }
    
    @Override
    public CTSchema insertNewSchema(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchema target = null;
            target = (CTSchema)this.get_store().insert_element_user(CTMapInfoImpl.SCHEMA$0, i);
            return target;
        }
    }
    
    @Override
    public CTSchema addNewSchema() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchema target = null;
            target = (CTSchema)this.get_store().add_element_user(CTMapInfoImpl.SCHEMA$0);
            return target;
        }
    }
    
    @Override
    public void removeSchema(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMapInfoImpl.SCHEMA$0, i);
        }
    }
    
    @Override
    public List<CTMap> getMapList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MapList extends AbstractList<CTMap>
            {
                @Override
                public CTMap get(final int i) {
                    return CTMapInfoImpl.this.getMapArray(i);
                }
                
                @Override
                public CTMap set(final int i, final CTMap o) {
                    final CTMap old = CTMapInfoImpl.this.getMapArray(i);
                    CTMapInfoImpl.this.setMapArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMap o) {
                    CTMapInfoImpl.this.insertNewMap(i).set(o);
                }
                
                @Override
                public CTMap remove(final int i) {
                    final CTMap old = CTMapInfoImpl.this.getMapArray(i);
                    CTMapInfoImpl.this.removeMap(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTMapInfoImpl.this.sizeOfMapArray();
                }
            }
            return new MapList();
        }
    }
    
    @Override
    public CTMap[] getMapArray() {
        return this.getXmlObjectArray(CTMapInfoImpl.MAP$2, new CTMap[0]);
    }
    
    @Override
    public CTMap getMapArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMap target = null;
            target = (CTMap)this.get_store().find_element_user(CTMapInfoImpl.MAP$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMapArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMapInfoImpl.MAP$2);
        }
    }
    
    @Override
    public void setMapArray(final CTMap[] mapArray) {
        this.check_orphaned();
        this.arraySetterHelper(mapArray, CTMapInfoImpl.MAP$2);
    }
    
    @Override
    public void setMapArray(final int i, final CTMap map) {
        this.generatedSetterHelperImpl(map, CTMapInfoImpl.MAP$2, i, (short)2);
    }
    
    @Override
    public CTMap insertNewMap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMap target = null;
            target = (CTMap)this.get_store().insert_element_user(CTMapInfoImpl.MAP$2, i);
            return target;
        }
    }
    
    @Override
    public CTMap addNewMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMap target = null;
            target = (CTMap)this.get_store().add_element_user(CTMapInfoImpl.MAP$2);
            return target;
        }
    }
    
    @Override
    public void removeMap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMapInfoImpl.MAP$2, i);
        }
    }
    
    @Override
    public String getSelectionNamespaces() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapInfoImpl.SELECTIONNAMESPACES$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSelectionNamespaces() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapInfoImpl.SELECTIONNAMESPACES$4);
            return target;
        }
    }
    
    @Override
    public void setSelectionNamespaces(final String selectionNamespaces) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapInfoImpl.SELECTIONNAMESPACES$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapInfoImpl.SELECTIONNAMESPACES$4);
            }
            target.setStringValue(selectionNamespaces);
        }
    }
    
    @Override
    public void xsetSelectionNamespaces(final XmlString selectionNamespaces) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapInfoImpl.SELECTIONNAMESPACES$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTMapInfoImpl.SELECTIONNAMESPACES$4);
            }
            target.set(selectionNamespaces);
        }
    }
    
    static {
        SCHEMA$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "Schema");
        MAP$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "Map");
        SELECTIONNAMESPACES$4 = new QName("", "SelectionNamespaces");
    }
}
