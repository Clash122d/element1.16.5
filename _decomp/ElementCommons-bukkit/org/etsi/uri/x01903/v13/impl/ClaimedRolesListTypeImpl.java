// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.AnyType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.ClaimedRolesListType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ClaimedRolesListTypeImpl extends XmlComplexContentImpl implements ClaimedRolesListType
{
    private static final long serialVersionUID = 1L;
    private static final QName CLAIMEDROLE$0;
    
    public ClaimedRolesListTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<AnyType> getClaimedRoleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClaimedRoleList extends AbstractList<AnyType>
            {
                @Override
                public AnyType get(final int i) {
                    return ClaimedRolesListTypeImpl.this.getClaimedRoleArray(i);
                }
                
                @Override
                public AnyType set(final int i, final AnyType o) {
                    final AnyType old = ClaimedRolesListTypeImpl.this.getClaimedRoleArray(i);
                    ClaimedRolesListTypeImpl.this.setClaimedRoleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final AnyType o) {
                    ClaimedRolesListTypeImpl.this.insertNewClaimedRole(i).set(o);
                }
                
                @Override
                public AnyType remove(final int i) {
                    final AnyType old = ClaimedRolesListTypeImpl.this.getClaimedRoleArray(i);
                    ClaimedRolesListTypeImpl.this.removeClaimedRole(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return ClaimedRolesListTypeImpl.this.sizeOfClaimedRoleArray();
                }
            }
            return new ClaimedRoleList();
        }
    }
    
    @Override
    public AnyType[] getClaimedRoleArray() {
        return this.getXmlObjectArray(ClaimedRolesListTypeImpl.CLAIMEDROLE$0, new AnyType[0]);
    }
    
    @Override
    public AnyType getClaimedRoleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().find_element_user(ClaimedRolesListTypeImpl.CLAIMEDROLE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfClaimedRoleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ClaimedRolesListTypeImpl.CLAIMEDROLE$0);
        }
    }
    
    @Override
    public void setClaimedRoleArray(final AnyType[] claimedRoleArray) {
        this.check_orphaned();
        this.arraySetterHelper(claimedRoleArray, ClaimedRolesListTypeImpl.CLAIMEDROLE$0);
    }
    
    @Override
    public void setClaimedRoleArray(final int i, final AnyType claimedRole) {
        this.generatedSetterHelperImpl(claimedRole, ClaimedRolesListTypeImpl.CLAIMEDROLE$0, i, (short)2);
    }
    
    @Override
    public AnyType insertNewClaimedRole(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().insert_element_user(ClaimedRolesListTypeImpl.CLAIMEDROLE$0, i);
            return target;
        }
    }
    
    @Override
    public AnyType addNewClaimedRole() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().add_element_user(ClaimedRolesListTypeImpl.CLAIMEDROLE$0);
            return target;
        }
    }
    
    @Override
    public void removeClaimedRole(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ClaimedRolesListTypeImpl.CLAIMEDROLE$0, i);
        }
    }
    
    static {
        CLAIMEDROLE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ClaimedRole");
    }
}
