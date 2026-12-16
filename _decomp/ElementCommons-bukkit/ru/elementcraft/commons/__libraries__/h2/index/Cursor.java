// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.Row;

public interface Cursor
{
    Row get();
    
    SearchRow getSearchRow();
    
    boolean next();
    
    boolean previous();
}
