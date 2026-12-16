// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception;

import java.util.stream.Stream;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.tuple.ImmutablePair;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import java.io.Serializable;

public class DefaultExceptionContext implements ExceptionContext, Serializable
{
    private static final long serialVersionUID = 20110706L;
    private final List<Pair<String, Object>> contextValues;
    
    public DefaultExceptionContext() {
        this.contextValues = new ArrayList<Pair<String, Object>>();
    }
    
    @Override
    public DefaultExceptionContext addContextValue(final String label, final Object value) {
        this.contextValues.add(new ImmutablePair<String, Object>(label, value));
        return this;
    }
    
    @Override
    public List<Pair<String, Object>> getContextEntries() {
        return this.contextValues;
    }
    
    @Override
    public Set<String> getContextLabels() {
        return this.stream().map((Function<? super Pair<String, Object>, ?>)Pair::getKey).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    @Override
    public List<Object> getContextValues(final String label) {
        return this.stream().filter(pair -> StringUtils.equals(label, pair.getKey())).map((Function<? super Pair<String, Object>, ?>)Pair::getValue).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
    }
    
    @Override
    public Object getFirstContextValue(final String label) {
        return this.stream().filter(pair -> StringUtils.equals(label, pair.getKey())).findFirst().map((Function<? super Pair<String, Object>, ?>)Pair::getValue).orElse(null);
    }
    
    @Override
    public String getFormattedExceptionMessage(final String baseMessage) {
        final StringBuilder buffer = new StringBuilder(256);
        if (baseMessage != null) {
            buffer.append(baseMessage);
        }
        if (!this.contextValues.isEmpty()) {
            if (buffer.length() > 0) {
                buffer.append('\n');
            }
            buffer.append("Exception Context:\n");
            int i = 0;
            for (final Pair<String, Object> pair : this.contextValues) {
                buffer.append("\t[");
                buffer.append(++i);
                buffer.append(':');
                buffer.append(pair.getKey());
                buffer.append("=");
                final Object value = pair.getValue();
                try {
                    buffer.append(Objects.toString(value));
                }
                catch (final Exception e) {
                    buffer.append("Exception thrown on toString(): ");
                    buffer.append(ExceptionUtils.getStackTrace(e));
                }
                buffer.append("]\n");
            }
            buffer.append("---------------------------------");
        }
        return buffer.toString();
    }
    
    @Override
    public DefaultExceptionContext setContextValue(final String label, final Object value) {
        this.contextValues.removeIf(p -> StringUtils.equals(label, p.getKey()));
        this.addContextValue(label, value);
        return this;
    }
    
    private Stream<Pair<String, Object>> stream() {
        return this.contextValues.stream();
    }
}
