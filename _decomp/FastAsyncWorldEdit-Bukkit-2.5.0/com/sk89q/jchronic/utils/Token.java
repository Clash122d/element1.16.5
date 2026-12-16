// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.utils;

import java.util.Iterator;
import java.util.LinkedList;
import com.sk89q.jchronic.tags.Tag;
import java.util.List;

public class Token
{
    private String _word;
    private List<Tag<?>> _tags;
    
    public Token(final String word) {
        this._word = word;
        this._tags = new LinkedList<Tag<?>>();
    }
    
    public String getWord() {
        return this._word;
    }
    
    public void tag(final Tag<?> newTag) {
        this._tags.add(newTag);
    }
    
    public void untag(final Class<?> tagClass) {
        final Iterator<Tag<?>> tagIter = this._tags.iterator();
        while (tagIter.hasNext()) {
            final Tag<?> tag = tagIter.next();
            if (tagClass.isInstance(tag)) {
                tagIter.remove();
            }
        }
    }
    
    public boolean isTagged() {
        return !this._tags.isEmpty();
    }
    
    public <T extends Tag> T getTag(final Class<T> tagClass) {
        final List<T> matches = this.getTags(tagClass);
        T matchingTag = null;
        if (matches.size() > 0) {
            matchingTag = matches.get(0);
        }
        return matchingTag;
    }
    
    public List<Tag<?>> getTags() {
        return this._tags;
    }
    
    public <T extends Tag<?>> List<T> getTags(final Class<T> tagClass) {
        final List<T> matches = new LinkedList<T>();
        for (final Tag<?> tag : this._tags) {
            if (tagClass.isInstance(tag)) {
                matches.add((T)tag);
            }
        }
        return matches;
    }
    
    @Override
    public String toString() {
        return String.valueOf(this._word) + " " + this._tags;
    }
}
