// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDataValidation extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdatavalidation9d0ctype");
    
    String getFormula1();
    
    STFormula xgetFormula1();
    
    boolean isSetFormula1();
    
    void setFormula1(final String p0);
    
    void xsetFormula1(final STFormula p0);
    
    void unsetFormula1();
    
    String getFormula2();
    
    STFormula xgetFormula2();
    
    boolean isSetFormula2();
    
    void setFormula2(final String p0);
    
    void xsetFormula2(final STFormula p0);
    
    void unsetFormula2();
    
    STDataValidationType.Enum getType();
    
    STDataValidationType xgetType();
    
    boolean isSetType();
    
    void setType(final STDataValidationType.Enum p0);
    
    void xsetType(final STDataValidationType p0);
    
    void unsetType();
    
    STDataValidationErrorStyle.Enum getErrorStyle();
    
    STDataValidationErrorStyle xgetErrorStyle();
    
    boolean isSetErrorStyle();
    
    void setErrorStyle(final STDataValidationErrorStyle.Enum p0);
    
    void xsetErrorStyle(final STDataValidationErrorStyle p0);
    
    void unsetErrorStyle();
    
    STDataValidationImeMode.Enum getImeMode();
    
    STDataValidationImeMode xgetImeMode();
    
    boolean isSetImeMode();
    
    void setImeMode(final STDataValidationImeMode.Enum p0);
    
    void xsetImeMode(final STDataValidationImeMode p0);
    
    void unsetImeMode();
    
    STDataValidationOperator.Enum getOperator();
    
    STDataValidationOperator xgetOperator();
    
    boolean isSetOperator();
    
    void setOperator(final STDataValidationOperator.Enum p0);
    
    void xsetOperator(final STDataValidationOperator p0);
    
    void unsetOperator();
    
    boolean getAllowBlank();
    
    XmlBoolean xgetAllowBlank();
    
    boolean isSetAllowBlank();
    
    void setAllowBlank(final boolean p0);
    
    void xsetAllowBlank(final XmlBoolean p0);
    
    void unsetAllowBlank();
    
    boolean getShowDropDown();
    
    XmlBoolean xgetShowDropDown();
    
    boolean isSetShowDropDown();
    
    void setShowDropDown(final boolean p0);
    
    void xsetShowDropDown(final XmlBoolean p0);
    
    void unsetShowDropDown();
    
    boolean getShowInputMessage();
    
    XmlBoolean xgetShowInputMessage();
    
    boolean isSetShowInputMessage();
    
    void setShowInputMessage(final boolean p0);
    
    void xsetShowInputMessage(final XmlBoolean p0);
    
    void unsetShowInputMessage();
    
    boolean getShowErrorMessage();
    
    XmlBoolean xgetShowErrorMessage();
    
    boolean isSetShowErrorMessage();
    
    void setShowErrorMessage(final boolean p0);
    
    void xsetShowErrorMessage(final XmlBoolean p0);
    
    void unsetShowErrorMessage();
    
    String getErrorTitle();
    
    STXstring xgetErrorTitle();
    
    boolean isSetErrorTitle();
    
    void setErrorTitle(final String p0);
    
    void xsetErrorTitle(final STXstring p0);
    
    void unsetErrorTitle();
    
    String getError();
    
    STXstring xgetError();
    
    boolean isSetError();
    
    void setError(final String p0);
    
    void xsetError(final STXstring p0);
    
    void unsetError();
    
    String getPromptTitle();
    
    STXstring xgetPromptTitle();
    
    boolean isSetPromptTitle();
    
    void setPromptTitle(final String p0);
    
    void xsetPromptTitle(final STXstring p0);
    
    void unsetPromptTitle();
    
    String getPrompt();
    
    STXstring xgetPrompt();
    
    boolean isSetPrompt();
    
    void setPrompt(final String p0);
    
    void xsetPrompt(final STXstring p0);
    
    void unsetPrompt();
    
    List getSqref();
    
    STSqref xgetSqref();
    
    void setSqref(final List p0);
    
    void xsetSqref(final STSqref p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDataValidation newInstance() {
            return (CTDataValidation)getTypeLoader().newInstance(CTDataValidation.type, null);
        }
        
        public static CTDataValidation newInstance(final XmlOptions options) {
            return (CTDataValidation)getTypeLoader().newInstance(CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final String xmlAsString) throws XmlException {
            return (CTDataValidation)getTypeLoader().parse(xmlAsString, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDataValidation)getTypeLoader().parse(xmlAsString, CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final File file) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(file, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(file, CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final URL u) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(u, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(u, CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final InputStream is) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(is, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(is, CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final Reader r) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(r, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDataValidation)getTypeLoader().parse(r, CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final XMLStreamReader sr) throws XmlException {
            return (CTDataValidation)getTypeLoader().parse(sr, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDataValidation)getTypeLoader().parse(sr, CTDataValidation.type, options);
        }
        
        public static CTDataValidation parse(final Node node) throws XmlException {
            return (CTDataValidation)getTypeLoader().parse(node, CTDataValidation.type, null);
        }
        
        public static CTDataValidation parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDataValidation)getTypeLoader().parse(node, CTDataValidation.type, options);
        }
        
        private Factory() {
        }
    }
}
