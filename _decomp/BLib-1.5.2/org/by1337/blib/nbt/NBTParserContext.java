// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

public class NBTParserContext
{
    private static final NBTParserContext EMPTY;
    private boolean allowMultipleTypeInList;
    private boolean doNotConvertListToArray;
    
    public boolean isAllowMultipleTypeInList() {
        return this.allowMultipleTypeInList;
    }
    
    public NBTParserContext setAllowMultipleTypeInList(final boolean allowMultipleTypeInList) {
        this.allowMultipleTypeInList = allowMultipleTypeInList;
        return this;
    }
    
    public boolean isDoNotConvertListToArray() {
        return this.doNotConvertListToArray;
    }
    
    public NBTParserContext setDoNotConvertListToArray(final boolean doNotConvertListToArray) {
        this.doNotConvertListToArray = doNotConvertListToArray;
        return this;
    }
    
    public static NBTParserContext empty() {
        return NBTParserContext.EMPTY;
    }
    
    static {
        EMPTY = new NBTParserContext();
    }
}
