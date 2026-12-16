// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUpdateLinks;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STObjects;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTWorkbookPrImpl extends XmlComplexContentImpl implements CTWorkbookPr
{
    private static final long serialVersionUID = 1L;
    private static final QName DATE1904$0;
    private static final QName SHOWOBJECTS$2;
    private static final QName SHOWBORDERUNSELECTEDTABLES$4;
    private static final QName FILTERPRIVACY$6;
    private static final QName PROMPTEDSOLUTIONS$8;
    private static final QName SHOWINKANNOTATION$10;
    private static final QName BACKUPFILE$12;
    private static final QName SAVEEXTERNALLINKVALUES$14;
    private static final QName UPDATELINKS$16;
    private static final QName CODENAME$18;
    private static final QName HIDEPIVOTFIELDLIST$20;
    private static final QName SHOWPIVOTCHARTFILTER$22;
    private static final QName ALLOWREFRESHQUERY$24;
    private static final QName PUBLISHITEMS$26;
    private static final QName CHECKCOMPATIBILITY$28;
    private static final QName AUTOCOMPRESSPICTURES$30;
    private static final QName REFRESHALLCONNECTIONS$32;
    private static final QName DEFAULTTHEMEVERSION$34;
    
    public CTWorkbookPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.DATE1904$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.DATE1904$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.DATE1904$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.DATE1904$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.DATE1904$0) != null;
        }
    }
    
    @Override
    public void setDate1904(final boolean date1904) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.DATE1904$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.DATE1904$0);
            }
            target.setBooleanValue(date1904);
        }
    }
    
    @Override
    public void xsetDate1904(final XmlBoolean date1904) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.DATE1904$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.DATE1904$0);
            }
            target.set(date1904);
        }
    }
    
    @Override
    public void unsetDate1904() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.DATE1904$0);
        }
    }
    
    @Override
    public STObjects.Enum getShowObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWOBJECTS$2);
            }
            if (target == null) {
                return null;
            }
            return (STObjects.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STObjects xgetShowObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STObjects target = null;
            target = (STObjects)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2);
            if (target == null) {
                target = (STObjects)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWOBJECTS$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2) != null;
        }
    }
    
    @Override
    public void setShowObjects(final STObjects.Enum showObjects) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2);
            }
            target.setEnumValue((StringEnumAbstractBase)showObjects);
        }
    }
    
    @Override
    public void xsetShowObjects(final STObjects showObjects) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STObjects target = null;
            target = (STObjects)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2);
            if (target == null) {
                target = (STObjects)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWOBJECTS$2);
            }
            target.set((XmlObject)showObjects);
        }
    }
    
    @Override
    public void unsetShowObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.SHOWOBJECTS$2);
        }
    }
    
    @Override
    public boolean getShowBorderUnselectedTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowBorderUnselectedTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowBorderUnselectedTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4) != null;
        }
    }
    
    @Override
    public void setShowBorderUnselectedTables(final boolean showBorderUnselectedTables) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            }
            target.setBooleanValue(showBorderUnselectedTables);
        }
    }
    
    @Override
    public void xsetShowBorderUnselectedTables(final XmlBoolean showBorderUnselectedTables) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
            }
            target.set(showBorderUnselectedTables);
        }
    }
    
    @Override
    public void unsetShowBorderUnselectedTables() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.SHOWBORDERUNSELECTEDTABLES$4);
        }
    }
    
    @Override
    public boolean getFilterPrivacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.FILTERPRIVACY$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFilterPrivacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.FILTERPRIVACY$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFilterPrivacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6) != null;
        }
    }
    
    @Override
    public void setFilterPrivacy(final boolean filterPrivacy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6);
            }
            target.setBooleanValue(filterPrivacy);
        }
    }
    
    @Override
    public void xsetFilterPrivacy(final XmlBoolean filterPrivacy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.FILTERPRIVACY$6);
            }
            target.set(filterPrivacy);
        }
    }
    
    @Override
    public void unsetFilterPrivacy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.FILTERPRIVACY$6);
        }
    }
    
    @Override
    public boolean getPromptedSolutions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPromptedSolutions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPromptedSolutions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8) != null;
        }
    }
    
    @Override
    public void setPromptedSolutions(final boolean promptedSolutions) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            }
            target.setBooleanValue(promptedSolutions);
        }
    }
    
    @Override
    public void xsetPromptedSolutions(final XmlBoolean promptedSolutions) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
            }
            target.set(promptedSolutions);
        }
    }
    
    @Override
    public void unsetPromptedSolutions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.PROMPTEDSOLUTIONS$8);
        }
    }
    
    @Override
    public boolean getShowInkAnnotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowInkAnnotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowInkAnnotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10) != null;
        }
    }
    
    @Override
    public void setShowInkAnnotation(final boolean showInkAnnotation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            }
            target.setBooleanValue(showInkAnnotation);
        }
    }
    
    @Override
    public void xsetShowInkAnnotation(final XmlBoolean showInkAnnotation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
            }
            target.set(showInkAnnotation);
        }
    }
    
    @Override
    public void unsetShowInkAnnotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.SHOWINKANNOTATION$10);
        }
    }
    
    @Override
    public boolean getBackupFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.BACKUPFILE$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBackupFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.BACKUPFILE$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBackupFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12) != null;
        }
    }
    
    @Override
    public void setBackupFile(final boolean backupFile) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12);
            }
            target.setBooleanValue(backupFile);
        }
    }
    
    @Override
    public void xsetBackupFile(final XmlBoolean backupFile) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.BACKUPFILE$12);
            }
            target.set(backupFile);
        }
    }
    
    @Override
    public void unsetBackupFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.BACKUPFILE$12);
        }
    }
    
    @Override
    public boolean getSaveExternalLinkValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSaveExternalLinkValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveExternalLinkValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14) != null;
        }
    }
    
    @Override
    public void setSaveExternalLinkValues(final boolean saveExternalLinkValues) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            }
            target.setBooleanValue(saveExternalLinkValues);
        }
    }
    
    @Override
    public void xsetSaveExternalLinkValues(final XmlBoolean saveExternalLinkValues) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
            }
            target.set(saveExternalLinkValues);
        }
    }
    
    @Override
    public void unsetSaveExternalLinkValues() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.SAVEEXTERNALLINKVALUES$14);
        }
    }
    
    @Override
    public STUpdateLinks.Enum getUpdateLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.UPDATELINKS$16);
            }
            if (target == null) {
                return null;
            }
            return (STUpdateLinks.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STUpdateLinks xgetUpdateLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUpdateLinks target = null;
            target = (STUpdateLinks)this.get_store().find_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16);
            if (target == null) {
                target = (STUpdateLinks)this.get_default_attribute_value(CTWorkbookPrImpl.UPDATELINKS$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUpdateLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16) != null;
        }
    }
    
    @Override
    public void setUpdateLinks(final STUpdateLinks.Enum updateLinks) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16);
            }
            target.setEnumValue((StringEnumAbstractBase)updateLinks);
        }
    }
    
    @Override
    public void xsetUpdateLinks(final STUpdateLinks updateLinks) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUpdateLinks target = null;
            target = (STUpdateLinks)this.get_store().find_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16);
            if (target == null) {
                target = (STUpdateLinks)this.get_store().add_attribute_user(CTWorkbookPrImpl.UPDATELINKS$16);
            }
            target.set((XmlObject)updateLinks);
        }
    }
    
    @Override
    public void unsetUpdateLinks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.UPDATELINKS$16);
        }
    }
    
    @Override
    public String getCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.CODENAME$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTWorkbookPrImpl.CODENAME$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.CODENAME$18) != null;
        }
    }
    
    @Override
    public void setCodeName(final String codeName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.CODENAME$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.CODENAME$18);
            }
            target.setStringValue(codeName);
        }
    }
    
    @Override
    public void xsetCodeName(final XmlString codeName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTWorkbookPrImpl.CODENAME$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTWorkbookPrImpl.CODENAME$18);
            }
            target.set(codeName);
        }
    }
    
    @Override
    public void unsetCodeName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.CODENAME$18);
        }
    }
    
    @Override
    public boolean getHidePivotFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidePivotFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHidePivotFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20) != null;
        }
    }
    
    @Override
    public void setHidePivotFieldList(final boolean hidePivotFieldList) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            }
            target.setBooleanValue(hidePivotFieldList);
        }
    }
    
    @Override
    public void xsetHidePivotFieldList(final XmlBoolean hidePivotFieldList) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
            }
            target.set(hidePivotFieldList);
        }
    }
    
    @Override
    public void unsetHidePivotFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.HIDEPIVOTFIELDLIST$20);
        }
    }
    
    @Override
    public boolean getShowPivotChartFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowPivotChartFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowPivotChartFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22) != null;
        }
    }
    
    @Override
    public void setShowPivotChartFilter(final boolean showPivotChartFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            }
            target.setBooleanValue(showPivotChartFilter);
        }
    }
    
    @Override
    public void xsetShowPivotChartFilter(final XmlBoolean showPivotChartFilter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
            }
            target.set(showPivotChartFilter);
        }
    }
    
    @Override
    public void unsetShowPivotChartFilter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.SHOWPIVOTCHARTFILTER$22);
        }
    }
    
    @Override
    public boolean getAllowRefreshQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAllowRefreshQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowRefreshQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24) != null;
        }
    }
    
    @Override
    public void setAllowRefreshQuery(final boolean allowRefreshQuery) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            }
            target.setBooleanValue(allowRefreshQuery);
        }
    }
    
    @Override
    public void xsetAllowRefreshQuery(final XmlBoolean allowRefreshQuery) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
            }
            target.set(allowRefreshQuery);
        }
    }
    
    @Override
    public void unsetAllowRefreshQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.ALLOWREFRESHQUERY$24);
        }
    }
    
    @Override
    public boolean getPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.PUBLISHITEMS$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.PUBLISHITEMS$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26) != null;
        }
    }
    
    @Override
    public void setPublishItems(final boolean publishItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26);
            }
            target.setBooleanValue(publishItems);
        }
    }
    
    @Override
    public void xsetPublishItems(final XmlBoolean publishItems) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.PUBLISHITEMS$26);
            }
            target.set(publishItems);
        }
    }
    
    @Override
    public void unsetPublishItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.PUBLISHITEMS$26);
        }
    }
    
    @Override
    public boolean getCheckCompatibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCheckCompatibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCheckCompatibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28) != null;
        }
    }
    
    @Override
    public void setCheckCompatibility(final boolean checkCompatibility) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            }
            target.setBooleanValue(checkCompatibility);
        }
    }
    
    @Override
    public void xsetCheckCompatibility(final XmlBoolean checkCompatibility) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
            }
            target.set(checkCompatibility);
        }
    }
    
    @Override
    public void unsetCheckCompatibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.CHECKCOMPATIBILITY$28);
        }
    }
    
    @Override
    public boolean getAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30) != null;
        }
    }
    
    @Override
    public void setAutoCompressPictures(final boolean autoCompressPictures) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            }
            target.setBooleanValue(autoCompressPictures);
        }
    }
    
    @Override
    public void xsetAutoCompressPictures(final XmlBoolean autoCompressPictures) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
            }
            target.set(autoCompressPictures);
        }
    }
    
    @Override
    public void unsetAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.AUTOCOMPRESSPICTURES$30);
        }
    }
    
    @Override
    public boolean getRefreshAllConnections() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRefreshAllConnections() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRefreshAllConnections() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32) != null;
        }
    }
    
    @Override
    public void setRefreshAllConnections(final boolean refreshAllConnections) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            }
            target.setBooleanValue(refreshAllConnections);
        }
    }
    
    @Override
    public void xsetRefreshAllConnections(final XmlBoolean refreshAllConnections) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
            }
            target.set(refreshAllConnections);
        }
    }
    
    @Override
    public void unsetRefreshAllConnections() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.REFRESHALLCONNECTIONS$32);
        }
    }
    
    @Override
    public long getDefaultThemeVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDefaultThemeVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultThemeVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34) != null;
        }
    }
    
    @Override
    public void setDefaultThemeVersion(final long defaultThemeVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
            }
            target.setLongValue(defaultThemeVersion);
        }
    }
    
    @Override
    public void xsetDefaultThemeVersion(final XmlUnsignedInt defaultThemeVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
            }
            target.set(defaultThemeVersion);
        }
    }
    
    @Override
    public void unsetDefaultThemeVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookPrImpl.DEFAULTTHEMEVERSION$34);
        }
    }
    
    static {
        DATE1904$0 = new QName("", "date1904");
        SHOWOBJECTS$2 = new QName("", "showObjects");
        SHOWBORDERUNSELECTEDTABLES$4 = new QName("", "showBorderUnselectedTables");
        FILTERPRIVACY$6 = new QName("", "filterPrivacy");
        PROMPTEDSOLUTIONS$8 = new QName("", "promptedSolutions");
        SHOWINKANNOTATION$10 = new QName("", "showInkAnnotation");
        BACKUPFILE$12 = new QName("", "backupFile");
        SAVEEXTERNALLINKVALUES$14 = new QName("", "saveExternalLinkValues");
        UPDATELINKS$16 = new QName("", "updateLinks");
        CODENAME$18 = new QName("", "codeName");
        HIDEPIVOTFIELDLIST$20 = new QName("", "hidePivotFieldList");
        SHOWPIVOTCHARTFILTER$22 = new QName("", "showPivotChartFilter");
        ALLOWREFRESHQUERY$24 = new QName("", "allowRefreshQuery");
        PUBLISHITEMS$26 = new QName("", "publishItems");
        CHECKCOMPATIBILITY$28 = new QName("", "checkCompatibility");
        AUTOCOMPRESSPICTURES$30 = new QName("", "autoCompressPictures");
        REFRESHALLCONNECTIONS$32 = new QName("", "refreshAllConnections");
        DEFAULTTHEMEVERSION$34 = new QName("", "defaultThemeVersion");
    }
}
