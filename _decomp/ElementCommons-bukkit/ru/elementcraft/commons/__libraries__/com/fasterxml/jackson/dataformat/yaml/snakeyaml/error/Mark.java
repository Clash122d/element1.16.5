// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.snakeyaml.error;

@Deprecated
public class Mark
{
    protected final ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark _source;
    
    protected Mark(final ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark src) {
        this._source = src;
    }
    
    public static Mark from(final ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.error.Mark src) {
        return (src == null) ? null : new Mark(src);
    }
    
    public String getName() {
        return this._source.getName();
    }
    
    public String get_snippet() {
        return this._source.get_snippet();
    }
    
    public String get_snippet(final int indent, final int max_length) {
        return this._source.get_snippet(indent, max_length);
    }
    
    public int getColumn() {
        return this._source.getColumn();
    }
    
    public int getLine() {
        return this._source.getLine();
    }
    
    public int getIndex() {
        return this._source.getIndex();
    }
}
