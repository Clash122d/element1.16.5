// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel.helpers;

import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlColumnPr;
import org.apache.poi.xssf.usermodel.XSSFTableColumn;
import org.apache.poi.xssf.usermodel.XSSFTable;

public class XSSFXmlColumnPr
{
    private XSSFTable table;
    private XSSFTableColumn tableColumn;
    private CTXmlColumnPr ctXmlColumnPr;
    
    @Internal
    public XSSFXmlColumnPr(final XSSFTableColumn tableColumn, final CTXmlColumnPr ctXmlColumnPr) {
        this.table = tableColumn.getTable();
        this.tableColumn = tableColumn;
        this.ctXmlColumnPr = ctXmlColumnPr;
    }
    
    public XSSFTableColumn getTableColumn() {
        return this.tableColumn;
    }
    
    public long getMapId() {
        return this.ctXmlColumnPr.getMapId();
    }
    
    public String getXPath() {
        return this.ctXmlColumnPr.getXpath();
    }
    
    public String getLocalXPath() {
        final StringBuilder localXPath = new StringBuilder();
        final int numberOfCommonXPathAxis = this.table.getCommonXpath().split("/").length - 1;
        final String[] xPathTokens = this.ctXmlColumnPr.getXpath().split("/");
        for (int i = numberOfCommonXPathAxis; i < xPathTokens.length; ++i) {
            localXPath.append("/" + xPathTokens[i]);
        }
        return localXPath.toString();
    }
    
    public String getXmlDataType() {
        return this.ctXmlColumnPr.getXmlDataType();
    }
}
