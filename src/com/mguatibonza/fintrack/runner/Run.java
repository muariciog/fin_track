package com.mguatibonza.fintrack.runner;

import com.formdev.flatlaf.FlatDarkLaf;
import com.mguatibonza.fintrack.presenter.Presenter;

public class Run {
    public static void main() {
        FlatDarkLaf.setup();
        new Presenter();
    }
}
