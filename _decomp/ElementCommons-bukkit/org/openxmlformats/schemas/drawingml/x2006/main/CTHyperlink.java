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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTHyperlink extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cthyperlink4457type");
    
    CTEmbeddedWAVAudioFile getSnd();
    
    boolean isSetSnd();
    
    void setSnd(final CTEmbeddedWAVAudioFile p0);
    
    CTEmbeddedWAVAudioFile addNewSnd();
    
    void unsetSnd();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    String getInvalidUrl();
    
    XmlString xgetInvalidUrl();
    
    boolean isSetInvalidUrl();
    
    void setInvalidUrl(final String p0);
    
    void xsetInvalidUrl(final XmlString p0);
    
    void unsetInvalidUrl();
    
    String getAction();
    
    XmlString xgetAction();
    
    boolean isSetAction();
    
    void setAction(final String p0);
    
    void xsetAction(final XmlString p0);
    
    void unsetAction();
    
    String getTgtFrame();
    
    XmlString xgetTgtFrame();
    
    boolean isSetTgtFrame();
    
    void setTgtFrame(final String p0);
    
    void xsetTgtFrame(final XmlString p0);
    
    void unsetTgtFrame();
    
    String getTooltip();
    
    XmlString xgetTooltip();
    
    boolean isSetTooltip();
    
    void setTooltip(final String p0);
    
    void xsetTooltip(final XmlString p0);
    
    void unsetTooltip();
    
    boolean getHistory();
    
    XmlBoolean xgetHistory();
    
    boolean isSetHistory();
    
    void setHistory(final boolean p0);
    
    void xsetHistory(final XmlBoolean p0);
    
    void unsetHistory();
    
    boolean getHighlightClick();
    
    XmlBoolean xgetHighlightClick();
    
    boolean isSetHighlightClick();
    
    void setHighlightClick(final boolean p0);
    
    void xsetHighlightClick(final XmlBoolean p0);
    
    void unsetHighlightClick();
    
    boolean getEndSnd();
    
    XmlBoolean xgetEndSnd();
    
    boolean isSetEndSnd();
    
    void setEndSnd(final boolean p0);
    
    void xsetEndSnd(final XmlBoolean p0);
    
    void unsetEndSnd();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTHyperlink newInstance() {
            return (CTHyperlink)getTypeLoader().newInstance(CTHyperlink.type, null);
        }
        
        public static CTHyperlink newInstance(final XmlOptions options) {
            return (CTHyperlink)getTypeLoader().newInstance(CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final String xmlAsString) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(xmlAsString, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(xmlAsString, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final File file) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(file, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(file, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final URL u) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(u, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(u, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final InputStream is) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(is, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(is, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final Reader r) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(r, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTHyperlink)getTypeLoader().parse(r, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final XMLStreamReader sr) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(sr, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(sr, CTHyperlink.type, options);
        }
        
        public static CTHyperlink parse(final Node node) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(node, CTHyperlink.type, null);
        }
        
        public static CTHyperlink parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTHyperlink)getTypeLoader().parse(node, CTHyperlink.type, options);
        }
        
        private Factory() {
        }
    }
}
