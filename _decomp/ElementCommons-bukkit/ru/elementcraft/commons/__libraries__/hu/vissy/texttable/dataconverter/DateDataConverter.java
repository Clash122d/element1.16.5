// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.dataconverter;

import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class DateDataConverter implements DataConverter<LocalDate>
{
    DateTimeFormatter formatter;
    
    public DateDataConverter() {
        this.formatter = DateTimeFormatter.ISO_LOCAL_DATE;
    }
    
    public DateDataConverter(final DateTimeFormatter formatter) {
        this.formatter = formatter;
    }
    
    @Override
    public String convert(final LocalDate data) {
        if (data == null) {
            return null;
        }
        return this.formatter.format(data);
    }
}
