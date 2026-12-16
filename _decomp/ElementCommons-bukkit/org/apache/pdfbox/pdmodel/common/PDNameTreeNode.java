// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Collection;
import java.util.Collections;
import org.apache.pdfbox.cos.COSString;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map;
import java.io.IOException;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSName;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public abstract class PDNameTreeNode<T extends COSObjectable> implements COSObjectable
{
    private static final Log LOG;
    private final COSDictionary node;
    private PDNameTreeNode<T> parent;
    
    protected PDNameTreeNode() {
        this.node = new COSDictionary();
    }
    
    protected PDNameTreeNode(final COSDictionary dict) {
        this.node = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.node;
    }
    
    public PDNameTreeNode<T> getParent() {
        return this.parent;
    }
    
    public void setParent(final PDNameTreeNode<T> parentNode) {
        this.parent = parentNode;
        this.calculateLimits();
    }
    
    public boolean isRootNode() {
        return this.parent == null;
    }
    
    public List<PDNameTreeNode<T>> getKids() {
        List<PDNameTreeNode<T>> retval = null;
        final COSArray kids = this.node.getCOSArray(COSName.KIDS);
        if (kids != null) {
            final List<PDNameTreeNode<T>> pdObjects = new ArrayList<PDNameTreeNode<T>>();
            for (int i = 0; i < kids.size(); ++i) {
                pdObjects.add(this.createChildNode((COSDictionary)kids.getObject(i)));
            }
            retval = new COSArrayList<PDNameTreeNode<T>>(pdObjects, kids);
        }
        return retval;
    }
    
    public void setKids(final List<? extends PDNameTreeNode<T>> kids) {
        if (kids != null && !kids.isEmpty()) {
            for (final PDNameTreeNode<T> kidsNode : kids) {
                kidsNode.setParent(this);
            }
            this.node.setItem(COSName.KIDS, COSArrayList.converterToCOSArray(kids));
            if (this.isRootNode()) {
                this.node.setItem(COSName.NAMES, null);
            }
        }
        else {
            this.node.setItem(COSName.KIDS, null);
            this.node.setItem(COSName.LIMITS, null);
        }
        this.calculateLimits();
    }
    
    private void calculateLimits() {
        if (this.isRootNode()) {
            this.node.setItem(COSName.LIMITS, null);
        }
        else {
            final List<PDNameTreeNode<T>> kids = this.getKids();
            if (kids != null && !kids.isEmpty()) {
                final PDNameTreeNode<T> firstKid = kids.get(0);
                final PDNameTreeNode<T> lastKid = kids.get(kids.size() - 1);
                final String lowerLimit = firstKid.getLowerLimit();
                this.setLowerLimit(lowerLimit);
                final String upperLimit = lastKid.getUpperLimit();
                this.setUpperLimit(upperLimit);
            }
            else {
                try {
                    final Map<String, T> names = this.getNames();
                    if (names != null && names.size() > 0) {
                        final Set<String> strings = names.keySet();
                        final String[] keys = strings.toArray(new String[strings.size()]);
                        final String lowerLimit2 = keys[0];
                        this.setLowerLimit(lowerLimit2);
                        final String upperLimit2 = keys[keys.length - 1];
                        this.setUpperLimit(upperLimit2);
                    }
                    else {
                        this.node.setItem(COSName.LIMITS, null);
                    }
                }
                catch (final IOException exception) {
                    this.node.setItem(COSName.LIMITS, null);
                    PDNameTreeNode.LOG.error("Error while calculating the Limits of a PageNameTreeNode:", exception);
                }
            }
        }
    }
    
    public T getValue(final String name) throws IOException {
        T retval = null;
        final Map<String, T> names = this.getNames();
        if (names != null) {
            retval = names.get(name);
        }
        else {
            final List<PDNameTreeNode<T>> kids = this.getKids();
            if (kids != null) {
                for (int i = 0; i < kids.size() && retval == null; ++i) {
                    final PDNameTreeNode<T> childNode = kids.get(i);
                    final String upperLimit = childNode.getUpperLimit();
                    final String lowerLimit = childNode.getLowerLimit();
                    if (upperLimit == null || lowerLimit == null || upperLimit.compareTo(lowerLimit) < 0 || (lowerLimit.compareTo(name) <= 0 && upperLimit.compareTo(name) >= 0)) {
                        retval = childNode.getValue(name);
                    }
                }
            }
            else {
                PDNameTreeNode.LOG.warn("NameTreeNode does not have \"names\" nor \"kids\" objects.");
            }
        }
        return retval;
    }
    
    public Map<String, T> getNames() throws IOException {
        final COSArray namesArray = this.node.getCOSArray(COSName.NAMES);
        if (namesArray != null) {
            final Map<String, T> names = new LinkedHashMap<String, T>();
            for (int i = 0; i < namesArray.size(); i += 2) {
                final COSBase base = namesArray.getObject(i);
                if (!(base instanceof COSString)) {
                    throw new IOException("Expected string, found " + base + " in name tree at index " + i);
                }
                final COSString key = (COSString)base;
                final COSBase cosValue = namesArray.getObject(i + 1);
                names.put(key.getString(), this.convertCOSToPD(cosValue));
            }
            return Collections.unmodifiableMap((Map<? extends String, ? extends T>)names);
        }
        return null;
    }
    
    protected abstract T convertCOSToPD(final COSBase p0) throws IOException;
    
    protected abstract PDNameTreeNode<T> createChildNode(final COSDictionary p0);
    
    public void setNames(final Map<String, T> names) {
        if (names == null) {
            this.node.setItem(COSName.NAMES, (COSObjectable)null);
            this.node.setItem(COSName.LIMITS, (COSObjectable)null);
        }
        else {
            final COSArray array = new COSArray();
            final List<String> keys = new ArrayList<String>(names.keySet());
            Collections.sort(keys);
            for (final String key : keys) {
                array.add(new COSString(key));
                array.add(names.get(key));
            }
            this.node.setItem(COSName.NAMES, array);
            this.calculateLimits();
        }
    }
    
    public String getUpperLimit() {
        String retval = null;
        final COSArray arr = this.node.getCOSArray(COSName.LIMITS);
        if (arr != null) {
            retval = arr.getString(1);
        }
        return retval;
    }
    
    private void setUpperLimit(final String upper) {
        COSArray arr = this.node.getCOSArray(COSName.LIMITS);
        if (arr == null) {
            arr = new COSArray();
            arr.add(null);
            arr.add(null);
            this.node.setItem(COSName.LIMITS, arr);
        }
        arr.setString(1, upper);
    }
    
    public String getLowerLimit() {
        String retval = null;
        final COSArray arr = this.node.getCOSArray(COSName.LIMITS);
        if (arr != null) {
            retval = arr.getString(0);
        }
        return retval;
    }
    
    private void setLowerLimit(final String lower) {
        COSArray arr = this.node.getCOSArray(COSName.LIMITS);
        if (arr == null) {
            arr = new COSArray();
            arr.add(null);
            arr.add(null);
            this.node.setItem(COSName.LIMITS, arr);
        }
        arr.setString(0, lower);
    }
    
    static {
        LOG = LogFactory.getLog(PDNameTreeNode.class);
    }
}
