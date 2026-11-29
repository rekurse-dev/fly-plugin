package com.rekurse.flyplugin;

public class PluginCore {
    private static PluginCore instance;

    private PluginCore() {}

    public static PluginCore getInstance() {
        if (instance == null) {
            instance = new PluginCore();
        }
        return instance;
    }

    public void initialize() {
        // initialize managers
    }
}
