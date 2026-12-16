// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import java.io.Serializable;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collections;
import java.util.TreeSet;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ValueInstantiator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;

public abstract class JDKValueInstantiators
{
    public static ValueInstantiator findStdValueInstantiator(final DeserializationConfig config, final Class<?> raw) {
        if (raw == JsonLocation.class) {
            return new JsonLocationInstantiator();
        }
        if (Collection.class.isAssignableFrom(raw)) {
            if (raw == ArrayList.class) {
                return ArrayListInstantiator.INSTANCE;
            }
            if (raw == HashSet.class) {
                return HashSetInstantiator.INSTANCE;
            }
            if (raw == LinkedList.class) {
                return new LinkedListInstantiator();
            }
            if (raw == TreeSet.class) {
                return new TreeSetInstantiator();
            }
            if (raw == Collections.emptySet().getClass()) {
                return new ConstantValueInstantiator(Collections.emptySet());
            }
            if (raw == Collections.emptyList().getClass()) {
                return new ConstantValueInstantiator(Collections.emptyList());
            }
        }
        else if (Map.class.isAssignableFrom(raw)) {
            if (raw == LinkedHashMap.class) {
                return LinkedHashMapInstantiator.INSTANCE;
            }
            if (raw == HashMap.class) {
                return HashMapInstantiator.INSTANCE;
            }
            if (raw == ConcurrentHashMap.class) {
                return new ConcurrentHashMapInstantiator();
            }
            if (raw == TreeMap.class) {
                return new TreeMapInstantiator();
            }
            if (raw == Collections.emptyMap().getClass()) {
                return new ConstantValueInstantiator(Collections.emptyMap());
            }
        }
        return null;
    }
    
    private abstract static class JDKValueInstantiator extends Base implements Serializable
    {
        private static final long serialVersionUID = 2L;
        
        public JDKValueInstantiator(final Class<?> type) {
            super(type);
        }
        
        @Override
        public final boolean canInstantiate() {
            return true;
        }
        
        @Override
        public final boolean canCreateUsingDefault() {
            return true;
        }
        
        @Override
        public abstract Object createUsingDefault(final DeserializationContext p0) throws IOException;
    }
    
    private static class ArrayListInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        static final ArrayListInstantiator INSTANCE;
        
        public ArrayListInstantiator() {
            super(ArrayList.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new ArrayList();
        }
        
        static {
            INSTANCE = new ArrayListInstantiator();
        }
    }
    
    private static class LinkedListInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        
        public LinkedListInstantiator() {
            super(LinkedList.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new LinkedList();
        }
    }
    
    private static class HashSetInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        static final HashSetInstantiator INSTANCE;
        
        public HashSetInstantiator() {
            super(HashSet.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new HashSet();
        }
        
        static {
            INSTANCE = new HashSetInstantiator();
        }
    }
    
    private static class TreeSetInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        
        public TreeSetInstantiator() {
            super(TreeSet.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new TreeSet();
        }
    }
    
    private static class ConcurrentHashMapInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        
        public ConcurrentHashMapInstantiator() {
            super(ConcurrentHashMap.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new ConcurrentHashMap();
        }
    }
    
    private static class HashMapInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        static final HashMapInstantiator INSTANCE;
        
        public HashMapInstantiator() {
            super(HashMap.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new HashMap();
        }
        
        static {
            INSTANCE = new HashMapInstantiator();
        }
    }
    
    private static class LinkedHashMapInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        static final LinkedHashMapInstantiator INSTANCE;
        
        public LinkedHashMapInstantiator() {
            super(LinkedHashMap.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new LinkedHashMap();
        }
        
        static {
            INSTANCE = new LinkedHashMapInstantiator();
        }
    }
    
    private static class TreeMapInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        
        public TreeMapInstantiator() {
            super(TreeMap.class);
        }
        
        @Override
        public Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return new TreeMap();
        }
    }
    
    private static class ConstantValueInstantiator extends JDKValueInstantiator
    {
        private static final long serialVersionUID = 2L;
        protected final Object _value;
        
        public ConstantValueInstantiator(final Object value) {
            super(value.getClass());
            this._value = value;
        }
        
        @Override
        public final Object createUsingDefault(final DeserializationContext ctxt) throws IOException {
            return this._value;
        }
    }
}
