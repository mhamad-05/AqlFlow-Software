// Contract implemented by controllers that use header mini tabs.
package org.example.frontend.controller;

// Defines callbacks for header-driven section navigation.
public interface SectionController {
    void handleMiniTabClick(String tabName);

    void injectHeader(HeaderController headerController);
}
