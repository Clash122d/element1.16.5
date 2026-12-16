// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import com.microsoft.schemas.office.visio.x2012.main.MasterShortcutType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.MasterType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.MastersType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class MastersTypeImpl extends XmlComplexContentImpl implements MastersType
{
    private static final long serialVersionUID = 1L;
    private static final QName MASTER$0;
    private static final QName MASTERSHORTCUT$2;
    
    public MastersTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<MasterType> getMasterList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MasterList extends AbstractList<MasterType>
            {
                @Override
                public MasterType get(final int i) {
                    return MastersTypeImpl.this.getMasterArray(i);
                }
                
                @Override
                public MasterType set(final int i, final MasterType o) {
                    final MasterType old = MastersTypeImpl.this.getMasterArray(i);
                    MastersTypeImpl.this.setMasterArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final MasterType o) {
                    MastersTypeImpl.this.insertNewMaster(i).set(o);
                }
                
                @Override
                public MasterType remove(final int i) {
                    final MasterType old = MastersTypeImpl.this.getMasterArray(i);
                    MastersTypeImpl.this.removeMaster(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return MastersTypeImpl.this.sizeOfMasterArray();
                }
            }
            return new MasterList();
        }
    }
    
    @Override
    public MasterType[] getMasterArray() {
        return this.getXmlObjectArray(MastersTypeImpl.MASTER$0, new MasterType[0]);
    }
    
    @Override
    public MasterType getMasterArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MasterType target = null;
            target = (MasterType)this.get_store().find_element_user(MastersTypeImpl.MASTER$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMasterArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(MastersTypeImpl.MASTER$0);
        }
    }
    
    @Override
    public void setMasterArray(final MasterType[] masterArray) {
        this.check_orphaned();
        this.arraySetterHelper(masterArray, MastersTypeImpl.MASTER$0);
    }
    
    @Override
    public void setMasterArray(final int i, final MasterType master) {
        this.generatedSetterHelperImpl(master, MastersTypeImpl.MASTER$0, i, (short)2);
    }
    
    @Override
    public MasterType insertNewMaster(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MasterType target = null;
            target = (MasterType)this.get_store().insert_element_user(MastersTypeImpl.MASTER$0, i);
            return target;
        }
    }
    
    @Override
    public MasterType addNewMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MasterType target = null;
            target = (MasterType)this.get_store().add_element_user(MastersTypeImpl.MASTER$0);
            return target;
        }
    }
    
    @Override
    public void removeMaster(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(MastersTypeImpl.MASTER$0, i);
        }
    }
    
    @Override
    public List<MasterShortcutType> getMasterShortcutList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MasterShortcutList extends AbstractList<MasterShortcutType>
            {
                @Override
                public MasterShortcutType get(final int i) {
                    return MastersTypeImpl.this.getMasterShortcutArray(i);
                }
                
                @Override
                public MasterShortcutType set(final int i, final MasterShortcutType o) {
                    final MasterShortcutType old = MastersTypeImpl.this.getMasterShortcutArray(i);
                    MastersTypeImpl.this.setMasterShortcutArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final MasterShortcutType o) {
                    MastersTypeImpl.this.insertNewMasterShortcut(i).set((XmlObject)o);
                }
                
                @Override
                public MasterShortcutType remove(final int i) {
                    final MasterShortcutType old = MastersTypeImpl.this.getMasterShortcutArray(i);
                    MastersTypeImpl.this.removeMasterShortcut(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return MastersTypeImpl.this.sizeOfMasterShortcutArray();
                }
            }
            return new MasterShortcutList();
        }
    }
    
    @Override
    public MasterShortcutType[] getMasterShortcutArray() {
        return this.getXmlObjectArray(MastersTypeImpl.MASTERSHORTCUT$2, new MasterShortcutType[0]);
    }
    
    @Override
    public MasterShortcutType getMasterShortcutArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MasterShortcutType target = null;
            target = (MasterShortcutType)this.get_store().find_element_user(MastersTypeImpl.MASTERSHORTCUT$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMasterShortcutArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(MastersTypeImpl.MASTERSHORTCUT$2);
        }
    }
    
    @Override
    public void setMasterShortcutArray(final MasterShortcutType[] masterShortcutArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])masterShortcutArray, MastersTypeImpl.MASTERSHORTCUT$2);
    }
    
    @Override
    public void setMasterShortcutArray(final int i, final MasterShortcutType masterShortcut) {
        this.generatedSetterHelperImpl((XmlObject)masterShortcut, MastersTypeImpl.MASTERSHORTCUT$2, i, (short)2);
    }
    
    @Override
    public MasterShortcutType insertNewMasterShortcut(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MasterShortcutType target = null;
            target = (MasterShortcutType)this.get_store().insert_element_user(MastersTypeImpl.MASTERSHORTCUT$2, i);
            return target;
        }
    }
    
    @Override
    public MasterShortcutType addNewMasterShortcut() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MasterShortcutType target = null;
            target = (MasterShortcutType)this.get_store().add_element_user(MastersTypeImpl.MASTERSHORTCUT$2);
            return target;
        }
    }
    
    @Override
    public void removeMasterShortcut(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(MastersTypeImpl.MASTERSHORTCUT$2, i);
        }
    }
    
    static {
        MASTER$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Master");
        MASTERSHORTCUT$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "MasterShortcut");
    }
}
