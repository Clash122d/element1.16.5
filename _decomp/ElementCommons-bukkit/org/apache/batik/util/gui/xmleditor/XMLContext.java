// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.xmleditor;

import java.awt.Color;
import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import javax.swing.text.StyleContext;

public class XMLContext extends StyleContext
{
    public static final String XML_DECLARATION_STYLE = "xml_declaration";
    public static final String DOCTYPE_STYLE = "doctype";
    public static final String COMMENT_STYLE = "comment";
    public static final String ELEMENT_STYLE = "element";
    public static final String CHARACTER_DATA_STYLE = "character_data";
    public static final String ATTRIBUTE_NAME_STYLE = "attribute_name";
    public static final String ATTRIBUTE_VALUE_STYLE = "attribute_value";
    public static final String CDATA_STYLE = "cdata";
    protected Map syntaxForegroundMap;
    protected Map syntaxFontMap;
    
    public XMLContext() {
        this.syntaxForegroundMap = null;
        this.syntaxFontMap = null;
        this.syntaxFontMap = new HashMap();
        this.syntaxForegroundMap = new HashMap();
        final Font defaultFont = new Font("Monospaced", 0, 12);
        String syntaxName = "default";
        Font font = defaultFont;
        Color fontForeground = Color.black;
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "xml_declaration";
        font = defaultFont.deriveFont(1);
        fontForeground = new Color(0, 0, 124);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "doctype";
        font = defaultFont.deriveFont(1);
        fontForeground = new Color(0, 0, 124);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "comment";
        font = defaultFont;
        fontForeground = new Color(128, 128, 128);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "element";
        font = defaultFont;
        fontForeground = new Color(0, 0, 255);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "character_data";
        font = defaultFont;
        fontForeground = Color.black;
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "attribute_name";
        font = defaultFont;
        fontForeground = new Color(0, 124, 0);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "attribute_value";
        font = defaultFont;
        fontForeground = new Color(153, 0, 107);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
        syntaxName = "cdata";
        font = defaultFont;
        fontForeground = new Color(124, 98, 0);
        this.syntaxFontMap.put(syntaxName, font);
        this.syntaxForegroundMap.put(syntaxName, fontForeground);
    }
    
    public XMLContext(final Map syntaxFontMap, final Map syntaxForegroundMap) {
        this.syntaxForegroundMap = null;
        this.syntaxFontMap = null;
        this.setSyntaxFont(syntaxFontMap);
        this.setSyntaxForeground(syntaxForegroundMap);
    }
    
    public void setSyntaxForeground(final Map syntaxForegroundMap) {
        if (syntaxForegroundMap == null) {
            throw new IllegalArgumentException("syntaxForegroundMap can not be null");
        }
        this.syntaxForegroundMap = syntaxForegroundMap;
    }
    
    public void setSyntaxFont(final Map syntaxFontMap) {
        if (syntaxFontMap == null) {
            throw new IllegalArgumentException("syntaxFontMap can not be null");
        }
        this.syntaxFontMap = syntaxFontMap;
    }
    
    public Color getSyntaxForeground(final int ctx) {
        final String name = this.getSyntaxName(ctx);
        return this.getSyntaxForeground(name);
    }
    
    public Color getSyntaxForeground(final String name) {
        return this.syntaxForegroundMap.get(name);
    }
    
    public Font getSyntaxFont(final int ctx) {
        final String name = this.getSyntaxName(ctx);
        return this.getSyntaxFont(name);
    }
    
    public Font getSyntaxFont(final String name) {
        return this.syntaxFontMap.get(name);
    }
    
    public String getSyntaxName(final int ctx) {
        String name = "character_data";
        switch (ctx) {
            case 6: {
                name = "xml_declaration";
                break;
            }
            case 7: {
                name = "doctype";
                break;
            }
            case 1: {
                name = "comment";
                break;
            }
            case 2: {
                name = "element";
                break;
            }
            case 4: {
                name = "attribute_name";
                break;
            }
            case 5: {
                name = "attribute_value";
                break;
            }
            case 10: {
                name = "cdata";
                break;
            }
            default: {
                name = "default";
                break;
            }
        }
        return name;
    }
}
