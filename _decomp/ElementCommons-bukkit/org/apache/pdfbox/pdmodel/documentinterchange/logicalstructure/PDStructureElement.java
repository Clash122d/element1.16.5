// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import java.util.Map;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDStructureElement extends PDStructureNode
{
    public static final String TYPE = "StructElem";
    
    public PDStructureElement(final String structureType, final PDStructureNode parent) {
        super("StructElem");
        this.setStructureType(structureType);
        this.setParent(parent);
    }
    
    public PDStructureElement(final COSDictionary dic) {
        super(dic);
    }
    
    public String getStructureType() {
        return this.getCOSObject().getNameAsString(COSName.S);
    }
    
    public final void setStructureType(final String structureType) {
        this.getCOSObject().setName(COSName.S, structureType);
    }
    
    public PDStructureNode getParent() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.P);
        if (base instanceof COSDictionary) {
            return PDStructureNode.create((COSDictionary)base);
        }
        return null;
    }
    
    public final void setParent(final PDStructureNode structureNode) {
        this.getCOSObject().setItem(COSName.P, structureNode);
    }
    
    public String getElementIdentifier() {
        return this.getCOSObject().getString(COSName.ID);
    }
    
    public void setElementIdentifier(final String id) {
        this.getCOSObject().setString(COSName.ID, id);
    }
    
    public PDPage getPage() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.PG);
        if (base instanceof COSDictionary) {
            return new PDPage((COSDictionary)base);
        }
        return null;
    }
    
    public void setPage(final PDPage page) {
        this.getCOSObject().setItem(COSName.PG, page);
    }
    
    public Revisions<PDAttributeObject> getAttributes() {
        final Revisions<PDAttributeObject> attributes = new Revisions<PDAttributeObject>();
        final COSBase a = this.getCOSObject().getDictionaryObject(COSName.A);
        if (a instanceof COSArray) {
            final COSArray aa = (COSArray)a;
            final Iterator<COSBase> it = aa.iterator();
            PDAttributeObject ao = null;
            while (it.hasNext()) {
                COSBase item = it.next();
                if (item instanceof COSObject) {
                    item = ((COSObject)item).getObject();
                }
                if (item instanceof COSDictionary) {
                    ao = PDAttributeObject.create((COSDictionary)item);
                    ao.setStructureElement(this);
                    attributes.addObject(ao, 0);
                }
                else {
                    if (!(item instanceof COSInteger)) {
                        continue;
                    }
                    attributes.setRevisionNumber(ao, ((COSNumber)item).intValue());
                }
            }
        }
        if (a instanceof COSDictionary) {
            final PDAttributeObject ao2 = PDAttributeObject.create((COSDictionary)a);
            ao2.setStructureElement(this);
            attributes.addObject(ao2, 0);
        }
        return attributes;
    }
    
    public void setAttributes(final Revisions<PDAttributeObject> attributes) {
        final COSName key = COSName.A;
        if (attributes.size() == 1 && attributes.getRevisionNumber(0) == 0) {
            final PDAttributeObject attributeObject = attributes.getObject(0);
            attributeObject.setStructureElement(this);
            this.getCOSObject().setItem(key, attributeObject);
            return;
        }
        final COSArray array = new COSArray();
        for (int i = 0; i < attributes.size(); ++i) {
            final PDAttributeObject attributeObject2 = attributes.getObject(i);
            attributeObject2.setStructureElement(this);
            final int revisionNumber = attributes.getRevisionNumber(i);
            if (revisionNumber < 0) {
                throw new IllegalArgumentException("The revision number shall be > -1");
            }
            array.add(attributeObject2);
            array.add(COSInteger.get(revisionNumber));
        }
        this.getCOSObject().setItem(key, array);
    }
    
    public void addAttribute(final PDAttributeObject attributeObject) {
        final COSName key = COSName.A;
        attributeObject.setStructureElement(this);
        final COSBase a = this.getCOSObject().getDictionaryObject(key);
        COSArray array;
        if (a instanceof COSArray) {
            array = (COSArray)a;
        }
        else {
            array = new COSArray();
            if (a != null) {
                array.add(a);
                array.add(COSInteger.get(0L));
            }
        }
        this.getCOSObject().setItem(key, array);
        array.add(attributeObject);
        array.add(COSInteger.get(this.getRevisionNumber()));
    }
    
    public void removeAttribute(final PDAttributeObject attributeObject) {
        final COSName key = COSName.A;
        final COSBase a = this.getCOSObject().getDictionaryObject(key);
        if (a instanceof COSArray) {
            final COSArray array = (COSArray)a;
            array.remove(attributeObject.getCOSObject());
            if (array.size() == 2 && array.getInt(1) == 0) {
                this.getCOSObject().setItem(key, array.getObject(0));
            }
        }
        else {
            COSBase directA = a;
            if (a instanceof COSObject) {
                directA = ((COSObject)a).getObject();
            }
            if (attributeObject.getCOSObject().equals(directA)) {
                this.getCOSObject().setItem(key, null);
            }
        }
        attributeObject.setStructureElement(null);
    }
    
    public void attributeChanged(final PDAttributeObject attributeObject) {
        final COSName key = COSName.A;
        final COSBase a = this.getCOSObject().getDictionaryObject(key);
        if (a instanceof COSArray) {
            final COSArray array = (COSArray)a;
            for (int i = 0; i < array.size(); ++i) {
                final COSBase entry = array.getObject(i);
                if (entry.equals(attributeObject.getCOSObject())) {
                    final COSBase next = array.get(i + 1);
                    if (next instanceof COSInteger) {
                        array.set(i + 1, COSInteger.get(this.getRevisionNumber()));
                    }
                }
            }
        }
        else {
            final COSArray array = new COSArray();
            array.add(a);
            array.add(COSInteger.get(this.getRevisionNumber()));
            this.getCOSObject().setItem(key, array);
        }
    }
    
    public Revisions<String> getClassNames() {
        final COSName key = COSName.C;
        final Revisions<String> classNames = new Revisions<String>();
        final COSBase c = this.getCOSObject().getDictionaryObject(key);
        if (c instanceof COSName) {
            classNames.addObject(((COSName)c).getName(), 0);
        }
        if (c instanceof COSArray) {
            final COSArray array = (COSArray)c;
            final Iterator<COSBase> it = array.iterator();
            String className = null;
            while (it.hasNext()) {
                COSBase item = it.next();
                if (item instanceof COSObject) {
                    item = ((COSObject)item).getObject();
                }
                if (item instanceof COSName) {
                    className = ((COSName)item).getName();
                    classNames.addObject(className, 0);
                }
                else {
                    if (!(item instanceof COSInteger)) {
                        continue;
                    }
                    classNames.setRevisionNumber(className, ((COSInteger)item).intValue());
                }
            }
        }
        return classNames;
    }
    
    public void setClassNames(final Revisions<String> classNames) {
        if (classNames == null) {
            return;
        }
        final COSName key = COSName.C;
        if (classNames.size() == 1 && classNames.getRevisionNumber(0) == 0) {
            final String className = classNames.getObject(0);
            this.getCOSObject().setName(key, className);
            return;
        }
        final COSArray array = new COSArray();
        for (int i = 0; i < classNames.size(); ++i) {
            final String className2 = classNames.getObject(i);
            final int revisionNumber = classNames.getRevisionNumber(i);
            if (revisionNumber < 0) {
                throw new IllegalArgumentException("The revision number shall be > -1");
            }
            array.add(COSName.getPDFName(className2));
            array.add(COSInteger.get(revisionNumber));
        }
        this.getCOSObject().setItem(key, array);
    }
    
    public void addClassName(final String className) {
        if (className == null) {
            return;
        }
        final COSName key = COSName.C;
        final COSBase c = this.getCOSObject().getDictionaryObject(key);
        COSArray array;
        if (c instanceof COSArray) {
            array = (COSArray)c;
        }
        else {
            array = new COSArray();
            if (c != null) {
                array.add(c);
                array.add(COSInteger.get(0L));
            }
        }
        this.getCOSObject().setItem(key, array);
        array.add(COSName.getPDFName(className));
        array.add(COSInteger.get(this.getRevisionNumber()));
    }
    
    public void removeClassName(final String className) {
        if (className == null) {
            return;
        }
        final COSName key = COSName.C;
        final COSBase c = this.getCOSObject().getDictionaryObject(key);
        final COSName name = COSName.getPDFName(className);
        if (c instanceof COSArray) {
            final COSArray array = (COSArray)c;
            array.remove(name);
            if (array.size() == 2 && array.getInt(1) == 0) {
                this.getCOSObject().setItem(key, array.getObject(0));
            }
        }
        else {
            COSBase directC = c;
            if (c instanceof COSObject) {
                directC = ((COSObject)c).getObject();
            }
            if (name.equals(directC)) {
                this.getCOSObject().setItem(key, null);
            }
        }
    }
    
    public int getRevisionNumber() {
        return this.getCOSObject().getInt(COSName.R, 0);
    }
    
    public void setRevisionNumber(final int revisionNumber) {
        if (revisionNumber < 0) {
            throw new IllegalArgumentException("The revision number shall be > -1");
        }
        this.getCOSObject().setInt(COSName.R, revisionNumber);
    }
    
    public void incrementRevisionNumber() {
        this.setRevisionNumber(this.getRevisionNumber() + 1);
    }
    
    public String getTitle() {
        return this.getCOSObject().getString(COSName.T);
    }
    
    public void setTitle(final String title) {
        this.getCOSObject().setString(COSName.T, title);
    }
    
    public String getLanguage() {
        return this.getCOSObject().getString(COSName.LANG);
    }
    
    public void setLanguage(final String language) {
        this.getCOSObject().setString(COSName.LANG, language);
    }
    
    public String getAlternateDescription() {
        return this.getCOSObject().getString(COSName.ALT);
    }
    
    public void setAlternateDescription(final String alternateDescription) {
        this.getCOSObject().setString(COSName.ALT, alternateDescription);
    }
    
    public String getExpandedForm() {
        return this.getCOSObject().getString(COSName.E);
    }
    
    public void setExpandedForm(final String expandedForm) {
        this.getCOSObject().setString(COSName.E, expandedForm);
    }
    
    public String getActualText() {
        return this.getCOSObject().getString(COSName.ACTUAL_TEXT);
    }
    
    public void setActualText(final String actualText) {
        this.getCOSObject().setString(COSName.ACTUAL_TEXT, actualText);
    }
    
    public String getStandardStructureType() {
        String type = this.getStructureType();
        final Map<String, Object> roleMap = this.getRoleMap();
        if (roleMap.containsKey(type)) {
            final Object mappedValue = this.getRoleMap().get(type);
            if (mappedValue instanceof String) {
                type = (String)mappedValue;
            }
        }
        return type;
    }
    
    public void appendKid(final PDMarkedContent markedContent) {
        if (markedContent == null) {
            return;
        }
        this.appendKid(COSInteger.get(markedContent.getMCID()));
    }
    
    public void appendKid(final PDMarkedContentReference markedContentReference) {
        this.appendObjectableKid(markedContentReference);
    }
    
    public void appendKid(final PDObjectReference objectReference) {
        this.appendObjectableKid(objectReference);
    }
    
    public void insertBefore(final COSInteger markedContentIdentifier, final Object refKid) {
        this.insertBefore(markedContentIdentifier, refKid);
    }
    
    public void insertBefore(final PDMarkedContentReference markedContentReference, final Object refKid) {
        this.insertObjectableBefore(markedContentReference, refKid);
    }
    
    public void insertBefore(final PDObjectReference objectReference, final Object refKid) {
        this.insertObjectableBefore(objectReference, refKid);
    }
    
    public void removeKid(final COSInteger markedContentIdentifier) {
        this.removeKid(markedContentIdentifier);
    }
    
    public void removeKid(final PDMarkedContentReference markedContentReference) {
        this.removeObjectableKid(markedContentReference);
    }
    
    public void removeKid(final PDObjectReference objectReference) {
        this.removeObjectableKid(objectReference);
    }
    
    private PDStructureTreeRoot getStructureTreeRoot() {
        PDStructureNode parent;
        for (parent = this.getParent(); parent instanceof PDStructureElement; parent = ((PDStructureElement)parent).getParent()) {}
        if (parent instanceof PDStructureTreeRoot) {
            return (PDStructureTreeRoot)parent;
        }
        return null;
    }
    
    private Map<String, Object> getRoleMap() {
        final PDStructureTreeRoot root = this.getStructureTreeRoot();
        if (root != null) {
            return root.getRoleMap();
        }
        return null;
    }
}
