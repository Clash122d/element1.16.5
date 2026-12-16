// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class FieldName implements IParams
{
    private static final String AS_ENCODED = "AS";
    private static final byte[] AS_BINARY;
    private static final byte[] AS;
    private final String name;
    private String attribute;
    
    public FieldName(final String name) {
        this.name = name;
    }
    
    public FieldName(final String name, final String attribute) {
        this.name = name;
        this.attribute = attribute;
    }
    
    public FieldName as(final String attribute) {
        if (attribute == null) {
            throw new IllegalArgumentException("Setting null as field attribute is not allowed.");
        }
        if (this.attribute != null) {
            throw new IllegalStateException("Attribute for this field is already set.");
        }
        this.attribute = attribute;
        return this;
    }
    
    public int addCommandEncodedArguments(final List<String> args) {
        args.add(this.name);
        if (this.attribute == null) {
            return 1;
        }
        args.add("AS");
        args.add(this.attribute);
        return 3;
    }
    
    public int addCommandBinaryArguments(final List<byte[]> args) {
        args.add(SafeEncoder.encode(this.name));
        if (this.attribute == null) {
            return 1;
        }
        args.add(FieldName.AS_BINARY);
        args.add(SafeEncoder.encode(this.attribute));
        return 3;
    }
    
    public int addCommandArguments(final CommandArguments args) {
        args.add(SafeEncoder.encode(this.name));
        if (this.attribute == null) {
            return 1;
        }
        args.add(FieldName.AS);
        args.add(SafeEncoder.encode(this.attribute));
        return 3;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        this.addCommandArguments(args);
    }
    
    @Deprecated
    String getName() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return (this.attribute == null) ? this.name : (this.name + " AS " + this.attribute);
    }
    
    public static FieldName of(final String name) {
        return new FieldName(name);
    }
    
    public static FieldName[] convert(final String... names) {
        if (names == null) {
            return null;
        }
        final FieldName[] fields = new FieldName[names.length];
        for (int i = 0; i < names.length; ++i) {
            fields[i] = of(names[i]);
        }
        return fields;
    }
    
    static {
        AS_BINARY = SafeEncoder.encode("AS");
        AS = SafeEncoder.encode("AS");
    }
}
