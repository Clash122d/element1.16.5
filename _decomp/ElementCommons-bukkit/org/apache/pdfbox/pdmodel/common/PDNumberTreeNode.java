// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSNull;
import java.util.Collection;
import java.util.Collections;
import org.apache.pdfbox.cos.COSInteger;
import java.util.HashMap;
import java.io.IOException;
import java.util.Map;
import org.apache.pdfbox.cos.COSBase;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDNumberTreeNode implements COSObjectable
{
    private static final Log LOG;
    private final COSDictionary node;
    private Class<? extends COSObjectable> valueType;
    
    public PDNumberTreeNode(final Class<? extends COSObjectable> valueClass) {
        this.valueType = null;
        this.node = new COSDictionary();
        this.valueType = valueClass;
    }
    
    public PDNumberTreeNode(final COSDictionary dict, final Class<? extends COSObjectable> valueClass) {
        this.valueType = null;
        this.node = dict;
        this.valueType = valueClass;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.node;
    }
    
    public List<PDNumberTreeNode> getKids() {
        List<PDNumberTreeNode> retval = null;
        final COSArray kids = (COSArray)this.node.getDictionaryObject(COSName.KIDS);
        if (kids != null) {
            final List<PDNumberTreeNode> pdObjects = new ArrayList<PDNumberTreeNode>();
            for (int i = 0; i < kids.size(); ++i) {
                pdObjects.add(this.createChildNode((COSDictionary)kids.getObject(i)));
            }
            retval = new COSArrayList<PDNumberTreeNode>(pdObjects, kids);
        }
        return retval;
    }
    
    public void setKids(final List<? extends PDNumberTreeNode> kids) {
        if (kids != null && !kids.isEmpty()) {
            final PDNumberTreeNode firstKid = (PDNumberTreeNode)kids.get(0);
            final PDNumberTreeNode lastKid = (PDNumberTreeNode)kids.get(kids.size() - 1);
            final Integer lowerLimit = firstKid.getLowerLimit();
            this.setLowerLimit(lowerLimit);
            final Integer upperLimit = lastKid.getUpperLimit();
            this.setUpperLimit(upperLimit);
        }
        else if (this.node.getDictionaryObject(COSName.NUMS) == null) {
            this.node.setItem(COSName.LIMITS, null);
        }
        this.node.setItem(COSName.KIDS, COSArrayList.converterToCOSArray(kids));
    }
    
    public Object getValue(final Integer index) throws IOException {
        final Map<Integer, COSObjectable> numbers = this.getNumbers();
        if (numbers != null) {
            return numbers.get(index);
        }
        Object retval = null;
        final List<PDNumberTreeNode> kids = this.getKids();
        if (kids != null) {
            for (int i = 0; i < kids.size() && retval == null; ++i) {
                final PDNumberTreeNode childNode = kids.get(i);
                if (childNode.getLowerLimit().compareTo(index) <= 0 && childNode.getUpperLimit().compareTo(index) >= 0) {
                    retval = childNode.getValue(index);
                }
            }
        }
        else {
            PDNumberTreeNode.LOG.warn("NumberTreeNode does not have \"nums\" nor \"kids\" objects.");
        }
        return retval;
    }
    
    public Map<Integer, COSObjectable> getNumbers() throws IOException {
        Map<Integer, COSObjectable> indices = null;
        final COSBase numBase = this.node.getDictionaryObject(COSName.NUMS);
        if (numBase instanceof COSArray) {
            final COSArray numbersArray = (COSArray)numBase;
            indices = new HashMap<Integer, COSObjectable>();
            if (numbersArray.size() % 2 != 0) {
                PDNumberTreeNode.LOG.warn("Numbers array has odd size: " + numbersArray.size());
            }
            for (int i = 0; i + 1 < numbersArray.size(); i += 2) {
                final COSBase base = numbersArray.getObject(i);
                if (!(base instanceof COSInteger)) {
                    PDNumberTreeNode.LOG.error("page labels ignored, index " + i + " should be a number, but is " + base);
                    return null;
                }
                final COSInteger key = (COSInteger)base;
                final COSBase cosValue = numbersArray.getObject(i + 1);
                indices.put(key.intValue(), (cosValue == null) ? null : this.convertCOSToPD(cosValue));
            }
            indices = Collections.unmodifiableMap((Map<? extends Integer, ? extends COSObjectable>)indices);
        }
        return indices;
    }
    
    protected COSObjectable convertCOSToPD(final COSBase base) throws IOException {
        try {
            return (COSObjectable)this.valueType.getDeclaredConstructor(base.getClass()).newInstance(base);
        }
        catch (final Throwable t) {
            throw new IOException("Error while trying to create value in number tree:" + t.getMessage(), t);
        }
    }
    
    protected PDNumberTreeNode createChildNode(final COSDictionary dic) {
        return new PDNumberTreeNode(dic, this.valueType);
    }
    
    public void setNumbers(final Map<Integer, ? extends COSObjectable> numbers) {
        if (numbers == null) {
            this.node.setItem(COSName.NUMS, (COSObjectable)null);
            this.node.setItem(COSName.LIMITS, (COSObjectable)null);
        }
        else {
            final List<Integer> keys = new ArrayList<Integer>(numbers.keySet());
            Collections.sort(keys);
            final COSArray array = new COSArray();
            for (final Integer key : keys) {
                array.add(COSInteger.get(key));
                final COSObjectable obj = (COSObjectable)numbers.get(key);
                array.add((obj == null) ? COSNull.NULL : obj);
            }
            Integer lower = null;
            Integer upper = null;
            if (!keys.isEmpty()) {
                lower = keys.get(0);
                upper = keys.get(keys.size() - 1);
            }
            this.setUpperLimit(upper);
            this.setLowerLimit(lower);
            this.node.setItem(COSName.NUMS, array);
        }
    }
    
    public Integer getUpperLimit() {
        Integer retval = null;
        final COSArray arr = (COSArray)this.node.getDictionaryObject(COSName.LIMITS);
        if (arr != null && arr.get(0) != null) {
            retval = arr.getInt(1);
        }
        return retval;
    }
    
    private void setUpperLimit(final Integer upper) {
        COSArray arr = (COSArray)this.node.getDictionaryObject(COSName.LIMITS);
        if (arr == null) {
            arr = new COSArray();
            arr.add(null);
            arr.add(null);
            this.node.setItem(COSName.LIMITS, arr);
        }
        if (upper != null) {
            arr.setInt(1, upper);
        }
        else {
            arr.set(1, null);
        }
    }
    
    public Integer getLowerLimit() {
        Integer retval = null;
        final COSArray arr = (COSArray)this.node.getDictionaryObject(COSName.LIMITS);
        if (arr != null && arr.get(0) != null) {
            retval = arr.getInt(0);
        }
        return retval;
    }
    
    private void setLowerLimit(final Integer lower) {
        COSArray arr = (COSArray)this.node.getDictionaryObject(COSName.LIMITS);
        if (arr == null) {
            arr = new COSArray();
            arr.add(null);
            arr.add(null);
            this.node.setItem(COSName.LIMITS, arr);
        }
        if (lower != null) {
            arr.setInt(0, lower);
        }
        else {
            arr.set(0, null);
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDNumberTreeNode.class);
    }
}
