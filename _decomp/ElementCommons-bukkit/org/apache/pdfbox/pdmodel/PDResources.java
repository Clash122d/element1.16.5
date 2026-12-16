// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import java.util.Collections;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.font.PDFontFactory;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDResources implements COSObjectable
{
    private final COSDictionary resources;
    private final ResourceCache cache;
    private final Map<COSName, SoftReference<PDFont>> directFontCache;
    
    public PDResources() {
        this.directFontCache = new HashMap<COSName, SoftReference<PDFont>>();
        this.resources = new COSDictionary();
        this.cache = null;
    }
    
    public PDResources(final COSDictionary resourceDictionary) {
        this.directFontCache = new HashMap<COSName, SoftReference<PDFont>>();
        if (resourceDictionary == null) {
            throw new IllegalArgumentException("resourceDictionary is null");
        }
        this.resources = resourceDictionary;
        this.cache = null;
    }
    
    public PDResources(final COSDictionary resourceDictionary, final ResourceCache resourceCache) {
        this.directFontCache = new HashMap<COSName, SoftReference<PDFont>>();
        if (resourceDictionary == null) {
            throw new IllegalArgumentException("resourceDictionary is null");
        }
        this.resources = resourceDictionary;
        this.cache = resourceCache;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.resources;
    }
    
    public PDFont getFont(final COSName name) throws IOException {
        final COSObject indirect = this.getIndirect(COSName.FONT, name);
        if (this.cache != null && indirect != null) {
            final PDFont cached = this.cache.getFont(indirect);
            if (cached != null) {
                return cached;
            }
        }
        else if (indirect == null) {
            final SoftReference<PDFont> ref = this.directFontCache.get(name);
            if (ref != null) {
                final PDFont cached2 = ref.get();
                if (cached2 != null) {
                    return cached2;
                }
            }
        }
        PDFont font = null;
        final COSBase base = this.get(COSName.FONT, name);
        if (base instanceof COSDictionary) {
            font = PDFontFactory.createFont((COSDictionary)base, this.cache);
        }
        if (this.cache != null && indirect != null) {
            this.cache.put(indirect, font);
        }
        else if (indirect == null) {
            this.directFontCache.put(name, new SoftReference<PDFont>(font));
        }
        return font;
    }
    
    public PDColorSpace getColorSpace(final COSName name) throws IOException {
        return this.getColorSpace(name, false);
    }
    
    public PDColorSpace getColorSpace(final COSName name, final boolean wasDefault) throws IOException {
        final COSObject indirect = this.getIndirect(COSName.COLORSPACE, name);
        if (this.cache != null && indirect != null) {
            final PDColorSpace cached = this.cache.getColorSpace(indirect);
            if (cached != null) {
                return cached;
            }
        }
        final COSBase object = this.get(COSName.COLORSPACE, name);
        PDColorSpace colorSpace;
        if (object != null) {
            colorSpace = PDColorSpace.create(object, this, wasDefault);
        }
        else {
            colorSpace = PDColorSpace.create(name, this, wasDefault);
        }
        if (this.cache != null && !(colorSpace instanceof PDPattern)) {
            this.cache.put(indirect, colorSpace);
        }
        return colorSpace;
    }
    
    public boolean hasColorSpace(final COSName name) {
        return this.get(COSName.COLORSPACE, name) != null;
    }
    
    public PDExtendedGraphicsState getExtGState(final COSName name) {
        final COSObject indirect = this.getIndirect(COSName.EXT_G_STATE, name);
        if (this.cache != null && indirect != null) {
            final PDExtendedGraphicsState cached = this.cache.getExtGState(indirect);
            if (cached != null) {
                return cached;
            }
        }
        PDExtendedGraphicsState extGState = null;
        final COSBase base = this.get(COSName.EXT_G_STATE, name);
        if (base instanceof COSDictionary) {
            extGState = new PDExtendedGraphicsState((COSDictionary)base);
        }
        if (this.cache != null) {
            this.cache.put(indirect, extGState);
        }
        return extGState;
    }
    
    public PDShading getShading(final COSName name) throws IOException {
        final COSObject indirect = this.getIndirect(COSName.SHADING, name);
        if (this.cache != null && indirect != null) {
            final PDShading cached = this.cache.getShading(indirect);
            if (cached != null) {
                return cached;
            }
        }
        PDShading shading = null;
        final COSBase base = this.get(COSName.SHADING, name);
        if (base instanceof COSDictionary) {
            shading = PDShading.create((COSDictionary)base);
        }
        if (this.cache != null) {
            this.cache.put(indirect, shading);
        }
        return shading;
    }
    
    public PDAbstractPattern getPattern(final COSName name) throws IOException {
        final COSObject indirect = this.getIndirect(COSName.PATTERN, name);
        if (this.cache != null && indirect != null) {
            final PDAbstractPattern cached = this.cache.getPattern(indirect);
            if (cached != null) {
                return cached;
            }
        }
        PDAbstractPattern pattern = null;
        final COSBase base = this.get(COSName.PATTERN, name);
        if (base instanceof COSDictionary) {
            pattern = PDAbstractPattern.create((COSDictionary)base, this.getResourceCache());
        }
        if (this.cache != null) {
            this.cache.put(indirect, pattern);
        }
        return pattern;
    }
    
    public PDPropertyList getProperties(final COSName name) {
        final COSObject indirect = this.getIndirect(COSName.PROPERTIES, name);
        if (this.cache != null && indirect != null) {
            final PDPropertyList cached = this.cache.getProperties(indirect);
            if (cached != null) {
                return cached;
            }
        }
        PDPropertyList propertyList = null;
        final COSBase base = this.get(COSName.PROPERTIES, name);
        if (base instanceof COSDictionary) {
            propertyList = PDPropertyList.create((COSDictionary)base);
        }
        if (this.cache != null) {
            this.cache.put(indirect, propertyList);
        }
        return propertyList;
    }
    
    public boolean isImageXObject(final COSName name) {
        COSBase value = this.get(COSName.XOBJECT, name);
        if (value == null) {
            return false;
        }
        if (value instanceof COSObject) {
            value = ((COSObject)value).getObject();
        }
        if (!(value instanceof COSStream)) {
            return false;
        }
        final COSStream stream = (COSStream)value;
        return COSName.IMAGE.equals(stream.getCOSName(COSName.SUBTYPE));
    }
    
    public PDXObject getXObject(final COSName name) throws IOException {
        final COSObject indirect = this.getIndirect(COSName.XOBJECT, name);
        if (this.cache != null && indirect != null) {
            final PDXObject cached = this.cache.getXObject(indirect);
            if (cached != null) {
                return cached;
            }
        }
        final COSBase value = this.get(COSName.XOBJECT, name);
        PDXObject xobject;
        if (value == null) {
            xobject = null;
        }
        else if (value instanceof COSObject) {
            xobject = PDXObject.createXObject(((COSObject)value).getObject(), this);
        }
        else {
            xobject = PDXObject.createXObject(value, this);
        }
        if (this.cache != null && this.isAllowedCache(xobject)) {
            this.cache.put(indirect, xobject);
        }
        return xobject;
    }
    
    private boolean isAllowedCache(final PDXObject xobject) {
        if (xobject instanceof PDImageXObject) {
            final COSBase colorSpace = xobject.getCOSObject().getDictionaryObject(COSName.COLORSPACE);
            if (colorSpace instanceof COSName) {
                final COSName colorSpaceName = (COSName)colorSpace;
                if (colorSpaceName.equals(COSName.DEVICECMYK) && this.hasColorSpace(COSName.DEFAULT_CMYK)) {
                    return false;
                }
                if (colorSpaceName.equals(COSName.DEVICERGB) && this.hasColorSpace(COSName.DEFAULT_RGB)) {
                    return false;
                }
                if (colorSpaceName.equals(COSName.DEVICEGRAY) && this.hasColorSpace(COSName.DEFAULT_GRAY)) {
                    return false;
                }
                if (this.hasColorSpace(colorSpaceName)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private COSObject getIndirect(final COSName kind, final COSName name) {
        final COSDictionary dict = (COSDictionary)this.resources.getDictionaryObject(kind);
        if (dict == null) {
            return null;
        }
        final COSBase base = dict.getItem(name);
        if (base instanceof COSObject) {
            return (COSObject)base;
        }
        return null;
    }
    
    private COSBase get(final COSName kind, final COSName name) {
        final COSDictionary dict = (COSDictionary)this.resources.getDictionaryObject(kind);
        if (dict == null) {
            return null;
        }
        return dict.getDictionaryObject(name);
    }
    
    public Iterable<COSName> getColorSpaceNames() {
        return this.getNames(COSName.COLORSPACE);
    }
    
    public Iterable<COSName> getXObjectNames() {
        return this.getNames(COSName.XOBJECT);
    }
    
    public Iterable<COSName> getFontNames() {
        return this.getNames(COSName.FONT);
    }
    
    public Iterable<COSName> getPropertiesNames() {
        return this.getNames(COSName.PROPERTIES);
    }
    
    public Iterable<COSName> getShadingNames() {
        return this.getNames(COSName.SHADING);
    }
    
    public Iterable<COSName> getPatternNames() {
        return this.getNames(COSName.PATTERN);
    }
    
    public Iterable<COSName> getExtGStateNames() {
        return this.getNames(COSName.EXT_G_STATE);
    }
    
    private Iterable<COSName> getNames(final COSName kind) {
        final COSDictionary dict = (COSDictionary)this.resources.getDictionaryObject(kind);
        if (dict == null) {
            return (Iterable<COSName>)Collections.emptySet();
        }
        return dict.keySet();
    }
    
    public COSName add(final PDFont font) {
        return this.add(COSName.FONT, "F", font);
    }
    
    public COSName add(final PDColorSpace colorSpace) {
        return this.add(COSName.COLORSPACE, "cs", colorSpace);
    }
    
    public COSName add(final PDExtendedGraphicsState extGState) {
        return this.add(COSName.EXT_G_STATE, "gs", extGState);
    }
    
    public COSName add(final PDShading shading) {
        return this.add(COSName.SHADING, "sh", shading);
    }
    
    public COSName add(final PDAbstractPattern pattern) {
        return this.add(COSName.PATTERN, "p", pattern);
    }
    
    public COSName add(final PDPropertyList properties) {
        if (properties instanceof PDOptionalContentGroup) {
            return this.add(COSName.PROPERTIES, "oc", properties);
        }
        return this.add(COSName.PROPERTIES, "Prop", properties);
    }
    
    public COSName add(final PDImageXObject image) {
        return this.add(COSName.XOBJECT, "Im", image);
    }
    
    public COSName add(final PDFormXObject form) {
        return this.add(COSName.XOBJECT, "Form", form);
    }
    
    public COSName add(final PDXObject xobject, final String prefix) {
        return this.add(COSName.XOBJECT, prefix, xobject);
    }
    
    private COSName add(final COSName kind, final String prefix, final COSObjectable object) {
        final COSDictionary dict = (COSDictionary)this.resources.getDictionaryObject(kind);
        if (dict != null && dict.containsValue(object.getCOSObject())) {
            return dict.getKeyForValue(object.getCOSObject());
        }
        if (dict != null && COSName.FONT.equals(kind)) {
            for (final Map.Entry<COSName, COSBase> entry : dict.entrySet()) {
                if (entry.getValue() instanceof COSObject && object.getCOSObject() == entry.getValue().getObject()) {
                    return entry.getKey();
                }
            }
        }
        final COSName name = this.createKey(kind, prefix);
        this.put(kind, name, object);
        return name;
    }
    
    private COSName createKey(final COSName kind, final String prefix) {
        final COSDictionary dict = (COSDictionary)this.resources.getDictionaryObject(kind);
        if (dict == null) {
            return COSName.getPDFName(prefix + 1);
        }
        int n = dict.keySet().size();
        String key;
        do {
            ++n;
            key = prefix + n;
        } while (dict.containsKey(key));
        return COSName.getPDFName(key);
    }
    
    private void put(final COSName kind, final COSName name, final COSObjectable object) {
        COSDictionary dict = (COSDictionary)this.resources.getDictionaryObject(kind);
        if (dict == null) {
            dict = new COSDictionary();
            this.resources.setItem(kind, dict);
        }
        dict.setItem(name, object);
    }
    
    public void put(final COSName name, final PDFont font) {
        this.put(COSName.FONT, name, font);
    }
    
    public void put(final COSName name, final PDColorSpace colorSpace) {
        this.put(COSName.COLORSPACE, name, colorSpace);
    }
    
    public void put(final COSName name, final PDExtendedGraphicsState extGState) {
        this.put(COSName.EXT_G_STATE, name, extGState);
    }
    
    public void put(final COSName name, final PDShading shading) {
        this.put(COSName.SHADING, name, shading);
    }
    
    public void put(final COSName name, final PDAbstractPattern pattern) {
        this.put(COSName.PATTERN, name, pattern);
    }
    
    public void put(final COSName name, final PDPropertyList properties) {
        this.put(COSName.PROPERTIES, name, properties);
    }
    
    public void put(final COSName name, final PDXObject xobject) {
        this.put(COSName.XOBJECT, name, xobject);
    }
    
    public ResourceCache getResourceCache() {
        return this.cache;
    }
}
