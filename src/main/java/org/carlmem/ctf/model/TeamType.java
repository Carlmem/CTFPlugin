package org.carlmem.ctf.model;

import org.jspecify.annotations.NullMarked;

@NullMarked
public enum TeamType {

    RED,

    BLUE;

    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
