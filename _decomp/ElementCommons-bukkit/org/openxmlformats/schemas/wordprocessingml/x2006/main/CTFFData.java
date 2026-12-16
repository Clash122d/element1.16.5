// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTFFData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctffdataaa7etype");
    
    List<CTFFName> getNameList();
    
    CTFFName[] getNameArray();
    
    CTFFName getNameArray(final int p0);
    
    int sizeOfNameArray();
    
    void setNameArray(final CTFFName[] p0);
    
    void setNameArray(final int p0, final CTFFName p1);
    
    CTFFName insertNewName(final int p0);
    
    CTFFName addNewName();
    
    void removeName(final int p0);
    
    List<CTDecimalNumber> getLabelList();
    
    CTDecimalNumber[] getLabelArray();
    
    CTDecimalNumber getLabelArray(final int p0);
    
    int sizeOfLabelArray();
    
    void setLabelArray(final CTDecimalNumber[] p0);
    
    void setLabelArray(final int p0, final CTDecimalNumber p1);
    
    CTDecimalNumber insertNewLabel(final int p0);
    
    CTDecimalNumber addNewLabel();
    
    void removeLabel(final int p0);
    
    List<CTUnsignedDecimalNumber> getTabIndexList();
    
    CTUnsignedDecimalNumber[] getTabIndexArray();
    
    CTUnsignedDecimalNumber getTabIndexArray(final int p0);
    
    int sizeOfTabIndexArray();
    
    void setTabIndexArray(final CTUnsignedDecimalNumber[] p0);
    
    void setTabIndexArray(final int p0, final CTUnsignedDecimalNumber p1);
    
    CTUnsignedDecimalNumber insertNewTabIndex(final int p0);
    
    CTUnsignedDecimalNumber addNewTabIndex();
    
    void removeTabIndex(final int p0);
    
    List<CTOnOff> getEnabledList();
    
    CTOnOff[] getEnabledArray();
    
    CTOnOff getEnabledArray(final int p0);
    
    int sizeOfEnabledArray();
    
    void setEnabledArray(final CTOnOff[] p0);
    
    void setEnabledArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewEnabled(final int p0);
    
    CTOnOff addNewEnabled();
    
    void removeEnabled(final int p0);
    
    List<CTOnOff> getCalcOnExitList();
    
    CTOnOff[] getCalcOnExitArray();
    
    CTOnOff getCalcOnExitArray(final int p0);
    
    int sizeOfCalcOnExitArray();
    
    void setCalcOnExitArray(final CTOnOff[] p0);
    
    void setCalcOnExitArray(final int p0, final CTOnOff p1);
    
    CTOnOff insertNewCalcOnExit(final int p0);
    
    CTOnOff addNewCalcOnExit();
    
    void removeCalcOnExit(final int p0);
    
    List<CTMacroName> getEntryMacroList();
    
    CTMacroName[] getEntryMacroArray();
    
    CTMacroName getEntryMacroArray(final int p0);
    
    int sizeOfEntryMacroArray();
    
    void setEntryMacroArray(final CTMacroName[] p0);
    
    void setEntryMacroArray(final int p0, final CTMacroName p1);
    
    CTMacroName insertNewEntryMacro(final int p0);
    
    CTMacroName addNewEntryMacro();
    
    void removeEntryMacro(final int p0);
    
    List<CTMacroName> getExitMacroList();
    
    CTMacroName[] getExitMacroArray();
    
    CTMacroName getExitMacroArray(final int p0);
    
    int sizeOfExitMacroArray();
    
    void setExitMacroArray(final CTMacroName[] p0);
    
    void setExitMacroArray(final int p0, final CTMacroName p1);
    
    CTMacroName insertNewExitMacro(final int p0);
    
    CTMacroName addNewExitMacro();
    
    void removeExitMacro(final int p0);
    
    List<CTFFHelpText> getHelpTextList();
    
    CTFFHelpText[] getHelpTextArray();
    
    CTFFHelpText getHelpTextArray(final int p0);
    
    int sizeOfHelpTextArray();
    
    void setHelpTextArray(final CTFFHelpText[] p0);
    
    void setHelpTextArray(final int p0, final CTFFHelpText p1);
    
    CTFFHelpText insertNewHelpText(final int p0);
    
    CTFFHelpText addNewHelpText();
    
    void removeHelpText(final int p0);
    
    List<CTFFStatusText> getStatusTextList();
    
    CTFFStatusText[] getStatusTextArray();
    
    CTFFStatusText getStatusTextArray(final int p0);
    
    int sizeOfStatusTextArray();
    
    void setStatusTextArray(final CTFFStatusText[] p0);
    
    void setStatusTextArray(final int p0, final CTFFStatusText p1);
    
    CTFFStatusText insertNewStatusText(final int p0);
    
    CTFFStatusText addNewStatusText();
    
    void removeStatusText(final int p0);
    
    List<CTFFCheckBox> getCheckBoxList();
    
    CTFFCheckBox[] getCheckBoxArray();
    
    CTFFCheckBox getCheckBoxArray(final int p0);
    
    int sizeOfCheckBoxArray();
    
    void setCheckBoxArray(final CTFFCheckBox[] p0);
    
    void setCheckBoxArray(final int p0, final CTFFCheckBox p1);
    
    CTFFCheckBox insertNewCheckBox(final int p0);
    
    CTFFCheckBox addNewCheckBox();
    
    void removeCheckBox(final int p0);
    
    List<CTFFDDList> getDdListList();
    
    CTFFDDList[] getDdListArray();
    
    CTFFDDList getDdListArray(final int p0);
    
    int sizeOfDdListArray();
    
    void setDdListArray(final CTFFDDList[] p0);
    
    void setDdListArray(final int p0, final CTFFDDList p1);
    
    CTFFDDList insertNewDdList(final int p0);
    
    CTFFDDList addNewDdList();
    
    void removeDdList(final int p0);
    
    List<CTFFTextInput> getTextInputList();
    
    CTFFTextInput[] getTextInputArray();
    
    CTFFTextInput getTextInputArray(final int p0);
    
    int sizeOfTextInputArray();
    
    void setTextInputArray(final CTFFTextInput[] p0);
    
    void setTextInputArray(final int p0, final CTFFTextInput p1);
    
    CTFFTextInput insertNewTextInput(final int p0);
    
    CTFFTextInput addNewTextInput();
    
    void removeTextInput(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFFData newInstance() {
            return (CTFFData)getTypeLoader().newInstance(CTFFData.type, null);
        }
        
        public static CTFFData newInstance(final XmlOptions options) {
            return (CTFFData)getTypeLoader().newInstance(CTFFData.type, options);
        }
        
        public static CTFFData parse(final String xmlAsString) throws XmlException {
            return (CTFFData)getTypeLoader().parse(xmlAsString, CTFFData.type, null);
        }
        
        public static CTFFData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFFData)getTypeLoader().parse(xmlAsString, CTFFData.type, options);
        }
        
        public static CTFFData parse(final File file) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(file, CTFFData.type, null);
        }
        
        public static CTFFData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(file, CTFFData.type, options);
        }
        
        public static CTFFData parse(final URL u) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(u, CTFFData.type, null);
        }
        
        public static CTFFData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(u, CTFFData.type, options);
        }
        
        public static CTFFData parse(final InputStream is) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(is, CTFFData.type, null);
        }
        
        public static CTFFData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(is, CTFFData.type, options);
        }
        
        public static CTFFData parse(final Reader r) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(r, CTFFData.type, null);
        }
        
        public static CTFFData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFFData)getTypeLoader().parse(r, CTFFData.type, options);
        }
        
        public static CTFFData parse(final XMLStreamReader sr) throws XmlException {
            return (CTFFData)getTypeLoader().parse(sr, CTFFData.type, null);
        }
        
        public static CTFFData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFFData)getTypeLoader().parse(sr, CTFFData.type, options);
        }
        
        public static CTFFData parse(final Node node) throws XmlException {
            return (CTFFData)getTypeLoader().parse(node, CTFFData.type, null);
        }
        
        public static CTFFData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFFData)getTypeLoader().parse(node, CTFFData.type, options);
        }
        
        private Factory() {
        }
    }
}
