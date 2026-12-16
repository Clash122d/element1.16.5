// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.text.SimpleDateFormat;
import java.text.DateFormat;

public class DateStringFormatConfig
{
    private final String dateFormatStr;
    private final DateFormat dateFormat;
    
    public DateStringFormatConfig(final String dateFormatStr) {
        this.dateFormatStr = dateFormatStr;
        this.dateFormat = new SimpleDateFormat(dateFormatStr);
    }
    
    public DateFormat getDateFormat() {
        return (DateFormat)this.dateFormat.clone();
    }
    
    @Override
    public String toString() {
        return this.dateFormatStr;
    }
}
