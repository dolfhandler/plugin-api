package com.plugin.api;

import javax.swing.JComponent;

public interface Plugin {

    String getName();

    void start(PluginContext context);

    void stop();

    JComponent getUI();
}
