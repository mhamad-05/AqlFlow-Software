package org.example.frontend.controller;

public interface SectionController {
    void handleMiniTabClick(String tabName);

    void injectHeader(HeaderController headerController);
}
