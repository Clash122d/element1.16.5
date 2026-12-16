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
import org.apache.xmlbeans.XmlBoolean;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTIgnoredError extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctignorederrorc51ftype");
    
    List getSqref();
    
    STSqref xgetSqref();
    
    void setSqref(final List p0);
    
    void xsetSqref(final STSqref p0);
    
    boolean getEvalError();
    
    XmlBoolean xgetEvalError();
    
    boolean isSetEvalError();
    
    void setEvalError(final boolean p0);
    
    void xsetEvalError(final XmlBoolean p0);
    
    void unsetEvalError();
    
    boolean getTwoDigitTextYear();
    
    XmlBoolean xgetTwoDigitTextYear();
    
    boolean isSetTwoDigitTextYear();
    
    void setTwoDigitTextYear(final boolean p0);
    
    void xsetTwoDigitTextYear(final XmlBoolean p0);
    
    void unsetTwoDigitTextYear();
    
    boolean getNumberStoredAsText();
    
    XmlBoolean xgetNumberStoredAsText();
    
    boolean isSetNumberStoredAsText();
    
    void setNumberStoredAsText(final boolean p0);
    
    void xsetNumberStoredAsText(final XmlBoolean p0);
    
    void unsetNumberStoredAsText();
    
    boolean getFormula();
    
    XmlBoolean xgetFormula();
    
    boolean isSetFormula();
    
    void setFormula(final boolean p0);
    
    void xsetFormula(final XmlBoolean p0);
    
    void unsetFormula();
    
    boolean getFormulaRange();
    
    XmlBoolean xgetFormulaRange();
    
    boolean isSetFormulaRange();
    
    void setFormulaRange(final boolean p0);
    
    void xsetFormulaRange(final XmlBoolean p0);
    
    void unsetFormulaRange();
    
    boolean getUnlockedFormula();
    
    XmlBoolean xgetUnlockedFormula();
    
    boolean isSetUnlockedFormula();
    
    void setUnlockedFormula(final boolean p0);
    
    void xsetUnlockedFormula(final XmlBoolean p0);
    
    void unsetUnlockedFormula();
    
    boolean getEmptyCellReference();
    
    XmlBoolean xgetEmptyCellReference();
    
    boolean isSetEmptyCellReference();
    
    void setEmptyCellReference(final boolean p0);
    
    void xsetEmptyCellReference(final XmlBoolean p0);
    
    void unsetEmptyCellReference();
    
    boolean getListDataValidation();
    
    XmlBoolean xgetListDataValidation();
    
    boolean isSetListDataValidation();
    
    void setListDataValidation(final boolean p0);
    
    void xsetListDataValidation(final XmlBoolean p0);
    
    void unsetListDataValidation();
    
    boolean getCalculatedColumn();
    
    XmlBoolean xgetCalculatedColumn();
    
    boolean isSetCalculatedColumn();
    
    void setCalculatedColumn(final boolean p0);
    
    void xsetCalculatedColumn(final XmlBoolean p0);
    
    void unsetCalculatedColumn();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTIgnoredError newInstance() {
            return (CTIgnoredError)getTypeLoader().newInstance(CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError newInstance(final XmlOptions options) {
            return (CTIgnoredError)getTypeLoader().newInstance(CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final String xmlAsString) throws XmlException {
            return (CTIgnoredError)getTypeLoader().parse(xmlAsString, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTIgnoredError)getTypeLoader().parse(xmlAsString, CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final File file) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(file, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(file, CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final URL u) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(u, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(u, CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final InputStream is) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(is, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(is, CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final Reader r) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(r, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTIgnoredError)getTypeLoader().parse(r, CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final XMLStreamReader sr) throws XmlException {
            return (CTIgnoredError)getTypeLoader().parse(sr, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTIgnoredError)getTypeLoader().parse(sr, CTIgnoredError.type, options);
        }
        
        public static CTIgnoredError parse(final Node node) throws XmlException {
            return (CTIgnoredError)getTypeLoader().parse(node, CTIgnoredError.type, null);
        }
        
        public static CTIgnoredError parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTIgnoredError)getTypeLoader().parse(node, CTIgnoredError.type, options);
        }
        
        private Factory() {
        }
    }
}
