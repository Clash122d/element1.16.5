// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NameTransformer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.BeanDeserializer;

public class ThrowableDeserializer extends BeanDeserializer
{
    private static final long serialVersionUID = 1L;
    protected static final String PROP_NAME_MESSAGE = "message";
    protected static final String PROP_NAME_SUPPRESSED = "suppressed";
    protected static final String PROP_NAME_LOCALIZED_MESSAGE = "localizedMessage";
    
    protected ThrowableDeserializer(final BeanDeserializer src, final NameTransformer unwrapper) {
        super(src, unwrapper);
        this._vanillaProcessing = false;
    }
    
    @Deprecated
    public ThrowableDeserializer(final BeanDeserializer baseDeserializer) {
        this(baseDeserializer, null);
    }
    
    public static ThrowableDeserializer construct(final DeserializationContext ctxt, final BeanDeserializer baseDeserializer) {
        return new ThrowableDeserializer(baseDeserializer, null);
    }
    
    @Override
    public JsonDeserializer<Object> unwrappingDeserializer(final NameTransformer unwrapper) {
        if (this.getClass() != ThrowableDeserializer.class) {
            return this;
        }
        return new ThrowableDeserializer(this, unwrapper);
    }
    
    @Override
    public Object deserializeFromObject(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (this._propertyBasedCreator != null) {
            return this._deserializeUsingPropertyBased(p, ctxt);
        }
        if (this._delegateDeserializer != null) {
            return this._valueInstantiator.createUsingDelegate(ctxt, this._delegateDeserializer.deserialize(p, ctxt));
        }
        if (this._beanType.isAbstract()) {
            return ctxt.handleMissingInstantiator(this.handledType(), this.getValueInstantiator(), p, "abstract type (need to add/enable type information?)", new Object[0]);
        }
        final boolean hasStringCreator = this._valueInstantiator.canCreateFromString();
        final boolean hasDefaultCtor = this._valueInstantiator.canCreateUsingDefault();
        if (!hasStringCreator && !hasDefaultCtor) {
            return ctxt.handleMissingInstantiator(this.handledType(), this.getValueInstantiator(), p, "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator", new Object[0]);
        }
        Throwable throwable = null;
        Object[] pending = null;
        Throwable[] suppressed = null;
        int pendingIx = 0;
        while (!p.hasToken(JsonToken.END_OBJECT)) {
            final String propName = p.currentName();
            final SettableBeanProperty prop = this._beanProperties.find(propName);
            p.nextToken();
            if (prop != null) {
                if (!"cause".equals(prop.getName()) || !p.hasToken(JsonToken.VALUE_NULL)) {
                    if (throwable != null) {
                        prop.deserializeAndSet(p, ctxt, throwable);
                    }
                    else {
                        if (pending == null) {
                            final int len = this._beanProperties.size();
                            pending = new Object[len + len];
                        }
                        else if (pendingIx == pending.length) {
                            pending = Arrays.copyOf(pending, pendingIx + 16);
                        }
                        pending[pendingIx++] = prop;
                        pending[pendingIx++] = prop.deserialize(p, ctxt);
                    }
                }
            }
            else if ("message".equalsIgnoreCase(propName)) {
                throwable = this._instantiate(ctxt, hasStringCreator, p.getValueAsString());
            }
            else if (this._ignorableProps != null && this._ignorableProps.contains(propName)) {
                p.skipChildren();
            }
            else if ("suppressed".equalsIgnoreCase(propName)) {
                if (p.hasToken(JsonToken.VALUE_NULL)) {
                    suppressed = null;
                }
                else {
                    final JsonDeserializer<Object> deser = ctxt.findRootValueDeserializer(ctxt.constructType(Throwable[].class));
                    suppressed = deser.deserialize(p, ctxt);
                }
            }
            else if ("localizedMessage".equalsIgnoreCase(propName)) {
                p.skipChildren();
            }
            else if (this._anySetter != null) {
                if (throwable == null) {
                    throwable = this._instantiate(ctxt, hasStringCreator, null);
                }
                this._anySetter.deserializeAndSet(p, ctxt, throwable, propName);
            }
            else if ("message".equalsIgnoreCase(propName)) {
                p.skipChildren();
            }
            else {
                this.handleUnknownProperty(p, ctxt, throwable, propName);
            }
            p.nextToken();
        }
        if (throwable == null) {
            throwable = this._instantiate(ctxt, hasStringCreator, null);
        }
        if (pending != null) {
            for (int i = 0, len2 = pendingIx; i < len2; i += 2) {
                final SettableBeanProperty prop2 = (SettableBeanProperty)pending[i];
                prop2.set(throwable, pending[i + 1]);
            }
        }
        if (suppressed != null) {
            for (final Throwable s : suppressed) {
                if (s != null) {
                    throwable.addSuppressed(s);
                }
            }
        }
        return throwable;
    }
    
    private Throwable _instantiate(final DeserializationContext ctxt, final boolean hasStringCreator, final String valueAsString) throws IOException {
        if (!hasStringCreator) {
            return (Throwable)this._valueInstantiator.createUsingDefault(ctxt);
        }
        if (valueAsString != null) {
            return (Throwable)this._valueInstantiator.createFromString(ctxt, valueAsString);
        }
        return (Throwable)this._valueInstantiator.createFromString(ctxt, null);
    }
}
