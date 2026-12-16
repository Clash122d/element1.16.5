// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.multipdf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import org.apache.pdfbox.cos.COSBase;
import java.util.Map;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDFCloneUtility
{
    private final PDDocument destination;
    private final Map<Object, COSBase> clonedVersion;
    private final Set<COSBase> clonedValues;
    
    public PDFCloneUtility(final PDDocument dest) {
        this.clonedVersion = new HashMap<Object, COSBase>();
        this.clonedValues = new HashSet<COSBase>();
        this.destination = dest;
    }
    
    public PDDocument getDestination() {
        return this.destination;
    }
    
    public COSBase cloneForNewDocument(final Object base) throws IOException {
        if (base == null) {
            return null;
        }
        COSBase retval = this.clonedVersion.get(base);
        if (retval != null) {
            return retval;
        }
        if (base instanceof COSBase && this.clonedValues.contains(base)) {
            return (COSBase)base;
        }
        if (base instanceof List) {
            final COSArray array = new COSArray();
            final List<?> list = (List<?>)base;
            for (final Object obj : list) {
                array.add(this.cloneForNewDocument(obj));
            }
            retval = array;
        }
        else if (base instanceof COSObjectable && !(base instanceof COSBase)) {
            retval = this.cloneForNewDocument(((COSObjectable)base).getCOSObject());
        }
        else if (base instanceof COSObject) {
            final COSObject object = (COSObject)base;
            retval = this.cloneForNewDocument(object.getObject());
        }
        else if (base instanceof COSArray) {
            final COSArray newArray = new COSArray();
            final COSArray array2 = (COSArray)base;
            for (int i = 0; i < array2.size(); ++i) {
                newArray.add(this.cloneForNewDocument(array2.get(i)));
            }
            retval = newArray;
        }
        else if (base instanceof COSStream) {
            final COSStream originalStream = (COSStream)base;
            final COSStream stream = this.destination.getDocument().createCOSStream();
            final OutputStream output = stream.createRawOutputStream();
            final InputStream input = originalStream.createRawInputStream();
            IOUtils.copy(input, output);
            input.close();
            output.close();
            this.clonedVersion.put(base, stream);
            for (final Map.Entry<COSName, COSBase> entry : originalStream.entrySet()) {
                stream.setItem(entry.getKey(), this.cloneForNewDocument(entry.getValue()));
            }
            retval = stream;
        }
        else if (base instanceof COSDictionary) {
            final COSDictionary dic = (COSDictionary)base;
            retval = new COSDictionary();
            this.clonedVersion.put(base, retval);
            for (final Map.Entry<COSName, COSBase> entry2 : dic.entrySet()) {
                ((COSDictionary)retval).setItem(entry2.getKey(), this.cloneForNewDocument(entry2.getValue()));
            }
        }
        else {
            retval = (COSBase)base;
        }
        this.clonedVersion.put(base, retval);
        this.clonedValues.add(retval);
        return retval;
    }
    
    public void cloneMerge(final COSObjectable base, final COSObjectable target) throws IOException {
        if (base == null) {
            return;
        }
        COSBase retval = this.clonedVersion.get(base);
        if (retval != null) {
            return;
        }
        if (!(base instanceof COSBase)) {
            this.cloneMerge(base.getCOSObject(), target.getCOSObject());
        }
        else if (base instanceof COSObject) {
            if (target instanceof COSObject) {
                this.cloneMerge(((COSObject)base).getObject(), ((COSObject)target).getObject());
            }
            else if (target instanceof COSDictionary || target instanceof COSArray) {
                this.cloneMerge(((COSObject)base).getObject(), target);
            }
        }
        else if (base instanceof COSArray) {
            if (target instanceof COSObject) {
                this.cloneMerge(base, ((COSObject)target).getObject());
            }
            else {
                final COSArray array = (COSArray)base;
                for (int i = 0; i < array.size(); ++i) {
                    ((COSArray)target).add(this.cloneForNewDocument(array.get(i)));
                }
            }
        }
        else if (base instanceof COSStream) {
            final COSStream originalStream = (COSStream)base;
            final COSStream stream = this.destination.getDocument().createCOSStream();
            final OutputStream output = stream.createOutputStream(originalStream.getFilters());
            IOUtils.copy(originalStream.createInputStream(), output);
            output.close();
            this.clonedVersion.put(base, stream);
            for (final Map.Entry<COSName, COSBase> entry : originalStream.entrySet()) {
                stream.setItem(entry.getKey(), this.cloneForNewDocument(entry.getValue()));
            }
            retval = stream;
        }
        else if (base instanceof COSDictionary) {
            if (target instanceof COSObject) {
                this.cloneMerge(base, ((COSObject)target).getObject());
            }
            else {
                final COSDictionary dic = (COSDictionary)base;
                this.clonedVersion.put(base, retval);
                for (final Map.Entry<COSName, COSBase> entry2 : dic.entrySet()) {
                    final COSName key = entry2.getKey();
                    final COSBase value = entry2.getValue();
                    if (((COSDictionary)target).getItem(key) != null) {
                        this.cloneMerge(value, ((COSDictionary)target).getItem(key));
                    }
                    else {
                        ((COSDictionary)target).setItem(key, this.cloneForNewDocument(value));
                    }
                }
            }
        }
        else {
            retval = (COSBase)base;
        }
        this.clonedVersion.put(base, retval);
        this.clonedValues.add(retval);
    }
}
