// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.xmleditor;

import javax.swing.text.View;
import javax.swing.text.Element;
import javax.swing.text.Document;
import java.awt.Font;
import javax.swing.JEditorPane;
import javax.swing.text.ViewFactory;
import javax.swing.text.DefaultEditorKit;

public class XMLEditorKit extends DefaultEditorKit
{
    public static final String XML_MIME_TYPE = "text/xml";
    protected XMLContext context;
    protected ViewFactory factory;
    
    public XMLEditorKit() {
        this(null);
    }
    
    public XMLEditorKit(final XMLContext context) {
        this.factory = null;
        this.factory = new XMLViewFactory();
        if (context == null) {
            this.context = new XMLContext();
        }
        else {
            this.context = context;
        }
    }
    
    public XMLContext getStylePreferences() {
        return this.context;
    }
    
    @Override
    public void install(final JEditorPane c) {
        super.install(c);
        final Object obj = this.context.getSyntaxFont("default");
        if (obj != null) {
            c.setFont((Font)obj);
        }
    }
    
    @Override
    public String getContentType() {
        return "text/xml";
    }
    
    @Override
    public Object clone() {
        final XMLEditorKit kit = new XMLEditorKit();
        kit.context = this.context;
        return kit;
    }
    
    @Override
    public Document createDefaultDocument() {
        final XMLDocument doc = new XMLDocument(this.context);
        return doc;
    }
    
    @Override
    public ViewFactory getViewFactory() {
        return this.factory;
    }
    
    protected class XMLViewFactory implements ViewFactory
    {
        @Override
        public View create(final Element elem) {
            return new XMLView(XMLEditorKit.this.context, elem);
        }
    }
}
