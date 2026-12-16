// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.validation;

import javax.xml.stream.XMLStreamException;

public class ValidatorPair extends XMLValidator
{
    public static final String ATTR_TYPE_DEFAULT = "CDATA";
    protected XMLValidator mFirst;
    protected XMLValidator mSecond;
    
    public ValidatorPair(final XMLValidator first, final XMLValidator second) {
        this.mFirst = first;
        this.mSecond = second;
    }
    
    @Override
    public XMLValidationSchema getSchema() {
        return null;
    }
    
    @Override
    public void validateElementStart(final String localName, final String uri, final String prefix) throws XMLStreamException {
        this.mFirst.validateElementStart(localName, uri, prefix);
        this.mSecond.validateElementStart(localName, uri, prefix);
    }
    
    @Override
    public String validateAttribute(final String localName, final String uri, final String prefix, String value) throws XMLStreamException {
        final String retVal = this.mFirst.validateAttribute(localName, uri, prefix, value);
        if (retVal != null) {
            value = retVal;
        }
        return this.mSecond.validateAttribute(localName, uri, prefix, value);
    }
    
    @Override
    public String validateAttribute(final String localName, final String uri, final String prefix, final char[] valueChars, final int valueStart, final int valueEnd) throws XMLStreamException {
        final String retVal = this.mFirst.validateAttribute(localName, uri, prefix, valueChars, valueStart, valueEnd);
        if (retVal != null) {
            return this.mSecond.validateAttribute(localName, uri, prefix, retVal);
        }
        return this.mSecond.validateAttribute(localName, uri, prefix, valueChars, valueStart, valueEnd);
    }
    
    @Override
    public int validateElementAndAttributes() throws XMLStreamException {
        final int textType1 = this.mFirst.validateElementAndAttributes();
        final int textType2 = this.mSecond.validateElementAndAttributes();
        return (textType1 < textType2) ? textType1 : textType2;
    }
    
    @Override
    public int validateElementEnd(final String localName, final String uri, final String prefix) throws XMLStreamException {
        final int textType1 = this.mFirst.validateElementEnd(localName, uri, prefix);
        final int textType2 = this.mSecond.validateElementEnd(localName, uri, prefix);
        return (textType1 < textType2) ? textType1 : textType2;
    }
    
    @Override
    public void validateText(final String text, final boolean lastTextSegment) throws XMLStreamException {
        this.mFirst.validateText(text, lastTextSegment);
        this.mSecond.validateText(text, lastTextSegment);
    }
    
    @Override
    public void validateText(final char[] cbuf, final int textStart, final int textEnd, final boolean lastTextSegment) throws XMLStreamException {
        this.mFirst.validateText(cbuf, textStart, textEnd, lastTextSegment);
        this.mSecond.validateText(cbuf, textStart, textEnd, lastTextSegment);
    }
    
    @Override
    public void validationCompleted(final boolean eod) throws XMLStreamException {
        this.mFirst.validationCompleted(eod);
        this.mSecond.validationCompleted(eod);
    }
    
    @Override
    public String getAttributeType(final int index) {
        final String type = this.mFirst.getAttributeType(index);
        if (type == null || type.length() == 0 || type.equals("CDATA")) {
            final String type2 = this.mSecond.getAttributeType(index);
            if (type2 != null && type2.length() > 0) {
                return type2;
            }
        }
        return type;
    }
    
    @Override
    public int getIdAttrIndex() {
        final int index = this.mFirst.getIdAttrIndex();
        if (index < 0) {
            return this.mSecond.getIdAttrIndex();
        }
        return index;
    }
    
    @Override
    public int getNotationAttrIndex() {
        final int index = this.mFirst.getNotationAttrIndex();
        if (index < 0) {
            return this.mSecond.getNotationAttrIndex();
        }
        return index;
    }
    
    public static boolean removeValidator(final XMLValidator root, final XMLValidationSchema schema, final XMLValidator[] results) {
        if (root instanceof ValidatorPair) {
            return ((ValidatorPair)root).doRemoveValidator(schema, results);
        }
        if (root.getSchema() == schema) {
            results[0] = root;
            results[1] = null;
            return true;
        }
        return false;
    }
    
    public static boolean removeValidator(final XMLValidator root, final XMLValidator vld, final XMLValidator[] results) {
        if (root == vld) {
            results[0] = root;
            results[1] = null;
            return true;
        }
        return root instanceof ValidatorPair && ((ValidatorPair)root).doRemoveValidator(vld, results);
    }
    
    private boolean doRemoveValidator(final XMLValidationSchema schema, final XMLValidator[] results) {
        if (removeValidator(this.mFirst, schema, results)) {
            final XMLValidator newFirst = results[1];
            if (newFirst == null) {
                results[1] = this.mSecond;
            }
            else {
                this.mFirst = newFirst;
                results[1] = this;
            }
            return true;
        }
        if (removeValidator(this.mSecond, schema, results)) {
            final XMLValidator newSecond = results[1];
            if (newSecond == null) {
                results[1] = this.mFirst;
            }
            else {
                this.mSecond = newSecond;
                results[1] = this;
            }
            return true;
        }
        return false;
    }
    
    private boolean doRemoveValidator(final XMLValidator vld, final XMLValidator[] results) {
        if (removeValidator(this.mFirst, vld, results)) {
            final XMLValidator newFirst = results[1];
            if (newFirst == null) {
                results[1] = this.mSecond;
            }
            else {
                this.mFirst = newFirst;
                results[1] = this;
            }
            return true;
        }
        if (removeValidator(this.mSecond, vld, results)) {
            final XMLValidator newSecond = results[1];
            if (newSecond == null) {
                results[1] = this.mFirst;
            }
            else {
                this.mSecond = newSecond;
                results[1] = this;
            }
            return true;
        }
        return false;
    }
}
