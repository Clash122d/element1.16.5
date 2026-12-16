// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml.snakeyaml.error;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;

@Deprecated
public class MarkedYAMLException extends YAMLException
{
    private static final long serialVersionUID = 1L;
    protected final ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.MarkedYAMLException _source;
    
    protected MarkedYAMLException(final JsonParser p, final ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.MarkedYAMLException src) {
        super(p, src);
        this._source = src;
    }
    
    public static MarkedYAMLException from(final JsonParser p, final ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.MarkedYAMLException src) {
        return new MarkedYAMLException(p, src);
    }
    
    public String getContext() {
        return this._source.getContext();
    }
    
    public Mark getContextMark() {
        return Mark.from(this._source.getContextMark());
    }
    
    public String getProblem() {
        return this._source.getProblem();
    }
    
    public Mark getProblemMark() {
        return Mark.from(this._source.getProblemMark());
    }
}
