// 
// Decompiled by Procyon v0.6.0
// 

package org.xml.sax.ext;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.AttributesImpl;

public class Attributes2Impl extends AttributesImpl implements Attributes2
{
    private boolean[] declared;
    private boolean[] specified;
    
    public Attributes2Impl() {
    }
    
    public Attributes2Impl(final Attributes attributes) {
        super(attributes);
    }
    
    public boolean isDeclared(final int i) {
        if (i < 0 || i >= this.getLength()) {
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        }
        return this.declared[i];
    }
    
    public boolean isDeclared(final String str, final String str2) {
        final int index = this.getIndex(str, str2);
        if (index < 0) {
            throw new IllegalArgumentException("No such attribute: local=" + str2 + ", namespace=" + str);
        }
        return this.declared[index];
    }
    
    public boolean isDeclared(final String str) {
        final int index = this.getIndex(str);
        if (index < 0) {
            throw new IllegalArgumentException("No such attribute: " + str);
        }
        return this.declared[index];
    }
    
    public boolean isSpecified(final int i) {
        if (i < 0 || i >= this.getLength()) {
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        }
        return this.specified[i];
    }
    
    public boolean isSpecified(final String str, final String str2) {
        final int index = this.getIndex(str, str2);
        if (index < 0) {
            throw new IllegalArgumentException("No such attribute: local=" + str2 + ", namespace=" + str);
        }
        return this.specified[index];
    }
    
    public boolean isSpecified(final String str) {
        final int index = this.getIndex(str);
        if (index < 0) {
            throw new IllegalArgumentException("No such attribute: " + str);
        }
        return this.specified[index];
    }
    
    public void setAttributes(final Attributes attributes) {
        final int length = attributes.getLength();
        super.setAttributes(attributes);
        this.declared = new boolean[length];
        this.specified = new boolean[length];
        if (attributes instanceof Attributes2) {
            final Attributes2 attributes2 = (Attributes2)attributes;
            for (int i = 0; i < length; ++i) {
                this.declared[i] = attributes2.isDeclared(i);
                this.specified[i] = attributes2.isSpecified(i);
            }
        }
        else {
            for (int j = 0; j < length; ++j) {
                this.declared[j] = !"CDATA".equals(attributes.getType(j));
                this.specified[j] = true;
            }
        }
    }
    
    public void addAttribute(final String s, final String s2, final String s3, final String anObject, final String s4) {
        super.addAttribute(s, s2, s3, anObject, s4);
        final int length = this.getLength();
        if (length < this.specified.length) {
            final boolean[] declared = new boolean[length];
            System.arraycopy(this.declared, 0, declared, 0, this.declared.length);
            this.declared = declared;
            final boolean[] specified = new boolean[length];
            System.arraycopy(this.specified, 0, specified, 0, this.specified.length);
            this.specified = specified;
        }
        this.specified[length - 1] = true;
        this.declared[length - 1] = !"CDATA".equals(anObject);
    }
    
    public void removeAttribute(final int n) {
        final int n2 = this.getLength() - 1;
        super.removeAttribute(n);
        if (n != n2) {
            System.arraycopy(this.declared, n + 1, this.declared, n, n2 - n);
            System.arraycopy(this.specified, n + 1, this.specified, n, n2 - n);
        }
    }
    
    public void setDeclared(final int i, final boolean b) {
        if (i < 0 || i >= this.getLength()) {
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        }
        this.declared[i] = b;
    }
    
    public void setSpecified(final int i, final boolean b) {
        if (i < 0 || i >= this.getLength()) {
            throw new ArrayIndexOutOfBoundsException("No attribute at index: " + i);
        }
        this.specified[i] = b;
    }
}
