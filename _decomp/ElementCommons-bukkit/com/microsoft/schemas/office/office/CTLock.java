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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLock extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlock6b8etype");
    
    STExt.Enum getExt();
    
    STExt xgetExt();
    
    boolean isSetExt();
    
    void setExt(final STExt.Enum p0);
    
    void xsetExt(final STExt p0);
    
    void unsetExt();
    
    STTrueFalse.Enum getPosition();
    
    STTrueFalse xgetPosition();
    
    boolean isSetPosition();
    
    void setPosition(final STTrueFalse.Enum p0);
    
    void xsetPosition(final STTrueFalse p0);
    
    void unsetPosition();
    
    STTrueFalse.Enum getSelection();
    
    STTrueFalse xgetSelection();
    
    boolean isSetSelection();
    
    void setSelection(final STTrueFalse.Enum p0);
    
    void xsetSelection(final STTrueFalse p0);
    
    void unsetSelection();
    
    STTrueFalse.Enum getGrouping();
    
    STTrueFalse xgetGrouping();
    
    boolean isSetGrouping();
    
    void setGrouping(final STTrueFalse.Enum p0);
    
    void xsetGrouping(final STTrueFalse p0);
    
    void unsetGrouping();
    
    STTrueFalse.Enum getUngrouping();
    
    STTrueFalse xgetUngrouping();
    
    boolean isSetUngrouping();
    
    void setUngrouping(final STTrueFalse.Enum p0);
    
    void xsetUngrouping(final STTrueFalse p0);
    
    void unsetUngrouping();
    
    STTrueFalse.Enum getRotation();
    
    STTrueFalse xgetRotation();
    
    boolean isSetRotation();
    
    void setRotation(final STTrueFalse.Enum p0);
    
    void xsetRotation(final STTrueFalse p0);
    
    void unsetRotation();
    
    STTrueFalse.Enum getCropping();
    
    STTrueFalse xgetCropping();
    
    boolean isSetCropping();
    
    void setCropping(final STTrueFalse.Enum p0);
    
    void xsetCropping(final STTrueFalse p0);
    
    void unsetCropping();
    
    STTrueFalse.Enum getVerticies();
    
    STTrueFalse xgetVerticies();
    
    boolean isSetVerticies();
    
    void setVerticies(final STTrueFalse.Enum p0);
    
    void xsetVerticies(final STTrueFalse p0);
    
    void unsetVerticies();
    
    STTrueFalse.Enum getAdjusthandles();
    
    STTrueFalse xgetAdjusthandles();
    
    boolean isSetAdjusthandles();
    
    void setAdjusthandles(final STTrueFalse.Enum p0);
    
    void xsetAdjusthandles(final STTrueFalse p0);
    
    void unsetAdjusthandles();
    
    STTrueFalse.Enum getText();
    
    STTrueFalse xgetText();
    
    boolean isSetText();
    
    void setText(final STTrueFalse.Enum p0);
    
    void xsetText(final STTrueFalse p0);
    
    void unsetText();
    
    STTrueFalse.Enum getAspectratio();
    
    STTrueFalse xgetAspectratio();
    
    boolean isSetAspectratio();
    
    void setAspectratio(final STTrueFalse.Enum p0);
    
    void xsetAspectratio(final STTrueFalse p0);
    
    void unsetAspectratio();
    
    STTrueFalse.Enum getShapetype();
    
    STTrueFalse xgetShapetype();
    
    boolean isSetShapetype();
    
    void setShapetype(final STTrueFalse.Enum p0);
    
    void xsetShapetype(final STTrueFalse p0);
    
    void unsetShapetype();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLock newInstance() {
            return (CTLock)getTypeLoader().newInstance(CTLock.type, null);
        }
        
        public static CTLock newInstance(final XmlOptions options) {
            return (CTLock)getTypeLoader().newInstance(CTLock.type, options);
        }
        
        public static CTLock parse(final String xmlAsString) throws XmlException {
            return (CTLock)getTypeLoader().parse(xmlAsString, CTLock.type, null);
        }
        
        public static CTLock parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLock)getTypeLoader().parse(xmlAsString, CTLock.type, options);
        }
        
        public static CTLock parse(final File file) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(file, CTLock.type, null);
        }
        
        public static CTLock parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(file, CTLock.type, options);
        }
        
        public static CTLock parse(final URL u) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(u, CTLock.type, null);
        }
        
        public static CTLock parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(u, CTLock.type, options);
        }
        
        public static CTLock parse(final InputStream is) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(is, CTLock.type, null);
        }
        
        public static CTLock parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(is, CTLock.type, options);
        }
        
        public static CTLock parse(final Reader r) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(r, CTLock.type, null);
        }
        
        public static CTLock parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLock)getTypeLoader().parse(r, CTLock.type, options);
        }
        
        public static CTLock parse(final XMLStreamReader sr) throws XmlException {
            return (CTLock)getTypeLoader().parse(sr, CTLock.type, null);
        }
        
        public static CTLock parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLock)getTypeLoader().parse(sr, CTLock.type, options);
        }
        
        public static CTLock parse(final Node node) throws XmlException {
            return (CTLock)getTypeLoader().parse(node, CTLock.type, null);
        }
        
        public static CTLock parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLock)getTypeLoader().parse(node, CTLock.type, options);
        }
        
        private Factory() {
        }
    }
}
