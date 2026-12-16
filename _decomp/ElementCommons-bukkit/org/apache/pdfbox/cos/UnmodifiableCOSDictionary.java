// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.util.Calendar;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

final class UnmodifiableCOSDictionary extends COSDictionary
{
    UnmodifiableCOSDictionary(final COSDictionary dict) {
        this.items = dict.items;
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setItem(final COSName key, final COSBase value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setItem(final COSName key, final COSObjectable value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setItem(final String key, final COSObjectable value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setBoolean(final String key, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setBoolean(final COSName key, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setItem(final String key, final COSBase value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setName(final String key, final String value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setName(final COSName key, final String value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setDate(final String key, final Calendar date) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setDate(final COSName key, final Calendar date) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setEmbeddedDate(final String embedded, final String key, final Calendar date) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setEmbeddedDate(final String embedded, final COSName key, final Calendar date) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setString(final String key, final String value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setString(final COSName key, final String value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setEmbeddedString(final String embedded, final String key, final String value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setEmbeddedString(final String embedded, final COSName key, final String value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setInt(final String key, final int value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setInt(final COSName key, final int value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setLong(final String key, final long value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setLong(final COSName key, final long value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setEmbeddedInt(final String embeddedDictionary, final String key, final int value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setEmbeddedInt(final String embeddedDictionary, final COSName key, final int value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setFloat(final String key, final float value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setFloat(final COSName key, final float value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void removeItem(final COSName key) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addAll(final COSDictionary dic) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void mergeInto(final COSDictionary dic) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setFlag(final COSName field, final int bitFlag, final boolean value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void setNeedToBeUpdated(final boolean flag) {
        throw new UnsupportedOperationException();
    }
}
