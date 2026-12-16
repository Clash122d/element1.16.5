// 
// Decompiled by Procyon v0.6.0
// 

package com.meldiron.commandsync.client;

import java.io.Reader;
import java.io.InputStreamReader;
import java.io.IOException;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.InetAddress;
import com.meldiron.commandsync.CommandSync;

public class ClientThread extends Thread
{
    private final CommandSync plugin;
    private final InetAddress ip;
    private final Integer port;
    private Boolean connected;
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private final Integer heartbeat;
    private final String name;
    private final String pass;
    private final String version;
    
    public ClientThread(final CommandSync plugin, final InetAddress ip, final Integer port, final Integer heartbeat, final String name, final String pass) {
        this.connected = false;
        this.version = "2.3";
        this.plugin = plugin;
        this.ip = ip;
        this.port = port;
        this.heartbeat = heartbeat;
        this.name = name;
        this.pass = pass;
        this.connect(false);
    }
    
    @Override
    public void run() {
        while (true) {
            if (this.connected) {
                this.out.println("heartbeat");
                if (this.out.checkError()) {
                    this.connected = false;
                    this.plugin.getDebugger().debug("Lost connection to the server.");
                }
                else {
                    try {
                        final int size = this.plugin.getCommonCommandsQueue().size();
                        int count = this.plugin.getCommandCount();
                        if (size > count) {
                            for (int i = count; i < size; ++i) {
                                final int integer1 = count;
                                final int integer2 = ++count;
                                final String output = this.plugin.getCommonCommandsQueue().get(i);
                                this.out.println(output);
                                this.plugin.getDebugger().debug("[" + this.socket.getInetAddress().getHostName() + ":" + this.socket.getPort() + "] Sent output - " + output);
                            }
                            this.plugin.setCommandCount(count);
                        }
                        while (this.in.ready()) {
                            final String input = this.in.readLine();
                            if (!input.equals("heartbeat")) {
                                this.plugin.getDebugger().debug("[" + this.socket.getInetAddress().getHostName() + ":" + this.socket.getPort() + "] Received input - " + input);
                                final String[] data = input.split(this.plugin.getSpacer());
                                if (!data[0].equals("console")) {
                                    continue;
                                }
                                final String command = data[2].replaceAll("\\+", " ");
                                Bukkit.getScheduler().runTask((Plugin)CommandSync.commandSync, () -> Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), command));
                                this.plugin.getDebugger().debug("Ran command /" + command);
                            }
                        }
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            else {
                this.connect(true);
            }
            try {
                Thread.sleep(this.heartbeat);
            }
            catch (final InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    private void connect(final Boolean sleep) {
        if (sleep) {
            try {
                Thread.sleep(10000L);
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
        }
        try {
            this.socket = new Socket(this.ip, this.port);
            this.out = new PrintWriter(this.socket.getOutputStream(), true);
            this.in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
            this.out.println(this.name);
            if (this.in.readLine().equals("n")) {
                this.plugin.getDebugger().debug("The name " + this.name + " is already connected.");
                this.socket.close();
                return;
            }
            this.out.println(this.pass);
            if (this.in.readLine().equals("n")) {
                this.plugin.getDebugger().debug("The password you provided is invalid.");
                this.socket.close();
                return;
            }
            this.out.println(this.version);
            if (this.in.readLine().equals("n")) {
                this.plugin.getDebugger().debug("The client's version of " + this.version + " does not match the server's version of " + this.in.readLine());
                this.socket.close();
                return;
            }
            this.connected = true;
            this.plugin.getDebugger().debug("Connected to " + this.ip.getHostName() + ":" + this.port + " under name " + this.name);
        }
        catch (final IOException e2) {
            this.plugin.getDebugger().debug("Could not connect to the server.");
        }
    }
}
