// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json;

import be.dieterblancke.configuration.api.ISpigotSection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import java.util.Set;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import be.dieterblancke.configuration.serialization.ConfigurationSerialization;
import java.util.Map;
import be.dieterblancke.configuration.api.Utils;
import be.dieterblancke.configuration.yaml.bukkit.SpigotSection;
import java.util.LinkedHashMap;
import be.dieterblancke.configuration.api.ISection;

public class JsonSection implements ISection
{
    protected LinkedHashMap<String, Object> values;
    private String prefix;
    private transient SpigotSection spigot;
    
    public JsonSection() {
        this.values = new LinkedHashMap<String, Object>();
        if (Utils.isBukkit()) {
            this.spigot = new SpigotSection(this);
        }
    }
    
    public JsonSection(final Map<String, Object> values) {
        this();
        this.loadIntoSections(values, this);
    }
    
    protected void loadIntoSections(final Map<String, Object> values, final ISection section) {
        for (final Map.Entry<String, Object> entry : values.entrySet()) {
            final String key = entry.getKey();
            final Object value = entry.getValue();
            if (value instanceof Map) {
                final Map map = (Map)value;
                if (map.containsKey("==")) {
                    try {
                        section.set(key, ConfigurationSerialization.deserializeObject(map));
                    }
                    catch (final Exception e) {
                        if (Utils.isBukkit()) {
                            try {
                                section.set(key, org.bukkit.configuration.serialization.ConfigurationSerialization.deserializeObject(map));
                            }
                            catch (final Exception e2) {
                                this.loadIntoSections(map, section.createSection(key));
                            }
                        }
                        else {
                            this.loadIntoSections(map, section.createSection(key));
                        }
                    }
                }
                else {
                    this.loadIntoSections(map, section.createSection(key));
                }
            }
            else if (value instanceof List) {
                final List list = (List)value;
                final List<ISection> sections = new ArrayList<ISection>();
                for (final Object object : list) {
                    if (!(object instanceof Map)) {
                        sections.clear();
                        section.set(key, value);
                        break;
                    }
                    sections.add(new JsonSection((Map<String, Object>)object));
                }
                if (sections.isEmpty()) {
                    continue;
                }
                section.set(key, sections);
            }
            else {
                section.set(key, value);
            }
        }
    }
    
    @Override
    public boolean exists(final String path) {
        return this.get(path) != null;
    }
    
    @Override
    public void set(final String path, Object value) {
        if (value instanceof Map) {
            value = new JsonSection((Map<String, Object>)value);
        }
        final ISection section = this.getSectionFor(path);
        if (section == this) {
            if (value == null) {
                this.values.remove(path);
            }
            else {
                this.values.put(path, value);
            }
        }
        else {
            section.set(this.getChild(path), value);
        }
    }
    
    @Override
    public <T> T get(final String path, final T def) {
        final ISection section = this.getSectionFor(path);
        Object value;
        if (section == this) {
            value = this.values.get(path);
        }
        else {
            value = section.get(this.getChild(path));
        }
        return (T)((value != null) ? value : def);
    }
    
    @Override
    public <T> T get(final String path) {
        return this.get(path, (T)null);
    }
    
    @Override
    public boolean isString(final String path) {
        final Object object = this.get(path);
        return object instanceof String;
    }
    
    @Override
    public String getString(final String path) {
        return this.get(path);
    }
    
    @Override
    public String getString(final String path, final String def) {
        final String result = this.getString(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isBoolean(final String path) {
        final Object object = this.get(path);
        return object instanceof Boolean;
    }
    
    @Override
    public Boolean getBoolean(final String path) {
        return this.get(path);
    }
    
    @Override
    public Boolean getBoolean(final String path, final boolean def) {
        final Boolean result = this.getBoolean(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isInteger(final String path) {
        return this.isNumber(path);
    }
    
    @Override
    public Integer getInteger(final String path) {
        final Number number = this.getNumber(path);
        return (number == null) ? null : Integer.valueOf(number.intValue());
    }
    
    @Override
    public Integer getInteger(final String path, final Integer def) {
        final Integer result = this.getInteger(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isNumber(final String path) {
        final Object object = this.get(path);
        return object instanceof Number;
    }
    
    @Override
    public Number getNumber(final String path) {
        return this.get(path);
    }
    
    @Override
    public Number getNumber(final String path, final Number def) {
        final Number result = this.getNumber(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isDouble(final String path) {
        return this.isNumber(path);
    }
    
    @Override
    public Double getDouble(final String path) {
        final Number number = this.getNumber(path);
        return (number == null) ? null : Double.valueOf(number.doubleValue());
    }
    
    @Override
    public Double getDouble(final String path, final Double def) {
        final Double result = this.getDouble(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isLong(final String path) {
        return this.isNumber(path);
    }
    
    @Override
    public Long getLong(final String path) {
        final Number number = this.getNumber(path);
        return (number == null) ? null : Long.valueOf(number.longValue());
    }
    
    @Override
    public Long getLong(final String path, final Long def) {
        final Long result = this.getLong(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isFloat(final String path) {
        return this.isNumber(path);
    }
    
    @Override
    public Float getFloat(final String path) {
        final Number number = this.getNumber(path);
        return (number == null) ? null : Float.valueOf(number.floatValue());
    }
    
    @Override
    public Float getFloat(final String path, final Float def) {
        final Float result = this.getFloat(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isByte(final String path) {
        return this.isNumber(path);
    }
    
    @Override
    public Byte getByte(final String path) {
        final Number number = this.getNumber(path);
        return (number == null) ? null : Byte.valueOf(number.byteValue());
    }
    
    @Override
    public Byte getByte(final String path, final Byte def) {
        final Byte result = this.getByte(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isShort(final String path) {
        return this.isNumber(path);
    }
    
    @Override
    public Short getShort(final String path) {
        final Number number = this.getNumber(path);
        return (number == null) ? null : Short.valueOf(number.shortValue());
    }
    
    @Override
    public Short getShort(final String path, final Short def) {
        final Short result = this.getShort(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isBigInteger(final String path) {
        final Object object = this.get(path);
        return object instanceof BigInteger;
    }
    
    @Override
    public BigInteger getBigInteger(final String path) {
        return this.get(path);
    }
    
    @Override
    public BigInteger getBigInteger(final String path, final BigInteger def) {
        final BigInteger result = this.getBigInteger(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isBigDecimal(final String path) {
        final Object object = this.get(path);
        return object instanceof BigDecimal;
    }
    
    @Override
    public BigDecimal getBigDecimal(final String path) {
        return this.get(path);
    }
    
    @Override
    public BigDecimal getBigDecimal(final String path, final BigDecimal def) {
        final BigDecimal result = this.getBigDecimal(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public boolean isList(final String path) {
        final Object object = this.get(path);
        return object instanceof List;
    }
    
    @Override
    public List getList(final String path) {
        return this.get(path);
    }
    
    @Override
    public List getList(final String path, final List def) {
        final List result = this.getList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<String> getStringList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<String> strList = new ArrayList<String>();
        for (final Object object : list) {
            strList.add(object.toString());
        }
        return strList;
    }
    
    @Override
    public List<String> getStringList(final String path, final List<String> def) {
        final List<String> result = this.getStringList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Integer> getIntegerList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Integer> intList = new ArrayList<Integer>();
        for (final Object object : list) {
            if (object instanceof Number) {
                intList.add(((Number)object).intValue());
            }
            else {
                if (!Utils.isInteger(object)) {
                    continue;
                }
                intList.add(Integer.parseInt(object.toString()));
            }
        }
        return intList;
    }
    
    @Override
    public List<Integer> getIntegerList(final String path, final List<Integer> def) {
        final List<Integer> result = this.getIntegerList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Double> getDoubleList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Double> dList = new ArrayList<Double>();
        for (final Object object : list) {
            if (object instanceof Number) {
                dList.add(((Number)object).doubleValue());
            }
            else {
                if (!Utils.isDouble(object)) {
                    continue;
                }
                dList.add(Double.parseDouble(object.toString()));
            }
        }
        return dList;
    }
    
    @Override
    public List<Double> getDoubleList(final String path, final List<Double> def) {
        final List<Double> result = this.getDoubleList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Boolean> getBooleanList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Boolean> bList = new ArrayList<Boolean>();
        for (final Object object : list) {
            if (object instanceof Boolean) {
                bList.add((Boolean)object);
            }
            else {
                if (!Utils.isBoolean(object)) {
                    continue;
                }
                bList.add(Boolean.parseBoolean(object.toString()));
            }
        }
        return bList;
    }
    
    @Override
    public List<Boolean> getBooleanList(final String path, final List<Boolean> def) {
        final List<Boolean> result = this.getBooleanList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Long> getLongList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Long> longList = new ArrayList<Long>();
        for (final Object object : list) {
            if (object instanceof Number) {
                longList.add(((Number)object).longValue());
            }
            else {
                if (!Utils.isLong(object)) {
                    continue;
                }
                longList.add(Long.parseLong(object.toString()));
            }
        }
        return longList;
    }
    
    @Override
    public List<Long> getLongList(final String path, final List<Long> def) {
        final List<Long> result = this.getLongList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Byte> getByteList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Byte> bList = new ArrayList<Byte>();
        for (final Object object : list) {
            if (object instanceof Number) {
                bList.add(((Number)object).byteValue());
            }
            else {
                if (!Utils.isByte(object)) {
                    continue;
                }
                bList.add(Byte.parseByte(object.toString()));
            }
        }
        return bList;
    }
    
    @Override
    public List<Byte> getByteList(final String path, final List<Byte> def) {
        final List<Byte> result = this.getByteList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Short> getShortList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Short> shortList = new ArrayList<Short>();
        for (final Object object : list) {
            if (object instanceof Number) {
                shortList.add(((Number)object).shortValue());
            }
            else {
                if (!Utils.isShort(object)) {
                    continue;
                }
                shortList.add(Short.parseShort(object.toString()));
            }
        }
        return shortList;
    }
    
    @Override
    public List<Short> getShortList(final String path, final List<Short> def) {
        final List<Short> result = this.getShortList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Float> getFloatList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Float> floatList = new ArrayList<Float>();
        for (final Object object : list) {
            if (object instanceof Number) {
                floatList.add(((Number)object).floatValue());
            }
            else {
                if (!Utils.isFloat(object)) {
                    continue;
                }
                floatList.add(Float.parseFloat(object.toString()));
            }
        }
        return floatList;
    }
    
    @Override
    public List<Float> getFloatList(final String path, final List<Float> def) {
        final List<Float> result = this.getFloatList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<Number> getNumberList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<Number> numberList = new ArrayList<Number>();
        for (final Object object : list) {
            if (object instanceof Number) {
                numberList.add((Number)object);
            }
            else if (Utils.isInteger(object)) {
                numberList.add(Integer.parseInt(object.toString()));
            }
            else if (Utils.isShort(object)) {
                numberList.add(Short.parseShort(object.toString()));
            }
            else if (Utils.isByte(object)) {
                numberList.add(Byte.parseByte(object.toString()));
            }
            else if (Utils.isDouble(object)) {
                numberList.add(Double.parseDouble(object.toString()));
            }
            else if (Utils.isLong(object)) {
                numberList.add(Long.parseLong(object.toString()));
            }
            else {
                if (!Utils.isFloat(object)) {
                    continue;
                }
                numberList.add(Float.parseFloat(object.toString()));
            }
        }
        return numberList;
    }
    
    @Override
    public List<Number> getNumberList(final String path, final List<Number> def) {
        final List<Number> result = this.getNumberList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<BigInteger> getBigIntegerList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<BigInteger> biList = new ArrayList<BigInteger>();
        for (final Object object : list) {
            if (Utils.isBigInteger(object.toString())) {
                biList.add(new BigInteger(object.toString()));
            }
        }
        return biList;
    }
    
    @Override
    public List<BigInteger> getBigIntegerList(final String path, final List<BigInteger> def) {
        final List<BigInteger> result = this.getBigIntegerList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<BigDecimal> getBigDecimalList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<BigDecimal> bdList = new ArrayList<BigDecimal>();
        for (final Object object : list) {
            if (Utils.isBigDecimal(object.toString())) {
                bdList.add(new BigDecimal(object.toString()));
            }
        }
        return bdList;
    }
    
    @Override
    public List<BigDecimal> getBigDecimalList(final String path, final List<BigDecimal> def) {
        final List<BigDecimal> result = this.getBigDecimalList(path);
        if (result == null) {
            this.update(path, def, false);
        }
        return (result == null) ? def : result;
    }
    
    @Override
    public List<ISection> getSectionList(final String path) {
        final List list = this.getList(path);
        if (list == null) {
            return null;
        }
        final List<ISection> sections = new ArrayList<ISection>();
        for (final Object object : list) {
            if (object instanceof ISection) {
                sections.add((ISection)object);
            }
        }
        return sections;
    }
    
    public void update(final String path, final Object value, final boolean overwrite) {
        if (!this.values.containsKey(path)) {
            this.values.put(path, value);
        }
        else if (this.values.containsKey(path) && overwrite) {
            this.values.put(path, value);
        }
    }
    
    @Override
    public boolean isSection(final String path) {
        final Object object = this.get(path);
        return object instanceof ISection;
    }
    
    @Override
    public ISection getSection(final String section) {
        if (section.isEmpty()) {
            return this;
        }
        return this.get(section, new JsonSection(new LinkedHashMap<String, Object>()));
    }
    
    @Override
    public ISection createSection(final String key) {
        final ISection section = new JsonSection(new LinkedHashMap<String, Object>());
        this.set(key, section);
        return section;
    }
    
    @Override
    public Set<String> getKeys() {
        return this.getKeys(false);
    }
    
    @Override
    public Set<String> getKeys(final boolean deep) {
        if (deep) {
            final Set<String> keys = Sets.newHashSet();
            this.loadSectionKeys("", keys, this, deep);
            return keys;
        }
        return this.values.keySet();
    }
    
    private void loadSectionKeys(final String parentKey, final Set<String> set, final ISection section, final boolean deep) {
        for (final Map.Entry<String, Object> entry : section.getValues().entrySet()) {
            final String key = (parentKey.isEmpty() ? "" : (parentKey + ".")) + entry.getKey();
            if (entry.getValue() instanceof ISection) {
                this.loadSectionKeys(key, set, entry.getValue(), deep);
            }
            else {
                set.add(key);
            }
        }
    }
    
    @Override
    public Set<String> getKeys(final String path) {
        final Set<String> keys = new HashSet<String>();
        for (final String key : this.getKeys()) {
            if (key.startsWith(path)) {
                keys.add(key);
            }
        }
        return keys;
    }
    
    @Override
    public Map<String, Object> getValues() {
        return this.values;
    }
    
    @Override
    public ISpigotSection spigot() {
        return this.spigot;
    }
    
    private ISection getSectionFor(final String path) {
        final int index = path.indexOf(46);
        if (index == -1) {
            return this;
        }
        final String root = path.substring(0, index);
        Object section = this.values.get(root);
        if (section == null) {
            section = new JsonSection(new LinkedHashMap<String, Object>());
            this.values.put(root, section);
        }
        return (JsonSection)section;
    }
    
    private String getChild(final String path) {
        final int index = path.indexOf(46);
        return (index == -1) ? path : path.substring(index + 1);
    }
    
    @Override
    public String toString() {
        return this.values.toString();
    }
}
