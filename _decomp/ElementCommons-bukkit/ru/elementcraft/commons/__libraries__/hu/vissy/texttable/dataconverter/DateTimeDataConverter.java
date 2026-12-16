// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class DateTimeDataConverter implements DataConverter<LocalDateTime>
{
    DateTimeFormatter formatter;
    
    public DateTimeDataConverter() {
        this.formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    }
    
    public DateTimeDataConverter(final DateTimeFormatter formatter) {
        this.formatter = formatter;
    }
    
    @Override
    public String convert(final LocalDateTime data) {
        if (data == null) {
            return null;
        }
        return this.formatter.format(data);
    }
}
