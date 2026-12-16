// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.impl;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.TokenBuffer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.util.Map;
import java.util.BitSet;

public class AsDeductionTypeDeserializer extends AsPropertyTypeDeserializer
{
    private static final long serialVersionUID = 1L;
    private static final BitSet EMPTY_CLASS_FINGERPRINT;
    private final Map<String, Integer> fieldBitIndex;
    private final Map<BitSet, String> subtypeFingerprints;
    
    public AsDeductionTypeDeserializer(final JavaType bt, final TypeIdResolver idRes, final JavaType defaultImpl, final DeserializationConfig config, final Collection<NamedType> subtypes) {
        super(bt, idRes, null, false, defaultImpl, null, true);
        this.fieldBitIndex = new HashMap<String, Integer>();
        this.subtypeFingerprints = this.buildFingerprints(config, subtypes);
    }
    
    public AsDeductionTypeDeserializer(final AsDeductionTypeDeserializer src, final BeanProperty property) {
        super(src, property);
        this.fieldBitIndex = src.fieldBitIndex;
        this.subtypeFingerprints = src.subtypeFingerprints;
    }
    
    @Override
    public TypeDeserializer forProperty(final BeanProperty prop) {
        return (prop == this._property) ? this : new AsDeductionTypeDeserializer(this, prop);
    }
    
    protected Map<BitSet, String> buildFingerprints(final DeserializationConfig config, final Collection<NamedType> subtypes) {
        final boolean ignoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        int nextField = 0;
        final Map<BitSet, String> fingerprints = new HashMap<BitSet, String>();
        for (final NamedType subtype : subtypes) {
            final JavaType subtyped = config.getTypeFactory().constructType(subtype.getType());
            final List<BeanPropertyDefinition> properties = config.introspect(subtyped).findProperties();
            final BitSet fingerprint = new BitSet(nextField + properties.size());
            for (final BeanPropertyDefinition property : properties) {
                String name = property.getName();
                if (ignoreCase) {
                    name = name.toLowerCase();
                }
                Integer bitIndex = this.fieldBitIndex.get(name);
                if (bitIndex == null) {
                    bitIndex = nextField++;
                    this.fieldBitIndex.put(name, bitIndex);
                }
                for (final PropertyName alias : property.findAliases()) {
                    String simpleName = alias.getSimpleName();
                    if (ignoreCase) {
                        simpleName = simpleName.toLowerCase();
                    }
                    if (!this.fieldBitIndex.containsKey(simpleName)) {
                        this.fieldBitIndex.put(simpleName, bitIndex);
                    }
                }
                fingerprint.set(bitIndex);
            }
            final String existingFingerprint = fingerprints.put(fingerprint, subtype.getType().getName());
            if (existingFingerprint != null) {
                throw new IllegalStateException(String.format("Subtypes %s and %s have the same signature and cannot be uniquely deduced.", existingFingerprint, subtype.getType().getName()));
            }
        }
        return fingerprints;
    }
    
    @Override
    public Object deserializeTypedFromObject(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        JsonToken t = p.currentToken();
        if (t == JsonToken.START_OBJECT) {
            t = p.nextToken();
        }
        else if (t != JsonToken.FIELD_NAME) {
            return this._deserializeTypedUsingDefaultImpl(p, ctxt, null, "Unexpected input");
        }
        if (t == JsonToken.END_OBJECT) {
            final String emptySubtype = this.subtypeFingerprints.get(AsDeductionTypeDeserializer.EMPTY_CLASS_FINGERPRINT);
            if (emptySubtype != null) {
                return this._deserializeTypedForId(p, ctxt, null, emptySubtype);
            }
        }
        final List<BitSet> candidates = new LinkedList<BitSet>(this.subtypeFingerprints.keySet());
        final TokenBuffer tb = ctxt.bufferForInputBuffering(p);
        final boolean ignoreCase = ctxt.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (t == JsonToken.FIELD_NAME) {
            String name = p.currentName();
            if (ignoreCase) {
                name = name.toLowerCase();
            }
            tb.copyCurrentStructure(p);
            final Integer bit = this.fieldBitIndex.get(name);
            if (bit != null) {
                prune(candidates, bit);
                if (candidates.size() == 1) {
                    return this._deserializeTypedForId(p, ctxt, tb, this.subtypeFingerprints.get(candidates.get(0)));
                }
            }
            t = p.nextToken();
        }
        final String msgToReportIfDefaultImplFailsToo = String.format("Cannot deduce unique subtype of %s (%d candidates match)", ClassUtil.getTypeDescription(this._baseType), candidates.size());
        return this._deserializeTypedUsingDefaultImpl(p, ctxt, tb, msgToReportIfDefaultImplFailsToo);
    }
    
    private static void prune(final List<BitSet> candidates, final int bit) {
        final Iterator<BitSet> iter = candidates.iterator();
        while (iter.hasNext()) {
            if (!iter.next().get(bit)) {
                iter.remove();
            }
        }
    }
    
    static {
        EMPTY_CLASS_FINGERPRINT = new BitSet(0);
    }
}
