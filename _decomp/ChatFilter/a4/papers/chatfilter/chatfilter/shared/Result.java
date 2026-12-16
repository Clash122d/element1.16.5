// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared;

import java.util.List;

public class Result
{
    private final boolean result;
    private final String[] message;
    private final Types type;
    private FilterWrapper filterWrapper;
    private final List<String> regexList;
    
    public Result(final boolean result, final String[] array, final Types type, final FilterWrapper filterWrapper, final List<String> regexList) {
        this.result = result;
        this.message = array;
        this.type = type;
        this.filterWrapper = filterWrapper;
        this.regexList = regexList;
    }
    
    public String[] getStringArray() {
        return this.message;
    }
    
    public List<String> getRegexList() {
        return this.regexList;
    }
    
    public boolean getResult() {
        return this.result;
    }
    
    public Types getType() {
        return this.type;
    }
    
    public FilterWrapper getFilterWrapper() {
        return this.filterWrapper;
    }
}
