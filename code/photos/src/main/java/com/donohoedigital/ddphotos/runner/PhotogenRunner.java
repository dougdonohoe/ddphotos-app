package com.donohoedigital.ddphotos.runner;

import com.donohoedigital.ddphotos.config.Site;

import java.util.List;

import static com.donohoedigital.ddphotos.runner.FlagVisibility.EDITABLE;
import static com.donohoedigital.ddphotos.runner.FlagVisibility.HIDDEN;

public class PhotogenRunner extends DdphotosRunner {

    // whole number of MB; blank omits the flag
    private static final String MAX_VIDEO_MB_PATTERN = "[0-9]*";

    @Override
    public String getSubCommand() {
        return "photogen";
    }

    @Override
    public boolean showsCompletionFeedback() {
        return true;
    }

    @Override
    protected List<FlagDef> subCommandFlagDefs(Site site) {
        return List.of(
                // pass -- so that photogen only uses our args
                new FlagDef.Constant("--", HIDDEN),
                new FlagDef.BooleanFlag("--doit", false, EDITABLE),
                new FlagDef.BooleanFlag("--index", false, EDITABLE),
                new FlagDef.BooleanFlag("--resize", false, EDITABLE),
                new FlagDef.BooleanFlag("--clean", false, EDITABLE),
                new FlagDef.BooleanFlag("--hero-only", false, EDITABLE),
                new FlagDef.BooleanFlag("--sync-only", false, EDITABLE),
                new FlagDef.BooleanFlag("--no-sync", false, EDITABLE),
                new FlagDef.BooleanFlag("--force", false, EDITABLE),
                new FlagDef.ValidatedTextField("--max-video-mb", MAX_VIDEO_MB_PATTERN, EDITABLE, 50)
        );
    }
}
