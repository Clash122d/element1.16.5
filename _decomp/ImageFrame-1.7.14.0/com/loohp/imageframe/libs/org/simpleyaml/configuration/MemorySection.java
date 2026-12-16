// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration;

import java.util.ArrayList;
import com.loohp.imageframe.libs.org.simpleyaml.utils.NumberConversions;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.List;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.serialization.ConfigurationSerializable;
import java.util.regex.Matcher;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import com.loohp.imageframe.libs.org.simpleyaml.utils.Validate;
import java.util.LinkedHashMap;
import java.util.Map;

public class MemorySection implements ConfigurationSection
{
    protected final Map<String, Object> map;
    private final Configuration root;
    private final ConfigurationSection parent;
    private final String path;
    private final String fullPath;
    
    protected MemorySection() {
        this.map = new LinkedHashMap<String, Object>();
        if (!(this instanceof Configuration)) {
            throw new IllegalStateException("Cannot construct a root MemorySection when not a Configuration");
        }
        this.path = "";
        this.fullPath = "";
        this.parent = null;
        this.root = (Configuration)this;
    }
    
    protected MemorySection(final ConfigurationSection parent, final String path) {
        this.map = new LinkedHashMap<String, Object>();
        Validate.notNull(parent, "Parent cannot be null");
        Validate.notNull(path, "Path cannot be null");
        this.path = path;
        this.parent = parent;
        Validate.notNull(this.root = parent.getRoot(), "Path cannot be orphaned");
        this.fullPath = createPath(parent, path);
    }
    
    public static String createPath(final ConfigurationSection section, final String key) {
        return createPath(section, key, (section == null) ? null : section.getRoot());
    }
    
    public static String createPath(final ConfigurationSection section, final String key, final ConfigurationSection relativeTo) {
        Validate.notNull(section, "Cannot create path without a section");
        final Configuration root = section.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot create path without a root");
        }
        final char separator = root.options().pathSeparator();
        final StringBuilder builder = new StringBuilder();
        for (ConfigurationSection parent = section; parent != null && parent != relativeTo; parent = parent.getParent()) {
            if (builder.length() > 0) {
                builder.insert(0, separator);
            }
            builder.insert(0, parent.getName());
        }
        if (key != null && key.length() > 0) {
            if (builder.length() > 0) {
                builder.append(separator);
            }
            builder.append(key);
        }
        return builder.toString();
    }
    
    @Override
    public Set<String> getKeys(final boolean deep) {
        final Set<String> result = new LinkedHashSet<String>();
        final Configuration root = this.getRoot();
        if (root != null && root.options().copyDefaults()) {
            final ConfigurationSection defaults = this.getDefaultSection();
            if (defaults != null) {
                result.addAll(defaults.getKeys(deep));
            }
        }
        this.mapChildrenKeys(result, this, deep);
        return result;
    }
    
    @Override
    public Map<String, Object> getValues(final boolean deep) {
        final Map<String, Object> result = new LinkedHashMap<String, Object>();
        final Configuration root = this.getRoot();
        if (root != null && root.options().copyDefaults()) {
            final ConfigurationSection defaults = this.getDefaultSection();
            if (defaults != null) {
                result.putAll(defaults.getValues(deep));
            }
        }
        this.mapChildrenValues(result, this, deep);
        return result;
    }
    
    @Override
    public Map<String, Object> getMapValues(final boolean deep) {
        return this.getValues(deep).entrySet().stream().map(entry -> {
            final String key = entry.getKey();
            final Object value = entry.getValue();
            if (value instanceof ConfigurationSection) {
                return new AbstractMap.SimpleEntry(key, ((ConfigurationSection)value).getMapValues(deep));
            }
            else {
                return new AbstractMap.SimpleEntry(key, value);
            }
        }).collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue));
    }
    
    @Override
    public boolean contains(final String path) {
        return this.get(path) != null;
    }
    
    @Override
    public boolean isSet(final String path) {
        final Configuration root = this.getRoot();
        if (root == null) {
            return false;
        }
        if (root.options().copyDefaults()) {
            return this.contains(path);
        }
        return this.get(path, null) != null;
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    @Override
    public String getCurrentPath() {
        return this.fullPath;
    }
    
    @Override
    public String getName() {
        return this.path;
    }
    
    @Override
    public Configuration getRoot() {
        return this.root;
    }
    
    @Override
    public ConfigurationSection getParent() {
        return this.parent;
    }
    
    @Override
    public Object get(final String path) {
        return this.get(path, this.getDefault(path));
    }
    
    @Override
    public Object get(final String path, final Object def) {
        Validate.notNull(path, "Path cannot be null");
        if (path.length() == 0) {
            return this;
        }
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot access section without a root");
        }
        final char separator = root.options().pathSeparator();
        int i1 = -1;
        Object section = this;
        int i2;
        while ((i1 = StringUtils.firstSeparatorIndex(path, separator, i2 = i1 + 1)) != -1) {
            final String node = path.substring(i2, i1);
            section = this.getSection(section, node);
            if (section == null) {
                return def;
            }
        }
        final String key = path.substring(i2);
        return this.getObject(section, key, def);
    }
    
    @Override
    public void set(final String path, final Object value) {
        Validate.notNull(path, "Path cannot be null");
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot use section without a root");
        }
        final char separator = root.options().pathSeparator();
        int i1 = -1;
        Object section = this;
        int i2;
        while ((i1 = StringUtils.firstSeparatorIndex(path, separator, i2 = i1 + 1)) != -1) {
            final String node = path.substring(i2, i1);
            final Object subSection = this.getSection(section, node);
            if (subSection == null) {
                if (!(section instanceof ConfigurationSection)) {
                    return;
                }
                section = ((ConfigurationSection)section).createSection(node);
            }
            else {
                section = subSection;
            }
        }
        final String key = path.substring(i2);
        this.setObject(section, key, value);
    }
    
    @Override
    public ConfigurationSection createSection(final String path) {
        Validate.notEmpty(path, "Cannot create section at empty path");
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot create section without a root");
        }
        final char separator = root.options().pathSeparator();
        int i1 = -1;
        Object section = this;
        int i2;
        while ((i1 = StringUtils.firstSeparatorIndex(path, separator, i2 = i1 + 1)) != -1) {
            final String node = path.substring(i2, i1);
            final Object subSection = this.getSection(section, node);
            if (subSection == null) {
                if (!(section instanceof ConfigurationSection)) {
                    return null;
                }
                section = ((ConfigurationSection)section).createSection(node);
            }
            else {
                section = subSection;
            }
        }
        final String key = path.substring(i2);
        if (section == this) {
            final ConfigurationSection result = new MemorySection(this, key);
            this.map.put(key, result);
            return result;
        }
        if (section instanceof ConfigurationSection) {
            return ((ConfigurationSection)section).createSection(key);
        }
        return null;
    }
    
    private Object getObject(final Object section, final String node, final Object def) {
        final Matcher listIndex = StringUtils.LIST_INDEX.matcher(node);
        if (!listIndex.matches()) {
            return this.getObjectRaw(section, node, def);
        }
        final Object object = findIndexed(section, listIndex.group(1), Integer.parseInt(listIndex.group(2)));
        return (object != null) ? object : def;
    }
    
    private Object getObjectRaw(Object section, final String node, final Object def) {
        if (section == this) {
            section = this.map;
        }
        if (section instanceof ConfigurationSection) {
            return ((ConfigurationSection)section).get(node, def);
        }
        if (section instanceof ConfigurationSerializable) {
            section = ((ConfigurationSerializable)section).serialize();
        }
        if (section instanceof Map) {
            return ((Map)section).getOrDefault(node, def);
        }
        return def;
    }
    
    private <K, V> void setObject(final Object section, final K node, final V value) {
        final Matcher listIndex = StringUtils.LIST_INDEX.matcher((CharSequence)node);
        if (!listIndex.matches()) {
            this.setObjectRaw(section, (Object)node, (Object)value);
        }
        else {
            Object it = null;
            final String iterableNode = listIndex.group(1);
            if (iterableNode != null && !iterableNode.isEmpty()) {
                it = find(section, iterableNode);
            }
            if (it instanceof MemorySection) {
                it = ((MemorySection)section).map;
            }
            else if (it instanceof ConfigurationSection) {
                it = ((ConfigurationSection)section).getValues(false);
            }
            if (it != null) {
                int index = Integer.parseInt(listIndex.group(2));
                if (it instanceof Map) {
                    final int len = ((Map)it).size();
                    index = asListIndex(index, len);
                    if (index >= 0 && index < len) {
                        K key = null;
                        final Iterator<K> iterator = ((Map)it).keySet().iterator();
                        int j = -1;
                        while (iterator.hasNext() && ++j <= index) {
                            key = iterator.next();
                        }
                        this.setObjectRaw(section, (Object)key, (Object)value);
                    }
                }
                else if (it instanceof List) {
                    final List<V> list = (List<V>)it;
                    final int len2 = list.size();
                    if (value == null && index == -1 && !list.isEmpty()) {
                        list.remove(len2 - 1);
                    }
                    else if (value != null && (index == -1 || index == len2)) {
                        list.add(value);
                    }
                    else {
                        index = asListIndex(index, len2);
                        if (index >= 0 && index < len2) {
                            if (value == null) {
                                list.remove(index);
                            }
                            else {
                                list.set(index, value);
                            }
                        }
                    }
                }
                else if (it instanceof Collection && value != null) {
                    final Collection<V> collection = (Collection<V>)it;
                    final int len2 = collection.size();
                    if (index == -1 || index == 0 || index == len2) {
                        ((Collection)it).add(value);
                    }
                }
            }
        }
    }
    
    private <K, V> void setObjectRaw(Object section, final K key, final V value) {
        if (key != null) {
            if (section == this) {
                section = this.map;
            }
            if (section instanceof ConfigurationSection) {
                ((ConfigurationSection)section).set(String.valueOf(key), value);
            }
            else if (section instanceof Map) {
                if (value == null) {
                    ((Map)section).remove(key);
                }
                else {
                    ((Map)section).put(key, value);
                }
            }
        }
    }
    
    private Object getSection(final Object parent, final String node) {
        final Matcher listIndex = StringUtils.LIST_INDEX.matcher(node);
        if (!listIndex.matches()) {
            return findSection(parent, node);
        }
        final Object section = findIndexed(parent, listIndex.group(1), Integer.parseInt(listIndex.group(2)));
        return isSection(section) ? section : null;
    }
    
    private static boolean isSection(final Object section) {
        return section instanceof ConfigurationSection || section instanceof ConfigurationSerializable || section instanceof Map;
    }
    
    private static Object findSection(Object section, final String node) {
        if (section instanceof ConfigurationSection) {
            final ConfigurationSection configurationSection = (ConfigurationSection)section;
            section = configurationSection.get(node, null);
            if (section == null && configurationSection instanceof MemorySection) {
                section = ((MemorySection)configurationSection).getDefault(node);
                if (section instanceof ConfigurationSection) {
                    section = configurationSection.createSection(node);
                }
            }
        }
        else if (section instanceof Map) {
            section = ((Map)section).get(node);
        }
        return isSection(section) ? section : null;
    }
    
    private static Object find(final Object section, final String node) {
        Object it = null;
        if (section instanceof ConfigurationSection) {
            final ConfigurationSection configurationSection = (ConfigurationSection)section;
            it = configurationSection.get(node, null);
            if (it == null && configurationSection instanceof MemorySection) {
                it = ((MemorySection)configurationSection).getDefault(node);
            }
        }
        else if (section instanceof Map) {
            it = ((Map)section).get(node);
        }
        return it;
    }
    
    private static Iterable<?> getIterable(Object section, final String node) {
        if (node != null && !node.isEmpty()) {
            section = find(section, node);
        }
        if (section instanceof ConfigurationSection) {
            section = ((ConfigurationSection)section).getValues(false).values();
        }
        return (section instanceof Iterable) ? ((Iterable)section) : null;
    }
    
    private static Object findIndexed(final Object section, final String iterableNode, final int index) {
        return getIndexed(getIterable(section, iterableNode), index);
    }
    
    private static Object getIndexed(final Iterable<?> iterable, int index) {
        if (iterable == null) {
            return null;
        }
        if (iterable instanceof Collection) {
            final int len = ((Collection)iterable).size();
            index = asListIndex(index, len);
            if (index < 0 || index >= len) {
                return null;
            }
        }
        if (iterable instanceof List) {
            return ((List)iterable).get(index);
        }
        Object value = null;
        final Iterator<?> it = iterable.iterator();
        if (index >= 0) {
            int i = -1;
            while (it.hasNext()) {
                value = it.next();
                if (++i == index) {
                    break;
                }
            }
            if (i != index) {
                return null;
            }
        }
        else {
            final LinkedList<Object> window = new LinkedList<Object>();
            final int windowSize = -index;
            int filled = 0;
            while (it.hasNext()) {
                window.add(it.next());
                if (filled == windowSize) {
                    window.removeFirst();
                }
                else {
                    ++filled;
                }
            }
            if (filled < windowSize) {
                return null;
            }
            value = window.getFirst();
        }
        return value;
    }
    
    private static int asListIndex(final int i, final int size) {
        if (i < 0) {
            return size + i;
        }
        return i;
    }
    
    @Override
    public String getString(final String path) {
        final Object def = this.getDefault(path);
        return this.getString(path, (def != null) ? def.toString() : null);
    }
    
    @Override
    public String getString(final String path, final String def) {
        final Object val = this.get(path, def);
        return (val != null) ? val.toString() : def;
    }
    
    @Override
    public boolean isString(final String path) {
        final Object val = this.get(path);
        return val instanceof String;
    }
    
    @Override
    public int getInt(final String path) {
        final Object def = this.getDefault(path);
        return this.getInt(path, (def instanceof Number) ? NumberConversions.toInt(def) : 0);
    }
    
    @Override
    public int getInt(final String path, final int def) {
        final Object val = this.get(path, def);
        return (val instanceof Number) ? NumberConversions.toInt(val) : def;
    }
    
    @Override
    public boolean isInt(final String path) {
        final Object val = this.get(path);
        return val instanceof Integer;
    }
    
    @Override
    public boolean getBoolean(final String path) {
        final Object def = this.getDefault(path);
        return this.getBoolean(path, def instanceof Boolean && (boolean)def);
    }
    
    @Override
    public boolean getBoolean(final String path, final boolean def) {
        final Object val = this.get(path, def);
        return (boolean)((val instanceof Boolean) ? val : def);
    }
    
    @Override
    public boolean isBoolean(final String path) {
        final Object val = this.get(path);
        return val instanceof Boolean;
    }
    
    @Override
    public double getDouble(final String path) {
        final Object def = this.getDefault(path);
        return this.getDouble(path, (def instanceof Number) ? NumberConversions.toDouble(def) : 0.0);
    }
    
    @Override
    public double getDouble(final String path, final double def) {
        final Object val = this.get(path, def);
        return (val instanceof Number) ? NumberConversions.toDouble(val) : def;
    }
    
    @Override
    public boolean isDouble(final String path) {
        final Object val = this.get(path);
        return val instanceof Double;
    }
    
    @Override
    public long getLong(final String path) {
        final Object def = this.getDefault(path);
        return this.getLong(path, (def instanceof Number) ? NumberConversions.toLong(def) : 0L);
    }
    
    @Override
    public long getLong(final String path, final long def) {
        final Object val = this.get(path, def);
        return (val instanceof Number) ? NumberConversions.toLong(val) : def;
    }
    
    @Override
    public boolean isLong(final String path) {
        final Object val = this.get(path);
        return val instanceof Long;
    }
    
    @Override
    public List<?> getList(final String path) {
        final Object def = this.getDefault(path);
        return this.getList(path, (def instanceof List) ? ((List)def) : null);
    }
    
    @Override
    public boolean isList(final String path) {
        final Object val = this.get(path);
        return val instanceof List;
    }
    
    @Override
    public List<String> getStringList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<String>(0);
        }
        final List<String> result = new ArrayList<String>();
        for (final Object object : list) {
            if (object instanceof String || this.isPrimitiveWrapper(object)) {
                result.add(String.valueOf(object));
            }
        }
        return result;
    }
    
    @Override
    public List<Integer> getIntegerList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Integer>(0);
        }
        final List<Integer> result = new ArrayList<Integer>();
        for (final Object object : list) {
            if (object instanceof Integer) {
                result.add((Integer)object);
            }
            else if (object instanceof String) {
                try {
                    result.add(Integer.valueOf((String)object));
                }
                catch (final Exception ex) {}
            }
            else if (object instanceof Character) {
                result.add((int)(char)object);
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add(((Number)object).intValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Boolean> getBooleanList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Boolean>(0);
        }
        final List<Boolean> result = new ArrayList<Boolean>();
        for (final Object object : list) {
            if (object instanceof Boolean) {
                result.add((Boolean)object);
            }
            else {
                if (!(object instanceof String)) {
                    continue;
                }
                if (Boolean.TRUE.toString().equals(object)) {
                    result.add(true);
                }
                else {
                    if (!Boolean.FALSE.toString().equals(object)) {
                        continue;
                    }
                    result.add(false);
                }
            }
        }
        return result;
    }
    
    @Override
    public List<Double> getDoubleList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Double>(0);
        }
        final List<Double> result = new ArrayList<Double>();
        for (final Object object : list) {
            if (object instanceof Double) {
                result.add((Double)object);
            }
            else if (object instanceof String) {
                try {
                    result.add(Double.valueOf((String)object));
                }
                catch (final Exception ex) {}
            }
            else if (object instanceof Character) {
                result.add((double)(char)object);
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add(((Number)object).doubleValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Float> getFloatList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Float>(0);
        }
        final List<Float> result = new ArrayList<Float>();
        for (final Object object : list) {
            if (object instanceof Float) {
                result.add((Float)object);
            }
            else if (object instanceof String) {
                try {
                    result.add(Float.valueOf((String)object));
                }
                catch (final Exception ex) {}
            }
            else if (object instanceof Character) {
                result.add((float)(char)object);
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add(((Number)object).floatValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Long> getLongList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Long>(0);
        }
        final List<Long> result = new ArrayList<Long>();
        for (final Object object : list) {
            if (object instanceof Long) {
                result.add((Long)object);
            }
            else if (object instanceof String) {
                try {
                    result.add(Long.valueOf((String)object));
                }
                catch (final Exception ex) {}
            }
            else if (object instanceof Character) {
                result.add((long)(char)object);
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add(((Number)object).longValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Byte> getByteList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Byte>(0);
        }
        final List<Byte> result = new ArrayList<Byte>();
        for (final Object object : list) {
            if (object instanceof Byte) {
                result.add((Byte)object);
            }
            else if (object instanceof String) {
                try {
                    result.add(Byte.valueOf((String)object));
                }
                catch (final Exception ex) {}
            }
            else if (object instanceof Character) {
                result.add((byte)(char)object);
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add(((Number)object).byteValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Character> getCharacterList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Character>(0);
        }
        final List<Character> result = new ArrayList<Character>();
        for (final Object object : list) {
            if (object instanceof Character) {
                result.add((Character)object);
            }
            else if (object instanceof String) {
                final String str = (String)object;
                if (str.length() != 1) {
                    continue;
                }
                result.add(str.charAt(0));
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add((char)((Number)object).intValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Short> getShortList(final String path) {
        final List<?> list = this.getList(path);
        if (list == null) {
            return new ArrayList<Short>(0);
        }
        final List<Short> result = new ArrayList<Short>();
        for (final Object object : list) {
            if (object instanceof Short) {
                result.add((Short)object);
            }
            else if (object instanceof String) {
                try {
                    result.add(Short.valueOf((String)object));
                }
                catch (final Exception ex) {}
            }
            else if (object instanceof Character) {
                result.add((short)(char)object);
            }
            else {
                if (!(object instanceof Number)) {
                    continue;
                }
                result.add(((Number)object).shortValue());
            }
        }
        return result;
    }
    
    @Override
    public List<Map<?, ?>> getMapList(final String path) {
        final List<?> list = this.getList(path);
        final List<Map<?, ?>> result = new ArrayList<Map<?, ?>>();
        if (list == null) {
            return result;
        }
        for (final Object object : list) {
            if (object instanceof Map) {
                result.add((Map)object);
            }
        }
        return result;
    }
    
    @Override
    public ConfigurationSection getConfigurationSection(final String path) {
        Object val = this.get(path, null);
        if (val != null) {
            return (val instanceof ConfigurationSection) ? ((ConfigurationSection)val) : null;
        }
        val = this.get(path, this.getDefault(path));
        return (val instanceof ConfigurationSection) ? this.createSection(path) : null;
    }
    
    @Override
    public boolean isConfigurationSection(final String path) {
        final Object val = this.get(path);
        return val instanceof ConfigurationSection;
    }
    
    @Override
    public ConfigurationSection getDefaultSection() {
        final Configuration root = this.getRoot();
        final Configuration defaults = (root == null) ? null : root.getDefaults();
        if (defaults != null && defaults.isConfigurationSection(this.getCurrentPath())) {
            return defaults.getConfigurationSection(this.getCurrentPath());
        }
        return null;
    }
    
    @Override
    public void addDefault(final String path, final Object value) {
        Validate.notNull(path, "Path cannot be null");
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot add default without root");
        }
        if (root == this) {
            throw new UnsupportedOperationException("Unsupported addDefault(String, Object) implementation");
        }
        root.addDefault(createPath(this, path), value);
    }
    
    @Override
    public ConfigurationSection createSection(final String path, final Map<?, ?> map) {
        final ConfigurationSection section = this.createSection(path);
        for (final Map.Entry<?, ?> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                section.createSection(entry.getKey().toString(), (Map<?, ?>)entry.getValue());
            }
            else {
                section.set(entry.getKey().toString(), entry.getValue());
            }
        }
        return section;
    }
    
    @Override
    public List<?> getList(final String path, final List<?> def) {
        final Object val = this.get(path, def);
        return (List<?>)((val instanceof List) ? val : def);
    }
    
    @Override
    public String toString() {
        final Configuration root = this.getRoot();
        return this.getClass().getSimpleName() + "[path='" + this.getCurrentPath() + "', root='" + ((root == null) ? null : root.getClass().getSimpleName()) + "']";
    }
    
    protected boolean isPrimitiveWrapper(final Object input) {
        return input instanceof Integer || input instanceof Boolean || input instanceof Character || input instanceof Byte || input instanceof Short || input instanceof Double || input instanceof Long || input instanceof Float;
    }
    
    protected Object getDefault(final String path) {
        Validate.notNull(path, "Path cannot be null");
        final Configuration root = this.getRoot();
        final Configuration defaults = (root == null) ? null : root.getDefaults();
        return (defaults == null) ? null : defaults.get(createPath(this, path));
    }
    
    protected void mapChildrenKeys(final Set<String> output, final ConfigurationSection section, final boolean deep) {
        if (section instanceof MemorySection) {
            final MemorySection sec = (MemorySection)section;
            for (final Map.Entry<String, Object> entry : sec.map.entrySet()) {
                output.add(createPath(section, entry.getKey(), this));
                if (deep && entry.getValue() instanceof ConfigurationSection) {
                    final ConfigurationSection subsection = entry.getValue();
                    this.mapChildrenKeys(output, subsection, deep);
                }
            }
        }
        else {
            final Set<String> keys = section.getKeys(deep);
            for (final String key : keys) {
                output.add(createPath(section, key, this));
            }
        }
    }
    
    protected void mapChildrenValues(final Map<String, Object> output, final ConfigurationSection section, final boolean deep) {
        if (section instanceof MemorySection) {
            final MemorySection sec = (MemorySection)section;
            for (final Map.Entry<String, Object> entry : sec.map.entrySet()) {
                output.put(createPath(section, entry.getKey(), this), entry.getValue());
                if (deep && entry.getValue() instanceof ConfigurationSection) {
                    this.mapChildrenValues(output, entry.getValue(), true);
                }
            }
        }
        else {
            final Map<String, Object> values = section.getValues(deep);
            for (final Map.Entry<String, Object> entry : values.entrySet()) {
                output.put(createPath(section, entry.getKey(), this), entry.getValue());
            }
        }
    }
}
