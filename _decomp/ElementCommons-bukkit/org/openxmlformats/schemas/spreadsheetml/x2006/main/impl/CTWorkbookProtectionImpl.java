// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnsignedShortHex;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookProtection;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTWorkbookProtectionImpl extends XmlComplexContentImpl implements CTWorkbookProtection
{
    private static final long serialVersionUID = 1L;
    private static final QName WORKBOOKPASSWORD$0;
    private static final QName WORKBOOKPASSWORDCHARACTERSET$2;
    private static final QName REVISIONSPASSWORD$4;
    private static final QName REVISIONSPASSWORDCHARACTERSET$6;
    private static final QName LOCKSTRUCTURE$8;
    private static final QName LOCKWINDOWS$10;
    private static final QName LOCKREVISION$12;
    private static final QName REVISIONSALGORITHMNAME$14;
    private static final QName REVISIONSHASHVALUE$16;
    private static final QName REVISIONSSALTVALUE$18;
    private static final QName REVISIONSSPINCOUNT$20;
    private static final QName WORKBOOKALGORITHMNAME$22;
    private static final QName WORKBOOKHASHVALUE$24;
    private static final QName WORKBOOKSALTVALUE$26;
    private static final QName WORKBOOKSPINCOUNT$28;
    
    public CTWorkbookProtectionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public byte[] getWorkbookPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUnsignedShortHex xgetWorkbookPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedShortHex target = null;
            target = (STUnsignedShortHex)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0) != null;
        }
    }
    
    @Override
    public void setWorkbookPassword(final byte[] workbookPassword) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
            }
            target.setByteArrayValue(workbookPassword);
        }
    }
    
    @Override
    public void xsetWorkbookPassword(final STUnsignedShortHex workbookPassword) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedShortHex target = null;
            target = (STUnsignedShortHex)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
            if (target == null) {
                target = (STUnsignedShortHex)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
            }
            target.set(workbookPassword);
        }
    }
    
    @Override
    public void unsetWorkbookPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.WORKBOOKPASSWORD$0);
        }
    }
    
    @Override
    public String getWorkbookPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetWorkbookPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2) != null;
        }
    }
    
    @Override
    public void setWorkbookPasswordCharacterSet(final String workbookPasswordCharacterSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
            }
            target.setStringValue(workbookPasswordCharacterSet);
        }
    }
    
    @Override
    public void xsetWorkbookPasswordCharacterSet(final XmlString workbookPasswordCharacterSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
            }
            target.set(workbookPasswordCharacterSet);
        }
    }
    
    @Override
    public void unsetWorkbookPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.WORKBOOKPASSWORDCHARACTERSET$2);
        }
    }
    
    @Override
    public byte[] getRevisionsPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUnsignedShortHex xgetRevisionsPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedShortHex target = null;
            target = (STUnsignedShortHex)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionsPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4) != null;
        }
    }
    
    @Override
    public void setRevisionsPassword(final byte[] revisionsPassword) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
            }
            target.setByteArrayValue(revisionsPassword);
        }
    }
    
    @Override
    public void xsetRevisionsPassword(final STUnsignedShortHex revisionsPassword) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedShortHex target = null;
            target = (STUnsignedShortHex)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
            if (target == null) {
                target = (STUnsignedShortHex)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
            }
            target.set(revisionsPassword);
        }
    }
    
    @Override
    public void unsetRevisionsPassword() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.REVISIONSPASSWORD$4);
        }
    }
    
    @Override
    public String getRevisionsPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetRevisionsPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionsPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6) != null;
        }
    }
    
    @Override
    public void setRevisionsPasswordCharacterSet(final String revisionsPasswordCharacterSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
            }
            target.setStringValue(revisionsPasswordCharacterSet);
        }
    }
    
    @Override
    public void xsetRevisionsPasswordCharacterSet(final XmlString revisionsPasswordCharacterSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
            }
            target.set(revisionsPasswordCharacterSet);
        }
    }
    
    @Override
    public void unsetRevisionsPasswordCharacterSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.REVISIONSPASSWORDCHARACTERSET$6);
        }
    }
    
    @Override
    public boolean getLockStructure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLockStructure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLockStructure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8) != null;
        }
    }
    
    @Override
    public void setLockStructure(final boolean lockStructure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            }
            target.setBooleanValue(lockStructure);
        }
    }
    
    @Override
    public void xsetLockStructure(final XmlBoolean lockStructure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
            }
            target.set(lockStructure);
        }
    }
    
    @Override
    public void unsetLockStructure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.LOCKSTRUCTURE$8);
        }
    }
    
    @Override
    public boolean getLockWindows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLockWindows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLockWindows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10) != null;
        }
    }
    
    @Override
    public void setLockWindows(final boolean lockWindows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            }
            target.setBooleanValue(lockWindows);
        }
    }
    
    @Override
    public void xsetLockWindows(final XmlBoolean lockWindows) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
            }
            target.set(lockWindows);
        }
    }
    
    @Override
    public void unsetLockWindows() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.LOCKWINDOWS$10);
        }
    }
    
    @Override
    public boolean getLockRevision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookProtectionImpl.LOCKREVISION$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLockRevision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookProtectionImpl.LOCKREVISION$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLockRevision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12) != null;
        }
    }
    
    @Override
    public void setLockRevision(final boolean lockRevision) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12);
            }
            target.setBooleanValue(lockRevision);
        }
    }
    
    @Override
    public void xsetLockRevision(final XmlBoolean lockRevision) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.LOCKREVISION$12);
            }
            target.set(lockRevision);
        }
    }
    
    @Override
    public void unsetLockRevision() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.LOCKREVISION$12);
        }
    }
    
    @Override
    public String getRevisionsAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetRevisionsAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionsAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14) != null;
        }
    }
    
    @Override
    public void setRevisionsAlgorithmName(final String revisionsAlgorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
            }
            target.setStringValue(revisionsAlgorithmName);
        }
    }
    
    @Override
    public void xsetRevisionsAlgorithmName(final STXstring revisionsAlgorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
            }
            target.set(revisionsAlgorithmName);
        }
    }
    
    @Override
    public void unsetRevisionsAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.REVISIONSALGORITHMNAME$14);
        }
    }
    
    @Override
    public byte[] getRevisionsHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetRevisionsHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionsHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16) != null;
        }
    }
    
    @Override
    public void setRevisionsHashValue(final byte[] revisionsHashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
            }
            target.setByteArrayValue(revisionsHashValue);
        }
    }
    
    @Override
    public void xsetRevisionsHashValue(final XmlBase64Binary revisionsHashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
            }
            target.set(revisionsHashValue);
        }
    }
    
    @Override
    public void unsetRevisionsHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.REVISIONSHASHVALUE$16);
        }
    }
    
    @Override
    public byte[] getRevisionsSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetRevisionsSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionsSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18) != null;
        }
    }
    
    @Override
    public void setRevisionsSaltValue(final byte[] revisionsSaltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
            }
            target.setByteArrayValue(revisionsSaltValue);
        }
    }
    
    @Override
    public void xsetRevisionsSaltValue(final XmlBase64Binary revisionsSaltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
            }
            target.set(revisionsSaltValue);
        }
    }
    
    @Override
    public void unsetRevisionsSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.REVISIONSSALTVALUE$18);
        }
    }
    
    @Override
    public long getRevisionsSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetRevisionsSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetRevisionsSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20) != null;
        }
    }
    
    @Override
    public void setRevisionsSpinCount(final long revisionsSpinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
            }
            target.setLongValue(revisionsSpinCount);
        }
    }
    
    @Override
    public void xsetRevisionsSpinCount(final XmlUnsignedInt revisionsSpinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
            }
            target.set(revisionsSpinCount);
        }
    }
    
    @Override
    public void unsetRevisionsSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.REVISIONSSPINCOUNT$20);
        }
    }
    
    @Override
    public String getWorkbookAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetWorkbookAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22) != null;
        }
    }
    
    @Override
    public void setWorkbookAlgorithmName(final String workbookAlgorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
            }
            target.setStringValue(workbookAlgorithmName);
        }
    }
    
    @Override
    public void xsetWorkbookAlgorithmName(final STXstring workbookAlgorithmName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
            }
            target.set(workbookAlgorithmName);
        }
    }
    
    @Override
    public void unsetWorkbookAlgorithmName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.WORKBOOKALGORITHMNAME$22);
        }
    }
    
    @Override
    public byte[] getWorkbookHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetWorkbookHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24) != null;
        }
    }
    
    @Override
    public void setWorkbookHashValue(final byte[] workbookHashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
            }
            target.setByteArrayValue(workbookHashValue);
        }
    }
    
    @Override
    public void xsetWorkbookHashValue(final XmlBase64Binary workbookHashValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
            }
            target.set(workbookHashValue);
        }
    }
    
    @Override
    public void unsetWorkbookHashValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.WORKBOOKHASHVALUE$24);
        }
    }
    
    @Override
    public byte[] getWorkbookSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetWorkbookSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26) != null;
        }
    }
    
    @Override
    public void setWorkbookSaltValue(final byte[] workbookSaltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
            }
            target.setByteArrayValue(workbookSaltValue);
        }
    }
    
    @Override
    public void xsetWorkbookSaltValue(final XmlBase64Binary workbookSaltValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
            }
            target.set(workbookSaltValue);
        }
    }
    
    @Override
    public void unsetWorkbookSaltValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.WORKBOOKSALTVALUE$26);
        }
    }
    
    @Override
    public long getWorkbookSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetWorkbookSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28) != null;
        }
    }
    
    @Override
    public void setWorkbookSpinCount(final long workbookSpinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
            }
            target.setLongValue(workbookSpinCount);
        }
    }
    
    @Override
    public void xsetWorkbookSpinCount(final XmlUnsignedInt workbookSpinCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
            }
            target.set(workbookSpinCount);
        }
    }
    
    @Override
    public void unsetWorkbookSpinCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookProtectionImpl.WORKBOOKSPINCOUNT$28);
        }
    }
    
    static {
        WORKBOOKPASSWORD$0 = new QName("", "workbookPassword");
        WORKBOOKPASSWORDCHARACTERSET$2 = new QName("", "workbookPasswordCharacterSet");
        REVISIONSPASSWORD$4 = new QName("", "revisionsPassword");
        REVISIONSPASSWORDCHARACTERSET$6 = new QName("", "revisionsPasswordCharacterSet");
        LOCKSTRUCTURE$8 = new QName("", "lockStructure");
        LOCKWINDOWS$10 = new QName("", "lockWindows");
        LOCKREVISION$12 = new QName("", "lockRevision");
        REVISIONSALGORITHMNAME$14 = new QName("", "revisionsAlgorithmName");
        REVISIONSHASHVALUE$16 = new QName("", "revisionsHashValue");
        REVISIONSSALTVALUE$18 = new QName("", "revisionsSaltValue");
        REVISIONSSPINCOUNT$20 = new QName("", "revisionsSpinCount");
        WORKBOOKALGORITHMNAME$22 = new QName("", "workbookAlgorithmName");
        WORKBOOKHASHVALUE$24 = new QName("", "workbookHashValue");
        WORKBOOKSALTVALUE$26 = new QName("", "workbookSaltValue");
        WORKBOOKSPINCOUNT$28 = new QName("", "workbookSpinCount");
    }
}
