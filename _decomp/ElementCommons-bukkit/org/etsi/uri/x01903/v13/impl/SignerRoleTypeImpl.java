// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.etsi.uri.x01903.v13.CertifiedRolesListType;
import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.ClaimedRolesListType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.SignerRoleType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignerRoleTypeImpl extends XmlComplexContentImpl implements SignerRoleType
{
    private static final long serialVersionUID = 1L;
    private static final QName CLAIMEDROLES$0;
    private static final QName CERTIFIEDROLES$2;
    
    public SignerRoleTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public ClaimedRolesListType getClaimedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ClaimedRolesListType target = null;
            target = (ClaimedRolesListType)this.get_store().find_element_user(SignerRoleTypeImpl.CLAIMEDROLES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetClaimedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignerRoleTypeImpl.CLAIMEDROLES$0) != 0;
        }
    }
    
    @Override
    public void setClaimedRoles(final ClaimedRolesListType claimedRoles) {
        this.generatedSetterHelperImpl(claimedRoles, SignerRoleTypeImpl.CLAIMEDROLES$0, 0, (short)1);
    }
    
    @Override
    public ClaimedRolesListType addNewClaimedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ClaimedRolesListType target = null;
            target = (ClaimedRolesListType)this.get_store().add_element_user(SignerRoleTypeImpl.CLAIMEDROLES$0);
            return target;
        }
    }
    
    @Override
    public void unsetClaimedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignerRoleTypeImpl.CLAIMEDROLES$0, 0);
        }
    }
    
    @Override
    public CertifiedRolesListType getCertifiedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertifiedRolesListType target = null;
            target = (CertifiedRolesListType)this.get_store().find_element_user(SignerRoleTypeImpl.CERTIFIEDROLES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCertifiedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignerRoleTypeImpl.CERTIFIEDROLES$2) != 0;
        }
    }
    
    @Override
    public void setCertifiedRoles(final CertifiedRolesListType certifiedRoles) {
        this.generatedSetterHelperImpl((XmlObject)certifiedRoles, SignerRoleTypeImpl.CERTIFIEDROLES$2, 0, (short)1);
    }
    
    @Override
    public CertifiedRolesListType addNewCertifiedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertifiedRolesListType target = null;
            target = (CertifiedRolesListType)this.get_store().add_element_user(SignerRoleTypeImpl.CERTIFIEDROLES$2);
            return target;
        }
    }
    
    @Override
    public void unsetCertifiedRoles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignerRoleTypeImpl.CERTIFIEDROLES$2, 0);
        }
    }
    
    static {
        CLAIMEDROLES$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "ClaimedRoles");
        CERTIFIEDROLES$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CertifiedRoles");
    }
}
