// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import java.util.ListIterator;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSObject;
import java.util.Collection;
import org.apache.pdfbox.cos.COSString;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;

public class COSArrayList<E> implements List<E>
{
    private final COSArray array;
    private final List<E> actual;
    private boolean isFiltered;
    private COSDictionary parentDict;
    private COSName dictKey;
    
    public COSArrayList() {
        this.isFiltered = false;
        this.array = new COSArray();
        this.actual = new ArrayList<E>();
    }
    
    public COSArrayList(final List<E> actualList, final COSArray cosArray) {
        this.isFiltered = false;
        this.actual = actualList;
        this.array = cosArray;
        if (this.actual.size() != this.array.size()) {
            this.isFiltered = true;
        }
    }
    
    public COSArrayList(final COSDictionary dictionary, final COSName dictionaryKey) {
        this.isFiltered = false;
        this.array = new COSArray();
        this.actual = new ArrayList<E>();
        this.parentDict = dictionary;
        this.dictKey = dictionaryKey;
    }
    
    public COSArrayList(final E actualObject, final COSBase item, final COSDictionary dictionary, final COSName dictionaryKey) {
        this.isFiltered = false;
        (this.array = new COSArray()).add(item);
        (this.actual = new ArrayList<E>()).add(actualObject);
        this.parentDict = dictionary;
        this.dictKey = dictionaryKey;
    }
    
    @Override
    public int size() {
        return this.actual.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.actual.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.actual.contains(o);
    }
    
    @Override
    public Iterator<E> iterator() {
        return this.actual.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.actual.toArray();
    }
    
    @Override
    public <X> X[] toArray(final X[] a) {
        return this.actual.toArray(a);
    }
    
    @Override
    public boolean add(final E o) {
        if (this.parentDict != null) {
            this.parentDict.setItem(this.dictKey, this.array);
            this.parentDict = null;
        }
        if (o instanceof String) {
            this.array.add(new COSString((String)o));
        }
        else if (this.array != null) {
            this.array.add(((COSObjectable)o).getCOSObject());
        }
        return this.actual.add(o);
    }
    
    @Override
    public boolean remove(final Object o) {
        if (this.isFiltered) {
            throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
        }
        boolean retval = true;
        final int index = this.actual.indexOf(o);
        if (index >= 0) {
            this.actual.remove(index);
            this.array.remove(index);
        }
        else {
            retval = false;
        }
        return retval;
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.actual.containsAll(c);
    }
    
    @Override
    public boolean addAll(final Collection<? extends E> c) {
        if (this.isFiltered) {
            throw new UnsupportedOperationException("Apping to a filtered List is not permitted");
        }
        if (this.parentDict != null && c.size() > 0) {
            this.parentDict.setItem(this.dictKey, this.array);
            this.parentDict = null;
        }
        this.array.addAll(this.toCOSObjectList(c));
        return this.actual.addAll(c);
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends E> c) {
        if (this.isFiltered) {
            throw new UnsupportedOperationException("Inserting to a filtered List is not permitted");
        }
        if (this.parentDict != null && c.size() > 0) {
            this.parentDict.setItem(this.dictKey, this.array);
            this.parentDict = null;
        }
        this.array.addAll(index, this.toCOSObjectList(c));
        return this.actual.addAll(index, c);
    }
    
    public static List<Integer> convertIntegerCOSArrayToList(final COSArray intArray) {
        List<Integer> retval = null;
        if (intArray != null) {
            final List<Integer> numbers = new ArrayList<Integer>();
            for (int i = 0; i < intArray.size(); ++i) {
                COSNumber num;
                if (intArray.get(i) instanceof COSObject) {
                    num = (COSNumber)((COSObject)intArray.get(i)).getObject();
                }
                else {
                    num = (COSNumber)intArray.get(i);
                }
                numbers.add(num.intValue());
            }
            retval = new COSArrayList<Integer>(numbers, intArray);
        }
        return retval;
    }
    
    public static List<Float> convertFloatCOSArrayToList(final COSArray floatArray) {
        List<Float> retval = null;
        if (floatArray != null) {
            final List<Float> numbers = new ArrayList<Float>(floatArray.size());
            for (int i = 0; i < floatArray.size(); ++i) {
                final COSBase base = floatArray.getObject(i);
                if (base instanceof COSNumber) {
                    numbers.add(((COSNumber)base).floatValue());
                }
                else {
                    numbers.add(null);
                }
            }
            retval = new COSArrayList<Float>(numbers, floatArray);
        }
        return retval;
    }
    
    public static List<String> convertCOSNameCOSArrayToList(final COSArray nameArray) {
        List<String> retval = null;
        if (nameArray != null) {
            final List<String> names = new ArrayList<String>();
            for (int i = 0; i < nameArray.size(); ++i) {
                names.add(((COSName)nameArray.getObject(i)).getName());
            }
            retval = new COSArrayList<String>(names, nameArray);
        }
        return retval;
    }
    
    public static List<String> convertCOSStringCOSArrayToList(final COSArray stringArray) {
        List<String> retval = null;
        if (stringArray != null) {
            final List<String> string = new ArrayList<String>();
            for (int i = 0; i < stringArray.size(); ++i) {
                string.add(((COSString)stringArray.getObject(i)).getString());
            }
            retval = new COSArrayList<String>(string, stringArray);
        }
        return retval;
    }
    
    public static COSArray convertStringListToCOSNameCOSArray(final List<String> strings) {
        final COSArray retval = new COSArray();
        for (final String string : strings) {
            retval.add(COSName.getPDFName(string));
        }
        return retval;
    }
    
    public static COSArray convertStringListToCOSStringCOSArray(final List<String> strings) {
        final COSArray retval = new COSArray();
        for (final String string : strings) {
            retval.add(new COSString(string));
        }
        return retval;
    }
    
    public static COSArray converterToCOSArray(final List<?> cosObjectableList) {
        COSArray array = null;
        if (cosObjectableList != null) {
            if (cosObjectableList instanceof COSArrayList) {
                array = ((COSArrayList)cosObjectableList).array;
            }
            else {
                array = new COSArray();
                for (final Object next : cosObjectableList) {
                    if (next instanceof String) {
                        array.add(new COSString((String)next));
                    }
                    else if (next instanceof Integer || next instanceof Long) {
                        array.add(COSInteger.get(((Number)next).longValue()));
                    }
                    else if (next instanceof Float || next instanceof Double) {
                        array.add(new COSFloat(((Number)next).floatValue()));
                    }
                    else if (next instanceof COSObjectable) {
                        final COSObjectable object = (COSObjectable)next;
                        array.add(object.getCOSObject());
                    }
                    else {
                        if (next != null) {
                            throw new IllegalArgumentException("Error: Don't know how to convert type to COSBase '" + next.getClass().getName() + "'");
                        }
                        array.add(COSNull.NULL);
                    }
                }
            }
        }
        return array;
    }
    
    private List<COSBase> toCOSObjectList(final Collection<?> list) {
        final List<COSBase> cosObjects = new ArrayList<COSBase>();
        for (final Object next : list) {
            if (next instanceof String) {
                cosObjects.add(new COSString((String)next));
            }
            else {
                final COSObjectable cos = (COSObjectable)next;
                cosObjects.add(cos.getCOSObject());
            }
        }
        return cosObjects;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        final Iterator iterator = c.iterator();
        while (iterator.hasNext()) {
            final COSBase itemCOSBase = iterator.next().getCOSObject();
            for (int i = this.array.size() - 1; i >= 0; --i) {
                if (itemCOSBase.equals(this.array.getObject(i))) {
                    this.array.remove(i);
                }
            }
        }
        return this.actual.removeAll(c);
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        final Iterator iterator = c.iterator();
        while (iterator.hasNext()) {
            final COSBase itemCOSBase = iterator.next().getCOSObject();
            for (int i = this.array.size() - 1; i >= 0; --i) {
                if (!itemCOSBase.equals(this.array.getObject(i))) {
                    this.array.remove(i);
                }
            }
        }
        return this.actual.retainAll(c);
    }
    
    @Override
    public void clear() {
        if (this.parentDict != null) {
            this.parentDict.setItem(this.dictKey, null);
        }
        this.actual.clear();
        this.array.clear();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this.actual.equals(o);
    }
    
    @Override
    public int hashCode() {
        return this.actual.hashCode();
    }
    
    @Override
    public E get(final int index) {
        return this.actual.get(index);
    }
    
    @Override
    public E set(final int index, final E element) {
        if (this.isFiltered) {
            throw new UnsupportedOperationException("Replacing an element in a filtered List is not permitted");
        }
        if (element instanceof String) {
            final COSString item = new COSString((String)element);
            if (this.parentDict != null && index == 0) {
                this.parentDict.setItem(this.dictKey, item);
            }
            this.array.set(index, item);
        }
        else {
            if (this.parentDict != null && index == 0) {
                this.parentDict.setItem(this.dictKey, ((COSObjectable)element).getCOSObject());
            }
            this.array.set(index, ((COSObjectable)element).getCOSObject());
        }
        return this.actual.set(index, element);
    }
    
    @Override
    public void add(final int index, final E element) {
        if (this.isFiltered) {
            throw new UnsupportedOperationException("Adding an element in a filtered List is not permitted");
        }
        if (this.parentDict != null) {
            this.parentDict.setItem(this.dictKey, this.array);
            this.parentDict = null;
        }
        this.actual.add(index, element);
        if (element instanceof String) {
            this.array.add(index, new COSString((String)element));
        }
        else {
            this.array.add(index, ((COSObjectable)element).getCOSObject());
        }
    }
    
    @Override
    public E remove(final int index) {
        if (this.isFiltered) {
            throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
        }
        this.array.remove(index);
        return this.actual.remove(index);
    }
    
    @Override
    public int indexOf(final Object o) {
        return this.actual.indexOf(o);
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        return this.actual.lastIndexOf(o);
    }
    
    @Override
    public ListIterator<E> listIterator() {
        return this.actual.listIterator();
    }
    
    @Override
    public ListIterator<E> listIterator(final int index) {
        return this.actual.listIterator(index);
    }
    
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        return this.actual.subList(fromIndex, toIndex);
    }
    
    @Override
    public String toString() {
        return "COSArrayList{" + this.array.toString() + "}";
    }
    
    public COSArray getCOSArray() {
        return this.array;
    }
    
    @Deprecated
    public COSArray toList() {
        return this.array;
    }
}
