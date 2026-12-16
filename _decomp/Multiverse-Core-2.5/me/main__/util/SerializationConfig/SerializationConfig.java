// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.logging.Level;
import java.lang.annotation.Annotation;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.lang.reflect.Field;
import java.util.logging.Logger;
import java.util.Map;
import org.bukkit.configuration.serialization.ConfigurationSerializable;

public abstract class SerializationConfig implements ConfigurationSerializable
{
    private static final InstanceCache<Serializor<?, ?>> serializorCache;
    private static final InstanceCache<Validator<?>> validatorCache;
    private static final Map<Class<? extends SerializationConfig>, Map<String, String>> aliasMap;
    private static Logger logger;
    private final Map<Field, Object> pendingVPropChanges;
    private Object objectUsing;
    private Validator globalValidator;
    private Map<Field, Validator> validatorMap;
    
    static {
        serializorCache = new InstanceCache<Serializor<?, ?>>();
        validatorCache = new InstanceCache<Validator<?>>();
        aliasMap = new WeakHashMap<Class<? extends SerializationConfig>, Map<String, String>>();
        SerializationConfig.logger = null;
    }
    
    public static void initLogging(final Logger log) {
        SerializationConfig.logger = log;
    }
    
    public static void registerAlias(final Class<? extends SerializationConfig> clazz, final String alias, final String property) {
        final Map<String, String> myAliasMap = getAliasMap(clazz);
        myAliasMap.put(alias, property);
    }
    
    public static Map<String, String> getAliasMap(final Class<? extends SerializationConfig> clazz) {
        if (!SerializationConfig.aliasMap.containsKey(clazz)) {
            Method defaultsMethod = null;
            Map<String, String> defaultMap = null;
            Label_0084: {
                try {
                    defaultsMethod = clazz.getDeclaredMethod("getAliases", (Class<?>[])new Class[0]);
                    defaultsMethod.setAccessible(true);
                    defaultMap = (Map)defaultsMethod.invoke(null, new Object[0]);
                }
                catch (final Exception e) {
                    defaultMap = null;
                    break Label_0084;
                }
                finally {
                    if (defaultsMethod != null) {
                        defaultsMethod.setAccessible(false);
                    }
                }
                if (defaultsMethod != null) {
                    defaultsMethod.setAccessible(false);
                }
            }
            if (defaultMap == null) {
                defaultMap = new HashMap<String, String>();
            }
            SerializationConfig.aliasMap.put(clazz, defaultMap);
        }
        return SerializationConfig.aliasMap.get(clazz);
    }
    
    protected final void registerAlias(final String alias, final String property) {
        registerAlias(this.getClass(), alias, property);
    }
    
    protected void registerObjectUsing(final Object object) {
        this.objectUsing = object;
    }
    
    protected void registerGlobalValidator(final Validator validator) {
        this.globalValidator = validator;
    }
    
    protected final Map<String, String> getAliasMap() {
        return getAliasMap(this.getClass());
    }
    
    public static void registerAll(final Class<? extends SerializationConfig> clazz) {
        ConfigurationSerialization.registerClass((Class)clazz);
        final Field[] fields = clazz.getDeclaredFields();
        Field[] array;
        for (int length = (array = fields).length, i = 0; i < length; ++i) {
            final Field f = array[i];
            f.setAccessible(true);
            if (f.isAnnotationPresent(Property.class)) {
                final Class<?> fieldclazz = f.getType();
                if (SerializationConfig.class.isAssignableFrom(fieldclazz)) {
                    final Class<? extends SerializationConfig> subclass = fieldclazz.asSubclass(SerializationConfig.class);
                    registerAll(subclass);
                }
                else if (ConfigurationSerializable.class.isAssignableFrom(fieldclazz)) {
                    final Class<? extends ConfigurationSerializable> subclass2 = fieldclazz.asSubclass(ConfigurationSerializable.class);
                    ConfigurationSerialization.registerClass((Class)subclass2);
                }
            }
            f.setAccessible(false);
        }
    }
    
    public static void unregisterAll(final Class<? extends SerializationConfig> clazz) {
        ConfigurationSerialization.unregisterClass((Class)clazz);
        final Field[] fields = clazz.getDeclaredFields();
        Field[] array;
        for (int length = (array = fields).length, i = 0; i < length; ++i) {
            final Field f = array[i];
            f.setAccessible(true);
            if (f.isAnnotationPresent(Property.class)) {
                final Class<?> fieldclazz = f.getType();
                if (ConfigurationSerializable.class.isAssignableFrom(fieldclazz)) {
                    final Class<? extends ConfigurationSerializable> subclass = fieldclazz.asSubclass(ConfigurationSerializable.class);
                    ConfigurationSerialization.unregisterClass((Class)subclass);
                }
            }
            f.setAccessible(false);
        }
    }
    
    public SerializationConfig() {
        this.pendingVPropChanges = new HashMap<Field, Object>();
        this.objectUsing = this;
        this.globalValidator = null;
        this.validatorMap = new HashMap<Field, Validator>();
        this.setDefaults();
    }
    
    public SerializationConfig(final Map<String, Object> values) {
        this.pendingVPropChanges = new HashMap<Field, Object>();
        this.objectUsing = this;
        this.globalValidator = null;
        this.validatorMap = new HashMap<Field, Validator>();
        this.loadValues(values);
    }
    
    private void log(final Level level, final String message) {
        this.log(level, message, null);
    }
    
    private void log(final Level level, final String message, final Exception e) {
        if (SerializationConfig.logger != null) {
            SerializationConfig.logger.log(level, message);
        }
        else if (e != null) {
            e.printStackTrace();
        }
    }
    
    protected void loadValues(final Map<String, Object> values) {
        this.setDefaults();
        final Field[] fields = this.getClass().getDeclaredFields();
        Field[] array;
        for (int length = (array = fields).length, i = 0; i < length; ++i) {
            final Field f = array[i];
            f.setAccessible(true);
            final Property propertyInfo = f.getAnnotation(Property.class);
            final Object serializedValue = values.get(f.getName());
            Label_0251: {
                if (serializedValue != null && propertyInfo != null) {
                    if (VirtualProperty.class.isAssignableFrom(f.getType())) {
                        if (!propertyInfo.persistVirtual()) {
                            break Label_0251;
                        }
                    }
                    try {
                        final Class<? extends Serializor<?, ?>> serializorClass = propertyInfo.serializor();
                        final Serializor serializor = SerializationConfig.serializorCache.getInstance(serializorClass, this);
                        final Object value = serializor.deserialize(serializedValue, getFieldType(f));
                        if (value != null) {
                            if (!VirtualProperty.class.isAssignableFrom(f.getType())) {
                                f.set(this, value);
                            }
                            else {
                                synchronized (this.pendingVPropChanges) {
                                    this.pendingVPropChanges.put(f, value);
                                    monitorexit(this.pendingVPropChanges);
                                }
                            }
                        }
                    }
                    catch (final IllegalAccessException e) {
                        this.log(Level.WARNING, "Access exception while loading value for " + f.getName(), e);
                    }
                    catch (final IllegalPropertyValueException e2) {
                        this.log(Level.WARNING, "Exception while loading value for " + f.getName(), e2);
                    }
                }
            }
            f.setAccessible(false);
        }
    }
    
    protected void flushPendingVPropChanges() {
        synchronized (this.pendingVPropChanges) {
            for (final Map.Entry<Field, Object> entry : this.pendingVPropChanges.entrySet()) {
                try {
                    entry.getKey().setAccessible(true);
                    ((VirtualProperty)entry.getKey().get(this)).set(entry.getValue());
                    entry.getKey().setAccessible(false);
                }
                catch (final IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
            this.pendingVPropChanges.clear();
            monitorexit(this.pendingVPropChanges);
        }
    }
    
    protected void buildVPropChanges() {
        synchronized (this.pendingVPropChanges) {
            if (!this.pendingVPropChanges.isEmpty()) {
                throw new IllegalStateException("pendingVPropChanges has to be empty!");
            }
            try {
                Field[] declaredFields;
                for (int length = (declaredFields = this.getClass().getDeclaredFields()).length, i = 0; i < length; ++i) {
                    final Field f = declaredFields[i];
                    f.setAccessible(true);
                    if (VirtualProperty.class.isAssignableFrom(f.getType()) && f.isAnnotationPresent(Property.class) && f.getAnnotation(Property.class).persistVirtual()) {
                        this.pendingVPropChanges.put(f, ((VirtualProperty)f.get(this)).get());
                    }
                    f.setAccessible(false);
                }
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            monitorexit(this.pendingVPropChanges);
        }
    }
    
    protected void copyValues(final SerializationConfig other) {
        this.loadValues(other.serialize());
    }
    
    public final Map<String, Object> serialize() {
        final Field[] fields = this.getClass().getDeclaredFields();
        final Map<String, Object> ret = new LinkedHashMap<String, Object>();
        Field[] array;
        for (int length = (array = fields).length, i = 0; i < length; ++i) {
            final Field f = array[i];
            if (this.pendingVPropChanges.containsKey(f)) {
                ret.put(f.getName(), SerializationConfig.serializorCache.getInstance(f.getAnnotation(Property.class).serializor()).serialize(this.pendingVPropChanges.get(f)));
            }
            else {
                f.setAccessible(true);
                final Property propertyInfo = f.getAnnotation(Property.class);
                Label_0218: {
                    if (propertyInfo != null) {
                        if (VirtualProperty.class.isAssignableFrom(f.getType())) {
                            if (!propertyInfo.persistVirtual()) {
                                break Label_0218;
                            }
                        }
                        try {
                            final Class<Serializor<?, ?>> serializorClass = (Class<Serializor<?, ?>>)propertyInfo.serializor();
                            final Serializor serializor = SerializationConfig.serializorCache.getInstance(serializorClass, this);
                            Object raw = f.get(this);
                            if (raw instanceof VirtualProperty) {
                                raw = ((VirtualProperty)raw).get();
                            }
                            ret.put(f.getName(), serializor.serialize(raw));
                        }
                        catch (final Exception ex) {}
                    }
                }
                f.setAccessible(false);
            }
        }
        return ret;
    }
    
    private String fixupName(final String name, final boolean ignoreCase) {
        if (this.getAliasMap().containsKey(name)) {
            return this.getAliasMap().get(name);
        }
        if (ignoreCase) {
            for (final Map.Entry<String, String> entry : this.getAliasMap().entrySet()) {
                if (entry.getKey().equalsIgnoreCase(name)) {
                    return entry.getValue();
                }
            }
        }
        return name;
    }
    
    public final boolean setPropertyValue(final String property, final Object value) throws ClassCastException, NoSuchPropertyException {
        return this.setPropertyValue(property, value, false);
    }
    
    public final boolean setPropertyValue(final String property, final Object value, final boolean ignoreCase) throws ClassCastException, NoSuchPropertyException {
        return this.setPropertyValue(property, value, ignoreCase, false);
    }
    
    private final boolean setPropertyValue(String property, Object value, final boolean ignoreCase, final boolean recursive) throws ClassCastException, NoSuchPropertyException {
        if (!recursive) {
            property = this.fixupName(property, ignoreCase);
        }
        try {
            final String[] nodes = property.split("\\.");
            if (nodes.length == 1) {
                Field field = null;
                try {
                    field = ReflectionUtils.getField(nodes[0], this.getClass(), ignoreCase);
                    field.setAccessible(true);
                    if (!field.isAnnotationPresent(Property.class)) {
                        throw new MissingAnnotationException("Property");
                    }
                    if (!field.getType().isAssignableFrom(value.getClass()) && !field.getType().isPrimitive() && !VirtualProperty.class.isAssignableFrom(field.getType())) {
                        throw new ClassCastException(String.valueOf(value.getClass().toString()) + " cannot be cast to " + field.getType().toString());
                    }
                    final Property propertyInfo = field.getAnnotation(Property.class);
                    if (VirtualProperty.class.isAssignableFrom(field.getType())) {
                        try {
                            value = this.validate(field, propertyInfo, value);
                        }
                        catch (final ChangeDeniedException e) {
                            return false;
                        }
                        final VirtualProperty<Object> vProp = (VirtualProperty<Object>)field.get(this);
                        vProp.set(value);
                        return true;
                    }
                    return this.validateAndDoChange(field, value);
                }
                catch (final MissingAnnotationException e2) {
                    throw new NoSuchPropertyException(e2);
                }
                catch (final NoSuchFieldException e3) {
                    throw new NoSuchPropertyException(e3);
                }
                catch (final ClassCastException e4) {
                    throw e4;
                }
                catch (final Exception e5) {
                    return false;
                }
                finally {
                    if (field != null) {
                        field.setAccessible(false);
                    }
                }
            }
            final String nextNode = nodes[0];
            final Field nodeField = ReflectionUtils.getField(nextNode, this.getClass(), ignoreCase);
            nodeField.setAccessible(true);
            if (!nodeField.isAnnotationPresent(Property.class)) {
                throw new Exception();
            }
            final SerializationConfig child = (SerializationConfig)nodeField.get(this);
            final StringBuilder sb = new StringBuilder();
            for (int i = 1; i < nodes.length; ++i) {
                sb.append(nodes[i]).append('.');
            }
            sb.deleteCharAt(sb.length() - 1);
            Exception ex = null;
            boolean ret;
            try {
                ret = child.setPropertyValue(sb.toString(), value, ignoreCase, true);
            }
            catch (final Exception e6) {
                ex = e6;
                ret = false;
            }
            try {
                this.validate(nodeField, nodeField.getAnnotation(Property.class), child);
            }
            catch (final Exception ex2) {}
            if (ex != null) {
                throw ex;
            }
            return ret;
        }
        catch (final ClassCastException e7) {
            throw e7;
        }
        catch (final NoSuchPropertyException e8) {
            throw e8;
        }
        catch (final Exception ex3) {
            return false;
        }
    }
    
    public final boolean setProperty(final String property, final String value) throws NoSuchPropertyException {
        return this.setProperty(property, value, false);
    }
    
    private static final Class<?> getFieldType(final Field field) {
        if (VirtualProperty.class.isAssignableFrom(field.getType())) {
            return field.getAnnotation(Property.class).virtualType();
        }
        return field.getType();
    }
    
    public final boolean setProperty(final String property, final String value, final boolean ignoreCase) throws NoSuchPropertyException {
        return this.setProperty(property, value, ignoreCase, false);
    }
    
    private final boolean setProperty(String property, final String value, final boolean ignoreCase, final boolean recursive) throws NoSuchPropertyException {
        if (!recursive) {
            property = this.fixupName(property, ignoreCase);
        }
        try {
            final String[] nodes = property.split("\\.");
            if (nodes.length == 1) {
                Field field = null;
                try {
                    field = ReflectionUtils.getField(nodes[0], this.getClass(), ignoreCase);
                    field.setAccessible(true);
                    if (!field.isAnnotationPresent(Property.class)) {
                        throw new MissingAnnotationException("Property");
                    }
                    final Property propertyInfo = field.getAnnotation(Property.class);
                    final Class<? extends Serializor<?, ?>> serializorClass = propertyInfo.serializor();
                    final Serializor serializor = SerializationConfig.serializorCache.getInstance(serializorClass, this);
                    Object oVal;
                    try {
                        oVal = serializor.deserialize(value, getFieldType(field));
                    }
                    catch (final IllegalPropertyValueException e) {
                        return false;
                    }
                    catch (final RuntimeException e2) {
                        return false;
                    }
                    if (VirtualProperty.class.isAssignableFrom(field.getType())) {
                        try {
                            oVal = this.validate(field, propertyInfo, oVal);
                        }
                        catch (final ChangeDeniedException e3) {
                            return false;
                        }
                        final VirtualProperty<Object> vProp = (VirtualProperty<Object>)field.get(this);
                        vProp.set(oVal);
                        return true;
                    }
                    return this.validateAndDoChange(field, oVal);
                }
                catch (final MissingAnnotationException e4) {
                    throw new NoSuchPropertyException(e4);
                }
                catch (final NoSuchFieldException e5) {
                    throw new NoSuchPropertyException(e5);
                }
                catch (final Exception e6) {
                    return false;
                }
                finally {
                    if (field != null) {
                        field.setAccessible(false);
                    }
                }
            }
            final String nextNode = nodes[0];
            final Field nodeField = ReflectionUtils.getField(nextNode, this.getClass(), ignoreCase);
            nodeField.setAccessible(true);
            if (!nodeField.isAnnotationPresent(Property.class)) {
                throw new Exception();
            }
            final SerializationConfig child = (SerializationConfig)nodeField.get(this);
            final StringBuilder sb = new StringBuilder();
            for (int i = 1; i < nodes.length; ++i) {
                sb.append(nodes[i]).append('.');
            }
            sb.deleteCharAt(sb.length() - 1);
            Exception ex = null;
            boolean ret;
            try {
                ret = child.setProperty(sb.toString(), value, ignoreCase, true);
            }
            catch (final Exception e7) {
                ex = e7;
                ret = false;
            }
            try {
                this.validate(nodeField, nodeField.getAnnotation(Property.class), child);
            }
            catch (final Exception ex2) {}
            if (ex != null) {
                throw ex;
            }
            return ret;
        }
        catch (final NoSuchPropertyException e8) {
            throw e8;
        }
        catch (final Exception ex3) {
            return false;
        }
    }
    
    public final String getProperty(final String property) throws NoSuchPropertyException {
        return this.getProperty(property, false);
    }
    
    public final String getProperty(final String property, final boolean ignoreCase) throws NoSuchPropertyException {
        try {
            final String[] nodes = property.split("\\.");
            if (nodes.length == 1) {
                Field field = null;
                try {
                    field = ReflectionUtils.getField(this.fixupName(nodes[0], ignoreCase), this.getClass(), ignoreCase);
                    field.setAccessible(true);
                    if (field.isAnnotationPresent(Property.class)) {
                        final Property propertyInfo = field.getAnnotation(Property.class);
                        final Class<? extends Serializor<?, ?>> serializorClass = propertyInfo.serializor();
                        final Serializor serializor = SerializationConfig.serializorCache.getInstance(serializorClass, this);
                        Object rawValue;
                        if (VirtualProperty.class.isAssignableFrom(field.getType())) {
                            final VirtualProperty<Object> vProp = (VirtualProperty<Object>)field.get(this);
                            rawValue = vProp.get();
                        }
                        else {
                            rawValue = field.get(this);
                        }
                        final Object serialized = serializor.serialize(rawValue);
                        return serialized.toString();
                    }
                    throw new MissingAnnotationException("Property");
                }
                catch (final MissingAnnotationException e) {
                    throw new NoSuchPropertyException(e);
                }
                catch (final NoSuchFieldException e2) {
                    throw new NoSuchPropertyException(e2);
                }
                catch (final Exception e3) {
                    throw e3;
                }
                finally {
                    if (field != null) {
                        field.setAccessible(false);
                    }
                }
            }
            final String nextNode = nodes[0];
            final Field nodeField = ReflectionUtils.getField(this.fixupName(nextNode, ignoreCase), this.getClass(), ignoreCase);
            nodeField.setAccessible(true);
            if (!nodeField.isAnnotationPresent(Property.class)) {
                throw new Exception();
            }
            final SerializationConfig child = (SerializationConfig)nodeField.get(this);
            final StringBuilder sb = new StringBuilder();
            for (int i = 1; i < nodes.length; ++i) {
                sb.append(nodes[i]).append('.');
            }
            sb.deleteCharAt(sb.length() - 1);
            return child.getProperty(sb.toString(), ignoreCase);
        }
        catch (final NoSuchPropertyException e4) {
            throw e4;
        }
        catch (final Exception e5) {
            throw new RuntimeException("Unexpected exception in getProperty(String, boolean)!", e5);
        }
    }
    
    public final String getPropertyDescription(final String property) throws NoSuchPropertyException {
        return this.getPropertyDescription(property, false);
    }
    
    public final String getPropertyDescription(final String property, final boolean ignoreCase) throws NoSuchPropertyException {
        try {
            final String[] nodes = property.split("\\.");
            if (nodes.length == 1) {
                Field field = null;
                try {
                    field = ReflectionUtils.getField(this.fixupName(nodes[0], ignoreCase), this.getClass(), ignoreCase);
                    field.setAccessible(true);
                    if (field.isAnnotationPresent(Property.class)) {
                        final Property propertyInfo = field.getAnnotation(Property.class);
                        return propertyInfo.description();
                    }
                    throw new MissingAnnotationException("Property");
                }
                catch (final MissingAnnotationException e) {
                    throw new NoSuchPropertyException(e);
                }
                catch (final NoSuchFieldException e2) {
                    throw new NoSuchPropertyException(e2);
                }
                catch (final Exception e3) {
                    throw e3;
                }
                finally {
                    if (field != null) {
                        field.setAccessible(false);
                    }
                }
            }
            final String nextNode = nodes[0];
            final Field nodeField = ReflectionUtils.getField(this.fixupName(nextNode, ignoreCase), this.getClass(), ignoreCase);
            nodeField.setAccessible(true);
            if (!nodeField.isAnnotationPresent(Property.class)) {
                throw new Exception();
            }
            final SerializationConfig child = (SerializationConfig)nodeField.get(this);
            final StringBuilder sb = new StringBuilder();
            for (int i = 1; i < nodes.length; ++i) {
                sb.append(nodes[i]).append('.');
            }
            sb.deleteCharAt(sb.length() - 1);
            return child.getProperty(sb.toString(), ignoreCase);
        }
        catch (final NoSuchPropertyException e4) {
            throw e4;
        }
        catch (final Exception e5) {
            throw new RuntimeException("Unexpected exception in getPropertyDescription(String, boolean)!", e5);
        }
    }
    
    protected final boolean setPropertyValueUnchecked(final String property, final Object value) {
        try {
            return this.setPropertyValue(property, value);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final boolean setPropertyValueUnchecked(final String property, final Object value, final boolean ignoreCase) {
        try {
            return this.setPropertyValue(property, value, ignoreCase);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final boolean setPropertyUnchecked(final String property, final String value) {
        try {
            return this.setProperty(property, value);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final boolean setPropertyUnchecked(final String property, final String value, final boolean ignoreCase) {
        try {
            return this.setProperty(property, value, ignoreCase);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final String getPropertyUnchecked(final String property) {
        try {
            return this.getProperty(property);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final String getPropertyUnchecked(final String property, final boolean ignoreCase) {
        try {
            return this.getProperty(property, ignoreCase);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final String getPropertyDescriptionUnchecked(final String property) {
        try {
            return this.getPropertyDescription(property);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected final String getPropertyDescriptionUnchecked(final String property, final boolean ignoreCase) {
        try {
            return this.getPropertyDescription(property, ignoreCase);
        }
        catch (final NoSuchPropertyException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected void registerValidator(final String fieldName, final Validator validator) {
        try {
            final Field field = ReflectionUtils.getField(fieldName, this.getClass(), true);
            if (field != null) {
                this.validatorMap.put(field, validator);
            }
        }
        catch (final NoSuchFieldException ex) {}
    }
    
    private Object validate(final Field field, final Property propertyInfo, Object newVal) throws IllegalAccessException, ChangeDeniedException {
        Validator<Object> validator = null;
        if (this.validatorMap.containsKey(field)) {
            validator = this.validatorMap.get(field);
        }
        else if (propertyInfo.validator() != Validator.class) {
            validator = SerializationConfig.validatorCache.getInstance(propertyInfo.validator(), this);
        }
        else if (this.globalValidator != null) {
            validator = this.globalValidator;
        }
        else if (this.getClass().isAnnotationPresent(ValidateAllWith.class)) {
            final ValidateAllWith validAll = this.getClass().getAnnotation(ValidateAllWith.class);
            validator = SerializationConfig.validatorCache.getInstance(validAll.value(), this);
        }
        if (validator != null) {
            try {
                if (validator instanceof ObjectUsingValidator) {
                    newVal = ((ObjectUsingValidator)validator).validateChange(field.getName(), newVal, this.getValue(field), this.objectUsing);
                }
                else {
                    newVal = validator.validateChange(field.getName(), newVal, this.getValue(field));
                }
            }
            catch (final ClassCastException e) {
                throw new IllegalArgumentException("Illegal validator!", e);
            }
        }
        return newVal;
    }
    
    private Object getValue(final Field field) throws IllegalArgumentException, IllegalAccessException {
        if (VirtualProperty.class.isAssignableFrom(field.getType())) {
            return ((VirtualProperty)field.get(this)).get();
        }
        return field.get(this);
    }
    
    private <T> boolean validateAndDoChange(final Field field, T newVal) throws Exception {
        if (!field.getType().isAssignableFrom(newVal.getClass()) && !field.getType().isPrimitive()) {
            return false;
        }
        final Property propInfo = field.getAnnotation(Property.class);
        try {
            newVal = (T)this.validate(field, propInfo, newVal);
        }
        catch (final ChangeDeniedException e) {
            return false;
        }
        field.set(this, newVal);
        return true;
    }
    
    protected abstract void setDefaults();
}
