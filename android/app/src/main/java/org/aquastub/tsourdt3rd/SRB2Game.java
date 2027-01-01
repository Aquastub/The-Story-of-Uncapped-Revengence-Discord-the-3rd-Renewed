package org.aquastub.tsourdt3rd;

import org.libsdl.app.SDLActivity;

/** Android entry point for the SDL2-based TSoURDt3rd runtime. */
public final class SRB2Game extends SDLActivity {
    @Override
    protected String[] getLibraries() {
        return new String[] { "SDL2", "main" };
    }
}
