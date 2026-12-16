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

public interface CTConditionalFormatting extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctconditionalformatting0deatype");
    
    List<CTCfRule> getCfRuleList();
    
    CTCfRule[] getCfRuleArray();
    
    CTCfRule getCfRuleArray(final int p0);
    
    int sizeOfCfRuleArray();
    
    void setCfRuleArray(final CTCfRule[] p0);
    
    void setCfRuleArray(final int p0, final CTCfRule p1);
    
    CTCfRule insertNewCfRule(final int p0);
    
    CTCfRule addNewCfRule();
    
    void removeCfRule(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    boolean getPivot();
    
    XmlBoolean xgetPivot();
    
    boolean isSetPivot();
    
    void setPivot(final boolean p0);
    
    void xsetPivot(final XmlBoolean p0);
    
    void unsetPivot();
    
    List getSqref();
    
    STSqref xgetSqref();
    
    boolean isSetSqref();
    
    void setSqref(final List p0);
    
    void xsetSqref(final STSqref p0);
    
    void unsetSqref();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTConditionalFormatting newInstance() {
            return (CTConditionalFormatting)getTypeLoader().newInstance(CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting newInstance(final XmlOptions options) {
            return (CTConditionalFormatting)getTypeLoader().newInstance(CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final String xmlAsString) throws XmlException {
            return (CTConditionalFormatting)getTypeLoader().parse(xmlAsString, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTConditionalFormatting)getTypeLoader().parse(xmlAsString, CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final File file) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(file, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(file, CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final URL u) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(u, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(u, CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final InputStream is) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(is, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(is, CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final Reader r) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(r, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTConditionalFormatting)getTypeLoader().parse(r, CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final XMLStreamReader sr) throws XmlException {
            return (CTConditionalFormatting)getTypeLoader().parse(sr, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTConditionalFormatting)getTypeLoader().parse(sr, CTConditionalFormatting.type, options);
        }
        
        public static CTConditionalFormatting parse(final Node node) throws XmlException {
            return (CTConditionalFormatting)getTypeLoader().parse(node, CTConditionalFormatting.type, null);
        }
        
        public static CTConditionalFormatting parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTConditionalFormatting)getTypeLoader().parse(node, CTConditionalFormatting.type, options);
        }
        
        private Factory() {
        }
    }
}
