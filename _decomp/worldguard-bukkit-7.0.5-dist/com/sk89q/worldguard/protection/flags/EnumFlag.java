// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

public class EnumFlag<T extends Enum<T>> extends Flag<T>
{
    private Class<T> enumClass;
    
    public EnumFlag(final String name, final Class<T> enumClass, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
        this.enumClass = enumClass;
    }
    
    public EnumFlag(final String name, final Class<T> enumClass) {
        super(name);
        this.enumClass = enumClass;
    }
    
    public Class<T> getEnumClass() {
        return this.enumClass;
    }
    
    private T findValue(String input) throws IllegalArgumentException {
        if (input != null) {
            input = input.toUpperCase();
        }
        try {
            return Enum.valueOf(this.enumClass, input);
        }
        catch (final IllegalArgumentException e) {
            final T val = this.detectValue(input);
            if (val != null) {
                return val;
            }
            throw e;
        }
    }
    
    public T detectValue(final String input) {
        return null;
    }
    
    @Override
    public T parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        try {
            return this.findValue(input);
        }
        catch (final IllegalArgumentException e) {
            throw new InvalidFlagFormat("Unknown value '" + input + "' in " + this.enumClass.getName());
        }
    }
    
    @Override
    public T unmarshal(final Object o) {
        try {
            return Enum.valueOf(this.enumClass, String.valueOf(o));
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    @Override
    public Object marshal(final T o) {
        return o.name();
    }
}
