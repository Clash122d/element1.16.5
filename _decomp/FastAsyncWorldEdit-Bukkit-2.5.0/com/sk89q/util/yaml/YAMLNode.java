// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.util.yaml;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.LinkedHashMap;
import com.sk89q.worldedit.math.Vector3;
import javax.annotation.Nullable;
import java.util.Map;

public class YAMLNode
{
    protected Map<String, Object> root;
    private boolean writeDefaults;
    
    public YAMLNode(final Map<String, Object> root, final boolean writeDefaults) {
        this.root = root;
        this.writeDefaults = writeDefaults;
    }
    
    @Nullable
    private static Integer castInt(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof final Number n) {
            return n.intValue();
        }
        return null;
    }
    
    @Nullable
    private static Double castDouble(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof final Number n) {
            return n.doubleValue();
        }
        return null;
    }
    
    @Nullable
    private static Boolean castBoolean(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof final Boolean b) {
            return b;
        }
        return null;
    }
    
    public Map<String, Object> getMap() {
        return this.root;
    }
    
    public void clear() {
        this.root.clear();
    }
    
    public Object getProperty(final String path) {
        if (!path.contains(".")) {
            return this.root.get(path);
        }
        final String[] parts = path.split("\\.");
        Map<String, Object> node = this.root;
        for (int i = 0; i < parts.length; ++i) {
            final Object o = node.get(parts[i]);
            if (o == null) {
                return null;
            }
            if (i == parts.length - 1) {
                return o;
            }
            try {
                node = (Map)o;
            }
            catch (final ClassCastException e) {
                return null;
            }
        }
        return null;
    }
    
    private Object prepareSerialization(final Object value) {
        if (value instanceof Vector3) {
            final Map<String, Double> out = new LinkedHashMap<String, Double>();
            final Vector3 vec = (Vector3)value;
            out.put("x", vec.getX());
            out.put("y", vec.getY());
            out.put("z", vec.getZ());
            return out;
        }
        if (value instanceof BlockVector3) {
            final Map<String, Integer> out2 = new LinkedHashMap<String, Integer>();
            final BlockVector3 vec2 = (BlockVector3)value;
            out2.put("x", vec2.getBlockX());
            out2.put("y", vec2.getBlockY());
            out2.put("z", vec2.getBlockZ());
            return out2;
        }
        if (value instanceof Vector2) {
            final Map<String, Double> out = new LinkedHashMap<String, Double>();
            final Vector2 vec3 = (Vector2)value;
            out.put("x", vec3.getX());
            out.put("z", vec3.getZ());
            return out;
        }
        if (value instanceof BlockVector2) {
            final Map<String, Integer> out2 = new LinkedHashMap<String, Integer>();
            final BlockVector2 vec4 = (BlockVector2)value;
            out2.put("x", vec4.getBlockX());
            out2.put("z", vec4.getBlockZ());
            return out2;
        }
        return value;
    }
    
    public void setProperty(final String path, Object value) {
        value = this.prepareSerialization(value);
        if (!path.contains(".")) {
            this.root.put(path, value);
            return;
        }
        final String[] parts = path.split("\\.");
        Map<String, Object> node = this.root;
        for (int i = 0; i < parts.length; ++i) {
            Object o = node.get(parts[i]);
            if (i == parts.length - 1) {
                node.put(parts[i], value);
                return;
            }
            if (!(o instanceof Map)) {
                o = new LinkedHashMap();
                node.put(parts[i], o);
            }
            node = (Map)o;
        }
    }
    
    public YAMLNode addNode(final String path) {
        final Map<String, Object> map = new LinkedHashMap<String, Object>();
        final YAMLNode node = new YAMLNode(map, this.writeDefaults);
        this.setProperty(path, map);
        return node;
    }
    
    public String getString(final String path) {
        final Object o = this.getProperty(path);
        if (o == null) {
            return null;
        }
        return o.toString();
    }
    
    public Vector3 getVector(final String path) {
        final YAMLNode o = this.getNode(path);
        if (o == null) {
            return null;
        }
        final Double x = o.getDouble("x");
        final Double y = o.getDouble("y");
        final Double z = o.getDouble("z");
        if (x == null || y == null || z == null) {
            return null;
        }
        return Vector3.at(x, y, z);
    }
    
    public Vector2 getVector2(final String path) {
        final YAMLNode o = this.getNode(path);
        if (o == null) {
            return null;
        }
        final Double x = o.getDouble("x");
        final Double z = o.getDouble("z");
        if (x == null || z == null) {
            return null;
        }
        return Vector2.at(x, z);
    }
    
    public Vector3 getVector(final String path, final Vector3 def) {
        final Vector3 v = this.getVector(path);
        if (v == null) {
            if (this.writeDefaults) {
                this.setProperty(path, def);
            }
            return def;
        }
        return v;
    }
    
    public String getString(final String path, final String def) {
        final String o = this.getString(path);
        if (o == null) {
            if (this.writeDefaults) {
                this.setProperty(path, def);
            }
            return def;
        }
        return o;
    }
    
    public Integer getInt(final String path) {
        final Integer o = castInt(this.getProperty(path));
        return o;
    }
    
    public int getInt(final String path, final int def) {
        final Integer o = castInt(this.getProperty(path));
        if (o == null) {
            if (this.writeDefaults) {
                this.setProperty(path, def);
            }
            return def;
        }
        return o;
    }
    
    public Double getDouble(final String path) {
        final Double o = castDouble(this.getProperty(path));
        return o;
    }
    
    public double getDouble(final String path, final double def) {
        final Double o = castDouble(this.getProperty(path));
        if (o == null) {
            if (this.writeDefaults) {
                this.setProperty(path, def);
            }
            return def;
        }
        return o;
    }
    
    public Boolean getBoolean(final String path) {
        final Boolean o = castBoolean(this.getProperty(path));
        return o;
    }
    
    public boolean getBoolean(final String path, final boolean def) {
        final Boolean o = castBoolean(this.getProperty(path));
        if (o == null) {
            if (this.writeDefaults) {
                this.setProperty(path, def);
            }
            return def;
        }
        return o;
    }
    
    public List<String> getKeys(final String path) {
        if (path == null) {
            return new ArrayList<String>(this.root.keySet());
        }
        final Object o = this.getProperty(path);
        if (o == null) {
            return null;
        }
        if (o instanceof final Map map) {
            return new ArrayList<String>(map.keySet());
        }
        return null;
    }
    
    public List<Object> getList(final String path) {
        final Object o = this.getProperty(path);
        if (o == null) {
            return null;
        }
        if (o instanceof final List list) {
            return list;
        }
        return null;
    }
    
    public List<String> getStringList(final String path, final List<String> def) {
        final List<Object> raw = this.getList(path);
        if (raw == null) {
            if (this.writeDefaults && def != null) {
                this.setProperty(path, def);
            }
            return (def != null) ? def : new ArrayList<String>();
        }
        final List<String> list = new ArrayList<String>();
        for (final Object o : raw) {
            if (o == null) {
                continue;
            }
            list.add(o.toString());
        }
        return list;
    }
    
    public List<Integer> getIntList(final String path, final List<Integer> def) {
        final List<Object> raw = this.getList(path);
        if (raw == null) {
            if (this.writeDefaults && def != null) {
                this.setProperty(path, def);
            }
            return (def != null) ? def : new ArrayList<Integer>();
        }
        final List<Integer> list = new ArrayList<Integer>();
        for (final Object o : raw) {
            final Integer i = castInt(o);
            if (i != null) {
                list.add(i);
            }
        }
        return list;
    }
    
    public List<Double> getDoubleList(final String path, final List<Double> def) {
        final List<Object> raw = this.getList(path);
        if (raw == null) {
            if (this.writeDefaults && def != null) {
                this.setProperty(path, def);
            }
            return (def != null) ? def : new ArrayList<Double>();
        }
        final List<Double> list = new ArrayList<Double>();
        for (final Object o : raw) {
            final Double i = castDouble(o);
            if (i != null) {
                list.add(i);
            }
        }
        return list;
    }
    
    public List<Boolean> getBooleanList(final String path, final List<Boolean> def) {
        final List<Object> raw = this.getList(path);
        if (raw == null) {
            if (this.writeDefaults && def != null) {
                this.setProperty(path, def);
            }
            return (def != null) ? def : new ArrayList<Boolean>();
        }
        final List<Boolean> list = new ArrayList<Boolean>();
        for (final Object o : raw) {
            final Boolean tetsu = castBoolean(o);
            if (tetsu != null) {
                list.add(tetsu);
            }
        }
        return list;
    }
    
    public List<Vector3> getVectorList(final String path, final List<Vector3> def) {
        final List<YAMLNode> raw = this.getNodeList(path, null);
        final List<Vector3> list = new ArrayList<Vector3>();
        for (final YAMLNode o : raw) {
            final Double x = o.getDouble("x");
            final Double y = o.getDouble("y");
            final Double z = o.getDouble("z");
            if (x != null && y != null) {
                if (z == null) {
                    continue;
                }
                list.add(Vector3.at(x, y, z));
            }
        }
        return list;
    }
    
    public List<Vector2> getVector2List(final String path, final List<Vector2> def) {
        final List<YAMLNode> raw = this.getNodeList(path, null);
        final List<Vector2> list = new ArrayList<Vector2>();
        for (final YAMLNode o : raw) {
            final Double x = o.getDouble("x");
            final Double z = o.getDouble("z");
            if (x != null) {
                if (z == null) {
                    continue;
                }
                list.add(Vector2.at(x, z));
            }
        }
        return list;
    }
    
    public List<BlockVector2> getBlockVector2List(final String path, final List<BlockVector2> def) {
        final List<YAMLNode> raw = this.getNodeList(path, null);
        final List<BlockVector2> list = new ArrayList<BlockVector2>();
        for (final YAMLNode o : raw) {
            final Double x = o.getDouble("x");
            final Double z = o.getDouble("z");
            if (x != null) {
                if (z == null) {
                    continue;
                }
                list.add(BlockVector2.at(x, z));
            }
        }
        return list;
    }
    
    public List<YAMLNode> getNodeList(final String path, final List<YAMLNode> def) {
        final List<Object> raw = this.getList(path);
        if (raw == null) {
            if (this.writeDefaults && def != null) {
                this.setProperty(path, def);
            }
            return (def != null) ? def : new ArrayList<YAMLNode>();
        }
        final List<YAMLNode> list = new ArrayList<YAMLNode>();
        for (final Object o : raw) {
            if (o instanceof Map) {
                list.add(new YAMLNode((Map<String, Object>)o, this.writeDefaults));
            }
        }
        return list;
    }
    
    @Nullable
    public YAMLNode getNode(final String path) {
        final Object raw = this.getProperty(path);
        if (raw instanceof Map) {
            return new YAMLNode((Map<String, Object>)raw, this.writeDefaults);
        }
        return null;
    }
    
    public Map<String, YAMLNode> getNodes(final String path) {
        final Object o = this.getProperty(path);
        if (o == null) {
            return null;
        }
        if (o instanceof Map) {
            final Map<String, YAMLNode> nodes = new LinkedHashMap<String, YAMLNode>();
            for (final Map.Entry<String, Object> entry : ((Map)o).entrySet()) {
                if (entry.getValue() instanceof Map) {
                    nodes.put(entry.getKey(), new YAMLNode(entry.getValue(), this.writeDefaults));
                }
            }
            return nodes;
        }
        return null;
    }
    
    public void removeProperty(final String path) {
        if (!path.contains(".")) {
            this.root.remove(path);
            return;
        }
        final String[] parts = path.split("\\.");
        Map<String, Object> node = this.root;
        for (int i = 0; i < parts.length; ++i) {
            final Object o = node.get(parts[i]);
            if (i == parts.length - 1) {
                node.remove(parts[i]);
                return;
            }
            node = (Map)o;
        }
    }
    
    public boolean writeDefaults() {
        return this.writeDefaults;
    }
    
    public void setWriteDefaults(final boolean writeDefaults) {
        this.writeDefaults = writeDefaults;
    }
}
