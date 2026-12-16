// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterNamedImpl;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterPositionalImpl;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.ParameterRecognitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterLabelException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterOccurrence;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;

public class ParameterRecognizerImpl implements ParameterRecognizer
{
    private ParameterStyle parameterStyle;
    private Map<String, QueryParameterImplementor<?>> namedQueryParameters;
    private Map<Integer, QueryParameterImplementor<?>> positionalQueryParameters;
    private int ordinalParameterImplicitPosition;
    private List<ParameterOccurrence> parameterList;
    private final StringBuilder sqlStringBuffer;
    
    public ParameterRecognizerImpl() {
        this.sqlStringBuffer = new StringBuilder();
        this.ordinalParameterImplicitPosition = 1;
    }
    
    @Override
    public void complete() {
        if (this.positionalQueryParameters != null) {
            final int[] positionsArray = this.positionalQueryParameters.keySet().stream().mapToInt(Integer::intValue).toArray();
            Arrays.sort(positionsArray);
            int previous = 0;
            boolean first = true;
            final int[] array = positionsArray;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final Integer position = array[i];
                if (position != previous + 1) {
                    if (first) {
                        throw new ParameterLabelException("Ordinal parameter labels start from '?" + position + "' (ordinal parameters must be labelled from '?1')");
                    }
                    throw new ParameterLabelException("Gap between '?" + previous + "' and '?" + position + "' in ordinal parameter labels (ordinal parameters must be labelled sequentially)");
                }
                else {
                    first = false;
                    previous = position;
                    ++i;
                }
            }
        }
    }
    
    public Map<String, QueryParameterImplementor<?>> getNamedQueryParameters() {
        return this.namedQueryParameters;
    }
    
    public Map<Integer, QueryParameterImplementor<?>> getPositionalQueryParameters() {
        return this.positionalQueryParameters;
    }
    
    public List<ParameterOccurrence> getParameterList() {
        return this.parameterList;
    }
    
    public String getAdjustedSqlString() {
        return this.sqlStringBuffer.toString();
    }
    
    @Override
    public void ordinalParameter(final int sourcePosition) {
        if (this.parameterStyle == null) {
            this.parameterStyle = ParameterStyle.JDBC;
        }
        else if (this.parameterStyle != ParameterStyle.JDBC) {
            throw new ParameterRecognitionException("Cannot mix parameter styles between JDBC-style, ordinal and named in the same query");
        }
        final int implicitPosition = this.ordinalParameterImplicitPosition++;
        QueryParameterImplementor<?> parameter = null;
        if (this.positionalQueryParameters == null) {
            this.positionalQueryParameters = new HashMap<Integer, QueryParameterImplementor<?>>();
        }
        else {
            parameter = this.positionalQueryParameters.get(implicitPosition);
        }
        if (parameter == null) {
            parameter = QueryParameterPositionalImpl.fromNativeQuery(implicitPosition);
            this.positionalQueryParameters.put(implicitPosition, parameter);
        }
        if (this.parameterList == null) {
            this.parameterList = new ArrayList<ParameterOccurrence>();
        }
        this.parameterList.add(new ParameterOccurrence(parameter, this.sqlStringBuffer.length()));
        this.sqlStringBuffer.append("?");
    }
    
    @Override
    public void namedParameter(final String name, final int sourcePosition) {
        if (this.parameterStyle == null) {
            this.parameterStyle = ParameterStyle.NAMED;
        }
        else if (this.parameterStyle != ParameterStyle.NAMED) {
            throw new ParameterRecognitionException("Cannot mix parameter styles between JDBC-style, ordinal and named in the same query");
        }
        QueryParameterImplementor<?> parameter = null;
        if (this.namedQueryParameters == null) {
            this.namedQueryParameters = new HashMap<String, QueryParameterImplementor<?>>();
        }
        else {
            parameter = this.namedQueryParameters.get(name);
        }
        if (parameter == null) {
            parameter = QueryParameterNamedImpl.fromNativeQuery(name);
            this.namedQueryParameters.put(name, parameter);
        }
        if (this.parameterList == null) {
            this.parameterList = new ArrayList<ParameterOccurrence>();
        }
        this.parameterList.add(new ParameterOccurrence(parameter, this.sqlStringBuffer.length()));
        this.sqlStringBuffer.append("?");
    }
    
    @Override
    public void jpaPositionalParameter(final int position, final int sourcePosition) {
        if (this.parameterStyle == null) {
            this.parameterStyle = ParameterStyle.NAMED;
        }
        else if (this.parameterStyle != ParameterStyle.NAMED) {
            throw new ParameterRecognitionException("Cannot mix parameter styles between JDBC-style, ordinal and named in the same query");
        }
        if (position < 1) {
            throw new QueryException("Incoming parameter position [" + position + "] is less than base [1]");
        }
        QueryParameterImplementor<?> parameter = null;
        if (this.positionalQueryParameters == null) {
            this.positionalQueryParameters = new HashMap<Integer, QueryParameterImplementor<?>>();
        }
        else {
            parameter = this.positionalQueryParameters.get(position);
        }
        if (parameter == null) {
            parameter = QueryParameterPositionalImpl.fromNativeQuery(position);
            this.positionalQueryParameters.put(position, parameter);
        }
        if (this.parameterList == null) {
            this.parameterList = new ArrayList<ParameterOccurrence>();
        }
        this.parameterList.add(new ParameterOccurrence(parameter, this.sqlStringBuffer.length()));
        this.sqlStringBuffer.append("?");
    }
    
    @Override
    public void other(final char character) {
        this.sqlStringBuffer.append(character);
    }
    
    private enum ParameterStyle
    {
        JDBC, 
        ORDINAL, 
        NAMED;
    }
}
