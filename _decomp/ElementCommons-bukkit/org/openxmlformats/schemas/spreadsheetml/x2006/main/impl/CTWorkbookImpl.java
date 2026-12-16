// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STConformanceClass;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWebPublishObjects;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFileRecoveryPr;
import java.util.List;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWebPublishing;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSmartTagTypes;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSmartTagPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotCaches;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCustomWorkbookViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleSize;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedNames;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalReferences;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFunctionGroups;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheets;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFileSharing;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFileVersion;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbook;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTWorkbookImpl extends XmlComplexContentImpl implements CTWorkbook
{
    private static final long serialVersionUID = 1L;
    private static final QName FILEVERSION$0;
    private static final QName FILESHARING$2;
    private static final QName WORKBOOKPR$4;
    private static final QName WORKBOOKPROTECTION$6;
    private static final QName BOOKVIEWS$8;
    private static final QName SHEETS$10;
    private static final QName FUNCTIONGROUPS$12;
    private static final QName EXTERNALREFERENCES$14;
    private static final QName DEFINEDNAMES$16;
    private static final QName CALCPR$18;
    private static final QName OLESIZE$20;
    private static final QName CUSTOMWORKBOOKVIEWS$22;
    private static final QName PIVOTCACHES$24;
    private static final QName SMARTTAGPR$26;
    private static final QName SMARTTAGTYPES$28;
    private static final QName WEBPUBLISHING$30;
    private static final QName FILERECOVERYPR$32;
    private static final QName WEBPUBLISHOBJECTS$34;
    private static final QName EXTLST$36;
    private static final QName CONFORMANCE$38;
    
    public CTWorkbookImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTFileVersion getFileVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileVersion target = null;
            target = (CTFileVersion)this.get_store().find_element_user(CTWorkbookImpl.FILEVERSION$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFileVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.FILEVERSION$0) != 0;
        }
    }
    
    @Override
    public void setFileVersion(final CTFileVersion fileVersion) {
        this.generatedSetterHelperImpl((XmlObject)fileVersion, CTWorkbookImpl.FILEVERSION$0, 0, (short)1);
    }
    
    @Override
    public CTFileVersion addNewFileVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileVersion target = null;
            target = (CTFileVersion)this.get_store().add_element_user(CTWorkbookImpl.FILEVERSION$0);
            return target;
        }
    }
    
    @Override
    public void unsetFileVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.FILEVERSION$0, 0);
        }
    }
    
    @Override
    public CTFileSharing getFileSharing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileSharing target = null;
            target = (CTFileSharing)this.get_store().find_element_user(CTWorkbookImpl.FILESHARING$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFileSharing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.FILESHARING$2) != 0;
        }
    }
    
    @Override
    public void setFileSharing(final CTFileSharing fileSharing) {
        this.generatedSetterHelperImpl((XmlObject)fileSharing, CTWorkbookImpl.FILESHARING$2, 0, (short)1);
    }
    
    @Override
    public CTFileSharing addNewFileSharing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileSharing target = null;
            target = (CTFileSharing)this.get_store().add_element_user(CTWorkbookImpl.FILESHARING$2);
            return target;
        }
    }
    
    @Override
    public void unsetFileSharing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.FILESHARING$2, 0);
        }
    }
    
    @Override
    public CTWorkbookPr getWorkbookPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorkbookPr target = null;
            target = (CTWorkbookPr)this.get_store().find_element_user(CTWorkbookImpl.WORKBOOKPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.WORKBOOKPR$4) != 0;
        }
    }
    
    @Override
    public void setWorkbookPr(final CTWorkbookPr workbookPr) {
        this.generatedSetterHelperImpl(workbookPr, CTWorkbookImpl.WORKBOOKPR$4, 0, (short)1);
    }
    
    @Override
    public CTWorkbookPr addNewWorkbookPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorkbookPr target = null;
            target = (CTWorkbookPr)this.get_store().add_element_user(CTWorkbookImpl.WORKBOOKPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetWorkbookPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.WORKBOOKPR$4, 0);
        }
    }
    
    @Override
    public CTWorkbookProtection getWorkbookProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorkbookProtection target = null;
            target = (CTWorkbookProtection)this.get_store().find_element_user(CTWorkbookImpl.WORKBOOKPROTECTION$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.WORKBOOKPROTECTION$6) != 0;
        }
    }
    
    @Override
    public void setWorkbookProtection(final CTWorkbookProtection workbookProtection) {
        this.generatedSetterHelperImpl(workbookProtection, CTWorkbookImpl.WORKBOOKPROTECTION$6, 0, (short)1);
    }
    
    @Override
    public CTWorkbookProtection addNewWorkbookProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorkbookProtection target = null;
            target = (CTWorkbookProtection)this.get_store().add_element_user(CTWorkbookImpl.WORKBOOKPROTECTION$6);
            return target;
        }
    }
    
    @Override
    public void unsetWorkbookProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.WORKBOOKPROTECTION$6, 0);
        }
    }
    
    @Override
    public CTBookViews getBookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookViews target = null;
            target = (CTBookViews)this.get_store().find_element_user(CTWorkbookImpl.BOOKVIEWS$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.BOOKVIEWS$8) != 0;
        }
    }
    
    @Override
    public void setBookViews(final CTBookViews bookViews) {
        this.generatedSetterHelperImpl(bookViews, CTWorkbookImpl.BOOKVIEWS$8, 0, (short)1);
    }
    
    @Override
    public CTBookViews addNewBookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookViews target = null;
            target = (CTBookViews)this.get_store().add_element_user(CTWorkbookImpl.BOOKVIEWS$8);
            return target;
        }
    }
    
    @Override
    public void unsetBookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.BOOKVIEWS$8, 0);
        }
    }
    
    @Override
    public CTSheets getSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheets target = null;
            target = (CTSheets)this.get_store().find_element_user(CTWorkbookImpl.SHEETS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSheets(final CTSheets sheets) {
        this.generatedSetterHelperImpl(sheets, CTWorkbookImpl.SHEETS$10, 0, (short)1);
    }
    
    @Override
    public CTSheets addNewSheets() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheets target = null;
            target = (CTSheets)this.get_store().add_element_user(CTWorkbookImpl.SHEETS$10);
            return target;
        }
    }
    
    @Override
    public CTFunctionGroups getFunctionGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunctionGroups target = null;
            target = (CTFunctionGroups)this.get_store().find_element_user(CTWorkbookImpl.FUNCTIONGROUPS$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFunctionGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.FUNCTIONGROUPS$12) != 0;
        }
    }
    
    @Override
    public void setFunctionGroups(final CTFunctionGroups functionGroups) {
        this.generatedSetterHelperImpl((XmlObject)functionGroups, CTWorkbookImpl.FUNCTIONGROUPS$12, 0, (short)1);
    }
    
    @Override
    public CTFunctionGroups addNewFunctionGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFunctionGroups target = null;
            target = (CTFunctionGroups)this.get_store().add_element_user(CTWorkbookImpl.FUNCTIONGROUPS$12);
            return target;
        }
    }
    
    @Override
    public void unsetFunctionGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.FUNCTIONGROUPS$12, 0);
        }
    }
    
    @Override
    public CTExternalReferences getExternalReferences() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalReferences target = null;
            target = (CTExternalReferences)this.get_store().find_element_user(CTWorkbookImpl.EXTERNALREFERENCES$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExternalReferences() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.EXTERNALREFERENCES$14) != 0;
        }
    }
    
    @Override
    public void setExternalReferences(final CTExternalReferences externalReferences) {
        this.generatedSetterHelperImpl(externalReferences, CTWorkbookImpl.EXTERNALREFERENCES$14, 0, (short)1);
    }
    
    @Override
    public CTExternalReferences addNewExternalReferences() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalReferences target = null;
            target = (CTExternalReferences)this.get_store().add_element_user(CTWorkbookImpl.EXTERNALREFERENCES$14);
            return target;
        }
    }
    
    @Override
    public void unsetExternalReferences() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.EXTERNALREFERENCES$14, 0);
        }
    }
    
    @Override
    public CTDefinedNames getDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDefinedNames target = null;
            target = (CTDefinedNames)this.get_store().find_element_user(CTWorkbookImpl.DEFINEDNAMES$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.DEFINEDNAMES$16) != 0;
        }
    }
    
    @Override
    public void setDefinedNames(final CTDefinedNames definedNames) {
        this.generatedSetterHelperImpl(definedNames, CTWorkbookImpl.DEFINEDNAMES$16, 0, (short)1);
    }
    
    @Override
    public CTDefinedNames addNewDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDefinedNames target = null;
            target = (CTDefinedNames)this.get_store().add_element_user(CTWorkbookImpl.DEFINEDNAMES$16);
            return target;
        }
    }
    
    @Override
    public void unsetDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.DEFINEDNAMES$16, 0);
        }
    }
    
    @Override
    public CTCalcPr getCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalcPr target = null;
            target = (CTCalcPr)this.get_store().find_element_user(CTWorkbookImpl.CALCPR$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.CALCPR$18) != 0;
        }
    }
    
    @Override
    public void setCalcPr(final CTCalcPr calcPr) {
        this.generatedSetterHelperImpl(calcPr, CTWorkbookImpl.CALCPR$18, 0, (short)1);
    }
    
    @Override
    public CTCalcPr addNewCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalcPr target = null;
            target = (CTCalcPr)this.get_store().add_element_user(CTWorkbookImpl.CALCPR$18);
            return target;
        }
    }
    
    @Override
    public void unsetCalcPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.CALCPR$18, 0);
        }
    }
    
    @Override
    public CTOleSize getOleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleSize target = null;
            target = (CTOleSize)this.get_store().find_element_user(CTWorkbookImpl.OLESIZE$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.OLESIZE$20) != 0;
        }
    }
    
    @Override
    public void setOleSize(final CTOleSize oleSize) {
        this.generatedSetterHelperImpl((XmlObject)oleSize, CTWorkbookImpl.OLESIZE$20, 0, (short)1);
    }
    
    @Override
    public CTOleSize addNewOleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleSize target = null;
            target = (CTOleSize)this.get_store().add_element_user(CTWorkbookImpl.OLESIZE$20);
            return target;
        }
    }
    
    @Override
    public void unsetOleSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.OLESIZE$20, 0);
        }
    }
    
    @Override
    public CTCustomWorkbookViews getCustomWorkbookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomWorkbookViews target = null;
            target = (CTCustomWorkbookViews)this.get_store().find_element_user(CTWorkbookImpl.CUSTOMWORKBOOKVIEWS$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomWorkbookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.CUSTOMWORKBOOKVIEWS$22) != 0;
        }
    }
    
    @Override
    public void setCustomWorkbookViews(final CTCustomWorkbookViews customWorkbookViews) {
        this.generatedSetterHelperImpl((XmlObject)customWorkbookViews, CTWorkbookImpl.CUSTOMWORKBOOKVIEWS$22, 0, (short)1);
    }
    
    @Override
    public CTCustomWorkbookViews addNewCustomWorkbookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomWorkbookViews target = null;
            target = (CTCustomWorkbookViews)this.get_store().add_element_user(CTWorkbookImpl.CUSTOMWORKBOOKVIEWS$22);
            return target;
        }
    }
    
    @Override
    public void unsetCustomWorkbookViews() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.CUSTOMWORKBOOKVIEWS$22, 0);
        }
    }
    
    @Override
    public CTPivotCaches getPivotCaches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotCaches target = null;
            target = (CTPivotCaches)this.get_store().find_element_user(CTWorkbookImpl.PIVOTCACHES$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivotCaches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.PIVOTCACHES$24) != 0;
        }
    }
    
    @Override
    public void setPivotCaches(final CTPivotCaches pivotCaches) {
        this.generatedSetterHelperImpl(pivotCaches, CTWorkbookImpl.PIVOTCACHES$24, 0, (short)1);
    }
    
    @Override
    public CTPivotCaches addNewPivotCaches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotCaches target = null;
            target = (CTPivotCaches)this.get_store().add_element_user(CTWorkbookImpl.PIVOTCACHES$24);
            return target;
        }
    }
    
    @Override
    public void unsetPivotCaches() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.PIVOTCACHES$24, 0);
        }
    }
    
    @Override
    public CTSmartTagPr getSmartTagPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagPr target = null;
            target = (CTSmartTagPr)this.get_store().find_element_user(CTWorkbookImpl.SMARTTAGPR$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmartTagPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.SMARTTAGPR$26) != 0;
        }
    }
    
    @Override
    public void setSmartTagPr(final CTSmartTagPr smartTagPr) {
        this.generatedSetterHelperImpl((XmlObject)smartTagPr, CTWorkbookImpl.SMARTTAGPR$26, 0, (short)1);
    }
    
    @Override
    public CTSmartTagPr addNewSmartTagPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagPr target = null;
            target = (CTSmartTagPr)this.get_store().add_element_user(CTWorkbookImpl.SMARTTAGPR$26);
            return target;
        }
    }
    
    @Override
    public void unsetSmartTagPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.SMARTTAGPR$26, 0);
        }
    }
    
    @Override
    public CTSmartTagTypes getSmartTagTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagTypes target = null;
            target = (CTSmartTagTypes)this.get_store().find_element_user(CTWorkbookImpl.SMARTTAGTYPES$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmartTagTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.SMARTTAGTYPES$28) != 0;
        }
    }
    
    @Override
    public void setSmartTagTypes(final CTSmartTagTypes smartTagTypes) {
        this.generatedSetterHelperImpl((XmlObject)smartTagTypes, CTWorkbookImpl.SMARTTAGTYPES$28, 0, (short)1);
    }
    
    @Override
    public CTSmartTagTypes addNewSmartTagTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTagTypes target = null;
            target = (CTSmartTagTypes)this.get_store().add_element_user(CTWorkbookImpl.SMARTTAGTYPES$28);
            return target;
        }
    }
    
    @Override
    public void unsetSmartTagTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.SMARTTAGTYPES$28, 0);
        }
    }
    
    @Override
    public CTWebPublishing getWebPublishing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishing target = null;
            target = (CTWebPublishing)this.get_store().find_element_user(CTWorkbookImpl.WEBPUBLISHING$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWebPublishing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.WEBPUBLISHING$30) != 0;
        }
    }
    
    @Override
    public void setWebPublishing(final CTWebPublishing webPublishing) {
        this.generatedSetterHelperImpl((XmlObject)webPublishing, CTWorkbookImpl.WEBPUBLISHING$30, 0, (short)1);
    }
    
    @Override
    public CTWebPublishing addNewWebPublishing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishing target = null;
            target = (CTWebPublishing)this.get_store().add_element_user(CTWorkbookImpl.WEBPUBLISHING$30);
            return target;
        }
    }
    
    @Override
    public void unsetWebPublishing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.WEBPUBLISHING$30, 0);
        }
    }
    
    @Override
    public List<CTFileRecoveryPr> getFileRecoveryPrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FileRecoveryPrList extends AbstractList<CTFileRecoveryPr>
            {
                @Override
                public CTFileRecoveryPr get(final int i) {
                    return CTWorkbookImpl.this.getFileRecoveryPrArray(i);
                }
                
                @Override
                public CTFileRecoveryPr set(final int i, final CTFileRecoveryPr o) {
                    final CTFileRecoveryPr old = CTWorkbookImpl.this.getFileRecoveryPrArray(i);
                    CTWorkbookImpl.this.setFileRecoveryPrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFileRecoveryPr o) {
                    CTWorkbookImpl.this.insertNewFileRecoveryPr(i).set((XmlObject)o);
                }
                
                @Override
                public CTFileRecoveryPr remove(final int i) {
                    final CTFileRecoveryPr old = CTWorkbookImpl.this.getFileRecoveryPrArray(i);
                    CTWorkbookImpl.this.removeFileRecoveryPr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTWorkbookImpl.this.sizeOfFileRecoveryPrArray();
                }
            }
            return new FileRecoveryPrList();
        }
    }
    
    @Override
    public CTFileRecoveryPr[] getFileRecoveryPrArray() {
        return this.getXmlObjectArray(CTWorkbookImpl.FILERECOVERYPR$32, new CTFileRecoveryPr[0]);
    }
    
    @Override
    public CTFileRecoveryPr getFileRecoveryPrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileRecoveryPr target = null;
            target = (CTFileRecoveryPr)this.get_store().find_element_user(CTWorkbookImpl.FILERECOVERYPR$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFileRecoveryPrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.FILERECOVERYPR$32);
        }
    }
    
    @Override
    public void setFileRecoveryPrArray(final CTFileRecoveryPr[] fileRecoveryPrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fileRecoveryPrArray, CTWorkbookImpl.FILERECOVERYPR$32);
    }
    
    @Override
    public void setFileRecoveryPrArray(final int i, final CTFileRecoveryPr fileRecoveryPr) {
        this.generatedSetterHelperImpl((XmlObject)fileRecoveryPr, CTWorkbookImpl.FILERECOVERYPR$32, i, (short)2);
    }
    
    @Override
    public CTFileRecoveryPr insertNewFileRecoveryPr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileRecoveryPr target = null;
            target = (CTFileRecoveryPr)this.get_store().insert_element_user(CTWorkbookImpl.FILERECOVERYPR$32, i);
            return target;
        }
    }
    
    @Override
    public CTFileRecoveryPr addNewFileRecoveryPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFileRecoveryPr target = null;
            target = (CTFileRecoveryPr)this.get_store().add_element_user(CTWorkbookImpl.FILERECOVERYPR$32);
            return target;
        }
    }
    
    @Override
    public void removeFileRecoveryPr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.FILERECOVERYPR$32, i);
        }
    }
    
    @Override
    public CTWebPublishObjects getWebPublishObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishObjects target = null;
            target = (CTWebPublishObjects)this.get_store().find_element_user(CTWorkbookImpl.WEBPUBLISHOBJECTS$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWebPublishObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.WEBPUBLISHOBJECTS$34) != 0;
        }
    }
    
    @Override
    public void setWebPublishObjects(final CTWebPublishObjects webPublishObjects) {
        this.generatedSetterHelperImpl((XmlObject)webPublishObjects, CTWorkbookImpl.WEBPUBLISHOBJECTS$34, 0, (short)1);
    }
    
    @Override
    public CTWebPublishObjects addNewWebPublishObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWebPublishObjects target = null;
            target = (CTWebPublishObjects)this.get_store().add_element_user(CTWorkbookImpl.WEBPUBLISHOBJECTS$34);
            return target;
        }
    }
    
    @Override
    public void unsetWebPublishObjects() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.WEBPUBLISHOBJECTS$34, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTWorkbookImpl.EXTLST$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTWorkbookImpl.EXTLST$36) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTWorkbookImpl.EXTLST$36, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTWorkbookImpl.EXTLST$36);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTWorkbookImpl.EXTLST$36, 0);
        }
    }
    
    @Override
    public STConformanceClass.Enum getConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookImpl.CONFORMANCE$38);
            if (target == null) {
                return null;
            }
            return (STConformanceClass.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STConformanceClass xgetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConformanceClass target = null;
            target = (STConformanceClass)this.get_store().find_attribute_user(CTWorkbookImpl.CONFORMANCE$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorkbookImpl.CONFORMANCE$38) != null;
        }
    }
    
    @Override
    public void setConformance(final STConformanceClass.Enum conformance) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorkbookImpl.CONFORMANCE$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorkbookImpl.CONFORMANCE$38);
            }
            target.setEnumValue((StringEnumAbstractBase)conformance);
        }
    }
    
    @Override
    public void xsetConformance(final STConformanceClass conformance) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConformanceClass target = null;
            target = (STConformanceClass)this.get_store().find_attribute_user(CTWorkbookImpl.CONFORMANCE$38);
            if (target == null) {
                target = (STConformanceClass)this.get_store().add_attribute_user(CTWorkbookImpl.CONFORMANCE$38);
            }
            target.set((XmlObject)conformance);
        }
    }
    
    @Override
    public void unsetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorkbookImpl.CONFORMANCE$38);
        }
    }
    
    static {
        FILEVERSION$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fileVersion");
        FILESHARING$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fileSharing");
        WORKBOOKPR$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "workbookPr");
        WORKBOOKPROTECTION$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "workbookProtection");
        BOOKVIEWS$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "bookViews");
        SHEETS$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheets");
        FUNCTIONGROUPS$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "functionGroups");
        EXTERNALREFERENCES$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "externalReferences");
        DEFINEDNAMES$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "definedNames");
        CALCPR$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "calcPr");
        OLESIZE$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oleSize");
        CUSTOMWORKBOOKVIEWS$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "customWorkbookViews");
        PIVOTCACHES$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotCaches");
        SMARTTAGPR$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "smartTagPr");
        SMARTTAGTYPES$28 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "smartTagTypes");
        WEBPUBLISHING$30 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "webPublishing");
        FILERECOVERYPR$32 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fileRecoveryPr");
        WEBPUBLISHOBJECTS$34 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "webPublishObjects");
        EXTLST$36 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        CONFORMANCE$38 = new QName("", "conformance");
    }
}
