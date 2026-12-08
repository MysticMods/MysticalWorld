package mysticmods.mysticalworld.config;

import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraftforge.common.ForgeConfigSpec;

public abstract class FeatureConfig extends AbstractConfig {

  public FeatureConfig() {
    super();
  }

  public boolean isFeature() {
    return true;
  }

  public abstract GenerationStep.Decoration getStage();

  public abstract boolean shouldSpawn();

  @Override
  public abstract void apply(ForgeConfigSpec.Builder builder);

  @Override
  public void reset() {
  }
}
