// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.manager;

import java.util.Iterator;
import io.netty.channel.ChannelHandler;
import com.comphenix.protocol.reflect.accessors.Accessors;
import io.netty.channel.ChannelFuture;
import java.lang.reflect.Field;
import java.util.List;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import com.comphenix.protocol.ProtocolLogger;
import java.lang.reflect.Method;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.injector.netty.Injector;
import org.bukkit.entity.Player;
import io.netty.channel.ChannelInboundHandler;
import java.util.HashSet;
import com.comphenix.protocol.injector.ListenerManager;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.injector.netty.channel.InjectionFactory;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.wrappers.Pair;
import java.util.Set;

public class NetworkManagerInjector
{
    private static final String INBOUND_INJECT_HANDLER_NAME = "protocol_lib_inbound_inject";
    private final Set<Pair<Object, FieldAccessor>> overriddenLists;
    private final ErrorReporter errorReporter;
    private final InjectionFactory injectionFactory;
    private final InjectionChannelInitializer pipelineInjectorHandler;
    private boolean closed;
    private boolean injected;
    
    public NetworkManagerInjector(final Plugin plugin, final ListenerManager listenerManager, final ErrorReporter reporter) {
        this.overriddenLists = new HashSet<Pair<Object, FieldAccessor>>();
        this.closed = false;
        this.injected = false;
        this.errorReporter = reporter;
        this.injectionFactory = new InjectionFactory(plugin, reporter, listenerManager);
        final InjectionChannelInboundHandler injectionHandler = new InjectionChannelInboundHandler(this.errorReporter, this.injectionFactory);
        this.pipelineInjectorHandler = new InjectionChannelInitializer("protocol_lib_inbound_inject", (ChannelInboundHandler)injectionHandler);
    }
    
    public Injector getInjector(final Player player) {
        return this.injectionFactory.fromPlayer(player);
    }
    
    public void inject() {
        if (this.closed || this.injected) {
            return;
        }
        final FuzzyReflection server = FuzzyReflection.fromClass(MinecraftReflection.getMinecraftServerClass());
        final List<Method> serverConnectionGetter = server.getMethodList(FuzzyMethodContract.newBuilder().parameterCount(0).banModifier(8).returnTypeExact(MinecraftReflection.getServerConnectionClass()).build());
        final Object serverInstance = server.getSingleton();
        Object serverConnection = null;
        for (final Method method : serverConnectionGetter) {
            try {
                serverConnection = method.invoke(serverInstance, new Object[0]);
                if (serverConnection != null) {
                    break;
                }
                continue;
            }
            catch (final Exception exception) {
                ProtocolLogger.debug("Exception invoking getter for server connection " + method, exception);
            }
        }
        if (serverConnection == null) {
            throw new IllegalStateException("Unable to retrieve ServerConnection instance from MinecraftServer");
        }
        final FuzzyReflection serverConnectionFuzzy = FuzzyReflection.fromObject(serverConnection, true);
        final List<Field> listFields = serverConnectionFuzzy.getFieldList(FuzzyFieldContract.newBuilder().typeDerivedOf(List.class).banModifier(8).build());
        for (final Field field : listFields) {
            if (field.getGenericType().getTypeName().contains(ChannelFuture.class.getName())) {
                final FieldAccessor accessor = Accessors.getFieldAccessor(field);
                final List<Object> value = (List<Object>)accessor.get(serverConnection);
                this.overriddenLists.add(new Pair<Object, FieldAccessor>(serverConnection, accessor));
                synchronized (value) {
                    final List<Object> newList = new ListeningList(value, (ChannelHandler)this.pipelineInjectorHandler);
                    accessor.set(serverConnection, newList);
                }
            }
        }
        this.injected = true;
    }
    
    public void close() {
        if (this.closed || !this.injected) {
            return;
        }
        this.closed = true;
        this.injected = false;
        for (final Pair<Object, FieldAccessor> list : this.overriddenLists) {
            final Object currentFieldValue = list.getSecond().get(list.getFirst());
            if (currentFieldValue instanceof ListeningList) {
                final ListeningList ourList = (ListeningList)currentFieldValue;
                final List<Object> original = ourList.getOriginal();
                synchronized (original) {
                    ourList.unProcessAll();
                    list.getSecond().set(list.getFirst(), original);
                }
            }
        }
        this.overriddenLists.clear();
        this.injectionFactory.close();
    }
}
