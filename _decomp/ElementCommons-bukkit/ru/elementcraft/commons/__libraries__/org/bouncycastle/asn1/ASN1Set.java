// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Iterable;

public abstract class ASN1Set extends ASN1Primitive implements Iterable<ASN1Encodable>
{
    protected final ASN1Encodable[] elements;
    protected final boolean isSorted;
    
    public static ASN1Set getInstance(final Object o) {
        if (o == null || o instanceof ASN1Set) {
            return (ASN1Set)o;
        }
        if (o instanceof ASN1SetParser) {
            return getInstance(((ASN1SetParser)o).toASN1Primitive());
        }
        if (o instanceof byte[]) {
            try {
                return getInstance(ASN1Primitive.fromByteArray((byte[])o));
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + ex.getMessage());
            }
        }
        if (o instanceof ASN1Encodable) {
            final ASN1Primitive asn1Primitive = ((ASN1Encodable)o).toASN1Primitive();
            if (asn1Primitive instanceof ASN1Set) {
                return (ASN1Set)asn1Primitive;
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + o.getClass().getName());
    }
    
    public static ASN1Set getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        if (b) {
            if (!asn1TaggedObject.isExplicit()) {
                throw new IllegalArgumentException("object implicit - explicit expected.");
            }
            return getInstance(asn1TaggedObject.getObject());
        }
        else {
            final ASN1Primitive object = asn1TaggedObject.getObject();
            if (asn1TaggedObject.isExplicit()) {
                if (asn1TaggedObject instanceof BERTaggedObject) {
                    return new BERSet(object);
                }
                return new DLSet(object);
            }
            else if (object instanceof ASN1Set) {
                final ASN1Set set = (ASN1Set)object;
                if (asn1TaggedObject instanceof BERTaggedObject) {
                    return set;
                }
                return (ASN1Set)set.toDLObject();
            }
            else {
                if (!(object instanceof ASN1Sequence)) {
                    throw new IllegalArgumentException("unknown object in getInstance: " + asn1TaggedObject.getClass().getName());
                }
                final ASN1Encodable[] arrayInternal = ((ASN1Sequence)object).toArrayInternal();
                if (asn1TaggedObject instanceof BERTaggedObject) {
                    return new BERSet(false, arrayInternal);
                }
                return new DLSet(false, arrayInternal);
            }
        }
    }
    
    protected ASN1Set() {
        this.elements = ASN1EncodableVector.EMPTY_ELEMENTS;
        this.isSorted = true;
    }
    
    protected ASN1Set(final ASN1Encodable asn1Encodable) {
        if (null == asn1Encodable) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.elements = new ASN1Encodable[] { asn1Encodable };
        this.isSorted = true;
    }
    
    protected ASN1Set(final ASN1EncodableVector asn1EncodableVector, final boolean b) {
        if (null == asn1EncodableVector) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        ASN1Encodable[] elements;
        if (b && asn1EncodableVector.size() >= 2) {
            elements = asn1EncodableVector.copyElements();
            sort(elements);
        }
        else {
            elements = asn1EncodableVector.takeElements();
        }
        this.elements = elements;
        this.isSorted = (b || elements.length < 2);
    }
    
    protected ASN1Set(final ASN1Encodable[] array, final boolean b) {
        if (Arrays.isNullOrContainsNull(array)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        final ASN1Encodable[] cloneElements = ASN1EncodableVector.cloneElements(array);
        if (b && cloneElements.length >= 2) {
            sort(cloneElements);
        }
        this.elements = cloneElements;
        this.isSorted = (b || cloneElements.length < 2);
    }
    
    ASN1Set(final boolean b, final ASN1Encodable[] elements) {
        this.elements = elements;
        this.isSorted = (b || elements.length < 2);
    }
    
    public Enumeration getObjects() {
        return new Enumeration() {
            private int pos = 0;
            
            public boolean hasMoreElements() {
                return this.pos < ASN1Set.this.elements.length;
            }
            
            public Object nextElement() {
                if (this.pos < ASN1Set.this.elements.length) {
                    return ASN1Set.this.elements[this.pos++];
                }
                throw new NoSuchElementException();
            }
        };
    }
    
    public ASN1Encodable getObjectAt(final int n) {
        return this.elements[n];
    }
    
    public int size() {
        return this.elements.length;
    }
    
    public ASN1Encodable[] toArray() {
        return ASN1EncodableVector.cloneElements(this.elements);
    }
    
    public ASN1SetParser parser() {
        return new ASN1SetParser() {
            private int pos = 0;
            final /* synthetic */ int val$count = ASN1Set.this.size();
            
            public ASN1Encodable readObject() throws IOException {
                if (this.val$count == this.pos) {
                    return null;
                }
                final ASN1Encodable asn1Encodable = ASN1Set.this.elements[this.pos++];
                if (asn1Encodable instanceof ASN1Sequence) {
                    return ((ASN1Sequence)asn1Encodable).parser();
                }
                if (asn1Encodable instanceof ASN1Set) {
                    return ((ASN1Set)asn1Encodable).parser();
                }
                return asn1Encodable;
            }
            
            public ASN1Primitive getLoadedObject() {
                return ASN1Set.this;
            }
            
            public ASN1Primitive toASN1Primitive() {
                return ASN1Set.this;
            }
        };
    }
    
    @Override
    public int hashCode() {
        int length = this.elements.length;
        int n = length + 1;
        while (--length >= 0) {
            n += this.elements[length].toASN1Primitive().hashCode();
        }
        return n;
    }
    
    @Override
    ASN1Primitive toDERObject() {
        ASN1Encodable[] elements;
        if (this.isSorted) {
            elements = this.elements;
        }
        else {
            elements = this.elements.clone();
            sort(elements);
        }
        return new DERSet(true, elements);
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return new DLSet(this.isSorted, this.elements);
    }
    
    @Override
    boolean asn1Equals(final ASN1Primitive asn1Primitive) {
        if (!(asn1Primitive instanceof ASN1Set)) {
            return false;
        }
        final ASN1Set set = (ASN1Set)asn1Primitive;
        final int size = this.size();
        if (set.size() != size) {
            return false;
        }
        final DERSet set2 = (DERSet)this.toDERObject();
        final DERSet set3 = (DERSet)set.toDERObject();
        for (int i = 0; i < size; ++i) {
            final ASN1Primitive asn1Primitive2 = set2.elements[i].toASN1Primitive();
            final ASN1Primitive asn1Primitive3 = set3.elements[i].toASN1Primitive();
            if (asn1Primitive2 != asn1Primitive3 && !asn1Primitive2.asn1Equals(asn1Primitive3)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    boolean isConstructed() {
        return true;
    }
    
    @Override
    abstract void encode(final ASN1OutputStream p0, final boolean p1) throws IOException;
    
    @Override
    public String toString() {
        final int size = this.size();
        if (size == 0) {
            return "[]";
        }
        final StringBuffer sb = new StringBuffer();
        sb.append('[');
        int n = 0;
        while (true) {
            sb.append(this.elements[n]);
            if (++n >= size) {
                break;
            }
            sb.append(", ");
        }
        sb.append(']');
        return sb.toString();
    }
    
    public Iterator<ASN1Encodable> iterator() {
        return new Arrays.Iterator<ASN1Encodable>(this.toArray());
    }
    
    private static byte[] getDEREncoded(final ASN1Encodable asn1Encodable) {
        try {
            return asn1Encodable.toASN1Primitive().getEncoded("DER");
        }
        catch (final IOException ex) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }
    
    private static boolean lessThanOrEqual(final byte[] array, final byte[] array2) {
        final int n = array[0] & 0xFFFFFFDF;
        final int n2 = array2[0] & 0xFFFFFFDF;
        if (n != n2) {
            return n < n2;
        }
        final int n3 = Math.min(array.length, array2.length) - 1;
        for (int i = 1; i < n3; ++i) {
            if (array[i] != array2[i]) {
                return (array[i] & 0xFF) < (array2[i] & 0xFF);
            }
        }
        return (array[n3] & 0xFF) <= (array2[n3] & 0xFF);
    }
    
    private static void sort(final ASN1Encodable[] array) {
        final int length = array.length;
        if (length < 2) {
            return;
        }
        ASN1Encodable asn1Encodable = array[0];
        ASN1Encodable asn1Encodable2 = array[1];
        byte[] derEncoded = getDEREncoded(asn1Encodable);
        byte[] derEncoded2 = getDEREncoded(asn1Encodable2);
        if (lessThanOrEqual(derEncoded2, derEncoded)) {
            final ASN1Encodable asn1Encodable3 = asn1Encodable2;
            asn1Encodable2 = asn1Encodable;
            asn1Encodable = asn1Encodable3;
            final byte[] array2 = derEncoded2;
            derEncoded2 = derEncoded;
            derEncoded = array2;
        }
        for (int i = 2; i < length; ++i) {
            final ASN1Encodable asn1Encodable4 = array[i];
            final byte[] derEncoded3 = getDEREncoded(asn1Encodable4);
            if (lessThanOrEqual(derEncoded2, derEncoded3)) {
                array[i - 2] = asn1Encodable;
                asn1Encodable = asn1Encodable2;
                derEncoded = derEncoded2;
                asn1Encodable2 = asn1Encodable4;
                derEncoded2 = derEncoded3;
            }
            else if (lessThanOrEqual(derEncoded, derEncoded3)) {
                array[i - 2] = asn1Encodable;
                asn1Encodable = asn1Encodable4;
                derEncoded = derEncoded3;
            }
            else {
                int n = i - 1;
                while (--n > 0) {
                    final ASN1Encodable asn1Encodable5 = array[n - 1];
                    if (lessThanOrEqual(getDEREncoded(asn1Encodable5), derEncoded3)) {
                        break;
                    }
                    array[n] = asn1Encodable5;
                }
                array[n] = asn1Encodable4;
            }
        }
        array[length - 2] = asn1Encodable;
        array[length - 1] = asn1Encodable2;
    }
}
