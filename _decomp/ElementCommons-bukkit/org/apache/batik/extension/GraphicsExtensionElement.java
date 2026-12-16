// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension;

import org.apache.batik.anim.dom.TraitInformation;
import org.apache.batik.dom.svg.SVGTestsSupport;
import org.w3c.dom.svg.SVGStringList;
import org.apache.batik.dom.util.XMLSupport;
import org.w3c.dom.svg.SVGAnimatedBoolean;
import org.w3c.dom.svg.SVGAnimatedTransformList;
import org.w3c.dom.svg.SVGException;
import org.w3c.dom.svg.SVGMatrix;
import org.w3c.dom.svg.SVGRect;
import org.w3c.dom.Element;
import org.apache.batik.anim.dom.SVGLocatableSupport;
import org.w3c.dom.svg.SVGElement;
import org.apache.batik.dom.AbstractDocument;
import org.apache.batik.anim.dom.SVGOMAnimatedBoolean;
import org.apache.batik.anim.dom.SVGOMAnimatedTransformList;
import org.apache.batik.util.DoublyIndexedTable;
import org.w3c.dom.svg.SVGTransformable;

public abstract class GraphicsExtensionElement extends StylableExtensionElement implements SVGTransformable
{
    protected static DoublyIndexedTable xmlTraitInformation;
    protected SVGOMAnimatedTransformList transform;
    protected SVGOMAnimatedBoolean externalResourcesRequired;
    
    protected GraphicsExtensionElement() {
        this.transform = this.createLiveAnimatedTransformList(null, "transform", "");
        this.externalResourcesRequired = this.createLiveAnimatedBoolean(null, "externalResourcesRequired", false);
    }
    
    protected GraphicsExtensionElement(final String name, final AbstractDocument owner) {
        super(name, owner);
        this.transform = this.createLiveAnimatedTransformList(null, "transform", "");
        this.externalResourcesRequired = this.createLiveAnimatedBoolean(null, "externalResourcesRequired", false);
    }
    
    @Override
    public SVGElement getNearestViewportElement() {
        return SVGLocatableSupport.getNearestViewportElement(this);
    }
    
    @Override
    public SVGElement getFarthestViewportElement() {
        return SVGLocatableSupport.getFarthestViewportElement(this);
    }
    
    @Override
    public SVGRect getBBox() {
        return SVGLocatableSupport.getBBox(this);
    }
    
    @Override
    public SVGMatrix getCTM() {
        return SVGLocatableSupport.getCTM(this);
    }
    
    @Override
    public SVGMatrix getScreenCTM() {
        return SVGLocatableSupport.getScreenCTM(this);
    }
    
    @Override
    public SVGMatrix getTransformToElement(final SVGElement element) throws SVGException {
        return SVGLocatableSupport.getTransformToElement(this, element);
    }
    
    @Override
    public SVGAnimatedTransformList getTransform() {
        return this.transform;
    }
    
    public SVGAnimatedBoolean getExternalResourcesRequired() {
        return this.externalResourcesRequired;
    }
    
    public String getXMLlang() {
        return XMLSupport.getXMLLang(this);
    }
    
    public void setXMLlang(final String lang) {
        this.setAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:lang", lang);
    }
    
    public String getXMLspace() {
        return XMLSupport.getXMLSpace(this);
    }
    
    public void setXMLspace(final String space) {
        this.setAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:space", space);
    }
    
    public SVGStringList getRequiredFeatures() {
        return SVGTestsSupport.getRequiredFeatures(this);
    }
    
    public SVGStringList getRequiredExtensions() {
        return SVGTestsSupport.getRequiredExtensions(this);
    }
    
    public SVGStringList getSystemLanguage() {
        return SVGTestsSupport.getSystemLanguage(this);
    }
    
    public boolean hasExtension(final String extension) {
        return SVGTestsSupport.hasExtension(this, extension);
    }
    
    static {
        final DoublyIndexedTable t = new DoublyIndexedTable(StylableExtensionElement.xmlTraitInformation);
        t.put(null, "transform", new TraitInformation(true, 9));
        t.put(null, "externalResourcesRequired", new TraitInformation(true, 49));
        t.put(null, "requiredExtensions", new TraitInformation(false, 33));
        t.put(null, "requiredFeatures", new TraitInformation(false, 33));
        t.put(null, "systemLanguage", new TraitInformation(false, 46));
        GraphicsExtensionElement.xmlTraitInformation = t;
    }
}
