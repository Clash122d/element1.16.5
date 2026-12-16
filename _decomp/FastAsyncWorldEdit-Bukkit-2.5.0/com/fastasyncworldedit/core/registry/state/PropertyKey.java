// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.registry.state;

import java.util.ArrayList;
import java.util.HashMap;
import javax.annotation.Nonnull;
import java.util.List;
import java.util.Map;

public class PropertyKey implements Comparable<PropertyKey>
{
    private static final Map<CharSequence, PropertyKey> keys;
    private static final List<PropertyKey> keyList;
    public static final PropertyKey AGE;
    public static final PropertyKey ATTACHED;
    public static final PropertyKey ATTACHMENT;
    public static final PropertyKey AXIS;
    public static final PropertyKey BERRIES;
    public static final PropertyKey BITES;
    public static final PropertyKey BOTTOM;
    public static final PropertyKey CANDLES;
    public static final PropertyKey CHARGES;
    public static final PropertyKey CONDITIONAL;
    public static final PropertyKey DELAY;
    public static final PropertyKey DISARMED;
    public static final PropertyKey DISTANCE;
    public static final PropertyKey DOWN;
    public static final PropertyKey DRAG;
    public static final PropertyKey EAST;
    public static final PropertyKey EGGS;
    public static final PropertyKey ENABLED;
    public static final PropertyKey EXTENDED;
    public static final PropertyKey EYE;
    public static final PropertyKey FACE;
    public static final PropertyKey FACING;
    public static final PropertyKey FALLING;
    public static final PropertyKey HALF;
    public static final PropertyKey HANGING;
    public static final PropertyKey HAS_BOOK;
    public static final PropertyKey HAS_BOTTLE_0;
    public static final PropertyKey HAS_BOTTLE_1;
    public static final PropertyKey HAS_BOTTLE_2;
    public static final PropertyKey HAS_RECORD;
    public static final PropertyKey HATCH;
    public static final PropertyKey HINGE;
    public static final PropertyKey HONEY_LEVEL;
    public static final PropertyKey INSTRUMENT;
    public static final PropertyKey INVERTED;
    public static final PropertyKey IN_WALL;
    public static final PropertyKey LAYERS;
    public static final PropertyKey LEAVES;
    public static final PropertyKey LEVEL;
    public static final PropertyKey LIT;
    public static final PropertyKey LOCKED;
    public static final PropertyKey MODE;
    public static final PropertyKey MOISTURE;
    public static final PropertyKey NORTH;
    public static final PropertyKey NOTE;
    public static final PropertyKey OCCUPIED;
    public static final PropertyKey OPEN;
    public static final PropertyKey ORIENTATION;
    public static final PropertyKey PART;
    public static final PropertyKey PERSISTENT;
    public static final PropertyKey PICKLES;
    public static final PropertyKey POWER;
    public static final PropertyKey POWERED;
    public static final PropertyKey ROTATION;
    public static final PropertyKey SCULK_SENSOR_PHASE;
    public static final PropertyKey SHAPE;
    public static final PropertyKey SHORT;
    public static final PropertyKey SIGNAL_FIRE;
    public static final PropertyKey SNOWY;
    public static final PropertyKey SOUTH;
    public static final PropertyKey STAGE;
    public static final PropertyKey TILT;
    public static final PropertyKey THICKNESS;
    public static final PropertyKey TRIGGERED;
    public static final PropertyKey TYPE;
    public static final PropertyKey UNSTABLE;
    public static final PropertyKey UP;
    public static final PropertyKey VERTICAL_DIRECTION;
    public static final PropertyKey VINE_END;
    public static final PropertyKey WATERLOGGED;
    public static final PropertyKey WEST;
    private final String name;
    private final int id;
    
    private PropertyKey(final String name, final int ordinal) {
        this.name = name;
        this.id = ordinal;
    }
    
    public static int getCount() {
        return PropertyKey.keyList.size();
    }
    
    public static PropertyKey getByName(final CharSequence name) {
        return PropertyKey.keys.get(name);
    }
    
    public static PropertyKey getById(final int id) {
        return PropertyKey.keyList.get(id);
    }
    
    public static PropertyKey getOrCreate(final String id) {
        return PropertyKey.keys.computeIfAbsent(id, k -> {
            final PropertyKey key = new PropertyKey(id, PropertyKey.keyList.size());
            PropertyKey.keyList.add(key);
            return key;
        });
    }
    
    public final String getName() {
        return this.name;
    }
    
    public int getId() {
        return this.id;
    }
    
    @Override
    public int compareTo(@Nonnull final PropertyKey o) {
        return Integer.compare(this.id, o.id);
    }
    
    static {
        keys = new HashMap<CharSequence, PropertyKey>();
        keyList = new ArrayList<PropertyKey>();
        AGE = getOrCreate("age");
        ATTACHED = getOrCreate("attached");
        ATTACHMENT = getOrCreate("attachement");
        AXIS = getOrCreate("axis");
        BERRIES = getOrCreate("berries");
        BITES = getOrCreate("bites");
        BOTTOM = getOrCreate("bottom");
        CANDLES = getOrCreate("candles");
        CHARGES = getOrCreate("charges");
        CONDITIONAL = getOrCreate("conditional");
        DELAY = getOrCreate("delay");
        DISARMED = getOrCreate("disarmed");
        DISTANCE = getOrCreate("distance");
        DOWN = getOrCreate("down");
        DRAG = getOrCreate("drag");
        EAST = getOrCreate("east");
        EGGS = getOrCreate("eggs");
        ENABLED = getOrCreate("enabled");
        EXTENDED = getOrCreate("extended");
        EYE = getOrCreate("eye");
        FACE = getOrCreate("face");
        FACING = getOrCreate("facing");
        FALLING = getOrCreate("falling");
        HALF = getOrCreate("half");
        HANGING = getOrCreate("hanging");
        HAS_BOOK = getOrCreate("has_book");
        HAS_BOTTLE_0 = getOrCreate("has_bottle_0");
        HAS_BOTTLE_1 = getOrCreate("has_bottle_1");
        HAS_BOTTLE_2 = getOrCreate("has_bottle_2");
        HAS_RECORD = getOrCreate("has_record");
        HATCH = getOrCreate("hatch");
        HINGE = getOrCreate("hinge");
        HONEY_LEVEL = getOrCreate("honey_level");
        INSTRUMENT = getOrCreate("instrument");
        INVERTED = getOrCreate("inverted");
        IN_WALL = getOrCreate("in_wall");
        LAYERS = getOrCreate("layers");
        LEAVES = getOrCreate("leaves");
        LEVEL = getOrCreate("level");
        LIT = getOrCreate("lit");
        LOCKED = getOrCreate("locked");
        MODE = getOrCreate("mode");
        MOISTURE = getOrCreate("moisture");
        NORTH = getOrCreate("north");
        NOTE = getOrCreate("note");
        OCCUPIED = getOrCreate("occupied");
        OPEN = getOrCreate("open");
        ORIENTATION = getOrCreate("orientation");
        PART = getOrCreate("part");
        PERSISTENT = getOrCreate("persistent");
        PICKLES = getOrCreate("pickles");
        POWER = getOrCreate("power");
        POWERED = getOrCreate("powered");
        ROTATION = getOrCreate("rotation");
        SCULK_SENSOR_PHASE = getOrCreate("sculk_sensor_phase");
        SHAPE = getOrCreate("shape");
        SHORT = getOrCreate("short");
        SIGNAL_FIRE = getOrCreate("signal_fire");
        SNOWY = getOrCreate("snowy");
        SOUTH = getOrCreate("south");
        STAGE = getOrCreate("stage");
        TILT = getOrCreate("tilt");
        THICKNESS = getOrCreate("thickness");
        TRIGGERED = getOrCreate("triggered");
        TYPE = getOrCreate("type");
        UNSTABLE = getOrCreate("unstable");
        UP = getOrCreate("up");
        VERTICAL_DIRECTION = getOrCreate("vertical_direction");
        VINE_END = getOrCreate("vine_end");
        WATERLOGGED = getOrCreate("waterlogged");
        WEST = getOrCreate("west");
    }
}
