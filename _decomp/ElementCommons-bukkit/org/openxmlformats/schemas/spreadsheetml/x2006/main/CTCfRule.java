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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCfRule extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcfrule3548type");
    
    List<String> getFormulaList();
    
    String[] getFormulaArray();
    
    String getFormulaArray(final int p0);
    
    List<STFormula> xgetFormulaList();
    
    STFormula[] xgetFormulaArray();
    
    STFormula xgetFormulaArray(final int p0);
    
    int sizeOfFormulaArray();
    
    void setFormulaArray(final String[] p0);
    
    void setFormulaArray(final int p0, final String p1);
    
    void xsetFormulaArray(final STFormula[] p0);
    
    void xsetFormulaArray(final int p0, final STFormula p1);
    
    void insertFormula(final int p0, final String p1);
    
    void addFormula(final String p0);
    
    STFormula insertNewFormula(final int p0);
    
    STFormula addNewFormula();
    
    void removeFormula(final int p0);
    
    CTColorScale getColorScale();
    
    boolean isSetColorScale();
    
    void setColorScale(final CTColorScale p0);
    
    CTColorScale addNewColorScale();
    
    void unsetColorScale();
    
    CTDataBar getDataBar();
    
    boolean isSetDataBar();
    
    void setDataBar(final CTDataBar p0);
    
    CTDataBar addNewDataBar();
    
    void unsetDataBar();
    
    CTIconSet getIconSet();
    
    boolean isSetIconSet();
    
    void setIconSet(final CTIconSet p0);
    
    CTIconSet addNewIconSet();
    
    void unsetIconSet();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STCfType.Enum getType();
    
    STCfType xgetType();
    
    boolean isSetType();
    
    void setType(final STCfType.Enum p0);
    
    void xsetType(final STCfType p0);
    
    void unsetType();
    
    long getDxfId();
    
    STDxfId xgetDxfId();
    
    boolean isSetDxfId();
    
    void setDxfId(final long p0);
    
    void xsetDxfId(final STDxfId p0);
    
    void unsetDxfId();
    
    int getPriority();
    
    XmlInt xgetPriority();
    
    void setPriority(final int p0);
    
    void xsetPriority(final XmlInt p0);
    
    boolean getStopIfTrue();
    
    XmlBoolean xgetStopIfTrue();
    
    boolean isSetStopIfTrue();
    
    void setStopIfTrue(final boolean p0);
    
    void xsetStopIfTrue(final XmlBoolean p0);
    
    void unsetStopIfTrue();
    
    boolean getAboveAverage();
    
    XmlBoolean xgetAboveAverage();
    
    boolean isSetAboveAverage();
    
    void setAboveAverage(final boolean p0);
    
    void xsetAboveAverage(final XmlBoolean p0);
    
    void unsetAboveAverage();
    
    boolean getPercent();
    
    XmlBoolean xgetPercent();
    
    boolean isSetPercent();
    
    void setPercent(final boolean p0);
    
    void xsetPercent(final XmlBoolean p0);
    
    void unsetPercent();
    
    boolean getBottom();
    
    XmlBoolean xgetBottom();
    
    boolean isSetBottom();
    
    void setBottom(final boolean p0);
    
    void xsetBottom(final XmlBoolean p0);
    
    void unsetBottom();
    
    STConditionalFormattingOperator.Enum getOperator();
    
    STConditionalFormattingOperator xgetOperator();
    
    boolean isSetOperator();
    
    void setOperator(final STConditionalFormattingOperator.Enum p0);
    
    void xsetOperator(final STConditionalFormattingOperator p0);
    
    void unsetOperator();
    
    String getText();
    
    XmlString xgetText();
    
    boolean isSetText();
    
    void setText(final String p0);
    
    void xsetText(final XmlString p0);
    
    void unsetText();
    
    STTimePeriod.Enum getTimePeriod();
    
    STTimePeriod xgetTimePeriod();
    
    boolean isSetTimePeriod();
    
    void setTimePeriod(final STTimePeriod.Enum p0);
    
    void xsetTimePeriod(final STTimePeriod p0);
    
    void unsetTimePeriod();
    
    long getRank();
    
    XmlUnsignedInt xgetRank();
    
    boolean isSetRank();
    
    void setRank(final long p0);
    
    void xsetRank(final XmlUnsignedInt p0);
    
    void unsetRank();
    
    int getStdDev();
    
    XmlInt xgetStdDev();
    
    boolean isSetStdDev();
    
    void setStdDev(final int p0);
    
    void xsetStdDev(final XmlInt p0);
    
    void unsetStdDev();
    
    boolean getEqualAverage();
    
    XmlBoolean xgetEqualAverage();
    
    boolean isSetEqualAverage();
    
    void setEqualAverage(final boolean p0);
    
    void xsetEqualAverage(final XmlBoolean p0);
    
    void unsetEqualAverage();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCfRule newInstance() {
            return (CTCfRule)getTypeLoader().newInstance(CTCfRule.type, null);
        }
        
        public static CTCfRule newInstance(final XmlOptions options) {
            return (CTCfRule)getTypeLoader().newInstance(CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final String xmlAsString) throws XmlException {
            return (CTCfRule)getTypeLoader().parse(xmlAsString, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCfRule)getTypeLoader().parse(xmlAsString, CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final File file) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(file, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(file, CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final URL u) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(u, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(u, CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final InputStream is) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(is, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(is, CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final Reader r) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(r, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCfRule)getTypeLoader().parse(r, CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final XMLStreamReader sr) throws XmlException {
            return (CTCfRule)getTypeLoader().parse(sr, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCfRule)getTypeLoader().parse(sr, CTCfRule.type, options);
        }
        
        public static CTCfRule parse(final Node node) throws XmlException {
            return (CTCfRule)getTypeLoader().parse(node, CTCfRule.type, null);
        }
        
        public static CTCfRule parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCfRule)getTypeLoader().parse(node, CTCfRule.type, options);
        }
        
        private Factory() {
        }
    }
}
