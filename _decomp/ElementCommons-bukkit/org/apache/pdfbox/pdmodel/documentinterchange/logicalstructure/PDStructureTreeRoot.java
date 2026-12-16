// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.util.HashMap;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSDictionaryMap;
import java.util.Map;
import org.apache.pdfbox.pdmodel.common.PDNumberTreeNode;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.PDStructureElementNameTreeNode;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDStructureTreeRoot extends PDStructureNode
{
    private static final Log LOG;
    private static final String TYPE = "StructTreeRoot";
    
    public PDStructureTreeRoot() {
        super("StructTreeRoot");
    }
    
    public PDStructureTreeRoot(final COSDictionary dic) {
        super(dic);
    }
    
    @Deprecated
    public COSArray getKArray() {
        COSBase k = this.getCOSObject().getDictionaryObject(COSName.K);
        if (k instanceof COSDictionary) {
            final COSDictionary kdict = (COSDictionary)k;
            k = kdict.getDictionaryObject(COSName.K);
            if (k instanceof COSArray) {
                return (COSArray)k;
            }
        }
        else if (k instanceof COSArray) {
            return (COSArray)k;
        }
        return null;
    }
    
    public COSBase getK() {
        return this.getCOSObject().getDictionaryObject(COSName.K);
    }
    
    public void setK(final COSBase k) {
        this.getCOSObject().setItem(COSName.K, k);
    }
    
    public PDNameTreeNode<PDStructureElement> getIDTree() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.ID_TREE);
        if (base instanceof COSDictionary) {
            return new PDStructureElementNameTreeNode((COSDictionary)base);
        }
        return null;
    }
    
    public void setIDTree(final PDNameTreeNode<PDStructureElement> idTree) {
        this.getCOSObject().setItem(COSName.ID_TREE, idTree);
    }
    
    public PDNumberTreeNode getParentTree() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.PARENT_TREE);
        if (base instanceof COSDictionary) {
            return new PDNumberTreeNode((COSDictionary)base, PDParentTreeValue.class);
        }
        return null;
    }
    
    public void setParentTree(final PDNumberTreeNode parentTree) {
        this.getCOSObject().setItem(COSName.PARENT_TREE, parentTree);
    }
    
    public int getParentTreeNextKey() {
        return this.getCOSObject().getInt(COSName.PARENT_TREE_NEXT_KEY);
    }
    
    public void setParentTreeNextKey(final int parentTreeNextkey) {
        this.getCOSObject().setInt(COSName.PARENT_TREE_NEXT_KEY, parentTreeNextkey);
    }
    
    public Map<String, Object> getRoleMap() {
        final COSBase rm = this.getCOSObject().getDictionaryObject(COSName.ROLE_MAP);
        if (rm instanceof COSDictionary) {
            try {
                return COSDictionaryMap.convertBasicTypesToMap((COSDictionary)rm);
            }
            catch (final IOException e) {
                PDStructureTreeRoot.LOG.error(e, e);
            }
        }
        return new HashMap<String, Object>();
    }
    
    public void setRoleMap(final Map<String, String> roleMap) {
        final COSDictionary rmDic = new COSDictionary();
        for (final Map.Entry<String, String> entry : roleMap.entrySet()) {
            rmDic.setName(entry.getKey(), entry.getValue());
        }
        this.getCOSObject().setItem(COSName.ROLE_MAP, rmDic);
    }
    
    static {
        LOG = LogFactory.getLog(PDStructureTreeRoot.class);
    }
}
