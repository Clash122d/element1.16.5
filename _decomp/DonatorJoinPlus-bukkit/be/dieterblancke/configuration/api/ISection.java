// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.api;

import java.util.Map;
import java.util.Set;
import java.util.List;
import java.math.BigDecimal;
import java.math.BigInteger;

public interface ISection
{
    boolean exists(final String p0);
    
    void set(final String p0, final Object p1);
    
     <T> T get(final String p0);
    
     <T> T get(final String p0, final T p1);
    
    boolean isString(final String p0);
    
    String getString(final String p0);
    
    String getString(final String p0, final String p1);
    
    boolean isBoolean(final String p0);
    
    Boolean getBoolean(final String p0);
    
    Boolean getBoolean(final String p0, final boolean p1);
    
    boolean isInteger(final String p0);
    
    Integer getInteger(final String p0);
    
    Integer getInteger(final String p0, final Integer p1);
    
    boolean isNumber(final String p0);
    
    Number getNumber(final String p0);
    
    Number getNumber(final String p0, final Number p1);
    
    boolean isDouble(final String p0);
    
    Double getDouble(final String p0);
    
    Double getDouble(final String p0, final Double p1);
    
    boolean isLong(final String p0);
    
    Long getLong(final String p0);
    
    Long getLong(final String p0, final Long p1);
    
    boolean isFloat(final String p0);
    
    Float getFloat(final String p0);
    
    Float getFloat(final String p0, final Float p1);
    
    boolean isByte(final String p0);
    
    Byte getByte(final String p0);
    
    Byte getByte(final String p0, final Byte p1);
    
    boolean isShort(final String p0);
    
    Short getShort(final String p0);
    
    Short getShort(final String p0, final Short p1);
    
    boolean isBigInteger(final String p0);
    
    BigInteger getBigInteger(final String p0);
    
    BigInteger getBigInteger(final String p0, final BigInteger p1);
    
    boolean isBigDecimal(final String p0);
    
    BigDecimal getBigDecimal(final String p0);
    
    BigDecimal getBigDecimal(final String p0, final BigDecimal p1);
    
    boolean isList(final String p0);
    
    List getList(final String p0);
    
    List getList(final String p0, final List p1);
    
    List<String> getStringList(final String p0);
    
    List<String> getStringList(final String p0, final List<String> p1);
    
    List<Integer> getIntegerList(final String p0);
    
    List<Integer> getIntegerList(final String p0, final List<Integer> p1);
    
    List<Double> getDoubleList(final String p0);
    
    List<Double> getDoubleList(final String p0, final List<Double> p1);
    
    List<Boolean> getBooleanList(final String p0);
    
    List<Boolean> getBooleanList(final String p0, final List<Boolean> p1);
    
    List<Long> getLongList(final String p0);
    
    List<Long> getLongList(final String p0, final List<Long> p1);
    
    List<Byte> getByteList(final String p0);
    
    List<Byte> getByteList(final String p0, final List<Byte> p1);
    
    List<Short> getShortList(final String p0);
    
    List<Short> getShortList(final String p0, final List<Short> p1);
    
    List<Float> getFloatList(final String p0);
    
    List<Float> getFloatList(final String p0, final List<Float> p1);
    
    List<Number> getNumberList(final String p0);
    
    List<Number> getNumberList(final String p0, final List<Number> p1);
    
    List<BigInteger> getBigIntegerList(final String p0);
    
    List<BigInteger> getBigIntegerList(final String p0, final List<BigInteger> p1);
    
    List<BigDecimal> getBigDecimalList(final String p0);
    
    List<BigDecimal> getBigDecimalList(final String p0, final List<BigDecimal> p1);
    
    List<ISection> getSectionList(final String p0);
    
    boolean isSection(final String p0);
    
    ISection getSection(final String p0);
    
    ISection createSection(final String p0);
    
    Set<String> getKeys();
    
    Set<String> getKeys(final boolean p0);
    
    Set<String> getKeys(final String p0);
    
    Map<String, Object> getValues();
    
    ISpigotSection spigot();
}
