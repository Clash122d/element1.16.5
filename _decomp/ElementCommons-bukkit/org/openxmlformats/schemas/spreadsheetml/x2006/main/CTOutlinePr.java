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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOutlinePr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctoutlineprc483type");
    
    boolean getApplyStyles();
    
    XmlBoolean xgetApplyStyles();
    
    boolean isSetApplyStyles();
    
    void setApplyStyles(final boolean p0);
    
    void xsetApplyStyles(final XmlBoolean p0);
    
    void unsetApplyStyles();
    
    boolean getSummaryBelow();
    
    XmlBoolean xgetSummaryBelow();
    
    boolean isSetSummaryBelow();
    
    void setSummaryBelow(final boolean p0);
    
    void xsetSummaryBelow(final XmlBoolean p0);
    
    void unsetSummaryBelow();
    
    boolean getSummaryRight();
    
    XmlBoolean xgetSummaryRight();
    
    boolean isSetSummaryRight();
    
    void setSummaryRight(final boolean p0);
    
    void xsetSummaryRight(final XmlBoolean p0);
    
    void unsetSummaryRight();
    
    boolean getShowOutlineSymbols();
    
    XmlBoolean xgetShowOutlineSymbols();
    
    boolean isSetShowOutlineSymbols();
    
    void setShowOutlineSymbols(final boolean p0);
    
    void xsetShowOutlineSymbols(final XmlBoolean p0);
    
    void unsetShowOutlineSymbols();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOutlinePr newInstance() {
            return (CTOutlinePr)getTypeLoader().newInstance(CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr newInstance(final XmlOptions options) {
            return (CTOutlinePr)getTypeLoader().newInstance(CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final String xmlAsString) throws XmlException {
            return (CTOutlinePr)getTypeLoader().parse(xmlAsString, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOutlinePr)getTypeLoader().parse(xmlAsString, CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final File file) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(file, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(file, CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final URL u) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(u, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(u, CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final InputStream is) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(is, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(is, CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final Reader r) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(r, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOutlinePr)getTypeLoader().parse(r, CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final XMLStreamReader sr) throws XmlException {
            return (CTOutlinePr)getTypeLoader().parse(sr, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOutlinePr)getTypeLoader().parse(sr, CTOutlinePr.type, options);
        }
        
        public static CTOutlinePr parse(final Node node) throws XmlException {
            return (CTOutlinePr)getTypeLoader().parse(node, CTOutlinePr.type, null);
        }
        
        public static CTOutlinePr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOutlinePr)getTypeLoader().parse(node, CTOutlinePr.type, options);
        }
        
        private Factory() {
        }
    }
}
