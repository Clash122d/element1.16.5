// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson;

import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.DebugMetaInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.DebugMetaInterface;
import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.UserInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.UserInterface;
import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.MessageInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.MessageInterface;
import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.ExceptionInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.InterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.StackTraceInterface;
import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.StackTraceInterfaceBinding;
import de.Keyle.MyPet.util.sentry.marshaller.Marshaller;
import de.Keyle.MyPet.util.sentry.dsn.Dsn;
import de.Keyle.MyPet.util.sentry.DefaultSentryClientFactory;

public class GsonSentryClientFactory extends DefaultSentryClientFactory
{
    @Override
    protected Marshaller createMarshaller(final Dsn dsn) {
        final int maxMessageLength = this.getMaxMessageLength(dsn);
        final GsonMarshaller marshaller = this.createGsonMarshaller(maxMessageLength);
        final StackTraceInterfaceBinding stackTraceBinding = new StackTraceInterfaceBinding();
        stackTraceBinding.setRemoveCommonFramesWithEnclosing(this.getHideCommonFramesEnabled(dsn));
        stackTraceBinding.setInAppFrames(this.getInAppFrames(dsn));
        marshaller.addInterfaceBinding(StackTraceInterface.class, (InterfaceBinding<SentryInterface>)stackTraceBinding);
        marshaller.addInterfaceBinding(ExceptionInterface.class, (InterfaceBinding<SentryInterface>)new ExceptionInterfaceBinding(stackTraceBinding));
        marshaller.addInterfaceBinding(MessageInterface.class, (InterfaceBinding<SentryInterface>)new MessageInterfaceBinding(maxMessageLength));
        marshaller.addInterfaceBinding(UserInterface.class, (InterfaceBinding<SentryInterface>)new UserInterfaceBinding());
        marshaller.addInterfaceBinding(DebugMetaInterface.class, (InterfaceBinding<SentryInterface>)new DebugMetaInterfaceBinding());
        marshaller.setCompression(this.getCompressionEnabled(dsn));
        return marshaller;
    }
    
    protected GsonMarshaller createGsonMarshaller(final int maxMessageLength) {
        return new GsonMarshaller(maxMessageLength);
    }
}
