package com.plugin.api;

import javax.swing.JFrame;

public interface PluginContext {

    JFrame getMainFrame();

    void publish(String topic, Object payload);
    
}
