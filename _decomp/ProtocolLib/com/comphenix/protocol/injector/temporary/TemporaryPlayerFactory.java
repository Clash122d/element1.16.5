// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.temporary;

import java.util.Iterator;
import com.comphenix.protocol.events.NetworkMarker;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.utility.ChatExtensions;
import com.comphenix.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import com.comphenix.protocol.utility.ByteBuddyFactory;
import com.comphenix.net.bytebuddy.description.ByteCodeElement;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.implementation.MethodDelegation;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import org.bukkit.Bukkit;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.AllArguments;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.FieldValue;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.Origin;
import java.lang.reflect.Method;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.This;
import com.comphenix.protocol.injector.netty.Injector;
import org.bukkit.entity.Player;
import java.lang.reflect.Constructor;

public class TemporaryPlayerFactory
{
    private static final Constructor<? extends Player> PLAYER_CONSTRUCTOR;
    
    private TemporaryPlayerFactory() {
    }
    
    public static Injector getInjectorFromPlayer(final Player player) {
        if (player instanceof TemporaryPlayer) {
            return ((TemporaryPlayer)player).getInjector();
        }
        return null;
    }
    
    public static void setInjectorForPlayer(final Player player, final Injector injector) {
        ((TemporaryPlayer)player).setInjector(injector);
    }
    
    private static Constructor<? extends Player> setupProxyPlayerConstructor() {
        final MethodDelegation implementation = MethodDelegation.to(new Object() {
            @RuntimeType
            public Object delegate(@This final Object obj, @Origin final Method method, @FieldValue("injector") final Injector injector, @AllArguments final Object... args) throws Throwable {
                final String methodName = method.getName();
                if (injector == null) {
                    throw new IllegalStateException("Unable to find injector.");
                }
                if (methodName.equals("getPlayer")) {
                    return injector.getPlayer();
                }
                if (methodName.equals("getAddress")) {
                    return injector.getAddress();
                }
                if (methodName.equals("getServer")) {
                    return Bukkit.getServer();
                }
                Label_0175: {
                    if (!methodName.equals("chat")) {
                        if (!methodName.equals("sendMessage")) {
                            break Label_0175;
                        }
                    }
                    try {
                        final Object argument = args[0];
                        if (argument instanceof String) {
                            return sendMessage(injector, (String)argument);
                        }
                        if (argument instanceof String[]) {
                            for (final String message : (String[])argument) {
                                sendMessage(injector, message);
                            }
                            return null;
                        }
                    }
                    catch (final Exception exception) {
                        throw exception.getCause();
                    }
                }
                if (methodName.equals("kickPlayer")) {
                    injector.disconnect((String)args[0]);
                    return null;
                }
                final Player updated = injector.getPlayer();
                if (updated != obj && updated != null) {
                    return method.invoke(updated, args);
                }
                if (methodName.equals("isOnline")) {
                    return injector.isConnected();
                }
                if (methodName.equals("getName")) {
                    return "UNKNOWN[" + injector.getAddress() + "]";
                }
                throw new UnsupportedOperationException("The method " + method.getName() + " is not supported for temporary players.");
            }
        });
        final ElementMatcher.Junction<ByteCodeElement> callbackFilter = ElementMatchers.not((ElementMatcher<? super ByteCodeElement>)ElementMatchers.isDeclaredBy(Object.class).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(TemporaryPlayer.class)));
        try {
            final Constructor<?> constructor = ByteBuddyFactory.getInstance().createSubclass(TemporaryPlayer.class, ConstructorStrategy.Default.DEFAULT_CONSTRUCTOR).name(TemporaryPlayerFactory.class.getPackage().getName() + ".TemporaryPlayerInvocationHandler").implement(Player.class).method(callbackFilter).intercept(implementation).make().load(ByteBuddyFactory.getInstance().getClassLoader(), ClassLoadingStrategy.Default.INJECTION).getLoaded().getDeclaredConstructor((Class<?>[])new Class[0]);
            return (Constructor<? extends Player>)constructor;
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException("Failed to find Temporary Player constructor!", e);
        }
    }
    
    private static Object sendMessage(final Injector injector, final String message) {
        for (final PacketContainer packet : ChatExtensions.createChatPackets(message)) {
            injector.sendClientboundPacket(packet.getHandle(), null, false);
        }
        return null;
    }
    
    public static Player createTemporaryPlayer() {
        try {
            return (Player)TemporaryPlayerFactory.PLAYER_CONSTRUCTOR.newInstance(new Object[0]);
        }
        catch (final ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to create temporary player", exception);
        }
    }
    
    static {
        PLAYER_CONSTRUCTOR = setupProxyPlayerConstructor();
    }
}
