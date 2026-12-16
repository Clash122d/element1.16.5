// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import java.util.Iterator;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import java.util.Collection;
import java.util.Collections;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import com.fastasyncworldedit.core.command.tool.scroll.Scroll;
import java.util.Set;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.command.tool.brush.Brush;
import java.util.Map;
import com.sk89q.worldedit.internal.expression.Expression;

public class BrushSettings
{
    private static final Expression DEFAULT_SIZE;
    private final Map<SettingType, Object> constructor;
    private Brush brush;
    private Mask mask;
    private Mask sourceMask;
    private ResettableExtent transform;
    private Pattern material;
    private Expression size;
    private final Set<String> permissions;
    private Scroll scrollAction;
    
    public BrushSettings() {
        this.constructor = new ConcurrentHashMap<SettingType, Object>();
        this.size = BrushSettings.DEFAULT_SIZE;
        this.permissions = new HashSet<String>();
        this.constructor.put(SettingType.PERMISSIONS, this.permissions);
    }
    
    public BrushSettings setBrush(final Brush brush) {
        final Brush tmp = this.brush;
        if (tmp != brush) {
            if (brush == null || (tmp != null && tmp.getClass() != brush.getClass())) {
                this.clear();
            }
            this.brush = brush;
        }
        return this;
    }
    
    public BrushSettings clear() {
        this.brush = null;
        this.mask = null;
        this.sourceMask = null;
        this.transform = null;
        this.material = null;
        this.scrollAction = null;
        this.size = BrushSettings.DEFAULT_SIZE;
        this.permissions.clear();
        this.constructor.clear();
        return this;
    }
    
    public BrushSettings clearPerms() {
        this.permissions.clear();
        return this;
    }
    
    public BrushSettings addSetting(final SettingType type, final String args) {
        this.constructor.put(type, args);
        return this;
    }
    
    public Map<SettingType, Object> getSettings() {
        return this.constructor;
    }
    
    public BrushSettings setMask(final Mask mask) {
        if (mask == null) {
            this.constructor.remove(SettingType.MASK);
        }
        this.mask = mask;
        return this;
    }
    
    public BrushSettings setSourceMask(final Mask mask) {
        if (mask == null) {
            this.constructor.remove(SettingType.SOURCE_MASK);
        }
        this.sourceMask = mask;
        return this;
    }
    
    public BrushSettings setTransform(final ResettableExtent transform) {
        if (transform == null) {
            this.constructor.remove(SettingType.TRANSFORM);
        }
        this.transform = transform;
        return this;
    }
    
    public BrushSettings setFill(final Pattern pattern) {
        if (pattern == null) {
            this.constructor.remove(SettingType.FILL);
        }
        this.material = pattern;
        return this;
    }
    
    public BrushSettings setSize(final Expression size) {
        Preconditions.checkNotNull((Object)size);
        this.size = size;
        if (size == BrushSettings.DEFAULT_SIZE) {
            this.constructor.remove(SettingType.SIZE);
        }
        else {
            this.constructor.put(SettingType.SIZE, size.toString());
        }
        return this;
    }
    
    public BrushSettings setSize(final double size) {
        return this.setSize(Expression.compile(Double.toString(size), new String[0]));
    }
    
    public BrushSettings setScrollAction(final Scroll scrollAction) {
        if (scrollAction == null) {
            this.constructor.remove(SettingType.SCROLL_ACTION);
        }
        this.scrollAction = scrollAction;
        return this;
    }
    
    public BrushSettings addPermission(final String permission) {
        this.permissions.add(permission);
        return this;
    }
    
    public BrushSettings addPermissions(final String... perms) {
        Collections.addAll(this.permissions, perms);
        return this;
    }
    
    public Brush getBrush() {
        return this.brush;
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    public Mask getSourceMask() {
        return this.sourceMask;
    }
    
    public ResettableExtent getTransform() {
        return this.transform;
    }
    
    public Pattern getMaterial() {
        return this.material;
    }
    
    public double getSize() {
        try {
            return this.size.evaluate(new double[0]);
        }
        catch (final EvaluationException e) {
            throw new RuntimeException(e);
        }
    }
    
    public Expression getSizeExpression() {
        return this.size;
    }
    
    public Set<String> getPermissions() {
        return Collections.unmodifiableSet((Set<? extends String>)this.permissions);
    }
    
    public Scroll getScrollAction() {
        return this.scrollAction;
    }
    
    public boolean canUse(final Actor actor) {
        final Set<String> perms = this.getPermissions();
        for (final String perm : perms) {
            if (actor.hasPermission(perm)) {
                return true;
            }
        }
        return perms.isEmpty();
    }
    
    @Override
    public String toString() {
        String name = this.getSettings().get(SettingType.BRUSH);
        if (name != null) {
            return name;
        }
        name = this.brush.getClass().getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }
    
    static {
        DEFAULT_SIZE = Expression.compile("1", new String[0]);
    }
    
    public enum SettingType
    {
        BRUSH, 
        SIZE, 
        MASK, 
        SOURCE_MASK, 
        TRANSFORM, 
        FILL, 
        PERMISSIONS, 
        SCROLL_ACTION;
    }
}
