// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import java.util.Map;
import java.util.List;

public interface IText extends IResolvable
{
    List<String> getLines();
    
    List<String> getChapters();
    
    Map<String, Integer> getBookmarks();
    
    default int getLineCount() {
        return this.getLines().size();
    }
}
