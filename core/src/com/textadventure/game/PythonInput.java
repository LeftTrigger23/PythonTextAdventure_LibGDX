package com.textadventure.game;

import com.pty4j.PtyProcess;
import com.pty4j.PtyProcessBuilder;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class PythonInput {

    public static void main(String[] args) throws InterruptedException, IOException {
        String[] cmd = { "/bin/sh", "-l" };
        Map<String, String> env = new HashMap<>(System.getenv());
        env.put("TERM", "xterm");
        PtyProcess process = new PtyProcessBuilder().setCommand(cmd).setEnvironment(env).start();

        OutputStream os = process.getOutputStream();
        InputStream is = process.getInputStream();

// ... work with the streams ...

// wait until the PTY child process is terminated
        int result = process.waitFor();
    }
}
