// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface DocumentSettingsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("documentsettingstype945btype");
    
    GlueSettingsType getGlueSettings();
    
    boolean isSetGlueSettings();
    
    void setGlueSettings(final GlueSettingsType p0);
    
    GlueSettingsType addNewGlueSettings();
    
    void unsetGlueSettings();
    
    SnapSettingsType getSnapSettings();
    
    boolean isSetSnapSettings();
    
    void setSnapSettings(final SnapSettingsType p0);
    
    SnapSettingsType addNewSnapSettings();
    
    void unsetSnapSettings();
    
    SnapExtensionsType getSnapExtensions();
    
    boolean isSetSnapExtensions();
    
    void setSnapExtensions(final SnapExtensionsType p0);
    
    SnapExtensionsType addNewSnapExtensions();
    
    void unsetSnapExtensions();
    
    SnapAnglesType getSnapAngles();
    
    boolean isSetSnapAngles();
    
    void setSnapAngles(final SnapAnglesType p0);
    
    SnapAnglesType addNewSnapAngles();
    
    void unsetSnapAngles();
    
    DynamicGridEnabledType getDynamicGridEnabled();
    
    boolean isSetDynamicGridEnabled();
    
    void setDynamicGridEnabled(final DynamicGridEnabledType p0);
    
    DynamicGridEnabledType addNewDynamicGridEnabled();
    
    void unsetDynamicGridEnabled();
    
    ProtectStylesType getProtectStyles();
    
    boolean isSetProtectStyles();
    
    void setProtectStyles(final ProtectStylesType p0);
    
    ProtectStylesType addNewProtectStyles();
    
    void unsetProtectStyles();
    
    ProtectShapesType getProtectShapes();
    
    boolean isSetProtectShapes();
    
    void setProtectShapes(final ProtectShapesType p0);
    
    ProtectShapesType addNewProtectShapes();
    
    void unsetProtectShapes();
    
    ProtectMastersType getProtectMasters();
    
    boolean isSetProtectMasters();
    
    void setProtectMasters(final ProtectMastersType p0);
    
    ProtectMastersType addNewProtectMasters();
    
    void unsetProtectMasters();
    
    ProtectBkgndsType getProtectBkgnds();
    
    boolean isSetProtectBkgnds();
    
    void setProtectBkgnds(final ProtectBkgndsType p0);
    
    ProtectBkgndsType addNewProtectBkgnds();
    
    void unsetProtectBkgnds();
    
    CustomMenusFileType getCustomMenusFile();
    
    boolean isSetCustomMenusFile();
    
    void setCustomMenusFile(final CustomMenusFileType p0);
    
    CustomMenusFileType addNewCustomMenusFile();
    
    void unsetCustomMenusFile();
    
    CustomToolbarsFileType getCustomToolbarsFile();
    
    boolean isSetCustomToolbarsFile();
    
    void setCustomToolbarsFile(final CustomToolbarsFileType p0);
    
    CustomToolbarsFileType addNewCustomToolbarsFile();
    
    void unsetCustomToolbarsFile();
    
    AttachedToolbarsType getAttachedToolbars();
    
    boolean isSetAttachedToolbars();
    
    void setAttachedToolbars(final AttachedToolbarsType p0);
    
    AttachedToolbarsType addNewAttachedToolbars();
    
    void unsetAttachedToolbars();
    
    long getTopPage();
    
    XmlUnsignedInt xgetTopPage();
    
    boolean isSetTopPage();
    
    void setTopPage(final long p0);
    
    void xsetTopPage(final XmlUnsignedInt p0);
    
    void unsetTopPage();
    
    long getDefaultTextStyle();
    
    XmlUnsignedInt xgetDefaultTextStyle();
    
    boolean isSetDefaultTextStyle();
    
    void setDefaultTextStyle(final long p0);
    
    void xsetDefaultTextStyle(final XmlUnsignedInt p0);
    
    void unsetDefaultTextStyle();
    
    long getDefaultLineStyle();
    
    XmlUnsignedInt xgetDefaultLineStyle();
    
    boolean isSetDefaultLineStyle();
    
    void setDefaultLineStyle(final long p0);
    
    void xsetDefaultLineStyle(final XmlUnsignedInt p0);
    
    void unsetDefaultLineStyle();
    
    long getDefaultFillStyle();
    
    XmlUnsignedInt xgetDefaultFillStyle();
    
    boolean isSetDefaultFillStyle();
    
    void setDefaultFillStyle(final long p0);
    
    void xsetDefaultFillStyle(final XmlUnsignedInt p0);
    
    void unsetDefaultFillStyle();
    
    long getDefaultGuideStyle();
    
    XmlUnsignedInt xgetDefaultGuideStyle();
    
    boolean isSetDefaultGuideStyle();
    
    void setDefaultGuideStyle(final long p0);
    
    void xsetDefaultGuideStyle(final XmlUnsignedInt p0);
    
    void unsetDefaultGuideStyle();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static DocumentSettingsType newInstance() {
            return (DocumentSettingsType)getTypeLoader().newInstance(DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType newInstance(final XmlOptions options) {
            return (DocumentSettingsType)getTypeLoader().newInstance(DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final String xmlAsString) throws XmlException {
            return (DocumentSettingsType)getTypeLoader().parse(xmlAsString, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DocumentSettingsType)getTypeLoader().parse(xmlAsString, DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final File file) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(file, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(file, DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final URL u) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(u, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(u, DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final InputStream is) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(is, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(is, DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final Reader r) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(r, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DocumentSettingsType)getTypeLoader().parse(r, DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final XMLStreamReader sr) throws XmlException {
            return (DocumentSettingsType)getTypeLoader().parse(sr, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DocumentSettingsType)getTypeLoader().parse(sr, DocumentSettingsType.type, options);
        }
        
        public static DocumentSettingsType parse(final Node node) throws XmlException {
            return (DocumentSettingsType)getTypeLoader().parse(node, DocumentSettingsType.type, null);
        }
        
        public static DocumentSettingsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (DocumentSettingsType)getTypeLoader().parse(node, DocumentSettingsType.type, options);
        }
        
        private Factory() {
        }
    }
}
