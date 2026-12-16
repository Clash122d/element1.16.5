// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office.impl;

import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.CTSignatureLine;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSignatureLineImpl extends XmlComplexContentImpl implements CTSignatureLine
{
    private static final long serialVersionUID = 1L;
    private static final QName EXT$0;
    private static final QName ISSIGNATURELINE$2;
    private static final QName ID$4;
    private static final QName PROVID$6;
    private static final QName SIGNINGINSTRUCTIONSSET$8;
    private static final QName ALLOWCOMMENTS$10;
    private static final QName SHOWSIGNDATE$12;
    private static final QName SUGGESTEDSIGNER$14;
    private static final QName SUGGESTEDSIGNER2$16;
    private static final QName SUGGESTEDSIGNEREMAIL$18;
    private static final QName SIGNINGINSTRUCTIONS$20;
    private static final QName ADDLXML$22;
    private static final QName SIGPROVURL$24;
    
    public CTSignatureLineImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STExt.Enum getExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.EXT$0);
            if (target == null) {
                return null;
            }
            return (STExt.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STExt xgetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTSignatureLineImpl.EXT$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.EXT$0) != null;
        }
    }
    
    @Override
    public void setExt(final STExt.Enum ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.EXT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.EXT$0);
            }
            target.setEnumValue(ext);
        }
    }
    
    @Override
    public void xsetExt(final STExt ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTSignatureLineImpl.EXT$0);
            if (target == null) {
                target = (STExt)this.get_store().add_attribute_user(CTSignatureLineImpl.EXT$0);
            }
            target.set(ext);
        }
    }
    
    @Override
    public void unsetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.EXT$0);
        }
    }
    
    @Override
    public STTrueFalse.Enum getIssignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetIssignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetIssignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2) != null;
        }
    }
    
    @Override
    public void setIssignatureline(final STTrueFalse.Enum issignatureline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2);
            }
            target.setEnumValue(issignatureline);
        }
    }
    
    @Override
    public void xsetIssignatureline(final STTrueFalse issignatureline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTSignatureLineImpl.ISSIGNATURELINE$2);
            }
            target.set(issignatureline);
        }
    }
    
    @Override
    public void unsetIssignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.ISSIGNATURELINE$2);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ID$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTSignatureLineImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.ID$4) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.ID$4);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STGuid id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTSignatureLineImpl.ID$4);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTSignatureLineImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.ID$4);
        }
    }
    
    @Override
    public String getProvid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.PROVID$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetProvid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTSignatureLineImpl.PROVID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetProvid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.PROVID$6) != null;
        }
    }
    
    @Override
    public void setProvid(final String provid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.PROVID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.PROVID$6);
            }
            target.setStringValue(provid);
        }
    }
    
    @Override
    public void xsetProvid(final STGuid provid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTSignatureLineImpl.PROVID$6);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTSignatureLineImpl.PROVID$6);
            }
            target.set(provid);
        }
    }
    
    @Override
    public void unsetProvid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.PROVID$6);
        }
    }
    
    @Override
    public STTrueFalse.Enum getSigninginstructionsset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetSigninginstructionsset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetSigninginstructionsset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8) != null;
        }
    }
    
    @Override
    public void setSigninginstructionsset(final STTrueFalse.Enum signinginstructionsset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
            }
            target.setEnumValue(signinginstructionsset);
        }
    }
    
    @Override
    public void xsetSigninginstructionsset(final STTrueFalse signinginstructionsset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
            }
            target.set(signinginstructionsset);
        }
    }
    
    @Override
    public void unsetSigninginstructionsset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SIGNINGINSTRUCTIONSSET$8);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowcomments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetAllowcomments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowcomments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10) != null;
        }
    }
    
    @Override
    public void setAllowcomments(final STTrueFalse.Enum allowcomments) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10);
            }
            target.setEnumValue(allowcomments);
        }
    }
    
    @Override
    public void xsetAllowcomments(final STTrueFalse allowcomments) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTSignatureLineImpl.ALLOWCOMMENTS$10);
            }
            target.set(allowcomments);
        }
    }
    
    @Override
    public void unsetAllowcomments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.ALLOWCOMMENTS$10);
        }
    }
    
    @Override
    public STTrueFalse.Enum getShowsigndate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetShowsigndate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetShowsigndate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12) != null;
        }
    }
    
    @Override
    public void setShowsigndate(final STTrueFalse.Enum showsigndate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12);
            }
            target.setEnumValue(showsigndate);
        }
    }
    
    @Override
    public void xsetShowsigndate(final STTrueFalse showsigndate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTSignatureLineImpl.SHOWSIGNDATE$12);
            }
            target.set(showsigndate);
        }
    }
    
    @Override
    public void unsetShowsigndate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SHOWSIGNDATE$12);
        }
    }
    
    @Override
    public String getSuggestedsigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSuggestedsigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetSuggestedsigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14) != null;
        }
    }
    
    @Override
    public void setSuggestedsigner(final String suggestedsigner) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
            }
            target.setStringValue(suggestedsigner);
        }
    }
    
    @Override
    public void xsetSuggestedsigner(final XmlString suggestedsigner) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
            }
            target.set(suggestedsigner);
        }
    }
    
    @Override
    public void unsetSuggestedsigner() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SUGGESTEDSIGNER$14);
        }
    }
    
    @Override
    public String getSuggestedsigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSuggestedsigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetSuggestedsigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16) != null;
        }
    }
    
    @Override
    public void setSuggestedsigner2(final String suggestedsigner2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
            }
            target.setStringValue(suggestedsigner2);
        }
    }
    
    @Override
    public void xsetSuggestedsigner2(final XmlString suggestedsigner2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
            }
            target.set(suggestedsigner2);
        }
    }
    
    @Override
    public void unsetSuggestedsigner2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SUGGESTEDSIGNER2$16);
        }
    }
    
    @Override
    public String getSuggestedsigneremail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSuggestedsigneremail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetSuggestedsigneremail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18) != null;
        }
    }
    
    @Override
    public void setSuggestedsigneremail(final String suggestedsigneremail) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
            }
            target.setStringValue(suggestedsigneremail);
        }
    }
    
    @Override
    public void xsetSuggestedsigneremail(final XmlString suggestedsigneremail) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
            }
            target.set(suggestedsigneremail);
        }
    }
    
    @Override
    public void unsetSuggestedsigneremail() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SUGGESTEDSIGNEREMAIL$18);
        }
    }
    
    @Override
    public String getSigninginstructions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSigninginstructions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetSigninginstructions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20) != null;
        }
    }
    
    @Override
    public void setSigninginstructions(final String signinginstructions) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
            }
            target.setStringValue(signinginstructions);
        }
    }
    
    @Override
    public void xsetSigninginstructions(final XmlString signinginstructions) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
            }
            target.set(signinginstructions);
        }
    }
    
    @Override
    public void unsetSigninginstructions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SIGNINGINSTRUCTIONS$20);
        }
    }
    
    @Override
    public String getAddlxml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ADDLXML$22);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAddlxml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.ADDLXML$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetAddlxml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.ADDLXML$22) != null;
        }
    }
    
    @Override
    public void setAddlxml(final String addlxml) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.ADDLXML$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.ADDLXML$22);
            }
            target.setStringValue(addlxml);
        }
    }
    
    @Override
    public void xsetAddlxml(final XmlString addlxml) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.ADDLXML$22);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSignatureLineImpl.ADDLXML$22);
            }
            target.set(addlxml);
        }
    }
    
    @Override
    public void unsetAddlxml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.ADDLXML$22);
        }
    }
    
    @Override
    public String getSigprovurl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGPROVURL$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSigprovurl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGPROVURL$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetSigprovurl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSignatureLineImpl.SIGPROVURL$24) != null;
        }
    }
    
    @Override
    public void setSigprovurl(final String sigprovurl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGPROVURL$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSignatureLineImpl.SIGPROVURL$24);
            }
            target.setStringValue(sigprovurl);
        }
    }
    
    @Override
    public void xsetSigprovurl(final XmlString sigprovurl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTSignatureLineImpl.SIGPROVURL$24);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTSignatureLineImpl.SIGPROVURL$24);
            }
            target.set(sigprovurl);
        }
    }
    
    @Override
    public void unsetSigprovurl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSignatureLineImpl.SIGPROVURL$24);
        }
    }
    
    static {
        EXT$0 = new QName("urn:schemas-microsoft-com:vml", "ext");
        ISSIGNATURELINE$2 = new QName("", "issignatureline");
        ID$4 = new QName("", "id");
        PROVID$6 = new QName("", "provid");
        SIGNINGINSTRUCTIONSSET$8 = new QName("", "signinginstructionsset");
        ALLOWCOMMENTS$10 = new QName("", "allowcomments");
        SHOWSIGNDATE$12 = new QName("", "showsigndate");
        SUGGESTEDSIGNER$14 = new QName("urn:schemas-microsoft-com:office:office", "suggestedsigner");
        SUGGESTEDSIGNER2$16 = new QName("urn:schemas-microsoft-com:office:office", "suggestedsigner2");
        SUGGESTEDSIGNEREMAIL$18 = new QName("urn:schemas-microsoft-com:office:office", "suggestedsigneremail");
        SIGNINGINSTRUCTIONS$20 = new QName("", "signinginstructions");
        ADDLXML$22 = new QName("", "addlxml");
        SIGPROVURL$24 = new QName("", "sigprovurl");
    }
}
