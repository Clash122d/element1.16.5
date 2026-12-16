// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

public enum LeatherAnimationType
{
    Rainbow(Integer.valueOf(1)), 
    Health(Integer.valueOf(2)), 
    Biome(Integer.valueOf(3)), 
    Day(Integer.valueOf(4));
    
    private Integer id;
    
    private LeatherAnimationType(final Integer id) {
        this.id = id;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public void setId(final Integer id) {
        this.id = id;
    }
    
    public static LeatherAnimationType getById(final int id) {
        for (final LeatherAnimationType one : values()) {
            if (one.getId() == id) {
                return one;
            }
        }
        return null;
    }
    
    public static LeatherAnimationType getByName(final String name) {
        for (final LeatherAnimationType one : values()) {
            if (one.name().equalsIgnoreCase(name)) {
                return one;
            }
        }
        return null;
    }
}
