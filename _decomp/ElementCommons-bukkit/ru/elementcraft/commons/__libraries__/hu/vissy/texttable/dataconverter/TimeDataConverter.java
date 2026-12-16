// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.time.LocalTime;

public class TimeDataConverter implements DataConverter<LocalTime>
{
    DateTimeFormatter formatter;
    
    public TimeDataConverter() {
        this.formatter = DateTimeFormatter.ISO_LOCAL_TIME;
    }
    
    public TimeDataConverter(final DateTimeFormatter formatter) {
        this.formatter = formatter;
    }
    
    @Override
    public String convert(final LocalTime data) {
        if (data == null) {
            return null;
        }
        return this.formatter.format(data);
    }
}
