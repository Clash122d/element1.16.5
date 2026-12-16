// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office;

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
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTShapeLayout extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshapelayoutbda4type");
    
    CTIdMap getIdmap();
    
    boolean isSetIdmap();
    
    void setIdmap(final CTIdMap p0);
    
    CTIdMap addNewIdmap();
    
    void unsetIdmap();
    
    CTRegroupTable getRegrouptable();
    
    boolean isSetRegrouptable();
    
    void setRegrouptable(final CTRegroupTable p0);
    
    CTRegroupTable addNewRegrouptable();
    
    void unsetRegrouptable();
    
    CTRules getRules();
    
    boolean isSetRules();
    
    void setRules(final CTRules p0);
    
    CTRules addNewRules();
    
    void unsetRules();
    
    STExt.Enum getExt();
    
    STExt xgetExt();
    
    boolean isSetExt();
    
    void setExt(final STExt.Enum p0);
    
    void xsetExt(final STExt p0);
    
    void unsetExt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShapeLayout newInstance() {
            return (CTShapeLayout)getTypeLoader().newInstance(CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout newInstance(final XmlOptions options) {
            return (CTShapeLayout)getTypeLoader().newInstance(CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final String xmlAsString) throws XmlException {
            return (CTShapeLayout)getTypeLoader().parse(xmlAsString, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShapeLayout)getTypeLoader().parse(xmlAsString, CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final File file) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(file, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(file, CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final URL u) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(u, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(u, CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final InputStream is) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(is, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(is, CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final Reader r) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(r, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShapeLayout)getTypeLoader().parse(r, CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final XMLStreamReader sr) throws XmlException {
            return (CTShapeLayout)getTypeLoader().parse(sr, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShapeLayout)getTypeLoader().parse(sr, CTShapeLayout.type, options);
        }
        
        public static CTShapeLayout parse(final Node node) throws XmlException {
            return (CTShapeLayout)getTypeLoader().parse(node, CTShapeLayout.type, null);
        }
        
        public static CTShapeLayout parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShapeLayout)getTypeLoader().parse(node, CTShapeLayout.type, options);
        }
        
        private Factory() {
        }
    }
}
