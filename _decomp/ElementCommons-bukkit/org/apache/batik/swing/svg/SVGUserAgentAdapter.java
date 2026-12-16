// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.apache.batik.bridge.RelaxedExternalResourceSecurity;
import org.apache.batik.bridge.ExternalResourceSecurity;
import org.apache.batik.bridge.RelaxedScriptSecurity;
import org.apache.batik.bridge.ScriptSecurity;
import org.apache.batik.util.ParsedURL;
import org.w3c.dom.Element;
import org.apache.batik.util.XMLResourceDescriptor;

public class SVGUserAgentAdapter implements SVGUserAgent
{
    @Override
    public void displayError(final String message) {
        System.err.println(message);
    }
    
    @Override
    public void displayError(final Exception ex) {
        ex.printStackTrace();
    }
    
    @Override
    public void displayMessage(final String message) {
        System.out.println(message);
    }
    
    @Override
    public void showAlert(final String message) {
        System.err.println(message);
    }
    
    @Override
    public String showPrompt(final String message) {
        return "";
    }
    
    @Override
    public String showPrompt(final String message, final String defaultValue) {
        return defaultValue;
    }
    
    @Override
    public boolean showConfirm(final String message) {
        return false;
    }
    
    @Override
    public float getPixelUnitToMillimeter() {
        return 0.26458332f;
    }
    
    @Override
    public float getPixelToMM() {
        return this.getPixelUnitToMillimeter();
    }
    
    @Override
    public String getDefaultFontFamily() {
        return "Serif";
    }
    
    @Override
    public float getMediumFontSize() {
        return 228.59999f / (72.0f * this.getPixelUnitToMillimeter());
    }
    
    @Override
    public float getLighterFontWeight(final float f) {
        final int weight = (int)((f + 50.0f) / 100.0f) * 100;
        switch (weight) {
            case 100: {
                return 100.0f;
            }
            case 200: {
                return 100.0f;
            }
            case 300: {
                return 200.0f;
            }
            case 400: {
                return 300.0f;
            }
            case 500: {
                return 400.0f;
            }
            case 600: {
                return 400.0f;
            }
            case 700: {
                return 400.0f;
            }
            case 800: {
                return 400.0f;
            }
            case 900: {
                return 400.0f;
            }
            default: {
                throw new IllegalArgumentException("Bad Font Weight: " + f);
            }
        }
    }
    
    @Override
    public float getBolderFontWeight(final float f) {
        final int weight = (int)((f + 50.0f) / 100.0f) * 100;
        switch (weight) {
            case 100: {
                return 600.0f;
            }
            case 200: {
                return 600.0f;
            }
            case 300: {
                return 600.0f;
            }
            case 400: {
                return 600.0f;
            }
            case 500: {
                return 600.0f;
            }
            case 600: {
                return 700.0f;
            }
            case 700: {
                return 800.0f;
            }
            case 800: {
                return 900.0f;
            }
            case 900: {
                return 900.0f;
            }
            default: {
                throw new IllegalArgumentException("Bad Font Weight: " + f);
            }
        }
    }
    
    @Override
    public String getLanguages() {
        return "en";
    }
    
    @Override
    public String getUserStyleSheetURI() {
        return null;
    }
    
    @Override
    public String getXMLParserClassName() {
        return XMLResourceDescriptor.getXMLParserClassName();
    }
    
    @Override
    public boolean isXMLParserValidating() {
        return false;
    }
    
    @Override
    public String getMedia() {
        return "screen";
    }
    
    @Override
    public String getAlternateStyleSheet() {
        return null;
    }
    
    @Override
    public void openLink(final String uri, final boolean newc) {
    }
    
    @Override
    public boolean supportExtension(final String s) {
        return false;
    }
    
    @Override
    public void handleElement(final Element elt, final Object data) {
    }
    
    @Override
    public ScriptSecurity getScriptSecurity(final String scriptType, final ParsedURL scriptURL, final ParsedURL docURL) {
        return new RelaxedScriptSecurity(scriptType, scriptURL, docURL);
    }
    
    @Override
    public void checkLoadScript(final String scriptType, final ParsedURL scriptURL, final ParsedURL docURL) throws SecurityException {
        final ScriptSecurity s = this.getScriptSecurity(scriptType, scriptURL, docURL);
        if (s != null) {
            s.checkLoadScript();
        }
    }
    
    @Override
    public ExternalResourceSecurity getExternalResourceSecurity(final ParsedURL resourceURL, final ParsedURL docURL) {
        return new RelaxedExternalResourceSecurity(resourceURL, docURL);
    }
    
    @Override
    public void checkLoadExternalResource(final ParsedURL resourceURL, final ParsedURL docURL) throws SecurityException {
        final ExternalResourceSecurity s = this.getExternalResourceSecurity(resourceURL, docURL);
        if (s != null) {
            s.checkLoadExternalResource();
        }
    }
}
