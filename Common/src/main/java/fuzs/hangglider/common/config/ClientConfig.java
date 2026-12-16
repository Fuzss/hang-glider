package fuzs.hangglider.common.config;

import fuzs.puzzleslib.common.api.config.v3.Config;
import fuzs.puzzleslib.common.api.config.v3.ConfigCore;

public class ClientConfig implements ConfigCore {
    @Config(description = "Automatically switch to third-person mode while gliding.")
    public boolean autoThirdPersonGliding = false;
}
