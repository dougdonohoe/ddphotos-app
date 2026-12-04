package com.donohoedigital.ddphotos.runner;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PhotogenRunnerTest {

    @Test
    public void syncFlags_offByDefault_passedWhenChecked() {
        List<FlagDef> defs = new PhotogenRunner().subCommandFlagDefs(null);
        for (String name : List.of("--sync-only", "--no-sync")) {
            FlagDef def = defs.stream().filter(d -> d.name().equals(name)).findFirst().orElseThrow();
            assertEquals(List.of(), def.toArgs("false"), name);
            assertEquals(List.of(name), def.toArgs("true"), name);
        }
    }

    @Test
    public void maxVideoMb_omittedWhenBlank_passedWithValue() {
        FlagDef.ValidatedTextField def = (FlagDef.ValidatedTextField) new PhotogenRunner().subCommandFlagDefs(null)
                .stream().filter(d -> d.name().equals("--max-video-mb")).findFirst().orElseThrow();
        assertEquals(List.of(), def.toArgs(""));
        assertEquals(List.of(), def.toArgs(null));
        assertEquals(List.of("--max-video-mb", "25"), def.toArgs("25"));
        assertTrue("".matches(def.pattern()));
        assertTrue("25".matches(def.pattern()));
        assertFalse("-1".matches(def.pattern()));
        assertFalse("2.5".matches(def.pattern()));
    }
}
