package com.racing.ui;

import com.racing.model.Player;
import javafx.beans.value.ChangeListener;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Window;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

class KeyboardControls {
    private static final Set<KeyCode> GAME_KEYS = EnumSet.of(
            KeyCode.W, KeyCode.A, KeyCode.S, KeyCode.D,
            KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT);

    private final Scene scene;
    private final Set<KeyCode> pressed = EnumSet.noneOf(KeyCode.class);
    private final EventHandler<KeyEvent> keyPressedFilter;
    private final EventHandler<KeyEvent> keyReleasedFilter;
    private final ChangeListener<Boolean> focusListener = (obs, wasFocused, isFocused) -> {
        if (!isFocused) {
            pressed.clear();
        }
    };
    private Window window;

    KeyboardControls(Scene scene, Runnable onToggleDebug) {
        this.scene = scene;

        keyPressedFilter = e -> {
            pressed.add(e.getCode());
            if (e.getCode() == KeyCode.F1) {
                onToggleDebug.run();
            }
            if (GAME_KEYS.contains(e.getCode())) {
                e.consume();
            }
        };
        keyReleasedFilter = e -> {
            pressed.remove(e.getCode());
            if (GAME_KEYS.contains(e.getCode())) {
                e.consume();
            }
        };
    }

    void attach() {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, keyPressedFilter);
        scene.addEventFilter(KeyEvent.KEY_RELEASED, keyReleasedFilter);
        window = scene.getWindow();
        if (window != null) {
            window.focusedProperty().addListener(focusListener);
        }
    }

    void detach() {
        scene.removeEventFilter(KeyEvent.KEY_PRESSED, keyPressedFilter);
        scene.removeEventFilter(KeyEvent.KEY_RELEASED, keyReleasedFilter);
        if (window != null) {
            window.focusedProperty().removeListener(focusListener);
        }
    }

    void applyTo(List<Player> players) {
        players.get(0).getInput().set(
                pressed.contains(KeyCode.W), pressed.contains(KeyCode.S),
                pressed.contains(KeyCode.A), pressed.contains(KeyCode.D));
        players.get(1).getInput().set(
                pressed.contains(KeyCode.UP), pressed.contains(KeyCode.DOWN),
                pressed.contains(KeyCode.LEFT), pressed.contains(KeyCode.RIGHT));
    }
}
