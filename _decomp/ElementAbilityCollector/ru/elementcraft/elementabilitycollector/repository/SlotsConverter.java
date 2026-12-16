// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.repository;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;

@Converter
public class SlotsConverter implements AttributeConverter<String[], String>
{
    public String convertToDatabaseColumn(final String[] attribute) {
        final StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (final String att : attribute) {
            if (!first) {
                sb.append("|");
            }
            sb.append(att);
            first = false;
        }
        return sb.toString();
    }
    
    public String[] convertToEntityAttribute(final String dbData) {
        if (dbData == null) {
            return new String[9];
        }
        final String[] args = dbData.split("\\|");
        if (args.length != 9) {
            return new String[9];
        }
        final String[] newValue = new String[9];
        for (int i = 0; i < 9; ++i) {
            final String value = args[i];
            if (value != null) {
                if (!value.equalsIgnoreCase("null")) {
                    newValue[i] = value;
                }
            }
        }
        return newValue;
    }
}
