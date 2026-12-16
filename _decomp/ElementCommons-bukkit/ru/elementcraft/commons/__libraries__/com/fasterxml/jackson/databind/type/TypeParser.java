// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type;

import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.io.Serializable;

public class TypeParser implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected static final int MAX_TYPE_LENGTH = 64000;
    protected static final int MAX_TYPE_NESTING = 1000;
    protected final TypeFactory _factory;
    
    public TypeParser(final TypeFactory f) {
        this._factory = f;
    }
    
    public TypeParser withFactory(final TypeFactory f) {
        return (f == this._factory) ? this : new TypeParser(f);
    }
    
    public JavaType parse(final String canonical) throws IllegalArgumentException {
        if (canonical.length() > 64000) {
            throw new IllegalArgumentException(String.format("Failed to parse type %s: too long (%d characters), maximum length allowed: %d", _quoteTruncated(canonical), canonical.length(), 64000));
        }
        final MyTokenizer tokens = new MyTokenizer(canonical.trim());
        final JavaType type = this.parseType(tokens, 1000);
        if (tokens.hasMoreTokens()) {
            throw this._problem(tokens, "Unexpected tokens after complete type");
        }
        return type;
    }
    
    protected JavaType parseType(final MyTokenizer tokens, final int nestingAllowed) throws IllegalArgumentException {
        if (!tokens.hasMoreTokens()) {
            throw this._problem(tokens, "Unexpected end-of-string");
        }
        final Class<?> base = this.findClass(tokens.nextToken(), tokens);
        if (tokens.hasMoreTokens()) {
            final String token = tokens.nextToken();
            if ("<".equals(token)) {
                final List<JavaType> parameterTypes = this.parseTypes(tokens, nestingAllowed - 1);
                final TypeBindings b = TypeBindings.create(base, parameterTypes);
                return this._factory._fromClass(null, base, b);
            }
            tokens.pushBack(token);
        }
        return this._factory._fromClass(null, base, TypeBindings.emptyBindings());
    }
    
    protected List<JavaType> parseTypes(final MyTokenizer tokens, final int nestingAllowed) throws IllegalArgumentException {
        if (nestingAllowed < 0) {
            throw this._problem(tokens, "too deeply nested; exceeds maximum of 1000 nesting levels");
        }
        final ArrayList<JavaType> types = new ArrayList<JavaType>();
        while (tokens.hasMoreTokens()) {
            types.add(this.parseType(tokens, nestingAllowed));
            if (!tokens.hasMoreTokens()) {
                break;
            }
            final String token = tokens.nextToken();
            if (">".equals(token)) {
                return types;
            }
            if (!",".equals(token)) {
                throw this._problem(tokens, "Unexpected token '" + token + "', expected ',' or '>')");
            }
        }
        throw this._problem(tokens, "Unexpected end-of-string");
    }
    
    protected Class<?> findClass(final String className, final MyTokenizer tokens) {
        try {
            return this._factory.findClass(className);
        }
        catch (final Exception e) {
            ClassUtil.throwIfRTE(e);
            throw this._problem(tokens, "Cannot locate class '" + className + "', problem: " + e.getMessage());
        }
    }
    
    protected IllegalArgumentException _problem(final MyTokenizer tokens, final String msg) {
        return new IllegalArgumentException(String.format("Failed to parse type %s (remaining: %s): %s", _quoteTruncated(tokens.getAllInput()), _quoteTruncated(tokens.getRemainingInput()), msg));
    }
    
    private static String _quoteTruncated(final String str) {
        if (str.length() <= 1000) {
            return "'" + str + "'";
        }
        return String.format("'%s...'[truncated %d charaters]", str.substring(0, 1000), str.length() - 1000);
    }
    
    protected static final class MyTokenizer extends StringTokenizer
    {
        protected final String _input;
        protected int _index;
        protected String _pushbackToken;
        
        public MyTokenizer(final String str) {
            super(str, "<,>", true);
            this._input = str;
        }
        
        @Override
        public boolean hasMoreTokens() {
            return this._pushbackToken != null || super.hasMoreTokens();
        }
        
        @Override
        public String nextToken() {
            String token;
            if (this._pushbackToken != null) {
                token = this._pushbackToken;
                this._pushbackToken = null;
            }
            else {
                token = super.nextToken();
                this._index += token.length();
                token = token.trim();
            }
            return token;
        }
        
        public void pushBack(final String token) {
            this._pushbackToken = token;
        }
        
        public String getAllInput() {
            return this._input;
        }
        
        public String getRemainingInput() {
            return this._input.substring(this._index);
        }
    }
}
