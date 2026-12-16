// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.JvmName;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.Cipher;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import kotlin.jvm.JvmOverloads;
import java.io.FileNotFoundException;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import java.io.OutputStream;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 4, xi = 48, d1 = { "ru/elementcraft/commons/__libraries__/okio/Okio__JvmOkioKt", "ru/elementcraft/commons/__libraries__/okio/Okio__OkioKt" })
public final class Okio
{
    @NotNull
    public static final Sink sink(@NotNull final OutputStream $this$sink) {
        return Okio__JvmOkioKt.sink($this$sink);
    }
    
    @NotNull
    public static final Source source(@NotNull final InputStream $this$source) {
        return Okio__JvmOkioKt.source($this$source);
    }
    
    @NotNull
    public static final Sink sink(@NotNull final Socket $this$sink) throws IOException {
        return Okio__JvmOkioKt.sink($this$sink);
    }
    
    @NotNull
    public static final Source source(@NotNull final Socket $this$source) throws IOException {
        return Okio__JvmOkioKt.source($this$source);
    }
    
    @JvmOverloads
    @NotNull
    public static final Sink sink(@NotNull final File $this$sink, final boolean append) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink($this$sink, append);
    }
    
    @NotNull
    public static final Sink appendingSink(@NotNull final File $this$appendingSink) throws FileNotFoundException {
        return Okio__JvmOkioKt.appendingSink($this$appendingSink);
    }
    
    @NotNull
    public static final Source source(@NotNull final File $this$source) throws FileNotFoundException {
        return Okio__JvmOkioKt.source($this$source);
    }
    
    @NotNull
    public static final Sink sink(@NotNull final Path $this$sink, @NotNull final OpenOption... options) throws IOException {
        return Okio__JvmOkioKt.sink($this$sink, options);
    }
    
    @NotNull
    public static final Source source(@NotNull final Path $this$source, @NotNull final OpenOption... options) throws IOException {
        return Okio__JvmOkioKt.source($this$source, options);
    }
    
    @NotNull
    public static final CipherSink cipherSink(@NotNull final Sink $this$cipherSink, @NotNull final Cipher cipher) {
        return Okio__JvmOkioKt.cipherSink($this$cipherSink, cipher);
    }
    
    @NotNull
    public static final CipherSource cipherSource(@NotNull final Source $this$cipherSource, @NotNull final Cipher cipher) {
        return Okio__JvmOkioKt.cipherSource($this$cipherSource, cipher);
    }
    
    @NotNull
    public static final HashingSink hashingSink(@NotNull final Sink $this$hashingSink, @NotNull final Mac mac) {
        return Okio__JvmOkioKt.hashingSink($this$hashingSink, mac);
    }
    
    @NotNull
    public static final HashingSource hashingSource(@NotNull final Source $this$hashingSource, @NotNull final Mac mac) {
        return Okio__JvmOkioKt.hashingSource($this$hashingSource, mac);
    }
    
    @NotNull
    public static final HashingSink hashingSink(@NotNull final Sink $this$hashingSink, @NotNull final MessageDigest digest) {
        return Okio__JvmOkioKt.hashingSink($this$hashingSink, digest);
    }
    
    @NotNull
    public static final HashingSource hashingSource(@NotNull final Source $this$hashingSource, @NotNull final MessageDigest digest) {
        return Okio__JvmOkioKt.hashingSource($this$hashingSource, digest);
    }
    
    @NotNull
    public static final FileSystem openZip(@NotNull final FileSystem $this$openZip, @NotNull final ru.elementcraft.commons.__libraries__.okio.Path zipPath) throws IOException {
        return Okio__JvmOkioKt.openZip($this$openZip, zipPath);
    }
    
    @NotNull
    public static final FileSystem asResourceFileSystem(@NotNull final ClassLoader $this$asResourceFileSystem) {
        return Okio__JvmOkioKt.asResourceFileSystem($this$asResourceFileSystem);
    }
    
    public static final boolean isAndroidGetsocknameError(@NotNull final AssertionError $this$isAndroidGetsocknameError) {
        return Okio__JvmOkioKt.isAndroidGetsocknameError($this$isAndroidGetsocknameError);
    }
    
    @JvmOverloads
    @NotNull
    public static final Sink sink(@NotNull final File $this$sink) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink($this$sink);
    }
    
    @NotNull
    public static final BufferedSource buffer(@NotNull final Source $this$buffer) {
        return Okio__OkioKt.buffer($this$buffer);
    }
    
    @NotNull
    public static final BufferedSink buffer(@NotNull final Sink $this$buffer) {
        return Okio__OkioKt.buffer($this$buffer);
    }
    
    @JvmName(name = "blackhole")
    @NotNull
    public static final Sink blackhole() {
        return Okio__OkioKt.blackhole();
    }
    
    public static final <T extends Closeable, R> R use(final T $this$use, @NotNull final Function1<? super T, ? extends R> block) {
        return Okio__OkioKt.use($this$use, block);
    }
}
