package com.stsvita.compat;

import com.stsvita.backend.VitaNatives;
import com.stsvita.gen.BuildFlags;

public final class RoomGc {

    private static final long ROOM_MIN_FREE = 32L << 20;

    public static void collect(boolean fight) {
        long free = Runtime.getRuntime().freeMemory();
        boolean run = fight || free < ROOM_MIN_FREE;
        long t0 = BuildFlags.BENCH ? VitaNatives.micros() : 0;
        if (run) {
            System.gc();
        }
        if (BuildFlags.BENCH) {
            VitaNatives.log("[bench-roomgc] fight=" + fight + " free_kb=" + (free >> 10) + " gc=" + run
                    + " ms=" + (VitaNatives.micros() - t0) / 1000 + " after_kb="
                    + (Runtime.getRuntime().freeMemory() >> 10));
        }
    }

    private RoomGc() {}
}
