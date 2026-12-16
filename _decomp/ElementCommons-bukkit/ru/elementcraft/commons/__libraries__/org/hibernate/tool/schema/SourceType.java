// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema;

public enum SourceType
{
    METADATA, 
    SCRIPT, 
    METADATA_THEN_SCRIPT, 
    SCRIPT_THEN_METADATA;
    
    public static SourceType interpret(final Object value, final SourceType defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof SourceType) {
            return (SourceType)value;
        }
        final String name = value.toString().trim().replace('-', '_');
        if (name.isEmpty()) {
            return SourceType.METADATA;
        }
        for (final SourceType sourceType : values()) {
            if (sourceType.toString().equalsIgnoreCase(name)) {
                return sourceType;
            }
        }
        throw new IllegalArgumentException("Unrecognized schema generation source type: '" + value);
    }
}
