/*
 * Copyright (C) 2019 Tachibana General Laboratories, LLC
 * Copyright (C) 2019 Yaroslav Pronin <proninyaroslav@mail.ru>
 *
 * This file is part of Download Navi.
 *
 * Download Navi is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Download Navi is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Download Navi.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.tachibana.downloader.core;

import android.os.Build;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/*
 * SSL handshake error solution: https://www.freshbytelabs.com/2018/09/how-to-solve-sslhandshakeexception-in.html
 */

public class TLSSocketFactory extends SSLSocketFactory
{
    private static volatile SSLSocketFactory sharedDelegate;
    private final SSLSocketFactory delegate;

    public TLSSocketFactory() throws KeyManagementException, NoSuchAlgorithmException
    {
        delegate = getSharedDelegate();
    }

    private static SSLSocketFactory getSharedDelegate() throws KeyManagementException, NoSuchAlgorithmException
    {
        SSLSocketFactory local = sharedDelegate;
        if (local == null) {
            synchronized (TLSSocketFactory.class) {
                local = sharedDelegate;
                if (local == null) {
                    SSLContext context = SSLContext.getInstance("TLS");
                    context.init(null, null, null);
                    local = context.getSocketFactory();
                    sharedDelegate = local;
                }
            }
        }
        return local;
    }

    @Override
    public String[] getDefaultCipherSuites()
    {
        return delegate.getDefaultCipherSuites();
    }

    @Override
    public String[] getSupportedCipherSuites()
    {
        return delegate.getSupportedCipherSuites();
    }

    @Override
    public Socket createSocket() throws IOException
    {
        return configureSocket(delegate.createSocket());
    }

    @Override
    public Socket createSocket(Socket s, String host, int port, boolean autoClose) throws IOException
    {
        return configureSocket(delegate.createSocket(s, host, port, autoClose));
    }

    @Override
    public Socket createSocket(String host, int port) throws IOException
    {
        return configureSocket(delegate.createSocket(host, port));
    }

    @Override
    public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException
    {
        return configureSocket(delegate.createSocket(host, port, localHost, localPort));
    }

    @Override
    public Socket createSocket(InetAddress host, int port) throws IOException
    {
        return configureSocket(delegate.createSocket(host, port));
    }

    @Override
    public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort) throws IOException
    {
        return configureSocket(delegate.createSocket(address, port, localAddress, localPort));
    }

    private Socket configureSocket(Socket socket)
    {
        try {
            socket.setReceiveBufferSize(512 * 1024);
            socket.setTcpNoDelay(true);
        } catch (Exception ignored) {
            /* Best-effort socket tuning */
        }
        if (socket instanceof SSLSocket && Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            ((SSLSocket)socket).setEnabledProtocols(new String[] {"TLSv1.1", "TLSv1.2"});
        }

        return socket;
    }
}