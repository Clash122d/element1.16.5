// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.ConnectType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.ConnectsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ConnectsTypeImpl extends XmlComplexContentImpl implements ConnectsType
{
    private static final long serialVersionUID = 1L;
    private static final QName CONNECT$0;
    
    public ConnectsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<ConnectType> getConnectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ConnectList extends AbstractList<ConnectType>
            {
                @Override
                public ConnectType get(final int i) {
                    return ConnectsTypeImpl.this.getConnectArray(i);
                }
                
                @Override
                public ConnectType set(final int i, final ConnectType o) {
                    final ConnectType old = ConnectsTypeImpl.this.getConnectArray(i);
                    ConnectsTypeImpl.this.setConnectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final ConnectType o) {
                    ConnectsTypeImpl.this.insertNewConnect(i).set(o);
                }
                
                @Override
                public ConnectType remove(final int i) {
                    final ConnectType old = ConnectsTypeImpl.this.getConnectArray(i);
                    ConnectsTypeImpl.this.removeConnect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return ConnectsTypeImpl.this.sizeOfConnectArray();
                }
            }
            return new ConnectList();
        }
    }
    
    @Override
    public ConnectType[] getConnectArray() {
        return this.getXmlObjectArray(ConnectsTypeImpl.CONNECT$0, new ConnectType[0]);
    }
    
    @Override
    public ConnectType getConnectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ConnectType target = null;
            target = (ConnectType)this.get_store().find_element_user(ConnectsTypeImpl.CONNECT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfConnectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ConnectsTypeImpl.CONNECT$0);
        }
    }
    
    @Override
    public void setConnectArray(final ConnectType[] connectArray) {
        this.check_orphaned();
        this.arraySetterHelper(connectArray, ConnectsTypeImpl.CONNECT$0);
    }
    
    @Override
    public void setConnectArray(final int i, final ConnectType connect) {
        this.generatedSetterHelperImpl(connect, ConnectsTypeImpl.CONNECT$0, i, (short)2);
    }
    
    @Override
    public ConnectType insertNewConnect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ConnectType target = null;
            target = (ConnectType)this.get_store().insert_element_user(ConnectsTypeImpl.CONNECT$0, i);
            return target;
        }
    }
    
    @Override
    public ConnectType addNewConnect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ConnectType target = null;
            target = (ConnectType)this.get_store().add_element_user(ConnectsTypeImpl.CONNECT$0);
            return target;
        }
    }
    
    @Override
    public void removeConnect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ConnectsTypeImpl.CONNECT$0, i);
        }
    }
    
    static {
        CONNECT$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Connect");
    }
}
