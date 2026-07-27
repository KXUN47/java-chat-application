package com.matlasystems.chat.client;

import java.util.concurrent.atomic.AtomicBoolean;

public final class ClientState {

    public static final AtomicBoolean RUNNING =
            new AtomicBoolean(true);

    private ClientState() {
        throw new UnsupportedOperationException("Utility class");
    }
}