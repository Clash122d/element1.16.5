// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class DuplicateMappingException extends MappingException
{
    private final String name;
    private final String type;
    
    public DuplicateMappingException(final Type type, final String name) {
        this("Duplicate " + type.text + " '" + name, type, name);
    }
    
    public DuplicateMappingException(final String customMessage, final Type type, final String name) {
        super(customMessage);
        this.type = type.name();
        this.name = name;
    }
    
    public String getType() {
        return this.type;
    }
    
    public String getName() {
        return this.name;
    }
    
    public enum Type
    {
        ENTITY("entity definition"), 
        COLLECTION("collection definition"), 
        TABLE("table mapping"), 
        PROPERTY("property mapping"), 
        COLUMN("column mapping"), 
        COLUMN_BINDING("physical column name mapping for logical column name"), 
        NAMED_ENTITY_GRAPH("named entity graph"), 
        QUERY("named query"), 
        RESULT_SET_MAPPING("SQL result set mapping"), 
        PROCEDURE("named stored procedure");
        
        private final String text;
        
        private Type(final String text) {
            this.text = text;
        }
    }
}
