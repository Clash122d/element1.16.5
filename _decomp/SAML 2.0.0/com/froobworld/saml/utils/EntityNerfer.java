// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import java.util.Map;
import java.util.HashMap;
import com.froobworld.saml.data.NerfedEntityData;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.Saml;
import java.util.regex.Pattern;
import java.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class EntityNerfer
{
    private static Class ENTITY_INSENTIENT_CLASS;
    private static Method LIVING_ENTITY_GET_HANDLE_METHOD;
    private static Field PATHFINDER_GOAL_SELECTOR_GOALS_FIELD;
    private static Field ENTITY_INSENTIENT_GOAL_SELECTOR_FIELD;
    private static Field ENTITY_INSENTIENT_TARGET_SELECTOR_FIELD;
    private static Field PATHFINDER_GOAL_WRAPPED_UNWRAPPED_FIELD;
    
    private static Object getPathfinderGoalFromWrapped(final Object wrappedPathfinderGoal) {
        try {
            return EntityNerfer.PATHFINDER_GOAL_WRAPPED_UNWRAPPED_FIELD.get(wrappedPathfinderGoal);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static String getPathfinderGoalName(final Object wrappedPathfinderGoal) {
        final Object pathfinderGoal = getPathfinderGoalFromWrapped(wrappedPathfinderGoal);
        if (pathfinderGoal == null) {
            return null;
        }
        final String canonicalName = Objects.toString(pathfinderGoal.getClass().getCanonicalName());
        final String packageName = pathfinderGoal.getClass().getPackage().getName();
        return canonicalName.replaceFirst(Pattern.quote(packageName + "."), "");
    }
    
    private static void wrapGoalSet(final Saml saml, final Object goalSelector, final LivingEntity entity) {
        try {
            final Set goals = (Set)EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD.get(goalSelector);
            if (!(goals instanceof GoalSkippingSetWrapper)) {
                EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD.set(goalSelector, new GoalSkippingSetWrapper(saml, goals, entity));
            }
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    private static void unwrapGoalSet(final Object goalSelector) {
        try {
            final Set goals = (Set)EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD.get(goalSelector);
            if (goals instanceof GoalSkippingSetWrapper) {
                EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD.set(goalSelector, ((GoalSkippingSetWrapper)goals).getOriginal());
            }
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    private static boolean hasWrappedGoalSet(final Object goalSelector) {
        try {
            final Set goals = (Set)EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD.get(goalSelector);
            if (goals instanceof GoalSkippingSetWrapper) {
                return true;
            }
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private static boolean isNerfable(final LivingEntity entity) {
        try {
            return EntityNerfer.ENTITY_INSENTIENT_CLASS.isInstance(EntityNerfer.LIVING_ENTITY_GET_HANDLE_METHOD.invoke(entity, new Object[0]));
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean isNerfed(final LivingEntity entity) {
        if (isNerfable(entity)) {
            try {
                final Object handle = EntityNerfer.LIVING_ENTITY_GET_HANDLE_METHOD.invoke(entity, new Object[0]);
                final Object goalSelector = EntityNerfer.ENTITY_INSENTIENT_GOAL_SELECTOR_FIELD.get(handle);
                final Object targetSelector = EntityNerfer.ENTITY_INSENTIENT_TARGET_SELECTOR_FIELD.get(handle);
                if (hasWrappedGoalSet(goalSelector) || hasWrappedGoalSet(targetSelector)) {
                    return true;
                }
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
    
    public static void nerf(final Saml saml, final LivingEntity entity, final NerfedEntityData nerfedEntityData) {
        if (isNerfable(entity)) {
            Object handle = null;
            try {
                handle = EntityNerfer.LIVING_ENTITY_GET_HANDLE_METHOD.invoke(entity, new Object[0]);
                final Object goalSelector = EntityNerfer.ENTITY_INSENTIENT_GOAL_SELECTOR_FIELD.get(handle);
                final Object targetSelector = EntityNerfer.ENTITY_INSENTIENT_TARGET_SELECTOR_FIELD.get(handle);
                wrapGoalSet(saml, goalSelector, entity);
                wrapGoalSet(saml, targetSelector, entity);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
            nerfedEntityData.setAsNerfedEntityData(saml, entity);
        }
    }
    
    public static void unnerf(final Saml saml, final LivingEntity entity) {
        if (isNerfable(entity)) {
            Object handle = null;
            try {
                handle = EntityNerfer.LIVING_ENTITY_GET_HANDLE_METHOD.invoke(entity, new Object[0]);
                final Object goalSelector = EntityNerfer.ENTITY_INSENTIENT_GOAL_SELECTOR_FIELD.get(handle);
                final Object targetSelector = EntityNerfer.ENTITY_INSENTIENT_TARGET_SELECTOR_FIELD.get(handle);
                unwrapGoalSet(goalSelector);
                unwrapGoalSet(targetSelector);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
            NerfedEntityData.stripOfNerfedEntityData(saml, entity);
        }
    }
    
    static {
        final Map<String, String> pathfinderGoalWrappedClassNames = new HashMap<String, String>();
        final String defaultPathfinderGoalWrappedClassName = "PathfinderGoalWrapped";
        pathfinderGoalWrappedClassNames.put("v1_14_R1", "PathfinderGoalWrapped");
        pathfinderGoalWrappedClassNames.put("v1_13_R2", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        pathfinderGoalWrappedClassNames.put("v1_13_R1", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        pathfinderGoalWrappedClassNames.put("v1_12_R1", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        pathfinderGoalWrappedClassNames.put("v1_11_R1", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        pathfinderGoalWrappedClassNames.put("v1_10_R1", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        pathfinderGoalWrappedClassNames.put("v1_9_R2", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        pathfinderGoalWrappedClassNames.put("v1_9_R1", "PathfinderGoalSelector$PathfinderGoalSelectorItem");
        final Map<String, String> goalSetFieldNames = new HashMap<String, String>();
        final String defaultGoalSetFieldName = "d";
        goalSetFieldNames.put("v1_14_R1", "d");
        goalSetFieldNames.put("v1_13_R2", "b");
        goalSetFieldNames.put("v1_13_R1", "b");
        goalSetFieldNames.put("v1_12_R1", "b");
        goalSetFieldNames.put("v1_11_R1", "b");
        goalSetFieldNames.put("v1_10_R1", "b");
        goalSetFieldNames.put("v1_9_R2", "b");
        goalSetFieldNames.put("v1_9_R1", "b");
        try {
            EntityNerfer.ENTITY_INSENTIENT_CLASS = Class.forName("net.minecraft.server." + NmsUtils.VERSION + ".EntityInsentient");
            EntityNerfer.LIVING_ENTITY_GET_HANDLE_METHOD = Class.forName("org.bukkit.craftbukkit." + NmsUtils.VERSION + ".entity.CraftLivingEntity").getMethod("getHandle", (Class<?>[])new Class[0]);
        }
        catch (final ClassNotFoundException | NoSuchMethodException e) {
            e.printStackTrace();
        }
        try {
            EntityNerfer.PATHFINDER_GOAL_WRAPPED_UNWRAPPED_FIELD = Class.forName("net.minecraft.server." + NmsUtils.VERSION + "." + pathfinderGoalWrappedClassNames.getOrDefault(NmsUtils.VERSION, defaultPathfinderGoalWrappedClassName)).getDeclaredField("a");
            EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD = Class.forName("net.minecraft.server." + NmsUtils.VERSION + ".PathfinderGoalSelector").getDeclaredField(goalSetFieldNames.getOrDefault(NmsUtils.VERSION, defaultGoalSetFieldName));
            EntityNerfer.ENTITY_INSENTIENT_GOAL_SELECTOR_FIELD = Class.forName("net.minecraft.server." + NmsUtils.VERSION + ".EntityInsentient").getField("goalSelector");
            EntityNerfer.ENTITY_INSENTIENT_TARGET_SELECTOR_FIELD = Class.forName("net.minecraft.server." + NmsUtils.VERSION + ".EntityInsentient").getField("targetSelector");
            EntityNerfer.PATHFINDER_GOAL_WRAPPED_UNWRAPPED_FIELD.setAccessible(true);
            EntityNerfer.PATHFINDER_GOAL_SELECTOR_GOALS_FIELD.setAccessible(true);
            EntityNerfer.ENTITY_INSENTIENT_GOAL_SELECTOR_FIELD.setAccessible(true);
            EntityNerfer.ENTITY_INSENTIENT_TARGET_SELECTOR_FIELD.setAccessible(true);
        }
        catch (final NoSuchFieldException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
