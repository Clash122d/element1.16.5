// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension;

import org.w3c.dom.svg.SVGAnimatedString;
import org.w3c.dom.css.CSSValue;
import org.w3c.dom.css.CSSStyleDeclaration;
import org.apache.batik.css.engine.StyleDeclarationProvider;
import org.w3c.dom.Node;
import org.apache.batik.dom.AbstractDocument;
import org.apache.batik.css.engine.StyleMap;
import org.apache.batik.util.ParsedURL;
import org.w3c.dom.svg.SVGStylable;
import org.apache.batik.css.engine.CSSStylableElement;

public abstract class StylableExtensionElement extends ExtensionElement implements CSSStylableElement, SVGStylable
{
    protected ParsedURL cssBase;
    protected StyleMap computedStyleMap;
    
    protected StylableExtensionElement() {
    }
    
    protected StylableExtensionElement(final String name, final AbstractDocument owner) {
        super(name, owner);
    }
    
    @Override
    public StyleMap getComputedStyleMap(final String pseudoElement) {
        return this.computedStyleMap;
    }
    
    @Override
    public void setComputedStyleMap(final String pseudoElement, final StyleMap sm) {
        this.computedStyleMap = sm;
    }
    
    @Override
    public String getXMLId() {
        return this.getAttributeNS(null, "id");
    }
    
    @Override
    public String getCSSClass() {
        return this.getAttributeNS(null, "class");
    }
    
    @Override
    public ParsedURL getCSSBase() {
        if (this.cssBase == null) {
            final String bu = this.getBaseURI();
            if (bu == null) {
                return null;
            }
            this.cssBase = new ParsedURL(bu);
        }
        return this.cssBase;
    }
    
    @Override
    public boolean isPseudoInstanceOf(final String pseudoClass) {
        if (pseudoClass.equals("first-child")) {
            Node n;
            for (n = this.getPreviousSibling(); n != null && n.getNodeType() != 1; n = n.getPreviousSibling()) {}
            return n == null;
        }
        return false;
    }
    
    @Override
    public StyleDeclarationProvider getOverrideStyleDeclarationProvider() {
        return null;
    }
    
    @Override
    public CSSStyleDeclaration getStyle() {
        throw new UnsupportedOperationException("Not implemented");
    }
    
    @Override
    public CSSValue getPresentationAttribute(final String name) {
        throw new UnsupportedOperationException("Not implemented");
    }
    
    @Override
    public SVGAnimatedString getClassName() {
        throw new UnsupportedOperationException("Not implemented");
    }
}
