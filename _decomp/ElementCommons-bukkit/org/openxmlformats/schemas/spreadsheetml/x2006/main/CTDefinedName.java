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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;

public interface CTDefinedName extends STFormula
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdefinedname9413type");
    
    String getName();
    
    STXstring xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    String getComment();
    
    STXstring xgetComment();
    
    boolean isSetComment();
    
    void setComment(final String p0);
    
    void xsetComment(final STXstring p0);
    
    void unsetComment();
    
    String getCustomMenu();
    
    STXstring xgetCustomMenu();
    
    boolean isSetCustomMenu();
    
    void setCustomMenu(final String p0);
    
    void xsetCustomMenu(final STXstring p0);
    
    void unsetCustomMenu();
    
    String getDescription();
    
    STXstring xgetDescription();
    
    boolean isSetDescription();
    
    void setDescription(final String p0);
    
    void xsetDescription(final STXstring p0);
    
    void unsetDescription();
    
    String getHelp();
    
    STXstring xgetHelp();
    
    boolean isSetHelp();
    
    void setHelp(final String p0);
    
    void xsetHelp(final STXstring p0);
    
    void unsetHelp();
    
    String getStatusBar();
    
    STXstring xgetStatusBar();
    
    boolean isSetStatusBar();
    
    void setStatusBar(final String p0);
    
    void xsetStatusBar(final STXstring p0);
    
    void unsetStatusBar();
    
    long getLocalSheetId();
    
    XmlUnsignedInt xgetLocalSheetId();
    
    boolean isSetLocalSheetId();
    
    void setLocalSheetId(final long p0);
    
    void xsetLocalSheetId(final XmlUnsignedInt p0);
    
    void unsetLocalSheetId();
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    boolean getFunction();
    
    XmlBoolean xgetFunction();
    
    boolean isSetFunction();
    
    void setFunction(final boolean p0);
    
    void xsetFunction(final XmlBoolean p0);
    
    void unsetFunction();
    
    boolean getVbProcedure();
    
    XmlBoolean xgetVbProcedure();
    
    boolean isSetVbProcedure();
    
    void setVbProcedure(final boolean p0);
    
    void xsetVbProcedure(final XmlBoolean p0);
    
    void unsetVbProcedure();
    
    boolean getXlm();
    
    XmlBoolean xgetXlm();
    
    boolean isSetXlm();
    
    void setXlm(final boolean p0);
    
    void xsetXlm(final XmlBoolean p0);
    
    void unsetXlm();
    
    long getFunctionGroupId();
    
    XmlUnsignedInt xgetFunctionGroupId();
    
    boolean isSetFunctionGroupId();
    
    void setFunctionGroupId(final long p0);
    
    void xsetFunctionGroupId(final XmlUnsignedInt p0);
    
    void unsetFunctionGroupId();
    
    String getShortcutKey();
    
    STXstring xgetShortcutKey();
    
    boolean isSetShortcutKey();
    
    void setShortcutKey(final String p0);
    
    void xsetShortcutKey(final STXstring p0);
    
    void unsetShortcutKey();
    
    boolean getPublishToServer();
    
    XmlBoolean xgetPublishToServer();
    
    boolean isSetPublishToServer();
    
    void setPublishToServer(final boolean p0);
    
    void xsetPublishToServer(final XmlBoolean p0);
    
    void unsetPublishToServer();
    
    boolean getWorkbookParameter();
    
    XmlBoolean xgetWorkbookParameter();
    
    boolean isSetWorkbookParameter();
    
    void setWorkbookParameter(final boolean p0);
    
    void xsetWorkbookParameter(final XmlBoolean p0);
    
    void unsetWorkbookParameter();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDefinedName newInstance() {
            return (CTDefinedName)getTypeLoader().newInstance(CTDefinedName.type, null);
        }
        
        public static CTDefinedName newInstance(final XmlOptions options) {
            return (CTDefinedName)getTypeLoader().newInstance(CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final String xmlAsString) throws XmlException {
            return (CTDefinedName)getTypeLoader().parse(xmlAsString, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDefinedName)getTypeLoader().parse(xmlAsString, CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final File file) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(file, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(file, CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final URL u) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(u, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(u, CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final InputStream is) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(is, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(is, CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final Reader r) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(r, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDefinedName)getTypeLoader().parse(r, CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final XMLStreamReader sr) throws XmlException {
            return (CTDefinedName)getTypeLoader().parse(sr, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDefinedName)getTypeLoader().parse(sr, CTDefinedName.type, options);
        }
        
        public static CTDefinedName parse(final Node node) throws XmlException {
            return (CTDefinedName)getTypeLoader().parse(node, CTDefinedName.type, null);
        }
        
        public static CTDefinedName parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDefinedName)getTypeLoader().parse(node, CTDefinedName.type, options);
        }
        
        private Factory() {
        }
    }
}
