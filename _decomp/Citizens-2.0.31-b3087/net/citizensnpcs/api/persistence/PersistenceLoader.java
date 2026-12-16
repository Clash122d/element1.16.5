// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import org.bukkit.util.EulerAngle;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import java.util.WeakHashMap;
import net.citizensnpcs.api.util.Messaging;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import com.google.common.collect.Collections2;
import java.util.Arrays;
import java.lang.reflect.Field;
import java.util.UUID;
import java.util.Iterator;
import com.google.common.primitives.Primitives;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.Set;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Collection;
import net.citizensnpcs.api.util.DataKey;
import java.lang.reflect.Constructor;
import java.util.Map;

public class PersistenceLoader
{
    private static Map<Class<?>, Constructor<?>> constructorCache;
    private static final Map<Class<?>, PersistField[]> fieldCache;
    private static final Map<Class<? extends Persister<?>>, Persister<?>> loadedDelegates;
    private static final Exception loadException;
    private static final Map<Class<?>, Class<? extends Persister<?>>> persistRedirects;
    private static final Map<Class<?>, PersisterRegistry<?>> registries;
    
    public static <T> PersisterRegistry<T> createRegistry(final Class<?> base) {
        final PersisterRegistry<T> registry = new PersisterRegistry<T>();
        PersistenceLoader.registries.put(base, registry);
        return registry;
    }
    
    private static String createRelativeKey(final String key, final int ext) {
        return createRelativeKey(key, Integer.toString(ext));
    }
    
    private static String createRelativeKey(final String parent, final String ext) {
        if (ext.isEmpty()) {
            return parent;
        }
        if (ext.charAt(0) == '.') {
            return parent.isEmpty() ? ext.substring(1, ext.length()) : (parent + ext);
        }
        return parent.isEmpty() ? ext : (parent + '.' + ext);
    }
    
    private static void deserialise(final PersistField field, final Object instance, final Object oldValue, final DataKey root) throws Exception {
        Class<?> type = field.getType();
        final Class<?> collectionType = field.getCollectionType();
        if (!Collection.class.isAssignableFrom(collectionType) && !Map.class.isAssignableFrom(collectionType)) {
            throw PersistenceLoader.loadException;
        }
        Object value;
        if (List.class.isAssignableFrom(type)) {
            List<Object> list = (List<Object>)(List.class.isAssignableFrom(collectionType) ? collectionType.newInstance() : Lists.newArrayList());
            final Object raw = root.getRaw(field.key);
            if (raw instanceof List && collectionType.isAssignableFrom(raw.getClass())) {
                list = (List)raw;
            }
            else {
                deserialiseCollection(list, root, field);
            }
            value = list;
        }
        else if (Set.class.isAssignableFrom(type)) {
            Set set;
            if (Set.class.isAssignableFrom(collectionType)) {
                set = (Set)collectionType.newInstance();
            }
            else if (field.getType().isEnum()) {
                set = EnumSet.noneOf(field.getType());
            }
            else {
                set = (Set)((oldValue != null && Set.class.isAssignableFrom(oldValue.getClass())) ? oldValue.getClass().newInstance() : Sets.newHashSet());
            }
            deserialiseCollection(set, root, field);
            value = set;
        }
        else if (Map.class.isAssignableFrom(type)) {
            Map<Object, Object> map;
            if (Map.class.isAssignableFrom(collectionType)) {
                map = (Map)collectionType.newInstance();
            }
            else {
                final boolean hasConcreteType = oldValue != null && Map.class.isAssignableFrom(oldValue.getClass()) && !oldValue.getClass().isInterface();
                map = (Map<Object, Object>)(hasConcreteType ? oldValue : Maps.newHashMap());
            }
            deserialiseMap(map, root, field);
            value = map;
        }
        else if (float[].class.isAssignableFrom(type)) {
            final List<Float> floats = Lists.newArrayList();
            for (final DataKey sub : root.getRelative(field.key).getIntegerSubKeys()) {
                floats.add((float)sub.getDouble(""));
            }
            value = new float[floats.size()];
            for (int i = 0; i < floats.size(); ++i) {
                ((float[])value)[i] = floats.get(i);
            }
        }
        else if (double[].class.isAssignableFrom(type)) {
            final List<Double> doubles = Lists.newArrayList();
            for (final DataKey sub : root.getRelative(field.key).getIntegerSubKeys()) {
                doubles.add(sub.getDouble(""));
            }
            value = new double[doubles.size()];
            for (int i = 0; i < doubles.size(); ++i) {
                ((double[])value)[i] = doubles.get(i);
            }
        }
        else if (int[].class.isAssignableFrom(type)) {
            final List<Integer> ints = Lists.newArrayList();
            for (final DataKey sub : root.getRelative(field.key).getIntegerSubKeys()) {
                ints.add(sub.getInt(""));
            }
            value = new int[ints.size()];
            for (int i = 0; i < ints.size(); ++i) {
                ((int[])value)[i] = ints.get(i);
            }
        }
        else if (field.key.equals("$key")) {
            value = (Integer.TYPE.isAssignableFrom(type) ? Integer.valueOf(Integer.parseInt(root.name())) : root.name());
        }
        else {
            value = deserialiseValue(field, root.getRelative(field.key));
        }
        if (value == null && field.isRequired()) {
            throw PersistenceLoader.loadException;
        }
        if (type.isPrimitive() || Primitives.isWrapperType((Class)type)) {
            if (value == null) {
                return;
            }
            if (!Primitives.isWrapperType((Class)type)) {
                type = Primitives.wrap((Class)type);
            }
            final Class<?> clazz = value.getClass();
            if (clazz == Integer.class && type != Integer.class && type != Double.class && type != Long.class && type != Float.class) {
                return;
            }
            if (clazz == Float.class && type != Double.class && type != Float.class) {
                return;
            }
            if (clazz == Double.class && type != Double.class) {
                if (type != Float.class) {
                    return;
                }
                value = ((Double)value).floatValue();
            }
            if (clazz == Byte.class && type != Short.class && type != Byte.class && type != Integer.class && type != Double.class && type != Long.class && type != Float.class) {
                return;
            }
            if (clazz == Short.class && type != Short.class && type != Integer.class && type != Double.class && type != Long.class && type != Float.class) {
                return;
            }
            if (clazz == Character.class && type != Character.class && type != Short.class && type != Integer.class && type != Double.class && type != Long.class && type != Float.class) {
                return;
            }
            field.set(instance, value);
        }
        else {
            if (value != null && !type.isAssignableFrom(value.getClass())) {
                if (root.getRelative(field.key).getSubKeys().iterator().hasNext() && field.field.getType() == String.class && field.delegate == null) {
                    field.set(instance, root.getRelative(field.key).name());
                }
                return;
            }
            field.set(instance, value);
        }
    }
    
    private static void deserialiseCollection(final Collection<Object> collection, final DataKey root, final PersistField field) {
        for (final DataKey subKey : root.getRelative(field.key).getSubKeys()) {
            final Object loaded = deserialiseCollectionValue(field, subKey, field.persistAnnotation.valueType());
            if (loaded == null) {
                continue;
            }
            collection.add(loaded);
        }
    }
    
    private static Object deserialiseCollectionValue(final PersistField field, final DataKey subKey, final Class<?> type) {
        final Object deserialised = deserialiseValue(field, subKey);
        if (deserialised == null || type == Object.class) {
            return deserialised;
        }
        Class<?> clazz = deserialised.getClass();
        if (type.isPrimitive() || Primitives.isWrapperType((Class)type)) {
            if (!Primitives.isWrapperType((Class)clazz)) {
                clazz = Primitives.wrap((Class)clazz);
            }
            if (type != clazz) {
                if (type == Long.class) {
                    return ((Number)deserialised).longValue();
                }
                if (type == Byte.class) {
                    return ((Number)deserialised).byteValue();
                }
                if (type == Short.class) {
                    return ((Number)deserialised).shortValue();
                }
                if (type == Float.class) {
                    return ((Number)deserialised).floatValue();
                }
                if (type == Double.class) {
                    return ((Number)deserialised).doubleValue();
                }
                if (type == Integer.class) {
                    return ((Number)deserialised).intValue();
                }
            }
        }
        return deserialised;
    }
    
    private static void deserialiseMap(final Map<Object, Object> map, final DataKey root, final PersistField field) {
        for (final DataKey subKey : root.getRelative(field.key).getSubKeys()) {
            final Object loaded = deserialiseCollectionValue(field, subKey, field.persistAnnotation.valueType());
            if (loaded == null) {
                continue;
            }
            Object key = subKey.name();
            final Class<?> type = field.persistAnnotation.keyType();
            if (type != String.class) {
                if (type.isPrimitive() || Primitives.isWrapperType((Class)type)) {
                    if (type == Long.class) {
                        key = Long.parseLong(String.valueOf(key));
                    }
                    if (type == Byte.class) {
                        key = Byte.parseByte(String.valueOf(key));
                    }
                    if (type == Short.class) {
                        key = Short.parseShort(String.valueOf(key));
                    }
                    if (type == Float.class) {
                        key = Float.parseFloat(String.valueOf(key));
                    }
                    if (type == Double.class) {
                        key = Double.parseDouble(String.valueOf(key));
                    }
                    if (type == Integer.class) {
                        key = Integer.parseInt(String.valueOf(key));
                    }
                }
                else {
                    if (type != UUID.class) {
                        throw new UnsupportedOperationException();
                    }
                    key = UUID.fromString(String.valueOf(key));
                }
            }
            map.put(key, loaded);
        }
    }
    
    private static Object deserialiseValue(final PersistField field, final DataKey root) {
        final Class<?> type = field.field.getType().isEnum() ? field.field.getType() : getGenericType(field.field);
        if (field.delegate == null && type.isEnum()) {
            final Class<? extends Enum> clazz = (Class<? extends Enum>)type;
            final Object obj = root.getRaw("");
            if (obj instanceof String) {
                try {
                    return Enum.valueOf((Class<Object>)clazz, obj.toString());
                }
                catch (final IllegalArgumentException ex) {}
            }
        }
        final Object deserialised = (field.delegate == null) ? root.getRaw("") : field.delegate.create(root);
        return deserialised;
    }
    
    private static void ensureDelegateLoaded(final Class<? extends Persister<?>> delegateClass) {
        if (PersistenceLoader.loadedDelegates.containsKey(delegateClass)) {
            return;
        }
        try {
            final Constructor<? extends Persister<?>> constructor = delegateClass.getConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            PersistenceLoader.loadedDelegates.put(delegateClass, (Persister)constructor.newInstance(new Object[0]));
        }
        catch (final Exception e) {
            e.printStackTrace();
            PersistenceLoader.loadedDelegates.put(delegateClass, null);
        }
    }
    
    private static Persister<?> getDelegate(final Field field, final Class<?> fieldType) {
        final DelegatePersistence delegate = field.getAnnotation(DelegatePersistence.class);
        if (delegate != null) {
            final Persister<?> persister = PersistenceLoader.loadedDelegates.get(delegate.value());
            return (persister == null) ? PersistenceLoader.loadedDelegates.get(PersistenceLoader.persistRedirects.get(fieldType)) : persister;
        }
        if (PersistenceLoader.registries.containsKey(fieldType)) {
            return PersistenceLoader.registries.get(fieldType);
        }
        return PersistenceLoader.loadedDelegates.get(PersistenceLoader.persistRedirects.get(fieldType));
    }
    
    private static PersistField[] getFields(final Class<?> clazz) {
        PersistField[] fields = PersistenceLoader.fieldCache.get(clazz);
        if (fields == null) {
            PersistenceLoader.fieldCache.put(clazz, fields = getFieldsFromClass(clazz));
        }
        return fields;
    }
    
    private static PersistField[] getFieldsFromClass(final Class<?> clazz) {
        final List<Field> toFilter = Lists.newArrayList((Object[])clazz.getDeclaredFields());
        for (Class<?> superClass = clazz.getSuperclass(); superClass != Object.class && superClass != null; superClass = superClass.getSuperclass()) {
            toFilter.addAll(Arrays.asList(superClass.getDeclaredFields()));
        }
        final Iterator<Field> itr = toFilter.iterator();
        while (itr.hasNext()) {
            final Field field = itr.next();
            field.setAccessible(true);
            final Persist persistAnnotation = field.getAnnotation(Persist.class);
            if (persistAnnotation == null) {
                itr.remove();
            }
            else {
                final DelegatePersistence delegate = field.getAnnotation(DelegatePersistence.class);
                if (delegate == null) {
                    continue;
                }
                final Class<? extends Persister<?>> delegateClass = delegate.value();
                ensureDelegateLoaded(delegateClass);
                final Persister<?> in = PersistenceLoader.loadedDelegates.get(delegateClass);
                if (in != null) {
                    continue;
                }
                itr.remove();
            }
        }
        return Collections2.transform((Collection)toFilter, a -> new PersistField(a)).toArray(new PersistField[toFilter.size()]);
    }
    
    private static Class<?> getGenericType(final Field field) {
        if (field.getGenericType() == null || !(field.getGenericType() instanceof ParameterizedType)) {
            return field.getType();
        }
        final Type[] args = ((ParameterizedType)field.getGenericType()).getActualTypeArguments();
        return (Class<?>)((args.length > 0 && args[0] instanceof Class) ? args[0] : field.getType());
    }
    
    public static <T> T load(final Class<? extends T> clazz, final DataKey root) {
        T instance = null;
        try {
            Constructor<?> constructor = PersistenceLoader.constructorCache.get(clazz);
            if (constructor == null) {
                for (final Constructor<?> cons : clazz.getDeclaredConstructors()) {
                    if (cons.getParameterCount() == 0) {
                        cons.setAccessible(true);
                        constructor = cons;
                        PersistenceLoader.constructorCache.put(clazz, constructor);
                        break;
                    }
                }
            }
            instance = (T)constructor.newInstance(new Object[0]);
        }
        catch (final Exception e) {
            Messaging.severe("Error creating instance for " + clazz + " using " + root);
            e.printStackTrace();
        }
        if (instance == null) {
            return null;
        }
        return load(instance, root);
    }
    
    public static <T> T load(final T instance, final DataKey root) {
        final Class<?> clazz = instance.getClass();
        final PersistField[] fields2;
        final PersistField[] fields = fields2 = getFields(clazz);
        for (final PersistField field : fields2) {
            try {
                field.populateDefault(instance);
                deserialise(field, instance, field.get(instance), field.getDataKey(root));
            }
            catch (final Exception e) {
                if (e != PersistenceLoader.loadException) {
                    e.printStackTrace();
                }
                return null;
            }
        }
        if (instance instanceof Persistable) {
            ((Persistable)instance).load(root);
        }
        return instance;
    }
    
    public static void registerPersistDelegate(final Class<?> clazz, final Class<? extends Persister<?>> delegateClass) {
        PersistenceLoader.persistRedirects.put(clazz, delegateClass);
        ensureDelegateLoaded(delegateClass);
    }
    
    public static void save(final Object instance, final DataKey root) {
        final Class<?> clazz = instance.getClass();
        final PersistField[] fields2;
        final PersistField[] fields = fields2 = getFields(clazz);
        for (final PersistField field : fields2) {
            serialise(field, field.get(instance), field.getDataKey(root));
        }
        if (instance instanceof Persistable) {
            ((Persistable)instance).save(root);
        }
    }
    
    private static void serialise(final PersistField field, final Object fieldValue, final DataKey root) {
        if (fieldValue == null) {
            return;
        }
        if (Collection.class.isAssignableFrom(field.getType())) {
            final Collection<?> collection = (Collection<?>)fieldValue;
            root.removeKey(field.key);
            int i = 0;
            for (final Object object : collection) {
                final String key = createRelativeKey(field.key, i);
                serialiseValue(field, root.getRelative(key), object);
                ++i;
            }
        }
        else if (Map.class.isAssignableFrom(field.getType())) {
            final Map<Object, Object> map = (Map<Object, Object>)fieldValue;
            root.removeKey(field.key);
            for (final Map.Entry<Object, Object> entry : map.entrySet()) {
                final String key2 = createRelativeKey(field.key, String.valueOf(entry.getKey()));
                serialiseValue(field, root.getRelative(key2), entry.getValue());
            }
        }
        else if (float[].class.isAssignableFrom(field.getType())) {
            final float[] floats = (float[])fieldValue;
            root.removeKey(field.key);
            for (int i = 0; i < floats.length; ++i) {
                final String key3 = createRelativeKey(field.key, i);
                serialiseValue(field, root.getRelative(key3), floats[i]);
            }
        }
        else if (double[].class.isAssignableFrom(field.getType())) {
            final double[] doubles = (double[])fieldValue;
            root.removeKey(field.key);
            for (int i = 0; i < doubles.length; ++i) {
                final String key3 = createRelativeKey(field.key, i);
                serialiseValue(field, root.getRelative(key3), doubles[i]);
            }
        }
        else if (int[].class.isAssignableFrom(field.getType())) {
            final int[] ints = (int[])fieldValue;
            root.removeKey(field.key);
            for (int i = 0; i < ints.length; ++i) {
                final String key3 = createRelativeKey(field.key, i);
                serialiseValue(field, root.getRelative(key3), ints[i]);
            }
        }
        else {
            if (field.key.equals("$key")) {
                return;
            }
            serialiseValue(field, root.getRelative(field.key), fieldValue);
        }
    }
    
    private static void serialiseValue(final PersistField field, final DataKey root, final Object value) {
        if (field.isDefault(value)) {
            root.removeKey("");
            return;
        }
        if (field.delegate != null) {
            field.delegate.save(value, root);
        }
        else if (value instanceof Enum) {
            root.setRaw("", ((Enum)value).name());
        }
        else {
            if (root.getSubKeys().iterator().hasNext() && !(value instanceof Collection)) {
                return;
            }
            root.setRaw("", value);
        }
    }
    
    static {
        PersistenceLoader.constructorCache = new WeakHashMap<Class<?>, Constructor<?>>();
        fieldCache = new WeakHashMap<Class<?>, PersistField[]>();
        loadedDelegates = new WeakHashMap<Class<? extends Persister<?>>, Persister<?>>();
        loadException = new Exception() {
            private static final long serialVersionUID = -4245839150826112365L;
            
            public void fillInStackTrace(final StackTraceElement[] elements) {
            }
        };
        persistRedirects = new WeakHashMap<Class<?>, Class<? extends Persister<?>>>();
        registries = new WeakHashMap<Class<?>, PersisterRegistry<?>>();
        registerPersistDelegate(Location.class, LocationPersister.class);
        registerPersistDelegate(ItemStack.class, ItemStackPersister.class);
        registerPersistDelegate(EulerAngle.class, EulerAnglePersister.class);
        registerPersistDelegate(UUID.class, UUIDPersister.class);
    }
    
    private static class PersistenceLoaderPersister implements Persister<Object>
    {
        private final Class<?> clazz;
        
        private PersistenceLoaderPersister(final Class<?> clazz) {
            this.clazz = clazz;
        }
        
        @Override
        public Object create(final DataKey root) {
            return PersistenceLoader.load(this.clazz, root);
        }
        
        @Override
        public void save(final Object instance, final DataKey root) {
            PersistenceLoader.save(instance, root);
        }
    }
    
    private static class PersistField
    {
        private boolean checkedForDefault;
        private Object defaultValue;
        private final Persister<?> delegate;
        private final Field field;
        private final String key;
        private final Persist persistAnnotation;
        private static final Object NULL;
        
        private PersistField(final Field field) {
            this.field = field;
            this.persistAnnotation = field.getAnnotation(Persist.class);
            this.key = (this.persistAnnotation.value().equals("UNINITIALISED") ? field.getName() : this.persistAnnotation.value());
            Class<?> fieldType = field.getType();
            if (field.getGenericType() instanceof ParameterizedType) {
                final int index = Map.class.isAssignableFrom(field.getType()) ? 1 : 0;
                fieldType = (Class)((ParameterizedType)field.getGenericType()).getActualTypeArguments()[index];
            }
            if (this.persistAnnotation.valueType() != Object.class) {
                fieldType = this.persistAnnotation.valueType();
            }
            this.delegate = (this.persistAnnotation.reify() ? new PersistenceLoaderPersister((Class)fieldType) : getDelegate(field, fieldType));
        }
        
        public <T> T get(final Object instance) {
            try {
                return (T)this.field.get(instance);
            }
            catch (final Exception e) {
                e.printStackTrace();
                return (T)PersistField.NULL;
            }
        }
        
        public Class<?> getCollectionType() {
            return this.persistAnnotation.collectionType();
        }
        
        public DataKey getDataKey(final DataKey root) {
            if (!this.persistAnnotation.namespace().isEmpty()) {
                return root.getFromRoot("global." + this.persistAnnotation.namespace());
            }
            return root;
        }
        
        public Class<?> getType() {
            return this.field.getType();
        }
        
        public boolean isDefault(final Object value) {
            return false;
        }
        
        public boolean isRequired() {
            return this.persistAnnotation.required();
        }
        
        public void populateDefault(final Object instance) {
            if (this.checkedForDefault) {
                return;
            }
            try {
                this.defaultValue = this.field.get(instance);
                this.checkedForDefault = true;
                if (this.defaultValue != null && !this.defaultValue.getClass().isPrimitive() && !(this.defaultValue instanceof Number) && !(this.defaultValue instanceof Enum) && !(this.defaultValue instanceof Boolean) && !(this.defaultValue instanceof String)) {
                    this.defaultValue = null;
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        
        public void set(final Object instance, final Object value) {
            try {
                this.field.set(instance, value);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        
        static {
            NULL = new Object();
        }
    }
}
