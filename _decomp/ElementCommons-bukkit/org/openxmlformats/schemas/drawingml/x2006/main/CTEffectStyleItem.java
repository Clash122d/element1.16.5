// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTEffectStyleItem extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cteffectstyleitem05c4type");
    
    CTEffectList getEffectLst();
    
    boolean isSetEffectLst();
    
    void setEffectLst(final CTEffectList p0);
    
    CTEffectList addNewEffectLst();
    
    void unsetEffectLst();
    
    CTEffectContainer getEffectDag();
    
    boolean isSetEffectDag();
    
    void setEffectDag(final CTEffectContainer p0);
    
    CTEffectContainer addNewEffectDag();
    
    void unsetEffectDag();
    
    CTScene3D getScene3D();
    
    boolean isSetScene3D();
    
    void setScene3D(final CTScene3D p0);
    
    CTScene3D addNewScene3D();
    
    void unsetScene3D();
    
    CTShape3D getSp3D();
    
    boolean isSetSp3D();
    
    void setSp3D(final CTShape3D p0);
    
    CTShape3D addNewSp3D();
    
    void unsetSp3D();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEffectStyleItem newInstance() {
            return (CTEffectStyleItem)getTypeLoader().newInstance(CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem newInstance(final XmlOptions options) {
            return (CTEffectStyleItem)getTypeLoader().newInstance(CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final String xmlAsString) throws XmlException {
            return (CTEffectStyleItem)getTypeLoader().parse(xmlAsString, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEffectStyleItem)getTypeLoader().parse(xmlAsString, CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final File file) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(file, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(file, CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final URL u) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(u, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(u, CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final InputStream is) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(is, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(is, CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final Reader r) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(r, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleItem)getTypeLoader().parse(r, CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final XMLStreamReader sr) throws XmlException {
            return (CTEffectStyleItem)getTypeLoader().parse(sr, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEffectStyleItem)getTypeLoader().parse(sr, CTEffectStyleItem.type, options);
        }
        
        public static CTEffectStyleItem parse(final Node node) throws XmlException {
            return (CTEffectStyleItem)getTypeLoader().parse(node, CTEffectStyleItem.type, null);
        }
        
        public static CTEffectStyleItem parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEffectStyleItem)getTypeLoader().parse(node, CTEffectStyleItem.type, options);
        }
        
        private Factory() {
        }
    }
}
