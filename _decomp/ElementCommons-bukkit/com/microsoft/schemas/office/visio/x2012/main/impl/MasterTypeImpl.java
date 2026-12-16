// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlUnsignedShort;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.IconType;
import com.microsoft.schemas.office.visio.x2012.main.RelType;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.PageSheetType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.MasterType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class MasterTypeImpl extends XmlComplexContentImpl implements MasterType
{
    private static final long serialVersionUID = 1L;
    private static final QName PAGESHEET$0;
    private static final QName REL$2;
    private static final QName ICON$4;
    private static final QName ID$6;
    private static final QName BASEID$8;
    private static final QName UNIQUEID$10;
    private static final QName MATCHBYNAME$12;
    private static final QName NAME$14;
    private static final QName NAMEU$16;
    private static final QName ISCUSTOMNAME$18;
    private static final QName ISCUSTOMNAMEU$20;
    private static final QName ICONSIZE$22;
    private static final QName PATTERNFLAGS$24;
    private static final QName PROMPT$26;
    private static final QName HIDDEN$28;
    private static final QName ICONUPDATE$30;
    private static final QName ALIGNNAME$32;
    private static final QName MASTERTYPE$34;
    
    public MasterTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public PageSheetType getPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageSheetType target = null;
            target = (PageSheetType)this.get_store().find_element_user(MasterTypeImpl.PAGESHEET$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(MasterTypeImpl.PAGESHEET$0) != 0;
        }
    }
    
    @Override
    public void setPageSheet(final PageSheetType pageSheet) {
        this.generatedSetterHelperImpl(pageSheet, MasterTypeImpl.PAGESHEET$0, 0, (short)1);
    }
    
    @Override
    public PageSheetType addNewPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageSheetType target = null;
            target = (PageSheetType)this.get_store().add_element_user(MasterTypeImpl.PAGESHEET$0);
            return target;
        }
    }
    
    @Override
    public void unsetPageSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(MasterTypeImpl.PAGESHEET$0, 0);
        }
    }
    
    @Override
    public RelType getRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RelType target = null;
            target = (RelType)this.get_store().find_element_user(MasterTypeImpl.REL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRel(final RelType rel) {
        this.generatedSetterHelperImpl(rel, MasterTypeImpl.REL$2, 0, (short)1);
    }
    
    @Override
    public RelType addNewRel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RelType target = null;
            target = (RelType)this.get_store().add_element_user(MasterTypeImpl.REL$2);
            return target;
        }
    }
    
    @Override
    public IconType getIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            IconType target = null;
            target = (IconType)this.get_store().find_element_user(MasterTypeImpl.ICON$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(MasterTypeImpl.ICON$4) != 0;
        }
    }
    
    @Override
    public void setIcon(final IconType icon) {
        this.generatedSetterHelperImpl((XmlObject)icon, MasterTypeImpl.ICON$4, 0, (short)1);
    }
    
    @Override
    public IconType addNewIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            IconType target = null;
            target = (IconType)this.get_store().add_element_user(MasterTypeImpl.ICON$4);
            return target;
        }
    }
    
    @Override
    public void unsetIcon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(MasterTypeImpl.ICON$4, 0);
        }
    }
    
    @Override
    public long getID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ID$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(MasterTypeImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public void setID(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.ID$6);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetID(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(MasterTypeImpl.ID$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(MasterTypeImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getBaseID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.BASEID$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBaseID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.BASEID$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetBaseID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.BASEID$8) != null;
        }
    }
    
    @Override
    public void setBaseID(final String baseID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.BASEID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.BASEID$8);
            }
            target.setStringValue(baseID);
        }
    }
    
    @Override
    public void xsetBaseID(final XmlString baseID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.BASEID$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(MasterTypeImpl.BASEID$8);
            }
            target.set(baseID);
        }
    }
    
    @Override
    public void unsetBaseID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.BASEID$8);
        }
    }
    
    @Override
    public String getUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.UNIQUEID$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.UNIQUEID$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.UNIQUEID$10) != null;
        }
    }
    
    @Override
    public void setUniqueID(final String uniqueID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.UNIQUEID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.UNIQUEID$10);
            }
            target.setStringValue(uniqueID);
        }
    }
    
    @Override
    public void xsetUniqueID(final XmlString uniqueID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.UNIQUEID$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(MasterTypeImpl.UNIQUEID$10);
            }
            target.set(uniqueID);
        }
    }
    
    @Override
    public void unsetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.UNIQUEID$10);
        }
    }
    
    @Override
    public boolean getMatchByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.MATCHBYNAME$12);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMatchByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.MATCHBYNAME$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetMatchByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.MATCHBYNAME$12) != null;
        }
    }
    
    @Override
    public void setMatchByName(final boolean matchByName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.MATCHBYNAME$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.MATCHBYNAME$12);
            }
            target.setBooleanValue(matchByName);
        }
    }
    
    @Override
    public void xsetMatchByName(final XmlBoolean matchByName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.MATCHBYNAME$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(MasterTypeImpl.MATCHBYNAME$12);
            }
            target.set(matchByName);
        }
    }
    
    @Override
    public void unsetMatchByName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.MATCHBYNAME$12);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.NAME$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.NAME$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.NAME$14) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.NAME$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.NAME$14);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.NAME$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(MasterTypeImpl.NAME$14);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.NAME$14);
        }
    }
    
    @Override
    public String getNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.NAMEU$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.NAMEU$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.NAMEU$16) != null;
        }
    }
    
    @Override
    public void setNameU(final String nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.NAMEU$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.NAMEU$16);
            }
            target.setStringValue(nameU);
        }
    }
    
    @Override
    public void xsetNameU(final XmlString nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.NAMEU$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(MasterTypeImpl.NAMEU$16);
            }
            target.set(nameU);
        }
    }
    
    @Override
    public void unsetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.NAMEU$16);
        }
    }
    
    @Override
    public boolean getIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18) != null;
        }
    }
    
    @Override
    public void setIsCustomName(final boolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18);
            }
            target.setBooleanValue(isCustomName);
        }
    }
    
    @Override
    public void xsetIsCustomName(final XmlBoolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(MasterTypeImpl.ISCUSTOMNAME$18);
            }
            target.set(isCustomName);
        }
    }
    
    @Override
    public void unsetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.ISCUSTOMNAME$18);
        }
    }
    
    @Override
    public boolean getIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20) != null;
        }
    }
    
    @Override
    public void setIsCustomNameU(final boolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20);
            }
            target.setBooleanValue(isCustomNameU);
        }
    }
    
    @Override
    public void xsetIsCustomNameU(final XmlBoolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(MasterTypeImpl.ISCUSTOMNAMEU$20);
            }
            target.set(isCustomNameU);
        }
    }
    
    @Override
    public void unsetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.ISCUSTOMNAMEU$20);
        }
    }
    
    @Override
    public int getIconSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ICONSIZE$22);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlUnsignedShort xgetIconSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.ICONSIZE$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetIconSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.ICONSIZE$22) != null;
        }
    }
    
    @Override
    public void setIconSize(final int iconSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ICONSIZE$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.ICONSIZE$22);
            }
            target.setIntValue(iconSize);
        }
    }
    
    @Override
    public void xsetIconSize(final XmlUnsignedShort iconSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.ICONSIZE$22);
            if (target == null) {
                target = (XmlUnsignedShort)this.get_store().add_attribute_user(MasterTypeImpl.ICONSIZE$22);
            }
            target.set(iconSize);
        }
    }
    
    @Override
    public void unsetIconSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.ICONSIZE$22);
        }
    }
    
    @Override
    public int getPatternFlags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.PATTERNFLAGS$24);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlUnsignedShort xgetPatternFlags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.PATTERNFLAGS$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetPatternFlags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.PATTERNFLAGS$24) != null;
        }
    }
    
    @Override
    public void setPatternFlags(final int patternFlags) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.PATTERNFLAGS$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.PATTERNFLAGS$24);
            }
            target.setIntValue(patternFlags);
        }
    }
    
    @Override
    public void xsetPatternFlags(final XmlUnsignedShort patternFlags) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.PATTERNFLAGS$24);
            if (target == null) {
                target = (XmlUnsignedShort)this.get_store().add_attribute_user(MasterTypeImpl.PATTERNFLAGS$24);
            }
            target.set(patternFlags);
        }
    }
    
    @Override
    public void unsetPatternFlags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.PATTERNFLAGS$24);
        }
    }
    
    @Override
    public String getPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.PROMPT$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.PROMPT$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.PROMPT$26) != null;
        }
    }
    
    @Override
    public void setPrompt(final String prompt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.PROMPT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.PROMPT$26);
            }
            target.setStringValue(prompt);
        }
    }
    
    @Override
    public void xsetPrompt(final XmlString prompt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(MasterTypeImpl.PROMPT$26);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(MasterTypeImpl.PROMPT$26);
            }
            target.set(prompt);
        }
    }
    
    @Override
    public void unsetPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.PROMPT$26);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.HIDDEN$28);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.HIDDEN$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.HIDDEN$28) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.HIDDEN$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.HIDDEN$28);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.HIDDEN$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(MasterTypeImpl.HIDDEN$28);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.HIDDEN$28);
        }
    }
    
    @Override
    public boolean getIconUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ICONUPDATE$30);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIconUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.ICONUPDATE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetIconUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.ICONUPDATE$30) != null;
        }
    }
    
    @Override
    public void setIconUpdate(final boolean iconUpdate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ICONUPDATE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.ICONUPDATE$30);
            }
            target.setBooleanValue(iconUpdate);
        }
    }
    
    @Override
    public void xsetIconUpdate(final XmlBoolean iconUpdate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(MasterTypeImpl.ICONUPDATE$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(MasterTypeImpl.ICONUPDATE$30);
            }
            target.set(iconUpdate);
        }
    }
    
    @Override
    public void unsetIconUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.ICONUPDATE$30);
        }
    }
    
    @Override
    public int getAlignName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ALIGNNAME$32);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlUnsignedShort xgetAlignName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.ALIGNNAME$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.ALIGNNAME$32) != null;
        }
    }
    
    @Override
    public void setAlignName(final int alignName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.ALIGNNAME$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.ALIGNNAME$32);
            }
            target.setIntValue(alignName);
        }
    }
    
    @Override
    public void xsetAlignName(final XmlUnsignedShort alignName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.ALIGNNAME$32);
            if (target == null) {
                target = (XmlUnsignedShort)this.get_store().add_attribute_user(MasterTypeImpl.ALIGNNAME$32);
            }
            target.set(alignName);
        }
    }
    
    @Override
    public void unsetAlignName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.ALIGNNAME$32);
        }
    }
    
    @Override
    public int getMasterType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.MASTERTYPE$34);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlUnsignedShort xgetMasterType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.MASTERTYPE$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetMasterType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MasterTypeImpl.MASTERTYPE$34) != null;
        }
    }
    
    @Override
    public void setMasterType(final int masterType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(MasterTypeImpl.MASTERTYPE$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(MasterTypeImpl.MASTERTYPE$34);
            }
            target.setIntValue(masterType);
        }
    }
    
    @Override
    public void xsetMasterType(final XmlUnsignedShort masterType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedShort target = null;
            target = (XmlUnsignedShort)this.get_store().find_attribute_user(MasterTypeImpl.MASTERTYPE$34);
            if (target == null) {
                target = (XmlUnsignedShort)this.get_store().add_attribute_user(MasterTypeImpl.MASTERTYPE$34);
            }
            target.set(masterType);
        }
    }
    
    @Override
    public void unsetMasterType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(MasterTypeImpl.MASTERTYPE$34);
        }
    }
    
    static {
        PAGESHEET$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "PageSheet");
        REL$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Rel");
        ICON$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Icon");
        ID$6 = new QName("", "ID");
        BASEID$8 = new QName("", "BaseID");
        UNIQUEID$10 = new QName("", "UniqueID");
        MATCHBYNAME$12 = new QName("", "MatchByName");
        NAME$14 = new QName("", "Name");
        NAMEU$16 = new QName("", "NameU");
        ISCUSTOMNAME$18 = new QName("", "IsCustomName");
        ISCUSTOMNAMEU$20 = new QName("", "IsCustomNameU");
        ICONSIZE$22 = new QName("", "IconSize");
        PATTERNFLAGS$24 = new QName("", "PatternFlags");
        PROMPT$26 = new QName("", "Prompt");
        HIDDEN$28 = new QName("", "Hidden");
        ICONUPDATE$30 = new QName("", "IconUpdate");
        ALIGNNAME$32 = new QName("", "AlignName");
        MASTERTYPE$34 = new QName("", "MasterType");
    }
}
