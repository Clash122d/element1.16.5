// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.bukkit.util.Vector;
import java.util.Arrays;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.EquivalentConverter;

public class WrappedEnumEntityUseAction extends AbstractWrapper implements ClonableWrapper
{
    public static final EquivalentConverter<WrappedEnumEntityUseAction> CONVERTER;
    private static final Class<?> PACKET_CLASS;
    private static final Class<?>[] DECLARED_CLASSES;
    private static final Class<?> HANDLE_TYPE;
    private static final MethodAccessor ACTION_USE;
    private static final ConstructorAccessor INTERACT;
    private static final ConstructorAccessor INTERACT_AT;
    private static final Object ATTACK;
    private static final WrappedEnumEntityUseAction ATTACK_WRAPPER;
    private final EnumWrappers.EntityUseAction action;
    private FieldAccessor handAccessor;
    private FieldAccessor positionAccessor;
    
    private WrappedEnumEntityUseAction(final Object handle) {
        super(WrappedEnumEntityUseAction.HANDLE_TYPE);
        this.setHandle(handle);
        this.action = EnumWrappers.getEntityUseActionConverter().getSpecific(WrappedEnumEntityUseAction.ACTION_USE.invoke(handle, new Object[0]));
    }
    
    private static ConstructorAccessor useAction(final Class<?>... parameterTypes) {
        for (final Class<?> subClass : WrappedEnumEntityUseAction.DECLARED_CLASSES) {
            final ConstructorAccessor accessor = Accessors.getConstructorAccessorOrNull(subClass, parameterTypes);
            if (accessor != null) {
                return accessor;
            }
        }
        throw new IllegalArgumentException("No constructor with " + Arrays.toString(parameterTypes) + " in " + WrappedEnumEntityUseAction.PACKET_CLASS);
    }
    
    public static WrappedEnumEntityUseAction fromHandle(final Object handle) {
        return new WrappedEnumEntityUseAction(handle);
    }
    
    public static WrappedEnumEntityUseAction attack() {
        return WrappedEnumEntityUseAction.ATTACK_WRAPPER;
    }
    
    public static WrappedEnumEntityUseAction interact(final EnumWrappers.Hand hand) {
        final Object handle = WrappedEnumEntityUseAction.INTERACT.invoke(EnumWrappers.getHandConverter().getGeneric(hand));
        return new WrappedEnumEntityUseAction(handle);
    }
    
    public static WrappedEnumEntityUseAction interactAt(final EnumWrappers.Hand hand, final Vector vector) {
        final Object handle = WrappedEnumEntityUseAction.INTERACT_AT.invoke(EnumWrappers.getHandConverter().getGeneric(hand), BukkitConverters.getVectorConverter().getGeneric(vector));
        return new WrappedEnumEntityUseAction(handle);
    }
    
    public EnumWrappers.EntityUseAction getAction() {
        return this.action;
    }
    
    public EnumWrappers.Hand getHand() {
        return EnumWrappers.getHandConverter().getSpecific(this.getHandAccessor().get(this.handle));
    }
    
    public void setHand(final EnumWrappers.Hand hand) {
        this.getHandAccessor().set(this.handle, EnumWrappers.getHandConverter().getGeneric(hand));
    }
    
    public Vector getPosition() {
        return BukkitConverters.getVectorConverter().getSpecific(this.getPositionAccessor().get(this.handle));
    }
    
    public void setPosition(final Vector position) {
        this.getPositionAccessor().set(this.handle, BukkitConverters.getVectorConverter().getGeneric(position));
    }
    
    @Override
    public WrappedEnumEntityUseAction deepClone() {
        switch (this.action) {
            case ATTACK: {
                return attack();
            }
            case INTERACT: {
                return interact(this.getHand());
            }
            case INTERACT_AT: {
                return interactAt(this.getHand(), this.getPosition());
            }
            default: {
                throw new IllegalArgumentException("Invalid EntityUseAction: " + this.action);
            }
        }
    }
    
    private FieldAccessor getHandAccessor() {
        if (this.handAccessor == null) {
            this.handAccessor = MinecraftReflection.getHandEntityUseActionEnumFieldAccessor(this.handle);
        }
        return this.handAccessor;
    }
    
    public FieldAccessor getPositionAccessor() {
        if (this.positionAccessor == null) {
            this.positionAccessor = MinecraftReflection.getVec3EntityUseActionEnumFieldAccessor(this.handle);
        }
        return this.positionAccessor;
    }
    
    static {
        CONVERTER = Converters.handle(AbstractWrapper::getHandle, WrappedEnumEntityUseAction::fromHandle, WrappedEnumEntityUseAction.class);
        PACKET_CLASS = PacketType.Play.Client.USE_ENTITY.getPacketClass();
        DECLARED_CLASSES = WrappedEnumEntityUseAction.PACKET_CLASS.getDeclaredClasses();
        HANDLE_TYPE = MinecraftReflection.getEnumEntityUseActionClass();
        ACTION_USE = MinecraftReflection.getEntityUseActionEnumMethodAccessor();
        INTERACT = useAction(EnumWrappers.getHandClass());
        INTERACT_AT = useAction(EnumWrappers.getHandClass(), MinecraftReflection.getVec3DClass());
        ATTACK = Accessors.getFieldAccessor(FuzzyReflection.fromClass(WrappedEnumEntityUseAction.PACKET_CLASS, true).getField(FuzzyFieldContract.newBuilder().requireModifier(8).typeExact(MinecraftReflection.getEnumEntityUseActionClass()).build())).get(null);
        ATTACK_WRAPPER = new WrappedEnumEntityUseAction(WrappedEnumEntityUseAction.ATTACK);
    }
}
