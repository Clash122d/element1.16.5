// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.SerializableString;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.SerializedString;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.PrettyPrinter;

public class DefaultPrettyPrinter implements PrettyPrinter, Instantiatable<DefaultPrettyPrinter>, Serializable
{
    private static final long serialVersionUID = 1L;
    @Deprecated
    public static final SerializedString DEFAULT_ROOT_VALUE_SEPARATOR;
    protected Indenter _arrayIndenter;
    protected Indenter _objectIndenter;
    protected SerializableString _rootSeparator;
    @Deprecated
    protected boolean _spacesInObjectEntries;
    protected transient int _nesting;
    protected Separators _separators;
    protected String _objectFieldValueSeparatorWithSpaces;
    protected String _objectEntrySeparator;
    protected String _objectEmptySeparator;
    protected String _arrayValueSeparator;
    protected String _arrayEmptySeparator;
    
    public DefaultPrettyPrinter() {
        this(DefaultPrettyPrinter.DEFAULT_SEPARATORS);
    }
    
    @Deprecated
    public DefaultPrettyPrinter(final String rootSeparator) {
        this((rootSeparator == null) ? null : new SerializedString(rootSeparator));
    }
    
    @Deprecated
    public DefaultPrettyPrinter(final SerializableString rootSeparator) {
        this(DefaultPrettyPrinter.DEFAULT_SEPARATORS.withRootSeparator(rootSeparator.getValue()));
    }
    
    @Deprecated
    public DefaultPrettyPrinter(final DefaultPrettyPrinter base, final SerializableString rootSeparator) {
        this._arrayIndenter = FixedSpaceIndenter.instance;
        this._objectIndenter = DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        this._spacesInObjectEntries = true;
        this._arrayIndenter = base._arrayIndenter;
        this._objectIndenter = base._objectIndenter;
        this._spacesInObjectEntries = base._spacesInObjectEntries;
        this._nesting = base._nesting;
        this._separators = base._separators;
        this._objectFieldValueSeparatorWithSpaces = base._objectFieldValueSeparatorWithSpaces;
        this._objectEntrySeparator = base._objectEntrySeparator;
        this._objectEmptySeparator = base._objectEmptySeparator;
        this._arrayValueSeparator = base._arrayValueSeparator;
        this._arrayEmptySeparator = base._arrayEmptySeparator;
        this._rootSeparator = rootSeparator;
    }
    
    public DefaultPrettyPrinter(final Separators separators) {
        this._arrayIndenter = FixedSpaceIndenter.instance;
        this._objectIndenter = DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        this._spacesInObjectEntries = true;
        this._separators = separators;
        this._rootSeparator = ((separators.getRootSeparator() == null) ? null : new SerializedString(separators.getRootSeparator()));
        this._objectFieldValueSeparatorWithSpaces = separators.getObjectFieldValueSpacing().apply(separators.getObjectFieldValueSeparator());
        this._objectEntrySeparator = separators.getObjectEntrySpacing().apply(separators.getObjectEntrySeparator());
        this._objectEmptySeparator = separators.getObjectEmptySeparator();
        this._arrayValueSeparator = separators.getArrayValueSpacing().apply(separators.getArrayValueSeparator());
        this._arrayEmptySeparator = separators.getArrayEmptySeparator();
    }
    
    public DefaultPrettyPrinter(final DefaultPrettyPrinter base) {
        this._arrayIndenter = FixedSpaceIndenter.instance;
        this._objectIndenter = DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        this._spacesInObjectEntries = true;
        this._rootSeparator = base._rootSeparator;
        this._arrayIndenter = base._arrayIndenter;
        this._objectIndenter = base._objectIndenter;
        this._spacesInObjectEntries = base._spacesInObjectEntries;
        this._nesting = base._nesting;
        this._separators = base._separators;
        this._objectFieldValueSeparatorWithSpaces = base._objectFieldValueSeparatorWithSpaces;
        this._objectEntrySeparator = base._objectEntrySeparator;
        this._objectEmptySeparator = base._objectEmptySeparator;
        this._arrayValueSeparator = base._arrayValueSeparator;
        this._arrayEmptySeparator = base._arrayEmptySeparator;
    }
    
    @Deprecated
    public DefaultPrettyPrinter withRootSeparator(final SerializableString rootSeparator) {
        if (this._rootSeparator == rootSeparator || (rootSeparator != null && rootSeparator.equals(this._rootSeparator))) {
            return this;
        }
        final Separators separators = this._separators.withRootSeparator((rootSeparator == null) ? null : rootSeparator.getValue());
        return new DefaultPrettyPrinter(this).withSeparators(separators);
    }
    
    @Deprecated
    public DefaultPrettyPrinter withRootSeparator(final String rootSeparator) {
        return this.withRootSeparator((rootSeparator == null) ? null : new SerializedString(rootSeparator));
    }
    
    public void indentArraysWith(final Indenter i) {
        this._arrayIndenter = ((i == null) ? NopIndenter.instance : i);
    }
    
    public void indentObjectsWith(final Indenter i) {
        this._objectIndenter = ((i == null) ? NopIndenter.instance : i);
    }
    
    public DefaultPrettyPrinter withArrayIndenter(Indenter i) {
        if (i == null) {
            i = NopIndenter.instance;
        }
        if (this._arrayIndenter == i) {
            return this;
        }
        final DefaultPrettyPrinter pp = new DefaultPrettyPrinter(this);
        pp._arrayIndenter = i;
        return pp;
    }
    
    public DefaultPrettyPrinter withObjectIndenter(Indenter i) {
        if (i == null) {
            i = NopIndenter.instance;
        }
        if (this._objectIndenter == i) {
            return this;
        }
        final DefaultPrettyPrinter pp = new DefaultPrettyPrinter(this);
        pp._objectIndenter = i;
        return pp;
    }
    
    @Deprecated
    public DefaultPrettyPrinter withSpacesInObjectEntries() {
        return this._withSpaces(true);
    }
    
    @Deprecated
    public DefaultPrettyPrinter withoutSpacesInObjectEntries() {
        return this._withSpaces(false);
    }
    
    protected DefaultPrettyPrinter _withSpaces(final boolean state) {
        if (this._spacesInObjectEntries == state) {
            return this;
        }
        final Separators copy = this._separators.withObjectFieldValueSpacing(state ? Separators.Spacing.BOTH : Separators.Spacing.NONE);
        final DefaultPrettyPrinter pp = this.withSeparators(copy);
        pp._spacesInObjectEntries = state;
        return pp;
    }
    
    public DefaultPrettyPrinter withSeparators(final Separators separators) {
        final DefaultPrettyPrinter result = new DefaultPrettyPrinter(this);
        result._separators = separators;
        result._rootSeparator = ((separators.getRootSeparator() == null) ? null : new SerializedString(separators.getRootSeparator()));
        result._objectFieldValueSeparatorWithSpaces = separators.getObjectFieldValueSpacing().apply(separators.getObjectFieldValueSeparator());
        result._objectEntrySeparator = separators.getObjectEntrySpacing().apply(separators.getObjectEntrySeparator());
        result._objectEmptySeparator = separators.getObjectEmptySeparator();
        result._arrayValueSeparator = separators.getArrayValueSpacing().apply(separators.getArrayValueSeparator());
        result._arrayEmptySeparator = separators.getArrayEmptySeparator();
        return result;
    }
    
    @Override
    public DefaultPrettyPrinter createInstance() {
        if (this.getClass() != DefaultPrettyPrinter.class) {
            throw new IllegalStateException("Failed `createInstance()`: " + this.getClass().getName() + " does not override method; it has to");
        }
        return new DefaultPrettyPrinter(this);
    }
    
    @Override
    public void writeRootValueSeparator(final JsonGenerator g) throws IOException {
        if (this._rootSeparator != null) {
            g.writeRaw(this._rootSeparator);
        }
    }
    
    @Override
    public void writeStartObject(final JsonGenerator g) throws IOException {
        g.writeRaw('{');
        if (!this._objectIndenter.isInline()) {
            ++this._nesting;
        }
    }
    
    @Override
    public void beforeObjectEntries(final JsonGenerator g) throws IOException {
        this._objectIndenter.writeIndentation(g, this._nesting);
    }
    
    @Override
    public void writeObjectFieldValueSeparator(final JsonGenerator g) throws IOException {
        g.writeRaw(this._objectFieldValueSeparatorWithSpaces);
    }
    
    @Override
    public void writeObjectEntrySeparator(final JsonGenerator g) throws IOException {
        g.writeRaw(this._objectEntrySeparator);
        this._objectIndenter.writeIndentation(g, this._nesting);
    }
    
    @Override
    public void writeEndObject(final JsonGenerator g, final int nrOfEntries) throws IOException {
        if (!this._objectIndenter.isInline()) {
            --this._nesting;
        }
        if (nrOfEntries > 0) {
            this._objectIndenter.writeIndentation(g, this._nesting);
        }
        else {
            g.writeRaw(this._objectEmptySeparator);
        }
        g.writeRaw('}');
    }
    
    @Override
    public void writeStartArray(final JsonGenerator g) throws IOException {
        if (!this._arrayIndenter.isInline()) {
            ++this._nesting;
        }
        g.writeRaw('[');
    }
    
    @Override
    public void beforeArrayValues(final JsonGenerator g) throws IOException {
        this._arrayIndenter.writeIndentation(g, this._nesting);
    }
    
    @Override
    public void writeArrayValueSeparator(final JsonGenerator g) throws IOException {
        g.writeRaw(this._arrayValueSeparator);
        this._arrayIndenter.writeIndentation(g, this._nesting);
    }
    
    @Override
    public void writeEndArray(final JsonGenerator g, final int nrOfValues) throws IOException {
        if (!this._arrayIndenter.isInline()) {
            --this._nesting;
        }
        if (nrOfValues > 0) {
            this._arrayIndenter.writeIndentation(g, this._nesting);
        }
        else {
            g.writeRaw(this._arrayEmptySeparator);
        }
        g.writeRaw(']');
    }
    
    static {
        DEFAULT_ROOT_VALUE_SEPARATOR = new SerializedString(" ");
    }
    
    public static class NopIndenter implements Indenter, Serializable
    {
        public static final NopIndenter instance;
        
        @Override
        public void writeIndentation(final JsonGenerator g, final int level) throws IOException {
        }
        
        @Override
        public boolean isInline() {
            return true;
        }
        
        static {
            instance = new NopIndenter();
        }
    }
    
    public static class FixedSpaceIndenter extends NopIndenter
    {
        public static final FixedSpaceIndenter instance;
        
        @Override
        public void writeIndentation(final JsonGenerator g, final int level) throws IOException {
            g.writeRaw(' ');
        }
        
        @Override
        public boolean isInline() {
            return true;
        }
        
        static {
            instance = new FixedSpaceIndenter();
        }
    }
    
    public interface Indenter
    {
        void writeIndentation(final JsonGenerator p0, final int p1) throws IOException;
        
        boolean isInline();
    }
}
