// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.List;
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
        if (parent == null) {
            throw new NullPointerException("Parent may not be null");
        }
        if (path == null) {
            throw new NullPointerException("Path may not be null");
        }
        this.path = path;
        this.parent = parent;
        this.root = parent.getRoot();
        if (this.root == null) {
            throw new NullPointerException("Path may not be orphaned");
        }
        this.fullPath = createPath(parent, path);
    }
    
    public static double toDouble(final Object obj, final double def) {
        if (obj instanceof final Number n) {
            return n.doubleValue();
        }
        if (obj instanceof final String s) {
            try {
                return Double.parseDouble(s);
            }
            catch (final NumberFormatException ex) {
                return def;
            }
        }
        if (obj instanceof List) {
            final List<?> val = (List<?>)obj;
            if (!val.isEmpty()) {
                return toDouble(val.get(0), def);
            }
        }
        return def;
    }
    
    public static int toInt(final Object obj, final int def) {
        if (obj instanceof final Number n) {
            return n.intValue();
        }
        if (obj instanceof final String s) {
            try {
                return Integer.parseInt(s);
            }
            catch (final NumberFormatException ex) {
                return def;
            }
        }
        if (obj instanceof List) {
            final List<?> val = (List<?>)obj;
            if (!val.isEmpty()) {
                return toInt(val.get(0), def);
            }
        }
        return def;
    }
    
    public static long toLong(final Object obj, final long def) {
        if (obj instanceof final Number n) {
            return n.longValue();
        }
        if (obj instanceof final String s) {
            try {
                return Long.parseLong(s);
            }
            catch (final NumberFormatException ex) {
                return def;
            }
        }
        if (obj instanceof List) {
            final List<?> val = (List<?>)obj;
            if (!val.isEmpty()) {
                return toLong(val.get(0), def);
            }
        }
        return def;
    }
    
    public static String createPath(final ConfigurationSection section, final String key) {
        return createPath(section, key, (section == null) ? null : section.getRoot());
    }
    
    public static String createPath(final ConfigurationSection section, final String key, final ConfigurationSection relativeTo) {
        if (section == null) {
            throw new NullPointerException("Cannot create path without a section");
        }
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
        if (key != null && !key.isEmpty()) {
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
    public void addDefault(final String path, final Object value) {
        if (path == null) {
            throw new NullPointerException("Path cannot be null");
        }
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
    public ConfigurationSection getDefaultSection() {
        final Configuration root = this.getRoot();
        final Configuration defaults = (root == null) ? null : root.getDefaults();
        if (defaults != null && defaults.isConfigurationSection(this.getCurrentPath())) {
            return defaults.getConfigurationSection(this.getCurrentPath());
        }
        return null;
    }
    
    @Override
    public void set(final String path, final Object value) {
        if (path == null) {
            throw new NullPointerException("Cannot set to an empty path");
        }
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot use section without a root");
        }
        final char separator = root.options().pathSeparator();
        int i1 = -1;
        ConfigurationSection section = this;
        int i2;
        while ((i1 = path.indexOf(separator, i2 = i1 + 1)) != -1) {
            final String node = path.substring(i2, i1);
            final ConfigurationSection subSection = section.getConfigurationSection(node);
            if (subSection == null) {
                section = section.createSection(node);
            }
            else {
                section = subSection;
            }
        }
        final String key = path.substring(i2);
        if (section == this) {
            if (value == null) {
                this.map.remove(key);
            }
            else {
                this.map.put(key, value);
            }
        }
        else {
            section.set(key, value);
        }
    }
    
    @Override
    public Object get(final String path) {
        return this.get(path, this.getDefault(path));
    }
    
    @Override
    public Object get(final String path, final Object def) {
        if (path == null) {
            throw new NullPointerException("Path cannot be null");
        }
        if (path.isEmpty()) {
            return this;
        }
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot access section without a root");
        }
        final char separator = root.options().pathSeparator();
        int i1 = -1;
        ConfigurationSection section = this;
        int i2;
        while ((i1 = path.indexOf(separator, i2 = i1 + 1)) != -1) {
            section = section.getConfigurationSection(path.substring(i2, i1));
            if (section == null) {
                return def;
            }
        }
        final String key = path.substring(i2);
        if (section != this) {
            return section.get(key, def);
        }
        final Object result = this.map.get(key);
        if (result == null) {
            return def;
        }
        return result;
    }
    
    @Override
    public ConfigurationSection createSection(final String path) {
        if (path == null) {
            throw new NullPointerException("Cannot create section at empty path");
        }
        final Configuration root = this.getRoot();
        if (root == null) {
            throw new IllegalStateException("Cannot create section without a root");
        }
        final char separator = root.options().pathSeparator();
        int i1 = -1;
        ConfigurationSection section = this;
        int i2;
        while ((i1 = path.indexOf(separator, i2 = i1 + 1)) != -1) {
            final String node = path.substring(i2, i1);
            final ConfigurationSection subSection = section.getConfigurationSection(node);
            if (subSection == null) {
                section = section.createSection(node);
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
        return section.createSection(key);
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
    public String getString(final String path) {
        final Object def = this.getDefault(path);
        return this.getString(path, (def != null) ? def.toString() : null);
    }
    
    @Override
    public String getString(final String path, final String def) {
        final Object val = this.get(path, def);
        if (val != null) {
            return val.toString();
        }
        return def;
    }
    
    @Override
    public boolean isString(final String path) {
        final Object val = this.get(path);
        return val instanceof String;
    }
    
    @Override
    public int getInt(final String path) {
        final Object def = this.getDefault(path);
        return this.getInt(path, toInt(def, 0));
    }
    
    @Override
    public int getInt(final String path, final int def) {
        final Object val = this.get(path, def);
        return toInt(val, def);
    }
    
    @Override
    public boolean isInt(final String path) {
        final Object val = this.get(path);
        return val instanceof Integer;
    }
    
    @Override
    public boolean getBoolean(final String path) {
        final Object def = this.getDefault(path);
        if (def instanceof Boolean) {
            return this.getBoolean(path, (boolean)def);
        }
        return this.getBoolean(path, false);
    }
    
    @Override
    public boolean getBoolean(final String path, final boolean def) {
        final Object val = this.get(path, def);
        if (val instanceof Boolean) {
            return (boolean)val;
        }
        return def;
    }
    
    @Override
    public boolean isBoolean(final String path) {
        final Object val = this.get(path);
        return val instanceof Boolean;
    }
    
    @Override
    public double getDouble(final String path) {
        final Object def = this.getDefault(path);
        return this.getDouble(path, toDouble(def, 0.0));
    }
    
    @Override
    public double getDouble(final String path, final double def) {
        final Object val = this.get(path, def);
        return toDouble(val, def);
    }
    
    @Override
    public boolean isDouble(final String path) {
        final Object val = this.get(path);
        return val instanceof Double;
    }
    
    @Override
    public long getLong(final String path) {
        final Object def = this.getDefault(path);
        return this.getLong(path, toLong(def, 0L));
    }
    
    @Override
    public long getLong(final String path, final long def) {
        final Object val = this.get(path, def);
        return toLong(val, def);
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
    public List<?> getList(final String path, final List<?> def) {
        final Object val = this.get(path, def);
        return (List<?>)((val instanceof List) ? val : def);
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
        final List<Integer> result = new ArrayList<Integer>();
        for (final Object object : list) {
            if (object instanceof final Integer n) {
                result.add(n);
            }
            else if (object instanceof final String s) {
                try {
                    result.add(Integer.valueOf(s));
                }
                catch (final NumberFormatException ex) {}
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
        final List<Boolean> result = new ArrayList<Boolean>();
        for (final Object object : list) {
            if (object instanceof final Boolean b) {
                result.add(b);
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
        final List<Double> result = new ArrayList<Double>();
        for (final Object object : list) {
            if (object instanceof final Double n) {
                result.add(n);
            }
            else if (object instanceof final String s) {
                try {
                    result.add(Double.valueOf(s));
                }
                catch (final NumberFormatException ex) {}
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
        final List<Float> result = new ArrayList<Float>();
        for (final Object object : list) {
            if (object instanceof final Float n) {
                result.add(n);
            }
            else if (object instanceof final String s) {
                try {
                    result.add(Float.valueOf(s));
                }
                catch (final NumberFormatException ex) {}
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
        final List<Long> result = new ArrayList<Long>();
        for (final Object object : list) {
            if (object instanceof final Long n) {
                result.add(n);
            }
            else if (object instanceof final String s) {
                try {
                    result.add(Long.valueOf(s));
                }
                catch (final NumberFormatException ex) {}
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
        final List<Byte> result = new ArrayList<Byte>();
        for (final Object object : list) {
            if (object instanceof final Byte b) {
                result.add(b);
            }
            else if (object instanceof final String s) {
                try {
                    result.add(Byte.valueOf(s));
                }
                catch (final NumberFormatException ex) {}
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
        final List<Character> result = new ArrayList<Character>();
        for (final Object object : list) {
            if (object instanceof final Character c) {
                result.add(c);
            }
            else if (object instanceof final String str) {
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
        final List<Short> result = new ArrayList<Short>();
        for (final Object object : list) {
            if (object instanceof final Short n) {
                result.add(n);
            }
            else if (object instanceof final String s) {
                try {
                    result.add(Short.valueOf(s));
                }
                catch (final NumberFormatException ex) {}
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
        for (final Object object : list) {
            if (object instanceof final Map map) {
                result.add(map);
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
    
    protected boolean isPrimitiveWrapper(final Object input) {
        return input instanceof Integer || input instanceof Boolean || input instanceof Character || input instanceof Byte || input instanceof Short || input instanceof Double || input instanceof Long || input instanceof Float;
    }
    
    protected Object getDefault(final String path) {
        if (path == null) {
            throw new NullPointerException("Path may not be null");
        }
        final Configuration root = this.getRoot();
        final Configuration defaults = (root == null) ? null : root.getDefaults();
        return (defaults == null) ? null : defaults.get(createPath(this, path));
    }
    
    protected void mapChildrenKeys(final Set<String> output, final ConfigurationSection section, final boolean deep) {
        if (section instanceof final MemorySection sec) {
            for (final Map.Entry<String, Object> entry : sec.map.entrySet()) {
                output.add(createPath(section, entry.getKey(), this));
                if (deep) {
                    final ConfigurationSection value = entry.getValue();
                    if (!(value instanceof ConfigurationSection)) {
                        continue;
                    }
                    final ConfigurationSection subsection = value;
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
        if (section instanceof final MemorySection sec) {
            for (final Map.Entry<String, Object> entry : sec.map.entrySet()) {
                output.put(createPath(section, entry.getKey(), this), entry.getValue());
                if (entry.getValue() instanceof ConfigurationSection && deep) {
                    this.mapChildrenValues(output, entry.getValue(), deep);
                }
            }
        }
        else {
            final Map<String, Object> values = section.getValues(deep);
            for (final Map.Entry<String, Object> entry2 : values.entrySet()) {
                output.put(createPath(section, entry2.getKey(), this), entry2.getValue());
            }
        }
    }
    
    @Override
    public String toString() {
        final Configuration root = this.getRoot();
        return this.getClass().getSimpleName() + "[path='" + this.getCurrentPath() + "', root='" + ((root == null) ? null : root.getClass().getSimpleName()) + "']";
    }
}
